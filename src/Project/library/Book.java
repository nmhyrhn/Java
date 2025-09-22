package Project.library;

    class Book {
    //필드
    private String title;
    private String author;
    private int price;

    //생성자
    public Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    //메소드
    //getter 는 지정된 필드값을 생성자를 통해 값을 받으면 main에서 호출하는 메소드이자 받은 값을 리턴해주는 부분
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPrice() {
        return price;
    }

        //오버라이드는? 상속 받을떄 같은변수이름, 매개변수등 부모를 참조하여 재정의하는건데 애는 어떤 메소드를 참조했는지 모르겠다
        //object
        @Override
        public String toString() {
            return title + " | " + author + " | " + price + "원";
    }

}
