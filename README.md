# A7 Guessing Game

Each student should complete this README individually, even when pair programming.

## Basic Information

Your name: Abigail Lei

Programming partner name, if any:

Other collaborators, including TAs:

If anyone was particularly helpful, please give them a shout-out here:

## References

Any references or resources used besides JavaDoc and course materials: https://www.geeksforgeeks.org/java/java-program-to-get-a-character-from-a-string/
https://stackoverflow.com/questions/3696441/converting-a-char-to-uppercase-in-java 
https://www.w3schools.com/java/java_user_input.asp
https://stackoverflow.com/questions/27408889/java-making-system-out-println-argument-span-multiple-lines 
https://www.w3schools.com/java/java_howto_remove_whitespace.asp
https://www.w3schools.com/java/java_files_read.asp
https://www.w3schools.com/java/ref_string_substring.asp
https://techvidvan.com/tutorials/java-command-line-arguments/?st_source=ai_mode#:~:text=Java%20Command%2Dline%20arguments%20Example,arguments%20in%20our%20Java%20program. 

If you used generative AI, how did you use it? What role did it play in your learning?

## Questions to Answer

How does your `DecisionTree` class differ from the base `BinaryTree<String>` class?
There are new accessors / getters that are pratically the same, except return a DecisionTree instead. There are new methods like read and write file and followPath.

How does your program decide whether to move left or right while playing the guessing game?
If the user said no, then the program recognized it as N and would move the the right. If the user said yes, the program would recognize it and would move to the left.

How does your program update and save what it learned after an incorrect guess?
After the incorrect guess, they would ask for a new question to differentiate between the incorrect answer and the correct answer and what the user would respond to get to the correct answer. Then, it is saved into the decision tree and the saving file to "remember" it.

## Reflection

Please provide a brief reflection on your experience with this assignment. What was most challenging? What was most interesting? What did you learn about representing decisions with trees?

It was pretty intersting to see it be so interactive. I liked the reading and writing aspect of it even if it was very challenging and ragebait to figure out the programs and write it in DFS first and then have to redo it and finally read the slideshow and realize I needed a queue. I learned how to represent the decisions of yes and no as trees. It was nice to understand how trees worked better as well.
