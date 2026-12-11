# quizgame
# Java Quiz Application

##  Project Description
Java Quiz Application is a console-based multiple-choice quiz game developed using Java. The application consists of 10 general knowledge questions, each containing four answer options.

Users must select the correct answer by entering the corresponding option number. The program evaluates the answers, calculates the final score and percentage, and displays feedback based on the player's performance.

The application also includes a **High Score Tracking System** that stores the highest score in a text file (`highscore.txt`) and retrieves it whenever the program is executed again.

## Features
- 10 multiple-choice general knowledge questions.
- Randomized question order every time the quiz starts.
- Four answer options for each question.
- Input validation to prevent invalid answers.
- Automatic score calculation.
- Percentage-based performance evaluation.
- Persistent high score storage using file handling.
- Displays the correct answer when the user selects a wrong option.

##  Technologies Used
- Java
- Scanner Class
- ArrayList and List
- Collections Framework
- Randomization using `Collections.shuffle()`
- File Handling (`Files`, `Path`, `Paths`)
- Exception Handling
- String Formatting

## How It Works
1. The program initializes a collection of 10 predefined general knowledge questions.
2. The previously stored high score is retrieved from `highscore.txt`.
3. The questions are shuffled randomly using `Collections.shuffle()`.
4. Each question is displayed with four possible answers.
5. The user enters an option number between 1 and 4.
6. The program validates the input and checks whether the selected answer is correct.
7. The score is updated for every correct answer.
8. After completing all questions, the program calculates the final score and percentage.
9. Feedback is displayed based on the user's performance.
10. The new score is compared with the previous high score.
11. If the new score is higher, the high score is updated and saved in `highscore.txt`.

##  Performance Evaluation

| Percentage | Feedback |
|---|---|
| 100% | Excellent work! |
| 70% – 99.9% | Great job! |
| 40% – 69.9% | Good effort. Keep practicing! |
| Below 40% | Keep studying and try again! |

##  Sample Output

```text
Welcome to the quiz!
High score: 7 / 10

Question 1: Which planet is known as the Red Planet?
1. Venus
2. Mars
3. Jupiter
4. Mercury

Your answer (1-4): 2
That's right!

Question 2: What is the largest ocean on Earth?
1. Atlantic Ocean
2. Indian Ocean
3. Pacific Ocean
4. Arctic Ocean

Your answer (1-4): 3
That's right!

Quiz complete!
Score: 8 / 10
Percentage: 80.0%
Great job!
High score: 8 / 10
```


## 👨‍💻 Author
Developed as a Java programming project to practice collections, object-oriented programming, file handling, exception handling, and interactive application development.
