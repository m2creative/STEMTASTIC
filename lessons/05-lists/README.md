# Lesson 5: Lists

**You will make:** a plant growth tracker with a bar chart.

## Big idea

A variable is one box. A **list** is a row of boxes with one name.

```java
ArrayList<Integer> heights = new ArrayList<>();
heights.add(2);
heights.add(5);
```

`<Integer>` means the list holds whole numbers. Use `<String>` for text.

| Code | What it does |
|---|---|
| `heights.add(9)` | Adds 9 to the end |
| `heights.get(0)` | Gets the **first** item |
| `heights.size()` | Counts the items |
| `heights.remove(0)` | Removes the first item |

⚠️ **Java counts from 0.** In a list of 4 items, the positions are 0, 1, 2 and 3. Asking for position 4 crashes!

This loop visits every item. Read it as "for each height in heights":

```java
for (int height : heights) {
    System.out.println(height);
}
```

## Run it

```
java lessons/05-lists/PlantTracker.java
```

## Change it

1. Add two more measurements. The chart updates by itself!
2. Try `heights.get(100)` and read the error.
3. Make a list of your favorite animals and print each one.

## Challenge

Find the total, hottest and average temperature. You should get 80, 24 and 20.0.

```
java lessons/05-lists/Challenge.java
```

⬅️ [Lesson 4](../04-methods/README.md) | ➡️ Next: [Lesson 6: Classes](../06-classes/README.md)
