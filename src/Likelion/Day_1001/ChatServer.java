package Likelion.Day_1001;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

// 각 클라이언트를 ClientHandler 스레드로 처리
// 입장/퇴장/채팅 메시지를 브로드캐스트
// bye 입력 시 해당 클라이언트 연결 종료

// 채팅 서버 클래스
public class ChatServer {
    private static final int PORT = 12345; // 서버 포트

    // 연결된 클라이언트들을 저장 (동시 접근 가능하도록 ConcurrentHashMap 기반 Set 사용)
    private static Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {
        System.out.println("채팅 서버가 포트 " + PORT + "에서 시작되었습니다.");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            // 1️⃣ 클라이언트 연결 대기 루프
            while (true) {
                Socket socket = serverSocket.accept(); // 클라이언트 연결 수락
                ClientHandler clientHandler = new ClientHandler(socket); // 클라이언트 처리 객체 생성
                clients.add(clientHandler); // 클라이언트 집합에 추가

                // ⭐ 현재 접속자 수 출력
                System.out.println("현재 접속자 수: " + clients.size());

                new Thread(clientHandler).start(); // 별도 스레드에서 클라이언트 처리 시작
            }
        } catch (IOException e) {
            System.err.println("서버 오류: " + e.getMessage());
        }
    }

    // 클라이언트 연결 처리 클래스
    static class ClientHandler implements Runnable {
        private Socket socket;      // 클라이언트 소켓
        private PrintWriter out;    // 클라이언트로 메시지 보내기
        private String nickname;    // 클라이언트 닉네임

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()))) {
                out = new PrintWriter(socket.getOutputStream(), true); // auto flush

                // 1️⃣ 닉네임 입력 요청
                out.println("닉네임을 입력하세요:"); // 클라이언트로 요청 메시지 전송
                nickname = in.readLine();          // 클라이언트로부터 닉네임 읽기

                if (nickname == null || nickname.trim().isEmpty()) { // 닉네임이 없으면 연결 종료
                    return;
                }

                // 서버 콘솔과 다른 클라이언트에 입장 메시지 전송
                System.out.println(nickname + "님이 채팅방에 입장했습니다.");
                broadcast(nickname + "님이 채팅방에 입장했습니다.", this);

                // 2️⃣ 클라이언트 메시지 처리 루프
                String message;
                while ((message = in.readLine()) != null) {
                    if ("bye".equalsIgnoreCase(message)) { // "bye" 입력 시 종료
                        break;
                    }
                    broadcast(nickname + ": " + message, this); // 다른 클라이언트에 메시지 전달
                }

            } catch (IOException e) {
                System.err.println("클라이언트 처리 오류: " + e.getMessage());
            } finally {
                // 클라이언트 종료 처리
                if (nickname != null) {
                    System.out.println(nickname + "님이 채팅방을 나갔습니다.");
                    broadcast(nickname + "님이 채팅방을 나갔습니다.", this);
                }
                clients.remove(this); // 클라이언트 집합에서 제거

                // ⭐ 퇴장 후 현재 접속자 수 출력
                System.out.println("현재 접속자 수: " + clients.size());

                try {
                    socket.close(); // 소켓 닫기
                } catch (IOException e) {
                    System.err.println("소켓 종료 오류: " + e.getMessage());
                }
            }
        }

        // 클라이언트에게 메시지 보내기
        public void sendMessage(String message) {
            if (out != null) {
                out.println(message);
            }
        }
    }

    // 서버에 연결된 모든 클라이언트에게 메시지 전송 (발신자 제외)
    private static void broadcast(String message, ClientHandler sender) {
        for (ClientHandler client : clients) {
            if (client != sender) { // 자기 자신은 제외
                client.sendMessage(message);
            }
        }
    }
}
