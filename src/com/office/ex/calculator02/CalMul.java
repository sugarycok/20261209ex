package com.office.ex.calculator02;

public class CalMul implements ICalOperator {

	@Override
	public void operate(int n1, int n2) {
		int result = n1 * n2;
		System.out.println("곱셈 값은: " + result);
		
	}

}
