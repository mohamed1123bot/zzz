package com.example.task2;

import lombok.SneakyThrows;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLException;

@SpringBootApplication
public class Task2Application {

	@SneakyThrows
    public static void main(String[] args)throws SQLException
	{
		SpringApplication.run(Task2Application.class, args);

		UserDao dao =new UserDao();

		User use=new User();
		use.setFirstname("mona");
		use.setLastname("ali");
		use.setUsername("mona111");
		use.setEmail("mona@gmail.com");
		use .setPassword("555666");
		use.setPhonenumber("99098889");

//		dao.addnewuser(use);

       // User loggedin = dao.login("Mohamed Za","mohamed zahran");

	  //  System.out.println("done!!"+loggedin.getFirstname());





    }

}
