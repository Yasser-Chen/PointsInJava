# PointsInJava

This repository contains an old bug I discovered in 2019 and recovered from an old hard drive. I reproduced the issue and created a fix.

## Commits
- First commit: the buggy implementation.
- Second commit: my fix.

## Notes
- I'll run it and fix it instantly, xd.
- I did a solution, but I still remember I had questions, so 100% there is something cool to fix in here.

## Notes
- Compile using :
```
    javac.exe .\Main.java
```
- Run using :
```
    java.exe Main
```

## Solution
```
    //after this instruction :
    p = inp.nextInt();
    // must add this :
    inp.nextLine();
    // meaning you must consume the line or else the next usage of nextInt wouldn't work
```