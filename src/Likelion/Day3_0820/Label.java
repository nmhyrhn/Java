package Likelion.Day3_0820;

public class Label {
    public static void main(String[] args) {
        outter:
        for (int i = 1; i <=100; i++)
        for (int j = 1; j <=100; j++){
            System.out.println(i+", "+j);
            if (i == 3 || j == 3){
                break outter;
            }
            System.out.println("반복문 종료");
        }
    }
}
