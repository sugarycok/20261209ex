package com.office.ex.calculator02;

public class CalDiv implements ICalOperator {

	@Override
	public void operate(int n1, int n2) {
		int result = n1 / n2;
		System.out.println("나눗셈 값은: " + result);
		
	}

}
