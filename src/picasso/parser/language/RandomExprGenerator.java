package picasso.parser.language;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import picasso.util.LanguageTracker;

/**
 * Generates random Picasso expressions.
 *
 * This class builds a random expression string in the Picasso language,
 * using a depth-bounded recursive algorithm.
 * 
 * @author Zuhaira Noor
 */
public class RandomExprGenerator {

    private final Random rng;
    private final int maxDepth;
    private final int minDepth = 3; // enforce at least this depth before allowing leaves/random for interesting expressions

    // Tracks whether any leaf has used x or y for this expression
    private boolean usedVariable;

    // Picasso language at construction time
    private final String[] unaryFunctions;
    private final String[] noArgFunctions; // random()
    private final String[] multiArgFunctions; // perlinColor, perlinBW
    private final String[] imageFunctions; // imageWrap, imageClip
    private final String[] binaryOperators;
    private final String[] imageFiles;

    /**
     * Constructs a generator with a given max depth and a new Random.
     *
     * @param maxDepth maximum recursive depth of the expression tree
     */
    public RandomExprGenerator(int maxDepth) {
        this(new Random(), maxDepth);
    }

    /**
     * Construct a generator with a specific Random and max depth.
     *
     * @param rng random number generator to use
     * @param maxDepth maximum recursive depth of the expression tree
     */
    public RandomExprGenerator(Random rng, int maxDepth) {
        if (maxDepth < 0) {
            throw new IllegalArgumentException("maxDepth must be non-negative");
        }
        if (rng == null) {
            throw new IllegalArgumentException("random number generator is required");
        }
        this.rng = rng;
        this.maxDepth = maxDepth;

        // Saving current Picasso Language from LanguageTracker into local arrays 
        // so we don't have to repeatedly look it up on every recursive call.
        this.unaryFunctions = LanguageTracker.getUnaryFunctions().toArray(new String[0]);
        this.noArgFunctions = LanguageTracker.getNoArgFunctions().toArray(new String[0]);
        this.multiArgFunctions = LanguageTracker.getMultiExprFunctions().toArray(new String[0]);
        this.imageFunctions = LanguageTracker.getImageFunctions().toArray(new String[0]);
        this.binaryOperators = LanguageTracker.getBinaryOperators().toArray(new String[0]);
        this.imageFiles = LanguageTracker.getImageFiles().toArray(new String[0]);
    }

    /**
     * Build a random expression string with this generator's maxDepth.
     *
     * @return Picasso expression string
     */
    public String buildExpression() {
        usedVariable = false; // reset for new expression
        String expr = build(maxDepth);
        return expr;
    }

    /**
     * Main recursive builder.
     *
     * @param depthRemaining how many more levels deep we can go
     * @return sub-expression string
     */
    private String build(int depthRemaining) {
        if (depthRemaining == 0) {
            // Must stop so return a leaf
            return buildLeaf(depthRemaining);
        }

        // Compute current depth
        int currentDepth = maxDepth - depthRemaining;

        // don't produce a leaf or a no-arg function before we reach minDepth.
        boolean forceNonLeaf = currentDepth < minDepth;

        /*
         * Categories:
         *   0: leaf
         *   1: unary function
         *   2: binary operator
         *   3: no-arg function (e.g. random())
         *   4: multi-expr function (e.g. perlinColor, perlinBW)
         *   5: image-based function (e.g. imageWrap, imageClip)
         *
         * Construct a weighted list of available categories and pick one at random.
         */
        List<Integer> choices = new ArrayList<>();

        // 0) LEAF: only after minDepth, will be more likely closer to reaching maxDepth
        if (!forceNonLeaf) {
        	int leafWeight;
        	if (depthRemaining <= 2) {
        	    leafWeight = 2;
        	} else {
        	    leafWeight = 1;
        	}

            for (int i = 0; i < leafWeight; i++) {
                choices.add(0);
            }
        }

        // 1) UNARY: should be very common
        if (unaryFunctions.length > 0) {
            for (int i = 0; i < 5; i++) { // weight: 5
                choices.add(1);
            }
        }

        // 2) BINARY: also very common
        if (binaryOperators.length > 0) {
            for (int i = 0; i < 4; i++) { // weight: 4
                choices.add(2);
            }
        }

        // 3) NO-ARG (random): very rare, only after minDepth
        if (noArgFunctions.length > 0) {
            if (rng.nextInt(10) == 0) { // 1 out of 10 chance of being added
                choices.add(3);
            }
        }

        // 4) MULTI-EXPR (perlins): occasional
        if (multiArgFunctions.length > 0) {
            choices.add(4); // weight: 1
        }
        
        // 5) IMAGE-BASED (imageWrap/Clip): very rare, only if we have images in images/ dir
        if (imageFunctions.length > 0 && imageFiles.length > 0) {
            if (rng.nextInt(20) == 0) { // 1 out of 20 chance of being added
                choices.add(5);
            }
        }

        int cases = choices.get(rng.nextInt(choices.size()));

        switch (cases) {
            case 0:
                return buildLeaf(depthRemaining);
            case 1:
                return buildUnary(depthRemaining);
            case 2:
                return buildBinary(depthRemaining);
            case 3:
                return buildNoArg();
            case 4:
                return buildMultiExpr(depthRemaining);
            case 5:
            	return buildImageFunction(depthRemaining);
            default:
                return buildLeaf(depthRemaining);
        }
    }

    /**
     * Builds a leaf expression.
     * Strongly biased toward x and y, and force x or y near the bottom if we have not used a variable yet.
     */
    private String buildLeaf(int depthRemaining) {
        // If near the bottom and have not used a variable yet, force leaf to be x or y
        if (!usedVariable && depthRemaining <= 2) {
            usedVariable = true;
            if (rng.nextBoolean()) {
                return "x";
            } else {
                return "y";
            } // same probability for x or y
        }

        // Bias: 4/7 of leaves are x or y, 1/7 numeric, 2/7 color
        int choice = rng.nextInt(7);
        switch (choice) {
            case 0:
            case 1:
                usedVariable = true;
                return "x";
            case 2:
            case 3:
                usedVariable = true;
                return "y";
            case 4:
                // numeric constant
                return formatConstant(rng.nextDouble());
            default:
                // RGB color: [c1,c2,c3]
                String c1 = formatConstant(rng.nextDouble());
                String c2 = formatConstant(rng.nextDouble());
                String c3 = formatConstant(rng.nextDouble());
                return "[" + c1 + "," + c2 + "," + c3 + "]";
        }
    }

    /**
     * Builds a unary function in the format: func(expr)
     * Geometric functions are preferred for more interesting images.
     */
    private String buildUnary(int depthRemaining) {
        if (unaryFunctions.length == 0) {
            return buildLeaf(depthRemaining);
        }

        // Preferred unary functions for patterns that are not too flat 
        String[] preferred = { "sin", "cos", "tan", "atan" };

        String func;

        // Pick from preferred with high probability
        if (rng.nextInt(10) < 7) { // 70% chance to use preferred list
            List<String> availablePreferred = new ArrayList<>();
            for (String p : preferred) {
                for (String u : unaryFunctions) {
                    if (p.equals(u)) {
                        availablePreferred.add(p);
                        break;
                    }
                }
            }
            if (!availablePreferred.isEmpty()) {
                func = availablePreferred.get(rng.nextInt(availablePreferred.size()));
            } else {
                func = pickAnyUnary(); // pick any unary function from the whole list
            }
        } else {
            func = pickAnyUnary();
        }

        String arg = build(depthRemaining - 1);
        return func + "(" + arg + ")";
    }

    /**
     * Helper: pick a unary function from the full list,
     * making clamp/wrap much rarer than others.
     */
    private String pickAnyUnary() {
        String func;
        while (true) {
            func = unaryFunctions[rng.nextInt(unaryFunctions.length)];

            // Flattening functions made rare
            if ("clamp".equals(func) || "wrap".equals(func) || "log".equals(func) || "exp".equals(func)) {
                // ~10% chance to accept
                if (rng.nextInt(10) == 0) {
                    break;
                } else {
                    continue;
                }
            }
            // Any other unary function is fine
            break;
        }
        return func;
    }

    /**
     * Builds a no-arg function in the format: func()
     */
    private String buildNoArg() {
        if (noArgFunctions.length == 0) {
            return buildLeaf(0);
        }
        String func = noArgFunctions[rng.nextInt(noArgFunctions.length)];
        return func + "()";
    }

    /**
     * Builds a binary operator expression in the format: (expr bin-op expr)
     */
    private String buildBinary(int depthRemaining) {
        if (binaryOperators.length == 0) {
            return buildLeaf(depthRemaining);
        }

        String op = pickBinaryOperator();
        String left = build(depthRemaining - 1);
        String right = build(depthRemaining - 1);
        return "(" + left + " " + op + " " + right + ")";
    }

    /**
     * Helper: chooses any binary operator with equal probability.
     */
    private String pickBinaryOperator() {
        int opIndex = rng.nextInt(binaryOperators.length);
        return binaryOperators[opIndex];
    }


    /**
     * Builds a multi-expr function in the format: func(expr, expr)
     */
    private String buildMultiExpr(int depthRemaining) {
        if (multiArgFunctions.length == 0) {
            return buildLeaf(depthRemaining);
        }
        String func = multiArgFunctions[rng.nextInt(multiArgFunctions.length)];

        StringBuilder sb = new StringBuilder();
        sb.append(func).append("(");
        for (int i = 0; i < 2; i++) {
            sb.append(build(depthRemaining - 1));
            if (i == 0) {
                sb.append(",");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /**
     * Builds an image-based function in the format: func("filename", expr, expr)
     * Uses the filenames of files in the images/ directory.
     */
    private String buildImageFunction(int depthRemaining) {
        if (imageFunctions.length == 0 || imageFiles.length == 0) {
            return buildLeaf(depthRemaining);
        }
        String func = imageFunctions[rng.nextInt(imageFunctions.length)];
        String file = imageFiles[rng.nextInt(imageFiles.length)];
        String xExpr = build(depthRemaining - 1);
        String yExpr = build(depthRemaining - 1);

        return func + "(\"" + file + "\"," + xExpr + "," + yExpr + ")";
    }

    /**
     * Format randomly generated constants according to Picasso parser 
     */
    private String formatConstant(double value) {
    	String s = Double.toString(value);

        // No scientific notation
        if (s.contains("E") || s.contains("e")) {
            s = convertScientificToPlain(s);
        }

        // Avoid "-0"
        if (s.equals("-0")) s = "0";

        return s;
    }
    
    /**
     * Converts string with scientific notation into a plain decimal string.
     */
    private String convertScientificToPlain(String sci) {
        java.math.BigDecimal bd = new java.math.BigDecimal(sci);

        String plain = bd.toPlainString();

        // Remove trailing zeros and decimal point
        plain = plain.replaceAll("0+$", "").replaceAll("\\.$", "");

        return plain;
    }

}
