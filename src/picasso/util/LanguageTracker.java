package picasso.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

import picasso.parser.language.BuiltinFunctionsReader;

/**
 * Loads data about the Picasso language from the same conf files and directories that the parser uses.
 *
 * This will let features like random expression generator stay in sync with
 * whatever functions, operators, and images are available in our Picasso Language.
 *
 * Sources:
 *   - conf/functions.conf (function names)
 *   - conf/operations.prop (operator symbols)
 *   - images/* (image filenames)
 *   
 * @author Zuhaira Noor
 */
public final class LanguageTracker {

    private static final String OPS_FILE = "conf/operations.prop";
    private static final String IMAGES_DIR = "images";

    // Function categories
    private static final List<String> UNARY_FUNCTIONS;
    private static final List<String> NO_ARG_FUNCTIONS; // random
    private static final List<String> MULTI_EXPR_FUNCTIONS; // perlinColor, perlinBW
    private static final List<String> IMAGE_FUNCTIONS; // imageWrap, imageClip

    // Operators and images
    private static final List<String> BINARY_OPERATORS;
    private static final List<String> IMAGE_FILES;

    static {
        UNARY_FUNCTIONS = new ArrayList<>();
        NO_ARG_FUNCTIONS = new ArrayList<>();
        MULTI_EXPR_FUNCTIONS = new ArrayList<>();
        IMAGE_FUNCTIONS = new ArrayList<>();
        BINARY_OPERATORS = new ArrayList<>();
        IMAGE_FILES = new ArrayList<>();

        loadFunctions();
        loadOperators();
        loadImages();
    }

    private LanguageTracker() {
        // no instantiation needed as it's only a utility class
    }

    /**
     * Load function names from conf/functions.conf using BuiltinFunctionsReader
     * and classify them as unary, no-arg, or multi-arg.
     */
    private static void loadFunctions() {
        List<String> functions = BuiltinFunctionsReader.getFunctionsList();
        if (functions == null) {
            return;
        }

        for (String func : functions) {
            if (func == null) {
                continue;
            }
            String name = func.trim();
            if (name.isEmpty()) {
                continue;
            }

            if (isNoArgFunctionName(name)) {
                NO_ARG_FUNCTIONS.add(name);
            } else if (isImageFunctionName(name)) {
                IMAGE_FUNCTIONS.add(name);
            } else if (isMultiExprFunctionName(name)) {
                MULTI_EXPR_FUNCTIONS.add(name);
            } else {
                UNARY_FUNCTIONS.add(name);
            }
        }
    }

    /**
     * Load operator symbols from conf/operations.prop and keep only
     * the binary operators we want to use in random expressions.
     */
    private static void loadOperators() {
        Properties props = new Properties();
        File file = new File(OPS_FILE);
        if (!file.exists()) {
            // If missing, just leave the operators list empty.
            return;
        }

        try (FileInputStream in = new FileInputStream(file)) {
            props.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not load operations file: " + OPS_FILE, e);
        }

        for (String key : props.stringPropertyNames()) {
            if (key == null) {
                continue;
            }
            String op = key.trim();
            if (op.isEmpty()) {
                continue;
            }
            if (isBinaryOperatorSymbol(op)) {
                BINARY_OPERATORS.add(op);
            }
        }
    }

    /**
     * Load image filenames from the images/ directory.
     * Can be any .png/.jpg/.jpeg files.
     */
    private static void loadImages() {
        File dir = new File(IMAGES_DIR);
        if (!dir.isDirectory()) {
            return;
        }
        String[] files = dir.list((d, name) -> {
            if (name == null) {
                return false;
            }
            String lower = name.toLowerCase();
            return (lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg"));
        });
        if (files != null) {
            IMAGE_FILES.addAll(Arrays.asList(files));
        }
    }

    // Classification:

    /**
     * No-argument functions
     */
    private static boolean isNoArgFunctionName(String name) {
        return "random".equals(name);
    }

    /**
     * Image-based multi-arg functions (need filename + exprs).
     */
    private static boolean isImageFunctionName(String name) {
        return "imageWrap".equals(name) || "imageClip".equals(name);
    }

    /**
     * Non-image multi-arg functions that take only expression arguments.
     */
    private static boolean isMultiExprFunctionName(String name) {
        return "perlinColor".equals(name) || "perlinBW".equals(name);
    }

    /**
     * Binary operators we want to use in random expressions.
     */
    private static boolean isBinaryOperatorSymbol(String op) {
        // excluding assignment
        if (op.length() != 1) {
            return false;
        }
        char c = op.charAt(0);
        return (c == '+' || c == '-' || c == '*' || c == '/' || c == '%' || c == '^');
    }

    // Getters:

    public static List<String> getUnaryFunctions() {
        return Collections.unmodifiableList(UNARY_FUNCTIONS);
    }

    public static List<String> getNoArgFunctions() {
        return Collections.unmodifiableList(NO_ARG_FUNCTIONS);
    }

    public static List<String> getMultiExprFunctions() {
        return Collections.unmodifiableList(MULTI_EXPR_FUNCTIONS);
    }

    public static List<String> getImageFunctions() {
        return Collections.unmodifiableList(IMAGE_FUNCTIONS);
    }

    public static List<String> getBinaryOperators() {
        return Collections.unmodifiableList(BINARY_OPERATORS);
    }

    public static List<String> getImageFiles() {
        return Collections.unmodifiableList(IMAGE_FILES);
    }
}
