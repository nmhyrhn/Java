package Project.customer;

import java.util.ArrayList;
import java.util.Scanner;

class MemberManager {
        ArrayList<Member> members =  new ArrayList<>();
        private Scanner sc = new Scanner(System.in);


        //회원등록
        public void addMember() {
            System.out.println("회원Id 입력 : ");
            String Id = sc.next();
            System.out.println("회원명 입력 : ");
            String Name = sc.next();
            System.out.println("이메일 입력 : ");
            String Email = sc.next();

            //예외처리
        try {
            // 이메일 유효성 검사
            //contains() 대상 문자열에 특정 문자열이 포함되어 있는지 확인
            //!를 사용해 존재하지 않는 경우로 지정
            if (!Email.contains("@")) {
                throw new InvalidEmailException("잘못된 이메일 형식입니다: " + Email);
                //재리뷰
            }

            // 예외가 없으면 회원 생성
            members.add(new Member(Id, Name, Email));
            System.out.println("회원 등록이 완료되었습니다.");

        } catch (InvalidEmailException e) {
                System.out.println("예외 발생: " + e.getMessage());
            }
        }


        //회원삭제
        public void removeMember() {
            System.out.println("삭제할 회원 Id 입력 : ");
            String Id = sc.next();

            boolean remove = members.removeIf(m -> m.getId().equals(Id));
            if(remove){
                System.out.println( "삭제되었습니다.");
            } else {
                System.out.println("회원 Id를 찾을 수 없습니다.");
            }

        }

        //회원검색
        public void listMembers() {
            if (members.isEmpty()) {
                System.out.println("등록된 회원이 없습니다.");
                return;
            }
            System.out.println("=== 전체 회원 몰록 === ");

            for (Member member : members) {
                System.out.println(member);
            }
            System.out.println();
        }

        //예외처리 메소드
        //내가 정의한 예외 클래스는 기본 Exception에 상속받아 사용한다
        public class InvalidEmailException extends Exception {
            public InvalidEmailException(String message) {
                //여기서 말하는 message는 뭔지 모르겠지만 Exception에서 상속받아 출력된다
                super(message);
            }
        }

}
