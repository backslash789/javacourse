package java1106;
import java.util.Scanner;


//第二層子類別（繼承 Rectangle）
class Cube extends Rectangle {
 double height;   //高度成員

 void computeVolume() {
     double volume = length * width * height;    //體積公式
     System.out.println("長方體體積：" + volume);  
 }
}

public class Java1106_volume {
 public static void main(String[] args) {
     /*Scanner sc = new Scanner(System.in);  //創造一個名為sc的物件 讀取使用者的輸入
     Cube cube = new Cube();               //創造一個名為cube的物件

     System.out.print("請輸入長方體的長：");
     cube.length = sc.nextDouble();         //給使用者輸入長度
     System.out.print("請輸入長方體的寬：");
     cube.width = sc.nextDouble();          //給使用者輸入寬度
     System.out.print("請輸入長方體的高：");
     cube.height = sc.nextDouble();         //給使用者輸入高度

     cube.computeVolume(); // 呼叫方法計算體積
     sc.close();  //關閉輸入*/
 }
}
