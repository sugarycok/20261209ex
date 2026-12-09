package com.office.ex.calculator;

public class Calculator {
	
	// 추천
	public void operate(int n1, int n2, ICalOperator operator) {
		operator.operate(n1, n2);
	} //느슨한 결함
	
	/*	//비추천
		// 기능: 덧셈, 뺄셈, 곱셈, 나눗셈
		// 덧셈
		public void calAdd(int n1, int n2) {
	//		int result = n1 + n2;
	//		System.out.println("result: " + result);
			
	//		CalAdd calAdd = new CalAdd();
	//		calAdd.calAdd(n1, n2);
			
			ICalOperator oper = new CalAdd();
			oper.operate(n1, n2);
		}
		
		// 뺄셈
		public void calSub(int n1, int n2) {
	//		int result = n1 - n2;
	//		System.out.println("result: " + result);
			
	//		CalSub calSub = new CalSub();
	//		calSub.calSub(n1, n2);
			
			ICalOperator oper = new CalSub();
			oper.operate(n1, n2);
		}
		
		// 곱셈
		public void calMul(int n1, int n2) {
	//		int result = n1 * n2;
	//		System.out.println("result: " + result);
			
	//		CalMul calMul = new CalMul();
	//		calMul.calMul(n1, n2);
			
			ICalOperator oper = new CalMul();
			oper.operate(n1, n2);
		}
		
		// 나눗셈
		public void calDiv(int n1, int n2) {
	//		int result = n1 / n2;
	//		System.out.println("result: " + result);
			
	//		CalDiv CalDiv = new CalDiv();
	//		CalDiv.calDiv(n1, n2);
			
			ICalOperator oper = new CalDiv();
			oper.operate(n1, n2);
		}
	*/

}
