package Likelion.Day3_0820;

public class OddNumbers {
    public static void main(String[] args) {
        int i = 1;
        while(i<=20){
            if(i % 2 == 0){
                i++;
                continue;
            }
            System.out.println(i);
            i++;
        }
    }
}
