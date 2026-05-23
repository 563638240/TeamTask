package com.teamtask.server;

import java.net.ServerSocket;
import java.net.Socket;

public class ServerMain {
    public static void main(String[] args) {
        System.out.println("========== TeamTask 服务端启动 ==========");
        try(ServerSocket serverSocket = new ServerSocket(8888)){
            System.out.println("服务端启动成功，等待客户端连接...");
            while(true){
                Socket socket = serverSocket.accept();
                System.out.println("新客户端连接: "+socket.getInetAddress());
                new Thread(new ClientHandler(socket)).start();
            }
        }catch (Exception e){
            System.err.println("服务端启动失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
