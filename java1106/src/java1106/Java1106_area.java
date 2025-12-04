package java1106;

import java.util.Scanner;

//父類別：Shape
class Shape {
 double area;   // 面積成員

 void computeArea() {
     System.out.println("print from I am from dad.");  // 測試print的來源
 }
}

//子類別：Rectangle（繼承 Shape）
class Rectangle extends Shape {
 double length;  //長成員
 double width;   //寬成員

 //子class再定義一個和父class同名computeArea()方法
 void computeArea() {
     area = length * width;  //長方形面積公式 長乘寬
     System.out.println("長方形面積：" + area);              
     System.out.println("print rectangle area from son."); //測試print的來源
 }
}

public class Java1106_area {
	 public static void main(String[] args) {
		 System.out.print("輸入要搜尋的數字：121");
	     /*Scanner sc = new Scanner(System.in); //創造一個名為sc的物件 讀取使用者輸入
	     Rectangle rect = new Rectangle(); // 建立entity from 已經定義好的模板

	     System.out.print("請輸入長方形的長：");
	     rect.length = sc.nextDouble();   //將使用者輸入的長度存入變數
	     System.out.print("請輸入長方形的寬：");
	     rect.width = sc.nextDouble();    //將使用者輸入的寬度存入變數

	     rect.computeArea(); // 呼叫方法計算面積
	     sc.close();  //關閉輸入*/
	 }
}
