package com.office.ex.calculator02;

import java.util.Scanner;

public class MainClass {
	
	public static void main(String[] args) {
		
		Calculator calculator = new Calculator();
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		


		while (systemFlag) {
			
			System.out.println("어떤 작업을 할 건가요? 1. 덧셈, 2. 뺄셈, 3. 곱셈, 4. 나눗셈, 99. 종료");
			int num1 = scanner.nextInt();
			
						if (num1 == 99) {
				System.out.println("작업 종료");
				systemFlag = false;
				break;
			}
			
			System.out.println("첫번째 숫자 입력");
			int num2 = scanner.nextInt();
			System.out.println("두번째 숫자 입력");
			int num3 = scanner.nextInt();
			
				switch (num1) {
			case 1:
				calculator.operate(num2, num3, new CalAdd());
				break;
				
			case 2:
				calculator.operate(num2, num3, new CalSub());
				break;
				
			case 3:
				calculator.operate(num2, num3, new CalMul());
				break;
				
			case 4:
				calculator.operate(num2, num3, new CalDiv());
				break;
				
			}
		}
		
		scanner.close();
	}

}
