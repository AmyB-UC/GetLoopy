public class Task5 {
    public static void main(String[] args) {

        // Outer loop controls the rows
        for (int row = 1; row <= 5; row++)
        {
            // Inner loop prints stars up to the current row number
            for (int col = 1; col <= row; col++)
            {
                System.out.print("* ");
            }
            System.out.println(); // move to next line after each row
        }
    }
}