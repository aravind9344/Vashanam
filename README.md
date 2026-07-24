# Vashanam - AI Voice-Controlled Music Player

Vashanam is a desktop music player built using Java, Spring Boot, JavaFX, and PostgreSQL. I started this project to learn desktop application development and to explore how voice recognition can be integrated into a Java application.

The application lets users manage their music library, search songs, create playlists, and control playback using voice commands.

## Features

- Import songs from a local folder
- Search songs by title, artist, or album
- Play, Pause, Resume and Stop music
- Voice commands for music control
- Playlist management
- Favorite songs
- Album artwork support
- Modern JavaFX desktop interface

## Voice Commands

Example commands:

- Play Believer
- Play Once Upon a Time
- Pause
- Resume
- Stop
- Next
- Previous

Voice recognition is implemented using the **Vosk Speech Recognition** engine, which works offline and converts spoken commands into text before executing them.

## Technologies Used

- Java 21
- Spring Boot
- JavaFX
- PostgreSQL
- SQLite
- JDBC
- Maven
- Vosk Speech Recognition

## Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── model
 ├── database
 ├── player
 ├── ui
 └── util
```

## Why I Built This

I wanted to build something beyond a basic CRUD application. Instead of creating another management system, I decided to build a desktop music player with voice control. This project helped me understand JavaFX, media playback, database integration, and speech recognition.

## Challenges

Some of the challenges I faced while building this project were:

- Integrating offline speech recognition
- Handling MP3 playback in JavaFX
- Managing music metadata
- Connecting voice commands with application actions
- Organizing the project using a layered architecture

Working through these problems helped me improve my debugging and Java development skills.

## Future Improvements

There are still several features I would like to add:

- Better voice recognition accuracy
- Natural language voice commands
- AI-based song recommendations
- Shuffle and repeat modes
- Lyrics support
- Recently played songs
- Dark and light themes

## Screenshots

Screenshots will be added soon.

## Getting Started

Clone the repository:

```bash
git clone https://github.com/your-username/vashanam.git
```

Open the project in IntelliJ IDEA and run:

```bash
mvn clean javafx:run
```

## Author

**Aravind S**

This project was developed as a personal project to improve my Java backend and desktop application development skills.
