# Adding a lesson

Organize lessons by topic. Add a lesson after the topic has been covered in class.

1. Choose an existing topic folder under `lessons/` or create a lowercase, hyphenated folder for the new topic.
2. Put the Java example and lesson Markdown in that folder. Match the Java filename to its public class. Use the [lesson template](lessons/TEMPLATE.md) for the Markdown.
3. Give students a runnable example, a diagram they can read on GitHub, a dry run using the actual code, operation costs, and edge cases. Include a sample input and the result they should see.
4. Compile and run the example from the repository root. Check the sample and at least one boundary case. Compile the existing examples in the same topic to catch conflicting class names.
5. Add the lesson and its Java example to the [topic index](lessons/README.md) in teaching order. Check the relative links before committing.
6. Make a focused commit for the completed lesson and push it to GitHub.

For a beginner-friendly example, keep setup small and show the state that changes after each operation in the dry run.
