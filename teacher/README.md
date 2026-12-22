# Teacher Guide

This course is written for roughly ages 10 to 14, with no coding experience. You don't need to be an expert, but do each lesson yourself before you teach it.

## Learn it first

For each lesson:

1. Read the page and run the example.
2. Do the "Change it" steps and the challenge **without** looking at the answer.
3. Compare with [the solutions](solutions). There is often more than one right answer.
4. Explain the big idea out loud in two sentences. If you get stuck, reread that part.
5. Break the program on purpose and read the errors. Students will hit the same ones.

Being one or two lessons ahead of your students is enough to begin.

## Before the first class

- Follow [Getting Started](../GETTING-STARTED.md) on a **student** Mac, signed in as a student. Installing Java usually needs an administrator password, so school-managed Macs may need your IT team.
- Check each Mac's chip (Apple menu, **About This Mac**). Apple and Intel Macs need different Java downloads.
- Install everything before the first class so lesson time goes to coding.
- If installs are blocked, pick one online compiler for everyone. Check its age rules, ads and privacy policy, and try Lesson 2 in it, because typed input works differently on each site.
- Share this link: https://github.com/m2creative/STEMTASTIC. Students don't need a GitHub account to read or download it.
- Solutions are in this public repository, so students can find them. Treat challenges as practice, not tests.

## A 45-minute lesson

| Minutes | Activity |
|---|---|
| 5 | Warm-up: ask the question from the table below |
| 10 | Show the big idea and type the code live. Mistakes are useful, so fix them aloud |
| 5 | Students predict what the example prints, then run it |
| 10 | "Change it", in pairs |
| 10 | Challenge |
| 5 | Share one thing that broke and how it was fixed |

Lessons 5 and 6 may need two sessions each. Allow two or three for Lesson 7.

## Lesson notes

| Lesson | Warm-up question | Watch out for |
|---|---|---|
| 1 | Can you give exact steps for making a sandwich? | Missing `;` or `"`. `"Age: " + age + 5` joins the text instead of adding, so it needs `(age + 5)` |
| 2 | What do you decide each morning, and how? | `=` instead of `==`. A `;` straight after `if (...)`. Order matters: the 30 to 40 check must come before `temperature < 100` |
| 3 | What do you do over and over? | Loops that never end. Being off by one with `<` and `<=` |
| 4 | What machines take something in and give something out? | Confusing `return` (gives back) with `println` (shows). Writing a method inside `main` |
| 5 | What lists do you use? | Counting from 0. Whole number division: `7 / 2` is `3`, but `7 / 2.0` is `3.5` |
| 6 | What do all robots have? What can they do? | Mixing up the class (blueprint) and the object (thing). Forgetting `new` or `this.` |
| 7 | What makes a quiz fun? | Trying too much at once. Change one thing, run it, then continue |

## When a student is stuck

Ask before you tell, and let them keep the keyboard:

1. What did you want to happen?
2. What happened instead?
3. What does the first line of the error say?
4. What did you change last?

**Finished early?** Ask them to add a feature, or to help someone using only questions.
**Finding it hard?** Stay with "Change it" and leave the challenge for later.

## Check understanding

- **After Lesson 3:** can they predict what a short loop prints?
- **After Lesson 5:** can they explain why `get(0)` is the first item?
- **After Lesson 7:** can they add a feature and explain how it works?

## Running the solutions

```
java teacher/solutions/Lesson1.java
```

Change the number for Lessons 1 to 6. Lesson 7 is open-ended, so it has no single answer.
