package com.office.ex.calculator02;

public class CalSub implements ICalOperator {

	@Override
	public void operate(int n1, int n2) {
		int result = n1 - n2;
		System.out.println("뻴셈 값은: " + result);
		
	}

}
