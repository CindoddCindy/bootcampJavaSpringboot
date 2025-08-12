package com.bootcampjava.javabootcamp;

import com.bootcampjava.javabootcamp.model.User;
import com.bootcampjava.javabootcamp.model.User2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavabootcampApplication {


	public static void main(String[] args) {
		SpringApplication.run(JavabootcampApplication.class, args);
		User user = new User();
		User2 user2 = new User2();
		System.out.println("panggil method getName : " + user2.getName());
		System.out.printf(" hasil penjumlahan : " + user2.penjumlahan(50, 50) );

		String name ="Roni";
		String password="123";
		System.out.printf("get boolean : " + user.setLogin(name,password));
		/*
		String name = "janu";
		System.out.printf("Call " + user.getName());
		System.out.println("Call Aliyah" + user.setUsername(name));
		System.out.printf("get boolean" + user.setLogin(name));
		System.out.printf("get penjumlahan : " + user.penjumlahan(20, 5));

		 */
	}


}
