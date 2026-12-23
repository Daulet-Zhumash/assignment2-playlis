# Assignment 2: Playlist

This Java program models a small music application with artists, songs, and playlists. Each song belongs to one artist and stores its play and like counts. A playlist stores songs in a fixed-size array and can share the same song objects with other playlists. The classes demonstrate encapsulation, association, and aggregation.

## Class diagram

![UML class diagram](docs/classes.png)

## Compile and run

Requires Java 17 or newer. From the project root:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Screenshots of the sample output and passing tests are in `docs/screenshots/`.

## Encapsulation and object relationships

`getArtist()` may return the original Artist object because Artist is immutable: all its fields are final and it has no setters. Returning it cannot let outside code change the artist's state. `getSongs()` must return a new array because arrays are mutable. If it returned the internal array, a caller could replace or remove playlist entries directly and bypass the Playlist methods.

The relationship between Playlist and Song is aggregation because a Song can exist independently of a Playlist. The same Song object can also be stored in more than one playlist.

## Bug example and fix

A common array-removal bug is to decrement `count` without shifting the remaining elements. That leaves a gap and can make later operations read the wrong entries. The `remove()` method shifts all following songs one position left, decrements `count`, and sets the freed last cell to `null`. Replace this example with a real bug you encountered and fixed while working on the project, as requested by the assignment.

## AI use

ChatGPT was used to help draft and review the Java implementation, tests, UML diagram, and README. The student should review, understand, and be able to explain every part of the submitted code. AI code completion in the IDE must remain turned off as required by the assignment.
