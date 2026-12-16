# Photo Renamer · Tagging photos in Java Swing

Chenyu Zhang and Xing Hu built this alpha project for University of Toronto CSC207 in fall 2016. Tags become part of photo filenames, so the interface also exposes earlier names.

## A small photo collection

Imagine a folder of winter travel photos with camera-generated names. Putting tags in the filenames makes them visible in a normal file browser, even outside this app. It also changes the paths that other programs may have saved. The old-name view matters because a label change affects the file itself.

| Step | What to inspect |
|---|---|
| Select a copy of a photo | Record its starting filename |
| Add `trip` twice | Check that the collection contains one `@trip` entry |
| Add `winter` | Confirm the two distinct tags |
| Inspect the old-name action | Compare the displayed history with the starting name |

The automated check covers the tag collection. The actual rename and history walkthrough is a separate manual exercise.

## Implementation

Start with [the Swing entry](photo_renamer/PhotoRenamer.java), follow [the file manager](Backend/ImageManager.java) and inspect [the tag collection](Backend/TagCollection.java). The [old-name action](GUI/OldNameButtonListener.java) handles name history.

Use a JDK and run the check below. To inspect the app, run `java -cp out photo_renamer.PhotoRenamer` on copies of images in a temporary directory. The application can rename files on disk.

## Local check

```sh
mkdir -p out && javac -encoding UTF-8 -d out photo_renamer/PhotoRenamer.java TagCheck.java && java -cp out TagCheck
```

## Verification and limits

The GUI entry point compiled. The independent tag check confirmed that repeating “trip” and adding “winter” creates two entries, with the expected @ prefix. No personal photos were renamed.

## What would make renaming safer?

Two photos might be assigned the same destination name, or another application might move the file during editing. A useful follow-up is to attempt both cases in a disposable folder and verify that the original files remain recoverable. A name history alone cannot guarantee recovery after a filesystem error.
