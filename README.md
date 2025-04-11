# Final Year Project - A concurrency-based game environment

## Project Description: 
The intial aim of the project was to develop a game-playing environment using a programming language such as Java. 
<br><br>
The game-playing environment developed in this project is a simplified version of the board game battleships, where the user can start and play multiple games concurrently against an enemy AI. 
<br><br>
The systems general features are detailed as followed:
- A graphical user interface
- Advanced feature to be able to play multiple games simultaneously 
- Error reporting within the environment
- User wins and losses are tracked and displayed

This project has two main releases:
- release-1.0
- release-2.0

More detail on features and bug fixes belonging to each release can be found in 'RELEASE-NOTES.md'.

## How to use this project:
As this project is a game-playing environment, there is only a need to run it in order to play. Below describes the two ways this can be done:

### Running the jar file
This project was created with the use of maven and configured with the Apache Maven Assembly plugin. The plugin has allowed me to package the project into a single runnable jar file including dependencies that can be easily downloaded and ran.

The relevant jar file can be found in the battleships/packaged jar file/ folder, named 'battleships-1.0-SNAPSHOT-jar-with-dependencies.jar'.
To play, download this file and run it on your computer.

### Running the Main class in an IDE
As this is a maven project, the steps below can be followed to import and run the project on an IDE that can support maven. 

1. Download this project
2. Import the downloaded file as a maven project in your chosen IDE
3. Run the 'Main.java' file found in the /battleships/src/main/java/battleships/game/ folder


