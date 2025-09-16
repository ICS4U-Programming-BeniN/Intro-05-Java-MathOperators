/**
 * Shows different math calculations
 *
 * @author Beni Nkongolo
 * @version 1.0
 * @since 2025-09-15
 */
public final class MathOps {

    /**
     * For style checker.
     * @exception IllegalStateException Utility class.
     * @see IllegalStateException
     */
    private MathOps() {
        throw new IllegalStateException("Utility class");
    }

    /** Main.
     * 
     * @param args Unused.
     */
    public static void main(String[] args) {
        // Addition
        System.out.println("3 + 3 = " + (3 + 3));
        // Subtraction
        System.out.println("2 - 1 = " + (2 - 1));
        //Multiplication
        System.out.println("2 * 2 = " + (2 * 2));
        //Division with non decimal
        System.out.println("3 / 3 = " + (3 / 3));
        // Division with decimal
        System.out.println("4 / 3 = " + (4 / 3));
        // Power of 2
        System.out.println("4 ^ 2 = " + (Math.pow(4, 2)));
        // Power of 3
        System.out.println("3 ^ 3 = " + (Math.pow(3, 3)));
        // Square root
        System.out.println("Sqrt(4) = " + (Math.sqrt(4)));
    }
}
