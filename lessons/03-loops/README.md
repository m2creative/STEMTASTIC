# Lesson 3: Loops

**You will make:** a rocket countdown.

## Big idea

Computers never get bored of repeating things. A **loop** runs the same code again and again.

Use a **`for` loop** when you know how many times:

```java
for (int i = 1; i <= 3; i++) {
    System.out.println(i);
}
```

It has three parts:

1. `int i = 1` is where to start.
2. `i <= 3` means keep going while this is true.
3. `i++` adds 1 after each turn. (`i--` takes away 1.)

This prints 1, 2, 3.

Use a **`while` loop** to keep going until something changes:

```java
while (fuel > 0) {
    fuel = fuel - 25;
}
```

⚠️ If the question is always true, the loop never ends. Press **Control + C** to stop it.

## Run it

```
java lessons/03-loops/Countdown.java
```

## Change it

1. Start the countdown at 20.
2. Count down by twos, using `i = i - 2`.
3. Make the rocket use 10 fuel each time.

## Challenge

Print the numbers 1 to 20, but print `STEM` for every number that can be divided by 3.

Hint: `%` gives the **remainder** after dividing. `6 % 3` is 0, so 6 can be divided by 3. `7 % 3` is 1, so 7 can't.

```
java lessons/03-loops/Challenge.java
```

⬅️ [Lesson 2](../02-decisions/README.md) | ➡️ Next: [Lesson 4: Methods](../04-methods/README.md)
