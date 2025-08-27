package Udemy;

import javax.sound.midi.Soundbank;

public class Array3 {
    public static void main(String[] args) {

        int [][] score = new int [][] {
                {100,7,50},
                {70,50,30},
                {50,80,70},
                {55,85,77},
                {100,80,75}
        };
        int korTotal = 0;
        int engTotal = 0;
        int matTotal = 0;

        int totalsum = 0;
        double totalavg = 0.0;

        System.out.println("번호\t국어\t영어\t수학\t총점\t평균");
        System.out.println("====================================");

        for (int i=0;i<score.length;i++){
            int sum = 0;
            double avg = 0.0;
            korTotal += score[i][0];
            engTotal += score[i][1];
            matTotal += score[i][2];

            System.out.print(i+1);
            for(int j=0;j<score[i].length;j++){
                sum += score[i][j];
                System.out.print("\t"+score[i][j]);
            }
            totalsum += sum;
            avg = (double) sum/score[i].length;
            totalavg += avg;
            System.out.print("\t" + sum + "\t" + avg);
            System.out.println();
        }

    }
}
