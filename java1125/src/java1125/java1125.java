package java1125;
import java.util.Scanner;

public class java1125 {
	public static void main(String[] args) {
		//System.out.println("print from I am from dad111.");  // 測試print的來源
        Scanner keyin = new Scanner(System.in);
        int[] data = {5, 7, 12, 16, 26, 71, 58};

        Search search = new Search();

        System.out.print("輸入要搜尋的數字：");
        int num = keyin.nextInt();

        // 呼叫 linear search
        System.out.println("linear search 是否找到："+search.linear(num, data));

        // 呼叫 binary search
        System.out.println("binary search 是否找到："+search.binary(num, data));

        keyin.close();
	}
}