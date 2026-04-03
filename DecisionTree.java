
public class DecisionTree extends BinaryTree<String> {

    public DecisionTree(String data) {
        super(data);
    }

    /**
     * questions will only create one branch?
     */
    public DecisionTree(String data, DecisionTree left, DecisionTree right) {
        super(data, left, right);
    }

    public DecisionTree(DecisionTree tree) {
        super(tree);
    }

    public DecisionTree followPath(String path) {
        if (path.isEmpty()) {
            return this;
        }

        char direction = path.charAt(0);
        String remainingPath = path.substring(1);

        if (validPath(direction)) {
            if (Character.toUpperCase(direction) == 'Y') { // follow left child
                System.out.println(this.getData());
                return this.getLeft().followPath(remainingPath);
            } else { // follow right child
                System.out.println(this.getData());
                return this.getRight().followPath(remainingPath);
            }
        }
        return this;
    }

    /**
     * Helper method for determining if a path is valid
     * @param direction
     * @return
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
     * 
     */
    public DecisionTree getLeft() {
        return (DecisionTree) super.getLeft();
    }

    /** Accessor for right child */
    public DecisionTree getRight() {
      	return (DecisionTree) super.getRight();
    }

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