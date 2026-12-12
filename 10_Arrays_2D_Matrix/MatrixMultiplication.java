import java.util.Scanner;

public class MatrixMultiplication 
{
    public static void matrixMul(int[][] A, int[][] B)
    {
        // Check multiplication condition
        if(A[0].length != B.length)
        {
            System.out.println("Matrix multiplication not possible");
            return;
        }

        int[][] result = new int[A.length][B[0].length];

        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < B[0].length; j++)
            {
                for(int k = 0; k < A[0].length; k++)
                {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // PRINT RESULT
        System.out.println("MULTIPLICATION RESULT:");

        for(int i = 0; i < result.length; i++)
        {
            for(int j = 0; j < result[i].length; j++)
            {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int[][] A = {
            {1, 2},
            {3, 4}
        };

        int[][] B = {
            {5, 6},
            {7, 8}
        };

        matrixMul(A, B);
    }
}
