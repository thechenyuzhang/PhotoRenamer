# Photo Renamer · Can a tag change be undone?

Xing Hu and I built this Java Swing alpha for the University of Toronto's CSC207 Software Design course in fall 2016. Storing tags directly in filenames makes them visible in any file browser. It also means that editing a label changes a real path on disk.

## Follow a rename backward

Suppose a photo starts as `lake.jpg`. After adding `trip` and `winter`, a user wants to restore the original name.

| Layer | What happens when the user selects **Change Back**? |
|---|---|
| [Swing listener](GUI/OldNameButtonListener.java#L47-L84) | Reads a selection from the image's name history and calls `goBackToName`. |
| [Image model](Backend/Image.java#L195-L248) | Constructs a path, attempts a filesystem rename and rebuilds tags on success. |
| [Image manager](Backend/ImageManager.java) | Tracks image objects separately from the folder listing that Swing refreshes. |

The model removes the existing manager entry before the rename succeeds and constructs paths using a Windows separator. If the old name is already occupied, history alone cannot guarantee recovery. I would check for a conflict before changing either the file or the manager.

[TagCheck.java](TagCheck.java) checks the tag rules in memory. The GUI entry compiled and the check passed. Adding `trip` twice and `winter` once produced two entries with `@trip` first. No personal photos were renamed.

<details>
<summary>Compile with a JDK and test the tag collection</summary>

```sh
mkdir -p out && javac -encoding UTF-8 -d out photo_renamer/PhotoRenamer.java TagCheck.java && java -cp out TagCheck
```

The check exercises [TagCollection](Backend/TagCollection.java). To explore the interface, open [the Swing entry point](photo_renamer/PhotoRenamer.java) or run `java -cp out photo_renamer.PhotoRenamer`. Work only with disposable copies in an isolated folder, including the working directory. The manual rename and recovery cases remain unverified.

</details>
