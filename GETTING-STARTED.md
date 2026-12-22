# Getting Started on a Mac

Do steps 1 to 3 once, with a grown-up. After that, you only need [Every time you code](#every-time-you-code).

## 1. Install Java

First, find out which chip your Mac has. Click the Apple menu in the top left corner, then **About This Mac**.

| It says | You need |
|---|---|
| Chip: **Apple** M1, M2, M3 or another M number | **aarch64** (also called ARM) |
| Processor: **Intel** | **x64** |

1. Go to **https://adoptium.net** and find the latest **LTS** version for **macOS** and your chip.
2. Download the **.pkg** file.
3. Open it and follow the steps. Your grown-up may need to type the Mac's password.

## 2. Install Visual Studio Code

This free app is where you will read, change and run your code.

1. Go to **https://code.visualstudio.com** and download it for Mac.
2. Open your **Downloads** folder. If you see a `.zip` or `.dmg` file, double-click it.
3. Drag **Visual Studio Code** into your **Applications** folder.

Don't use TextEdit for code. It can change your `"` marks into curly ones that Java can't read.

## 3. Get the lessons

You don't need an account.

1. Go to **https://github.com/m2creative/STEMTASTIC**
2. Click the green **Code** button, then **Download ZIP**.
3. Open your **Downloads** folder. If you see a ZIP file, double-click it to unzip it. Safari may have done this for you.
4. Drag the folder whose name starts with `STEMTASTIC` into your **Documents** folder.

## Every time you code

1. Open **Visual Studio Code**.
2. Click **File**, then **Open Folder**, and choose your STEMTASTIC folder. You should see `lessons` on the left.
3. Click **Terminal** at the top of the screen, then **New Terminal**. A box opens where you can type commands.

If your Mac asks to let Visual Studio Code use your Documents folder, click **Allow**. If it asks whether you trust the authors, check with your grown-up. If it offers to install Java extensions, you can say no. You don't need them.

### Check that Java works

Type this in the terminal and press **Return**:

```
java --version
```

You should see a version number that is **11 or bigger**.

### Run your first program

```
java lessons/01-hello/Hello.java
```

If you see a space explorer card, you're ready for [Lesson 1](lessons/01-hello/README.md)! 🎉

### Handy keys

| To do this | Press |
|---|---|
| Save your file (do this before you run it!) | **Command + S** |
| Undo a mistake | **Command + Z** |
| Get your last command back in the terminal | **Up arrow** |
| Stop a stuck program | Click the terminal, then **Control + C** (not Command) |

## If you can't install Java

Your grown-up or teacher can choose a free online Java compiler. Copy the code from a `.java` file, paste it in and press **Run**.

- If you get an error about the class name, change the name after the first `class` to `Main`.
- Lessons 2 and 7 ask for typed answers. If the website has an **Input** box, type every answer there first, one on each line.

## Fixing errors

Read the **first** error message. It usually tells you the line number.

| The message says | Try this |
|---|---|
| `';' expected` | Add a `;` at the end of that line, or the line just above |
| `cannot find symbol` | Check your spelling. Java thinks `Name` and `name` are different |
| `reached end of file while parsing` | You're missing a `}` |
| `unclosed string literal` | You're missing a `"` |
| `incompatible types` | You mixed types, such as putting text in an `int` |
| `Unable to locate a Java Runtime`, or `command not found: java` | Java isn't installed. If you just installed it, quit Visual Studio Code with Command + Q and open it again |
| `illegal character` | You may have curly quotes. Delete them and type `"` again in Visual Studio Code |
| `file not found` | Make sure you opened the folder that has `lessons` in it |

Still stuck? Read your code out loud, line by line. Then ask a friend or your teacher.

## Stay safe

- Don't put your full name, address, school or passwords in your code.
- Ask a grown-up before you install something or make an account.
