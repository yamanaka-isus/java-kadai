package controller;

import model.Calculator;

public class CalculatorController {
	private int firstValue; // 1つ目の変数を保持する変数
	private int secondValue;
	private String mathOperator; // 演算子を保持する変数
	
	public boolean isValid(int value) {
		// 0以上の整数を有効に
		return value >= 0; 
	}
	
	// 1つ目の数値をセット
	public void setFirstValue(int value) {
		this.firstValue = value;
		System.out.println("→" + firstValue);
	}
	
	public boolean isNotEmpty(String mathOperator) {
	    return mathOperator != null && !mathOperator.trim().isEmpty();
	}
	
	public boolean isValidOperator(String mathOperator) {
		// 演算子以外の入力を受け付けない
		return mathOperator.equals("+") ||
			   mathOperator.equals("-") ||
			   mathOperator.equals("*") ||
			   mathOperator.equals("/") ||
			   mathOperator.equals("%");
	}
	
	public boolean isValidDivisor(int value, String mathOperator) {
		// 演算子が"/"のときだけ、割る数が0でないかをチェック
		if (mathOperator.equals("/")) {
			return value != 0;
		}
		return true;
	}
	
	// 変数の値をセット
	public void setMathOperator(String operator) {
		this.mathOperator = operator;
		System.out.println("→" + mathOperator);
	}
	
	// 2つ目の数値をセット
	public void setSecondValue(int value) {
		this.secondValue = value;
		System.out.println("→" + secondValue + "\n");
	}
	
// 実行メソッド
public void processInput() {
	Calculator calculator = new Calculator();
	int result = 0;
	
	switch (mathOperator) {
	case "+":
		result = calculator.addValues(firstValue, secondValue);
		break;
	case "-":
		result = calculator.subtractValues(firstValue, secondValue);
		break;
	case "*":
		result = calculator.multiplyValues(firstValue, secondValue);
		break;
	case "/":
		result = calculator.divideValues(firstValue, secondValue);
		break;
	case "%":
		result = calculator.modValues(firstValue, secondValue);
		break;
	}
	System.out.print("結果:" + firstValue + mathOperator + secondValue +"=" + result);
	}
}