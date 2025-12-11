[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/n4JhxjZ1)

# TEAM CODE CATALYSTS
Samuel Wizda
Zuhaira Noor
Emma Strickland
Ayman Chowdhury
Anh H. X. Nhu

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

3) History Sidebar:

This extension improves usability by adding a dedicated history panel to the right side of the application window. 
* **Automatic Tracking:** Every expression evaluated by the user is automatically added to the top of the history list.
* **Recall:** Users can double-click any entry in the history list to instantly load that expression back into the input field for re-evaluation or editing.
* **Favorites:** Users can select an expression and click the "Toggle Favorite" button. Favorited expressions are visually marked with a star (★), allowing users to easily keep track of their best generated images.
