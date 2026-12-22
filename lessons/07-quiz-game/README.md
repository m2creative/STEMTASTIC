# Lesson 7: Build a quiz game

**You will make:** a science quiz to play with your friends.

This project uses everything you've learned: variables, input, decisions, loops, methods, lists and classes. Can you find each one in the code?

## One new idea: catching errors

In Lesson 2, typing a word instead of a number crashed the program. Now we can **catch** the error:

```java
try {
    return Integer.parseInt(input.nextLine().trim());
} catch (NumberFormatException error) {
    System.out.println("Please type a whole number, like 7:");
}
```

Java **tries** the first part. If it goes wrong, Java runs the `catch` part instead of crashing. `Integer.parseInt` turns text like `"7"` into the number `7`.

## Run it

```
java lessons/07-quiz-game/QuizGame.java
```

Try typing `banana` as an answer.

## Make it yours

Pick any of these. Easy ones are first.

1. ⭐ Add three questions of your own. The answers must be whole numbers.
2. ⭐ Print a special message for a perfect score.
3. ⭐⭐ Give players a second try.
4. ⭐⭐ Ask for the player's name and use it. Hint: `input.nextLine()` reads text.
5. ⭐⭐⭐ Make questions with word answers. Hint: compare text with `.equalsIgnoreCase()`, not `==`.

Then swap with a friend and play each other's quiz.

🎉 **You finished the course. You're a Java programmer!**

⬅️ [Lesson 6](../06-classes/README.md) | [Back to the start](../../README.md)
