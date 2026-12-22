# Lesson 6: Classes and objects

**You will make:** a team of robots.

## Big idea

A **class** is a blueprint. An **object** is a real thing built from it. From one robot blueprint you can build as many robots as you want, each with its own name and battery.

```java
Robot bolt = new Robot("Bolt", 50);
bolt.move();
```

A class has three main parts:

1. **Fields** are what it *has*, like `name` and `battery`.
2. A **constructor** is how to *build* it. It has the same name as the class.
3. **Methods** are what it *can do*, like `move()`.

In the constructor, `this.name = name` means "put the name I was given into **this** robot's name box".

You've used objects already: `Scanner` and `ArrayList` are classes that came with Java.

## Run it

```
java lessons/06-classes/RobotTeam.java
```

Before you run it, guess: which robot runs out of power?

## Change it

1. Build a third robot.
2. Add a `dance()` method that uses 5 battery.
3. Give robots a `color` field. What else has to change?

## Challenge

Finish the virtual pet.

```
java lessons/06-classes/Challenge.java
```

⬅️ [Lesson 5](../05-lists/README.md) | ➡️ Next: [Lesson 7: Quiz game](../07-quiz-game/README.md)
