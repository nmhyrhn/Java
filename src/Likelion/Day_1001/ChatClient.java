package Likelion.Day_1001;

import java.io.*;
import java.net.*;
import java.util.Scanner;

//서버로부터 닉네임 요청 메시지를 읽고 먼저 입력 → 전송
//이후 채팅 입력을 계속 보내면서 서버 메시지를 실시간으로 출력

// 채팅 클라이언트 클래스
public class ChatClient {
    private static final String SERVER_HOST = "15.164.228.241"; // 서버 주소
    private static final int SERVER_PORT = 8020;          // 서버 포트

    public static void main(String[] args) {
        // try-with-resources: 자동으로 리소스(close) 처리
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT); // 서버 연결
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream())); // 서버 메시지 읽기
             PrintWriter out = new PrintWriter(
                     socket.getOutputStream(), true); // 서버로 메시지 보내기, auto flush
             Scanner scanner = new Scanner(System.in)) { // 사용자 입력 처리

            // 1️⃣ 서버로부터 "닉네임을 입력하세요" 메시지 읽기
            System.out.println(in.readLine()); // 서버 메시지 출력
            String nickname = scanner.nextLine(); // 사용자로부터 닉네임 입력
            out.println(nickname); // 서버로 닉네임 전송

            // 2️⃣ 서버 메시지를 계속 읽는 스레드 시작
            Thread readerThread = new Thread(() -> {
                try {
                    String serverMessage;
                    while ((serverMessage = in.readLine()) != null) { // 서버 메시지 읽기
                        System.out.println(serverMessage); // 콘솔에 출력
                    }
                } catch (IOException e) {
                    System.err.println("서버 연결이 끊어졌습니다.");
                }
            });
            readerThread.start(); // 스레드 시작

            // 3️⃣ 사용자 입력 루프 (채팅)
            String userInput;
            while (!(userInput = scanner.nextLine()).equalsIgnoreCase("bye")) {
                out.println(userInput); // 서버로 메시지 전송
            }

            // "bye" 입력 시 서버에 종료 메시지 전송
            out.println("bye");

        } catch (IOException e) {
            System.err.println("서버 연결 실패: " + e.getMessage());
        }
    }
}
