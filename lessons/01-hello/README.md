# Lesson 1: Hello, Java!

**You will make:** a space explorer card.

## Big idea

A program is a list of instructions. The computer follows them from top to bottom.

A **variable** is like a labeled box. You put a value inside and use the label to get it back.

```java
String name = "Nova";
int age = 10;
```

Every box has a **type**, which says what can go in it:

| Type | Holds | Example |
|---|---|---|
| `String` | Text | `"Nova"` |
| `int` | Whole numbers | `10` |
| `double` | Decimal numbers | `1.4` |
| `boolean` | True or false | `true` |

This prints a message on the screen. The `+` joins text and variables together:

```java
System.out.println("Name: " + name);
```

**What about `public class` and `public static void main`?** Every program here has them. `main` is where Java starts. You'll learn more later, so just leave them there for now.

## Run it

```
java lessons/01-hello/Hello.java
```

## Change it

1. Make up a new explorer name and age.
2. Add a variable for a favorite planet and print it.
3. Delete one `;` and run it. Read the error, then put it back.

## Challenge

Open `Challenge.java` in this folder and do each `TODO`. Lines that start with `//` are **comments**. They are notes for people, and Java skips them.

```
java lessons/01-hello/Challenge.java
```

Hint: Java can multiply using `*`.

➡️ Next: [Lesson 2: Decisions](../02-decisions/README.md)
