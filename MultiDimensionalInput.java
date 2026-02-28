import java.util.Scanner;

public class MultiDimensionalInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter layers:");
        int x = sc.nextInt();

        System.out.println("Enter rows:");
        int y = sc.nextInt();

        System.out.println("Enter columns:");
        int z = sc.nextInt();

        int[][][] arr = new int[x][y][z];

        System.out.println("Enter elements:");
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                for (int k = 0; k < z; k++) {
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        System.out.println("Array elements are:");
        for (int i = 0; i < x; i++) {
            System.out.println("Layer " + i + ":");
            for (int j = 0; j < y; j++) {
                for (int k = 0; k < z; k++) {
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
        }

        sc.close();
    }
}