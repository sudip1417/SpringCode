package com.nit.debugging;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		int temp = num;
		int sum = 0;
		int count = 0;

		while (temp > 0) {
			count++;
			temp = temp / 10;
		}

		temp = num;
		int power;
		while (temp > 0) {
			int ld = temp % 10;
			power = (int) Math.pow(ld, count);
			sum = sum + power;
			temp = temp / 10;

		}
		if (num == sum) {
			System.out.println("Yes");
		} else {
			System.out.println("Not");
		}
	}

}
