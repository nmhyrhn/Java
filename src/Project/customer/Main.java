package Project.customer;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        MemberManager manager = new MemberManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("=========회원 등록 시스템=========");
            System.out.println("1.신규등록 2.회원삭제 3.회원조회 0.종료");
            System.out.println("===============================");
            int choice = sc.nextInt();
            sc.nextLine(); // 버퍼 비우기

            switch (choice) {
                case 1:
                    manager.addMember();
                    break;
                case 2:
                    manager.removeMember();
                    break;
                case 3:
                    manager.listMembers();
                    break;
                case 0:
                    System.out.println("시스템을 종료합니다.");
                    return;
                default:
                    System.out.println("잘못된 입력입니다.");
            }
        }
    }
}
