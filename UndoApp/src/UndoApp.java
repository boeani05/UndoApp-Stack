import java.util.EmptyStackException;
import java.util.Scanner;
import java.util.Stack;

public class UndoApp {
    private final Stack<String> history = new Stack<>();

    public static void main(String[] args) {
        UndoApp app = new UndoApp();

        Scanner scanner = new Scanner(System.in);

        String input;

        boolean doesLoopContinue = true;

        while (doesLoopContinue) {
            input = scanner.nextLine();
            switch (input) {
                case "undo":
                    app.handleUndo();
                    break;
                case "show":
                    app.printStack();
                    break;
                case "exit":
                    doesLoopContinue = false;
                    break;
                default:
                    app.handleInput(input);
            }
        }


    }

    private void handleInput(String txt) {
        history.push(txt);
    }

    private void handleUndo() {
        try {
            history.pop();
        } catch (EmptyStackException e) {
            System.err.println("Stack is empty!");
        }
    }

    private void printStack() {

        for (String s : history) {
            System.out.println(s);
        }
    }
}