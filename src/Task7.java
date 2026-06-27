public class Task7 {
    public static void main(String[] args) {

        // Outer loop controls the rows
        for (int row = 1; row <= 5; row++)
        {
            // Inner loop controls the columns
            for (int col = 1; col <= 5; col++)
            {
                System.out.print("* ");
            }
            System.out.println(); // move to next line after each row
        }
    }
}