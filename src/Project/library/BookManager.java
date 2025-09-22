package Project.library;

import java.util.*;

    class BookManager {
        private ArrayList<Book> books = new ArrayList<>();
        //book 객체를 저장할 리스트
        //Book 클래스를 제네릭 타입으로 지정했으므로, books에는 Book 객체만 저장
        private Scanner sc = new Scanner(System.in);
        //콘솔값 입력으로 입력값을 받는다 근데 scanner에 private를 쓰는 용도는 모르겠다 + class 내에서만 사용?
        //private를 붙인 이유는 이 클래스 내부에서만 사용하면 되는거라서

        // 책 등록
        //addBook메소드를 main에서 호출시 내역에 맞게 콘솔에서 입력받아 준다
        //이후 books.add(매개변수)로 내용을 저장한다 근데 어디에 저장하는건지 모르겠다 > list에 저장
        //
        //books는 book 타입을 받는 list를 books라는 객체명으로 지정한거다
        public void addBook() {
            System.out.print("제목 입력: ");
            String title = sc.nextLine();
            System.out.print("저자 입력: ");
            String author = sc.nextLine();
            System.out.print("가격 입력: ");
            int price = sc.nextInt();
            sc.nextLine(); // 버퍼 비우기

            //new book 생성자를 만들고 파마리터로 값을 넣음
            books.add(new Book(title, author, price));
            System.out.println("책이 등록되었습니다!\n");
        }

        // 책 조회
        public void searchBook() {
            System.out.print("검색할 제목 입력: ");
            String title = sc.nextLine();

            //향상된 for문을 통해서 book에 저장된 객체를 불러온다
            for (Book b : books) {
                //  불러온 값이 입력한 값과 동일하면 리턴값을 불러온다
                if (b.getTitle().equals(title)) {
                    System.out.println("검색 결과: " + b);
                    return;
                }
            }
            //동일하지 않으면 오류 메세지를 출력한다
            System.out.println("책을 찾을 수 없습니다.\n");
        }

        // 책 삭제
        public void deleteBook() {
            System.out.print("삭제할 제목 입력: ");
            String title = sc.nextLine();

            //타입은 boolean값으로 true/false로 if문 출력이 다름
            //removed는 books를 removeIf(지움)할거다 b가 b의 리턴값이(콘솔입력값) 저장값과 동일하다면 true다
            boolean removed = books.removeIf(b -> b.getTitle().equals(title));//람다식,
            if (removed) {
                System.out.println("삭제되었습니다!\n");
            } else {
                System.out.println("삭제할 책을 찾을 수 없습니다.\n");
            }
        }

        // 책 수정
        public void updateBook() {
            System.out.print("수정할 책 제목 입력: ");
            String title = sc.nextLine();

            //코드리뷰 꼭꼭꼭꼭 다시 해야함
            //향상된 for문으로 book타입의 books의 b객체를 부른다
            for (Book b : books) {
                if (b.getTitle().equals(title)) {
                    //저장값과 입력값이 같으면 근데 어떤게 기존 저장이고 어떤게 새 리턴값을 가져오는지
                    // b.getTitle() == 기존에 저장된 책 제목
                    // title == 사용자가 입력한 제목
                    System.out.print("새 제목: ");
                    String newTitle = sc.nextLine();
                    System.out.print("새 저자: ");
                    String newAuthor = sc.nextLine();
                    System.out.print("새 가격: ");
                    int newPrice = sc.nextInt();
                    sc.nextLine(); // 버퍼 비우기

                    //근데 내역을 지우고 받아야 하는게 아닌지?

//                    b.setTitle(newTitle);
//                    b.setAuthor(newAuthor);
//                    b.setPrice(newPrice);
                    //해당 방법도 사용가능

                    books.remove(b);
                    books.add(new Book(newTitle, newAuthor, newPrice));
                    System.out.println("수정 완료!\n");
                    return;
                }
            }
            System.out.println("해당 책을 찾을 수 없습니다.\n");
        }

        // 전체 목록 조회
        public void listAllBooks() {
            //isEmpty() 메소드는 문자열이 빈 값이면 true, 비어있지 않으면 false를 리턴하는 메소드
            if (books.isEmpty()) {
                System.out.println("등록된 책이 없습니다.\n");
                return;
            }
            System.out.println("=== 전체 책 목록 ===");
            for (Book b : books) {
                System.out.println(b);
            }
            System.out.println();
        }
    }