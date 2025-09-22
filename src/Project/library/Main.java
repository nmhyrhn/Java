package Project.library;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        BookManager manager = new BookManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===================도서 관리 시스템===================");
            System.out.println("1.신규등록 2.내역조회 3.내역삭제 4.내역수정 5.전체목록 0.종료");
            System.out.println("==================================================");
            int choice = sc.nextInt();
            sc.nextLine(); // 버퍼 비우기

            switch (choice) {
                case 1:
                    manager.addBook();
                    break;
                case 2:
                    manager.searchBook();
                    break;
                case 3:
                    manager.deleteBook();
                    break;
                case 4:
                    manager.updateBook();
                    break;
                case 5:
                    manager.listAllBooks();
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
