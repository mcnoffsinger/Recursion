import java.util.ArrayList;
/**
 * Tower of Hanoi Lab
 * 
 * The Tower of Hanoi is a classic problem that demonstrates recursion.
 * 
 * Rules:
 * - You have 3 pegs (A, B, C) and n disks of different sizes
 * - All disks start on peg A, sorted by size (largest at bottom)
 * - Goal: Move all disks from peg A to peg C
 * - Only one disk can be moved at a time
 * - A larger disk can never be placed on top of a smaller disk
 * 
 * Recursive solution:
 * To move n disks from source to destination using auxiliary peg:
 *   1. Move n-1 disks from source to auxiliary (using destination as helper)
 *   2. Move the largest disk from source to destination
 *   3. Move n-1 disks from auxiliary to destination (using source as helper)
 * 
 * @author Maxwell Noffsinger
 */
public class TowerOfHanoi {
    
    // Part 3: Move counter (you'll add this)
    private static int moveCount = 0;
    
    /**
     * PART 1: Implement the classic Tower of Hanoi solver
     * 
     * TODO: Implement this recursive method
     * 
     * Base case: if n == 1, move disk from source to destination
     * Recursive case:
     *   1. Move n-1 disks from source to auxiliary (using destination)
     *   2. Move disk n from source to destination
     *   3. Move n-1 disks from auxiliary to destination (using source)
     * 
     * @param n number of disks to move
     * @param source the source peg (e.g., 'A')
     * @param destination the destination peg (e.g., 'C')
     * @param auxiliary the auxiliary peg (e.g., 'B')
     */
    public static void moveDisks(int n, char source, char destination, char auxiliary) {

        //moveDisks(3, 'A', 'C', 'B');
        //updatetowers
        //getpeg
        //displaytowers

        if (n==1){
            // TODO: Implement base case
            System.out.println("Move Disk " + n + " from " + source + " to " + destination);
            updateTowers(source,destination);
            displayTowers();
            moveCount++;

        }else{
            // TODO: Implement recursive case (3 steps)
            moveDisks(n-1, source,auxiliary,destination);
            System.out.println("Move Disk " + n + " from " + source + " to " + destination);
            updateTowers(source,destination);
            displayTowers();
            moveCount++;
            moveDisks(n-1,auxiliary,destination,source);
        }
        

        
        
    }
    
    /**
     * PART 2: Add visualization
     * 
     * Modify this method to display the state of the towers after each move.
     * 
     * You can represent the towers however you like. Example:
     * A: [3, 2, 1]
     * B: []
     * C: []
     * 
     * Or get creative with ASCII art!
     * 
     * Hint: You'll need to track which disks are on which peg.
     * Consider using ArrayList<Integer> for each peg.
     */
    static ArrayList<Integer> ArrayA = new ArrayList<>();
    static ArrayList<Integer> ArrayB = new ArrayList<>();
    static ArrayList<Integer> ArrayC = new ArrayList<>();

    public static void initializeTowers(int length){
        ArrayA.clear();
        ArrayB.clear();
        ArrayC.clear();
        for (int i = length;i>0;i--){
            ArrayA.add(i);
        }
    }

    public static void updateTowers(char source, char destination){

        if (source == 'A'){//A
            if (destination == 'B'){
                ArrayB.add(ArrayA.get(ArrayA.size()-1));
                ArrayA.remove(ArrayA.size()-1);
            }else{

                ArrayC.add(ArrayA.get(ArrayA.size()-1));
                ArrayA.remove(ArrayA.size()-1);
            }

        }else if (source == 'B'){//B
            if (destination == 'A'){
                ArrayA.add(ArrayB.get(ArrayB.size()-1));
                ArrayB.remove(ArrayB.size()-1);
            }else{

                ArrayC.add(ArrayB.get(ArrayB.size()-1));
                ArrayB.remove(ArrayB.size()-1);
            }


        }else{//C
            if (destination == 'A'){
                ArrayA.add(ArrayC.get(ArrayC.size()-1));
                ArrayC.remove(ArrayC.size()-1);
            }else{
                ArrayB.add(ArrayC.get(ArrayC.size()-1));
                ArrayC.remove(ArrayC.size()-1);
            }
        }}
    public static void displayTowers() {
        // TODO: Implement tower visualization
        //System.out.println("--- Tower State ---");   THIS IS NOT IN EXAMPLE OUTPUT
        // Display pegs A, B, C and their disks
        System.out.println("A: " + ArrayA);
        System.out.println("B: " + ArrayB);
        System.out.println("C: " + ArrayC);
        System.out.println("");

    }
    
    /**
     * PART 3: Add move counting and validation
     * 
     * Enhance your solution to:
     * 1. Count total moves
     * 2. Verify the solution uses the minimum number of moves (2^n - 1)
     * 3. Optional: Add validation to ensure no illegal moves
     */
    public static void printStatistics(int n) {
        // TODO: Print statistics
        System.out.println("\n=== Statistics ===");
        System.out.println("Number of disks: " + n);
        System.out.println("Total moves: " + moveCount);
        System.out.println("Minimum possible moves: " + ((int)Math.pow(2, n) - 1));
        
        // Verify correctness
        if (moveCount == (int)Math.pow(2, n) - 1) {
            System.out.println("SUCCESS! Optimal solution.");
        } else {
            System.out.println("WARNING: Not optimal.");
        }
    }
    
    public static void main(String[] args) {
        int n = 3; // Start with 3 disks


        
        System.out.println("Tower of Hanoi - " + n + " disks");
        System.out.println("Moving disks from A to C using B\n");
        
        // Reset move counter
        moveCount = 0;

        //initialize towers
        initializeTowers(3);
        displayTowers();
        //updateTowers('A','B');
        //displayTowers();

        // Solve the puzzle
        moveDisks(n, 'A', 'C', 'B');
        
        // Display statistics
        printStatistics(n);
        
        // Test with different numbers of disks
        System.out.println("\n\n=== Try with 4 disks ===");
        initializeTowers(4);
        moveCount = 0;
        moveDisks(4, 'A', 'C', 'B');
        printStatistics(4);
    }
}