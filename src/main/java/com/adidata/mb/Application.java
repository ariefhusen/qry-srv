package com.adidata.mb;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.adidata.mb"})
public class Application {

	static final Logger logger = LoggerFactory.getLogger(Application.class);

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);

		String date=new SimpleDateFormat("dd-MM-yyyy HH:mm:ssZ").format(new Date());
		String str="- Application Started: ENGINE QUERY SERVICE";
		logger.info(date+str);
		System.out.println(date+str);
	}
}
