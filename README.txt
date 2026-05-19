MediTrack Pro - File Based Version

This version uses Core Java + Swing + File Handling.
No MySQL, no JDBC, no database setup required.

Default Login:
Username: admin
Password: admin123

How to run from terminal:
1. Open terminal in this project folder.
2. Compile:
   javac -d out src/meditrack/*.java src/meditrack/model/*.java src/meditrack/dao/*.java src/meditrack/ui/*.java
3. Run:
   java -cp out meditrack.Main

Data is saved automatically inside the data folder as .txt files.
