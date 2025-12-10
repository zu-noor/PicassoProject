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

1. Resize feature in the GUI:

This feature allows users to change the size of the image displayed as a result of evaluating the expression.
When the application is run, the user can click the "resize" button in the upper panel of the pop-up window.
The program then prompts the user for a new width and height for the window in pixels with the current size
of the image as a default input. When the user adds the new dimensions, the image in the window will be 
regenerated for the new size. If the new size is larger than the default, it will increase the size of the 
window. If the user doesn't enter a new value for the width or height, the size will remain the same. If the
user enters a size that is smaller than the window, the portion of the window not used by the new image size 
will be black. If the user does not enter anything for width or height, the program will generate a new pop-up
window that states that the dimensions must be integers and that the size is invalid.
