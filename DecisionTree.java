import java.io.File;
import java.io.FileWriter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Implements DecisionTree
 * @author Abigail Lei
 * @version April 2026
 */
public class DecisionTree extends BinaryTree<String> {

    /**
     * Constructor with data
     * Takes format from binaryTree
     * Null for left / right
     * @param data the data to include
     */ 
    public DecisionTree(String data) {
        super(data);
    }

    /**
     * Constructor with data, left, right
     * Creates children
     * @param data the String (question)
     * @param left the left child / answer / question
     * @param right right child / answer / question
     */
    public DecisionTree(String data, DecisionTree left, DecisionTree right) {
        super(data, left, right);
    }

    /**
     * Copy constructor for Decision tree
     * @param tree the tree to copy
     */
    public DecisionTree(DecisionTree tree) {
        super(tree);
    }

    /**
     * Follows a path
     * @param path the path to follow with N and Y
     * @return decision tree at end of path
     */
    public DecisionTree followPath(String path) {
        if (path.isEmpty()) {
            return this;
        }

        char direction = path.charAt(0);
        String remainingPath = path.substring(1);

        if (validPath(direction)) {
            if (Character.toUpperCase(direction) == 'Y') { // follow left child
                return this.getLeft().followPath(remainingPath);
            } else { // follow right child
                return this.getRight().followPath(remainingPath);
            }
        }
        return this;
    }

    /**
     * Helper method for determining if a path is valid
     * @param direction the direction to move
     * @return if its a valid path or not
     * @throws IllegalArgumentException the path isn't good
     */
    public boolean validPath(char direction) {
        if (direction == 'Y' || direction == 'y') {
            return true;
        } else if (direction == 'N' || direction == 'n') {
            return true;
        } else {
            throw new IllegalArgumentException("Invalid path direction");
        }
    }

    /**
     * Accessor for tree
     * @return DecisionTree at the left child
     */
    public DecisionTree getLeft() {
        return (DecisionTree) super.getLeft();
    }

    /** Accessor for right child 
     * @return DecisionTree right child
     */
    public DecisionTree getRight() {
        return (DecisionTree) super.getRight();
    }

    /**
     * Method to write file with BFS
     * @param filename the file to write
     */
    public void writeTree(String filename) {

        DecisionTree tree = this;
        String path = ""; // (path + " " + tree.getData())
        ArrayDeque<DecisionTree> treeQueue = new ArrayDeque<>();
        ArrayDeque<String> pathQueue = new ArrayDeque<>();
        treeQueue.add(tree);
        pathQueue.add("");

        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {

            while (!treeQueue.isEmpty()) {
                DecisionTree active = treeQueue.poll();
                path = pathQueue.poll();

                out.println(path + " " + active.getData());

                if (active.getLeft() != null) {
                    treeQueue.add(active.getLeft()); //Y
                    pathQueue.add(path + "Y");
                }

                if (active.getRight() != null) {
                    treeQueue.add(active.getRight()); //Y
                    pathQueue.add(path + "N");
                }
            }
            
        } catch (Exception e) {
            System.out.println("Could not find file");
        }
    }

    /**
     * Reads file to make decisiontree
     * @param filename file to read
     * @return decision tree
     */
    public static DecisionTree readFile(String filename) {
        DecisionTree tree = null;

        try (Scanner readFile = new Scanner(new File(filename))) {
            while (readFile.hasNextLine()) {
                String line = readFile.nextLine();
                int pathIndex = line.indexOf(" ");
                String path;
                String info;

            if (pathIndex == 0) {
                path = "";
                info = line.substring(1);
            } else if (tree == null) {
                path = "";
                info = line;
            } else {
                path = line.substring(0, pathIndex);
                info = line.substring(pathIndex + 1);
            }
                if (path.isEmpty()) {
                    tree = new DecisionTree(info);
                } else {
                    String parentPath = path.substring(0, path.length() - 1);
                    char direction = path.charAt(path.length() - 1);

                    DecisionTree parent = tree.followPath(parentPath);
                    DecisionTree child = new DecisionTree(info);
                    if (direction == 'Y') {
                        parent.setLeft(child);
                    } else if (direction == 'N') {
                        parent.setRight(child);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("File doesn't exist");
            return null;
        }
        return tree;
    }

/**
 * testing
 * @param args testing haha
 */
    public static void main(String[] args) {
        String one = "hi";
        String two = "bye";
        String three = "hello";
        String four = "yo";
        String five = "hey";
        String six = "erm";

        DecisionTree first = new DecisionTree(one);
        DecisionTree second = new DecisionTree(two);
        DecisionTree third = new DecisionTree(three, first, second);
        DecisionTree sixth = new DecisionTree(six);
        DecisionTree fifth = new DecisionTree(five, null, sixth);
        DecisionTree fourth = new DecisionTree(four, third, fifth);

    }
}
