# Lesson 4: Methods

**You will make:** a program that finds your weight on other planets.

## Big idea

A **method** is a mini-program with a name. Think of a juice machine: fruit goes **in**, juice comes **out**. Build it once and use it as often as you like.

```java
static double weightOn(double earthWeight, double gravity) {
    return earthWeight * gravity;
}
```

- `double` at the front is the type of answer that comes **out**.
- `weightOn` is the name.
- `earthWeight` and `gravity` go **in**. They are called **parameters**.
- `return` sends the answer back.

Use it by writing its name. This is called **calling** the method:

```java
double marsWeight = weightOn(40, 0.38);
```

A method that gives nothing back is `void`. Now you know part of what `static void main` means!

## Run it

```
java lessons/04-methods/PlanetWeight.java
```

`printf` is a fancy print. `%s` is a space for text, `%.1f` is a space for a number with 1 decimal place, and `%n` starts a new line.

## Change it

1. Change `earthWeight`.
2. Add Saturn, with gravity of about `1.07`.
3. Write a method `sayHello(String name)` and call it with three different names.

## Challenge

Finish the rectangle calculator. For a 5 by 3 rectangle, the area is 15 and the perimeter is 16.

```
java lessons/04-methods/Challenge.java
```

⬅️ [Lesson 3](../03-loops/README.md) | ➡️ Next: [Lesson 5: Lists](../05-lists/README.md)
