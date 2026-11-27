SIMPLE QUEUE - JAVA SOLUTIONS
=============================

This folder contains solutions to all 5 questions from the practice sheet.
Implementation: Integer array (Linear Queue)
No built-in Java Queue class is used.

FILES
-----
Q1Enqueue.java              Insert elements into a queue
Q2Dequeue.java              Delete the front element
Q3FrontElement.java         Display the front element
Q4RearElement.java          Display the rear element
Q5MultipleOperations.java   Perform multiple queue operations

HOW TO COMPILE AND RUN
----------------------
Open a terminal in this folder.

Example for Question 1:
    javac Q1Enqueue.java
    java Q1Enqueue

For the other questions, replace the filename/class name:
    javac Q2Dequeue.java
    java Q2Dequeue

    javac Q3FrontElement.java
    java Q3FrontElement

    javac Q4RearElement.java
    java Q4RearElement

    javac Q5MultipleOperations.java
    java Q5MultipleOperations

EXPECTED OUTPUTS
----------------
Q1:
Queue: 10 20 30 40 50

Q2:
Deleted Element: 10
Queue: 20 30 40 50

Q3:
Front Element: 15

Q4:
Rear Element: 25

Q5:
Deleted Element: 10
Queue: 20 30 40 50
Front: 20
Rear: 50

NOTE
----
These examples implement a Linear Queue. In a linear queue, positions
freed by dequeue are not reused. A Circular Queue is a different
implementation.
