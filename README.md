[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/n4JhxjZ1)

# TEAM CODE CATALYSTS
Ayman Chowdhury
Anh H. X. Nhu
Zuhaira Noor
Emma Strickland
Samuel Wizda

# Picasso

An application that allows the user to create expressions that
evaluate to colors and then eventually to images.

The given code base is a good start, but it is sparsely documented
(document each method/part after you understand what it's doing), and,
as your application grows, you may need to refactor.

See the specification for Picasso on the course web site.

## Running Picasso

To run Picasso, run `picasso.Main`

## Project Organization

`src` - the source code for the project

`conf` - the configuration files for the project

`images` - contains some sample images generated from Picasso. Some of the expressions for these images can be found in the `expressions` directory.

## Code Base History

This code base originated as a project in a course at Duke University.  The professors realized that the code could be designed better and refactored.  This code base has some code leftover from the original version.

## Extensions

1) Resize feature in the GUI:

This feature allows users to change the size of the image displayed as a result of evaluating the expression.
When the application is run, the user can click the "resize" button in the upper panel of the pop-up window.
The program then prompts the user for a new width and height for the window in pixels with the current size
of the image as a default input. When the user adds the new dimensions, the image in the window will be 
regenerated for the new size. If the new size is larger than the default, it will increase the size of the 
window. If the user doesn't enter a new value for the width or height, the size will remain the same. If the
user enters a size that is smaller than the window, the portion of the window not used by the new image size 
will be black. If the user does not enter anything for width or height, the program will generate a new pop-up
window that states that the dimensions must be integers and that the size is invalid.

2) Random Expression Generator:

This extension adds a feature that automatically generates random Picasso expressions for the user. When the application is running, the user can click the “Random” button in the button panel to produce a new, randomly generated expression, which is immediately inserted into the text field and evaluated on the spot. The user can also edit this generated expression in the text field afterward, allowing them to modify or build upon the randomized structure before re-evaluating it.

The generator creates expressions by randomly combining supported Picasso functions, operators, constants, and variables using a depth-bounded recursive algorithm. A minimum depth of 3 is enforced so that early expressions cannot terminate too soon, ensuring that generated images are sufficiently non-trivial, while a maximum depth of 8 (can be increased or decreased in Frame.java) prevents expressions from becoming too large to evaluate efficiently. To ensure that the results are visually interesting rather than flat or monochromatic, the generator applies several weighting adjustments: functions such as sin, cos, and atan appear more frequently because they tend to produce smooth variation across the canvas, while flattening functions like clamp, wrap, log, and exp appear less frequently. Binary operators are selected uniformly, and leaf nodes (constants and colors) are biased toward including x and y so that the resulting image changes across the screen. Image-based functions may also occasionally appear.

This extension uses the LanguageTracker helper class, which obtains information about the Picasso language. LanguageTracker reads and categorizes all supported functions, operators, and available image files in the Picasso project. By organizing them into groups such as unary functions, binary operators, multi-argument functions, and no-argument functions, the random generator automatically adapts to the current language configuration without requiring manual updates when new features are added.

3) History Sidebar:

This extension improves usability by adding a dedicated history panel to the right side of the application window. 
* **Automatic Tracking:** Every expression evaluated by the user is automatically added to the top of the history list.
* **Recall:** Users can double-click any entry in the history list to instantly load that expression back into the input field for re-evaluation or editing.
* **Favorites:** Users can select an expression and click the "Toggle Favorite" button. Favorited expressions are visually marked with a star (★), allowing users to easily keep track of their best generated images.

4) Animation of Expressions Over Time
This extension adds time-based animation by building in a new variable t, representing a time parameter that changes continuously during animation. All expression nodes were updated to accept an additional t argument in their evaluate method, allowing any expression containing t—such as sin(x+t) or rgb(x, y, t)—to evolve smoothly over time. The Evaluator was modified to store and pass this time value when computing pixel colors. Expression without t will still behave exactly like before.

A new Animate button was added to the GUI, which runs a background thread that loops t forward and backward, re-evaluating and repainting the canvas at each step. This helps animation become smooth without freezing the interface.Users just need to click the button to enable dynamic visual effects (movement, color shifting, ...).


