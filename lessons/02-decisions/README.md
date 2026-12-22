# Lesson 2: Decisions

**You will make:** a program that says if water is ice, liquid or steam.

## Big idea

Programs can choose what to do, just like you: **if** it's raining, take an umbrella, or **else** wear sunglasses.

```java
if (temperature <= 0) {
    System.out.println("It's ice!");
} else {
    System.out.println("It's not ice.");
}
```

The question goes inside `( )`. The answer must be true or false.

| Symbol | Means |
|---|---|
| `==` | is equal to |
| `!=` | is not equal to |
| `<` and `>` | is less than, is greater than |
| `<=` and `>=` | is less than or equal to, is greater than or equal to |

⚠️ One `=` puts a value in a box. Two `==` asks a question.

## Asking the user

A `Scanner` reads what someone types:

```java
Scanner input = new Scanner(System.in);
int temperature = input.nextInt();
```

The line `import java.util.Scanner;` at the top tells Java where to find it.

## Run it

```
java lessons/02-decisions/WaterChecker.java
```

Type a number and press **Return**. Try `-5`, `20` and `100`.

## Change it

1. Add an `else if` that says "Nice and warm!" from 30 to 40 degrees. Where does it need to go?
2. What happens if you type a word instead of a number? It crashes! You'll fix that kind of problem in Lesson 7.

## Challenge

Make a roller coaster height checker in `Challenge.java`.

```
java lessons/02-decisions/Challenge.java
```

⬅️ [Lesson 1](../01-hello/README.md) | ➡️ Next: [Lesson 3: Loops](../03-loops/README.md)
