package com.bank.configserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@SpringBootApplication
@EnableConfigServer
public class ConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigServerApplication.class, args);
		System.out.println("Hello Config Server.....");

		String str="Hello my name is Dheerndra this is my name";
		//output should be=> my=2,name=2,is=3, and arrange sentance like:= "and Deer Hello is my name this"

		str.chars().mapToObj(value -> String.valueOf((char) value));

		//String[] strArr=str.split(" ");
	/*	List<String> strList=Arrays.stream(strArr).collect(Collectors.toList());
		Map<String,Long> mapList=strList.stream().collect(Collectors.groupingBy(string -> str,Collectors.counting()));
		mapList.forEach((name,count)-> System.out.println(name+"="+count));*/
	}

}
