# Photo Renamer • Tagging photos in Java Swing

Chenyu Zhang and Xing Hu built this alpha project for University of Toronto CSC207 in fall 2016. Tags become part of photo filenames, so the interface also exposes earlier names.

## How it works

Start with [the Swing entry](photo_renamer/PhotoRenamer.java), follow [the file manager](Backend/ImageManager.java) and inspect [the tag collection](Backend/TagCollection.java). The [old-name action](GUI/OldNameButtonListener.java) handles name history.

Use a JDK and run the check below. To inspect the app, run `java -cp out photo_renamer.PhotoRenamer` on copies of images in a temporary directory. The application can rename files on disk.

## Offline check

```sh
mkdir -p out && javac -encoding UTF-8 -d out photo_renamer/PhotoRenamer.java TagCheck.java && java -cp out TagCheck
```

## Results and limits

The GUI entry point compiled. The independent tag check confirmed that repeating “trip” and adding “winter” creates two entries, with the expected @ prefix. No personal photos were renamed.
