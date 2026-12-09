package com.office.ex.calculator02;

public class Calculator {
	
	public void operate(int n1, int n2, ICalOperator operator) {
		operator.operate(n1, n2);
	}
}
