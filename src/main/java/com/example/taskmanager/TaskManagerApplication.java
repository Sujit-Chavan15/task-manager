
package com.example.taskmanager;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaskManagerApplication {

	public static void main(String[] args) {

		String dbUrl = System.getenv("DB_URL");

		System.out.println("========== DATABASE NETWORK DIAGNOSTIC ==========");

		if (dbUrl == null || dbUrl.isBlank()) {

			System.out.println("DB_URL environment variable is missing.");

		} else {

			try {

				String host = dbUrl.replaceFirst("^jdbc:mysql://", "")
						.split("[/:?]")[0];

				System.out.println("Database hostname: " + host);

				InetAddress[] addresses = InetAddress.getAllByName(host);

				for (InetAddress address : addresses) {

					System.out.println("Resolved IP: " + address.getHostAddress());

					try (Socket socket = new Socket()) {

						socket.connect(
								new InetSocketAddress(address, 3306), 5000);

						System.out.println("TCP CONNECTION SUCCESS");

						socket.setSoTimeout(5000);

						byte[] header = socket.getInputStream().readNBytes(5);

						System.out.println(
								"Received header bytes: " + Arrays.toString(header));

						if (header.length == 5 && (header[4] & 0xFF) == 10) {

							System.out.println(
									"MYSQL GREETING RECEIVED: Protocol version 10.");

						} else if (header.length == 0) {

							System.out.println(
									"MYSQL GREETING FAILED: Server closed connection.");

						} else {

							System.out.println(
									"UNEXPECTED OR INCOMPLETE MYSQL HEADER.");
						}

					} catch (Exception e) {

						System.out.println("CONNECTION FAILED: "
								+ e.getClass().getSimpleName()
								+ " - " + e.getMessage());
					}
				}

			} catch (Exception e) {

				System.out.println("DNS RESOLUTION FAILED: "
						+ e.getClass().getSimpleName()
						+ " - " + e.getMessage());
			}
		}

		System.out.println("========== END DIAGNOSTIC ==========");

		SpringApplication.run(TaskManagerApplication.class, args);
	}
}
