/*
 * 試設計一個CCalculator類別，內含a與b兩個資料成員，型別為int。請完成下列 的各函數的程式設計：

(a)   定義set_value()函數，用來設定資料成員a與b的值。

(b)  定義show()函數，可用來列印所有資料成員的值。

(c)   定義add()函數，可用來傳回a與b之和。

(d)  定義sub()函數，可用來傳回a與b之差。

(e)  定義mul()函數，可用來傳回a與b的乘積。

(f)    定義avg()函數，可用來傳回a與b之平均值，傳回值的型別為double。

(g)   試建立一個CCalculator類別的物件obj，並利用set_value()函數將a和b的值分別設為5和12，然後驗證每個函數是否正確。
 * */

class CCalculator {
    // (a) 資料成員
    int a;
    int b;

    // (a) 設定 a 和 b 的值
    void set_value(int x, int y) {
        a = x;
        b = y;
    }

    // (b) 顯示 a 和 b
    void show() {
        System.out.println("a = " + a + ", b = " + b);
    }

    // (c) 傳回 a + b
    int add() {
        return a + b;
    }

    // (d) 傳回 a - b
    int sub() {
        return a - b;
    }

    // (e) 傳回 a * b
    int mul() {
        return a * b;
    }

    // (f) 傳回 (a + b) / 2 的平均值（double 型別）
    double avg() {
        return (a + b) / 2.0;
    }
}


public class Ch02 {
    public static void main(String[] args){
    	// (g) 建立物件
        CCalculator obj = new CCalculator();

        // 設定 a=5, b=12
        obj.set_value(5, 12);

        // 顯示成員值
        obj.show();

        // 驗證各函數
        System.out.println("a + b = " + obj.add());
        System.out.println("a - b = " + obj.sub());
        System.out.println("a * b = " + obj.mul());
        System.out.println("平均值 = " + obj.avg());
    }
}
