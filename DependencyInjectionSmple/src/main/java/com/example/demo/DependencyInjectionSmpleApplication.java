package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.chapter03.used.Greet;
/**
 * SpringBooy起動クラス
 */
@SpringBootApplication
public class DependencyInjectionSmpleApplication {
	/**
	 * メインメソッド
	 * @param args
	 */
	public static void main(String[] args) {
		SpringApplication.run(DependencyInjectionSmpleApplication.class, args)
		.getBean(DependencyInjectionSmpleApplication.class).execute();
	}

/**
 * 注入される箇所（インターフェース）
 */
@Autowired
Greet greet;
/**
 * 実行メソッド
 */
    private void execute() {
	greet.greeting();
    }
 

}
