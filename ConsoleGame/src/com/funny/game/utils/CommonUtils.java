package com.funny.game.utils;

public class CommonUtils {
	private static final int REPEAT_COUNT = 50;
	
	
	public static void showLine() {
		print("-".repeat(REPEAT_COUNT));
	}
	
	public static void showLine(String lineStyle) {
		print(lineStyle.repeat(REPEAT_COUNT));
	}
	
	public static void print(String message) {
		System.out.println(message);
	}
}
