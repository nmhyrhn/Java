package Project.customer;

    class Member {

        //필드
        private String Id;
        private String Name;
        private String Email;

        //생성자
        public Member(String id, String name, String email) {
            this.Id = id;
            this.Name = name;
            this.Email = email;
        }

        //메소드 getter
        public String getId() {
            return Id;
        }
        public String getName() {
            return Name;
        }
        public String getEmail() {
            return Email;
        }

        @Override
        public String toString() {
            return Id + " | " + Name + " | " + Email;
        }

    }