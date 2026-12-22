# Getting Started

There are two ways to run Java. **Pick one.** Ask a grown-up to help.

| | Best for |
|---|---|
| **Way A: On your computer** | Windows and Mac computers where you can install things |
| **Way B: In a web browser** | Chromebooks, tablets and school computers |

## Way A: On your computer

### 1. Install Java (only once, with a grown-up)

1. Go to **https://adoptium.net** and download the latest **LTS** version for your computer.
2. Open the downloaded file and follow the steps. The normal choices are fine.

You also need a program for editing code. We suggest **Visual Studio Code**, free from **https://code.visualstudio.com**.

### 2. Get the lessons

You don't need an account.

1. Go to **https://github.com/m2creative/STEMTASTIC**
2. Click the green **Code** button, then **Download ZIP**.
3. Unzip it. On Windows, right-click the file and choose **Extract All**. On a Mac, double-click it.
4. Find the folder whose name starts with `STEMTASTIC`. If there is another `STEMTASTIC` folder inside, use the inside one. The right folder has `lessons` in it.

### 3. Open the folder

1. Open Visual Studio Code.
2. Click **File**, then **Open Folder**, and choose your STEMTASTIC folder.
3. If it asks whether you trust the authors, check with your grown-up.
4. Click **Terminal**, then **New Terminal**. A box opens at the bottom where you can type commands.

### 4. Check that Java works

Type this in the terminal and press **Enter**:

```
java --version
```

You should see a version number. It must be **11 or bigger**. If you just installed Java, close and reopen Visual Studio Code first.

### 5. Run your first program

```
java lessons/01-hello/Hello.java
```

If you see a space explorer card, you're ready for [Lesson 1](lessons/01-hello/README.md)! 🎉

**To change a program:** click its file on the left, edit it, **save it** (Ctrl+S, or Cmd+S on a Mac), then run the command again.

**To stop a stuck program:** click the terminal and press **Ctrl+C**.

## Way B: In a web browser

1. Ask your grown-up or teacher to choose an online Java compiler. Searching for "online Java compiler" finds several free ones.
2. On the GitHub website, open a lesson and click its `.java` file.
3. Copy all the code.
4. Paste it into the online compiler, replacing what was there, and press **Run**.

Good to know:

- If you get an error about the class name, change the name after the first `class` to `Main`.
- Lessons 2 and 7 ask you to type answers. Some websites have an **Input** box for this. Type every answer there **before** pressing Run, one on each line.
- Save your work by copying it into a document. The website might not keep it.

## Fixing errors

Read the **first** error message. It usually tells you the line number.

| The message says | Try this |
|---|---|
| `';' expected` | Add a `;` at the end of that line, or the line just above |
| `cannot find symbol` | Check your spelling. Java thinks `Name` and `name` are different |
| `reached end of file while parsing` | You're missing a `}` |
| `unclosed string literal` | You're missing a `"` |
| `incompatible types` | You mixed types, such as putting text in an `int` |
| `java` is not recognized, or command not found | Java isn't installed, or you need to reopen the terminal |
| `file not found` | Make sure you opened the folder that has `lessons` in it |

Still stuck? Read your code out loud, line by line. Then ask a friend or your teacher.

## Stay safe

- Don't put your full name, address, school or passwords in your code.
- Ask a grown-up before you install something or make an account.
