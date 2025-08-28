package EvaluationExam;

import java.util.Random;

public class RandomArraySum {
    public static void main(String[] args) {
        int[][] arr = new int[3][4];
        Random rand = new Random();
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = rand.nextInt(10); // 0~9 난수
                sum += arr[i][j];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("합은 " + sum);
    }
}

