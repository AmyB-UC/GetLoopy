public class Task6 {
    public static void main(String[] args) {

        // Outer loop controls the rows counting down from 5
        for (int row = 5; row >= 1; row--)
        {
            // Inner loop prints stars down to the current row number
            for (int col = 1; col <= row; col++)
            {
                System.out.print("* ");
            }
            System.out.println(); // move to next line after each row
        }
    }
}