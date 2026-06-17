package ClientServer.Server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiThreadSimpleServer {

	public static void main(String[] args) {

		ExecutorService executorService = Executors.newCachedThreadPool();

		try (ServerSocket serverSocket = new ServerSocket(5001)) {

			while (true) {
				Socket socket = serverSocket.accept();
				System.out.println("ClientServer.ClientServer.Client.Client.Server accepts client connection");
				socket.setSoTimeout(900_0000);
				executorService.submit(() -> handleClientRequest(socket));
			}
		} catch (IOException e) {
			System.out.println("ClientServer.ClientServer.Client.Client.Server exception " + e.getMessage());
		}
	}

	private static void handleClientRequest(Socket socket) {

		try (socket;
			 BufferedReader input = new BufferedReader(
					 new InputStreamReader(socket.getInputStream()));
			 PrintWriter output =
					 new PrintWriter(socket.getOutputStream(), true);
		) {
			while (true) {

				String echoString = input.readLine();

				System.out.println("ClientServer.ClientServer.Client.Client.Server got request data: " + echoString);
				if (echoString.equals("exit")) {
					break;
				}
				output.println("Echo from server: " + echoString);
			}
		} catch (Exception e) {
			System.out.println("ClientServer.ClientServer.Client.Client socket shut down here");
		}

	}
}
