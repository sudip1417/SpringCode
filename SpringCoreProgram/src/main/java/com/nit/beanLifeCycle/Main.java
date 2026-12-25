package com.nit.beanLifeCycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = 
				new ClassPathXmlApplicationContext("com/nit/beanLifeCycle/Application-Context.xml");
		MusicPlayer bean = context.getBean("music", MusicPlayer.class);
		bean.playSong();
		context.close();
	}
}
