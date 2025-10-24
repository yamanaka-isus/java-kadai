package main;

import java.util.InputMismatchException;
import java.util.Scanner;

import controller.CalculatorController;

public class ControllerMain {

    public static void main(String[] args) {
    	
    	// スキャナーを作成、これで入力を受け取る事が可能に
        Scanner scanner = new Scanner(System.in);
        
        // コントローラーのインスタンスを作成
        CalculatorController controller = new CalculatorController();

        int firstValue;
        try {
            System.out.print("１つ目の数値を入力してください: ");
            
        // ユーザーの入力値を整数として受け取る
            firstValue = scanner.nextInt();
        } catch (InputMismatchException e) {
        // 数値以外なら例外発生し以下の処理へ
            System.out.println("数値を入力してください（１つ目の数値）");
            scanner.close();
            return;
        }
        

        // 入力された値が有効かコントローラーでチェックする
        if (!controller.isValid(firstValue)) {
            System.out.println("無効な入力値です(１つ目の数値): " + firstValue);
            scanner.close();
            return;
        }

        // 有効な数値なら、コントローラーにセット
        controller.setFirstValue(firstValue);

        // --- 演算子の入力とチェック ---
        String mathOperator;
        try {
            System.out.print("\n演算子を入力してください（+ - * / %）: ");
            
        // ユーザーの入力値を文字列として受け取る
            mathOperator = scanner.next();
        } catch (InputMismatchException e) {
            System.out.println("演算子を入力してください（+ - * / %）");
            scanner.close();
            return;
        }
        
        // 空チェック
        if (!controller.isNotEmpty(mathOperator)) {
        	System.out.println("入力が空です。数値を入力してください");
        	scanner.close();
        	return;
        }


        // 入力された値が有効かコントローラーでチェックする
        if (!controller.isValidOperator(mathOperator)) {
            System.out.println("無効な演算子です: " + mathOperator);
            scanner.close();
            return;
        }

        // 有効な数値なら、コントローラーにセット
        controller.setMathOperator(mathOperator);

        // --- 2つ目の数値の入力とチェック ---
        int secondValue;
        try {
            System.out.print("\n２つ目の数値を入力してください: ");
        // ユーザーの入力値を文字列として受け取る
            secondValue = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("数値を入力してください（２つ目の数値）");
            scanner.close();
            return;
        }

        //
        if (!controller.isValid(secondValue)) {
            System.out.println("無効な入力値です(２つ目の数値): " + secondValue);
            scanner.close();
            return;
        }
        
        if (!controller.isValidDivisor(secondValue, mathOperator)) {
        	System.out.println("0で割れません");
        	scanner.close();
        	return;
        }

        // 有効な数値なら、コントローラーにセット
        controller.setSecondValue(secondValue);
        
        // 処理実行
        controller.processInput();

        scanner.close();
    }
}