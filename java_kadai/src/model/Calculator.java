package model;

public class Calculator {
	
	int result = 0;
	
	// 加算処理
	public int addValues (int num1, int num2) {
		
		int result = num1 + num2; 
		
		return result;
	}
	
	// 減算処理
	public int subtractValues (int num1, int num2) {
		
		int result = num1 - num2;
		
		return result;
	}
	
	// 乗算処理
	public int multiplyValues(int num1, int num2) {
		
		int result = num1 * num2;
		
		return result;
	}
	
	// 除算処理
	public int divideValues(int num1, int num2) {
		
		int result = num1 / num2;
		
		return result;
	}
	
	// 剰余算処理
	public int modValues(int num1, int num2) {
		
		int result = num1 % num2;
		
		return result;
	}
}