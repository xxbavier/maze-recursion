# Project 1: Maze Recursion

## Overview
This project demonstrates the use of recursion to solve a maze. The program navigates through a 2D grid, finding a path from the start to the end while avoiding obstacles.

## Features
- Recursive backtracking algorithm.
- Handles mazes of varying sizes.
- Visual representation of the maze and the solution path.

## Requirements
- Java Development Kit (JDK) 8 or higher.
- Basic understanding of recursion and arrays.


## File Structure
- `MazeSolver.java`: Main program file containing the recursive algorithm.
- `maze.txt`: Example maze input file.
- `README.md`: Project documentation.

## Example Input
The maze is represented as a text file:
```
1 1 1 1 1
1 0 0 0 1
1 0 1 0 1
1 0 1 0 0
1 1 1 1 1
```
- `1` represents walls.
- `0` represents open paths.

## Example Output
The program will display the solved maze with the path marked:
```
1 1 1 1 1
1 * * * 1
1 * 1 * 1
1 * 1 * *
1 1 1 1 1
```