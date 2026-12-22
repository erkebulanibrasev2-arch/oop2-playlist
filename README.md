# Playlist

## Program and class diagram

Playlist models artists, songs, and ordered playlists. Artists keep their original details, while songs count plays and likes. A song can appear in multiple playlists, so playing it from either playlist updates the same object. Each playlist manages its own order and capacity.

![UML class diagram](docs/classes.png)

## Compile and run

Use Java 17 or newer from the project root.

```text
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main output

![Main output](docs/screenshots/main-output.png)

### Test output

![Passing checks](docs/screenshots/tests-passing.png)

## Design and reflection

### Returning an artist and an array

`getArtist()` can return the artist object because its fields are final and it has no setters. The artist class is final too, so a subclass cannot change that behavior. `getSongs()` returns a new array because callers could otherwise replace entries in the playlist's private array. The new array contains the same song objects, so their play counts remain shared.

### Playlist and song relationship

The relationship is aggregation because songs exist independently of a playlist. The same song can belong to several playlists, and removing it from one leaves the song and the other playlists intact.

### Bug found and fixed

The first version of `getSongs()` returned the internal array. The copy checks failed because its length included unused slots and changing the returned array changed the playlist. The method now copies the occupied entries into a new array of length `count`.

