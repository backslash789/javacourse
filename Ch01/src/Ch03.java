/*
 * 三、設有一CCircle類別，可用來表示一個圓形。此類別內含三個多載的函數成員，可接收不同型別的引數(半徑r)，然後計算其圓面積。
 * 試在程式碼裡完成下列各敘述：

(a)試加入計算圓面積的area(double r)函數，其傳回值的型別為double。

(b)設計多載area(float r)函數，其傳回值的型別為float。

(c)設計多載area(int r)函數，其傳回值的型別為double。

(d)請於main()中分別呼叫area(2)、area(2.2f)與area(2.2)，並印出傳回值
 * */

class CCircle {
    double pi = 3.14; //假設圓周率3.14

    // (a) area(double r) → 傳回 double
    double area(double r) {
        return pi * r * r;
    }

    // (b) area(float r) → 傳回 float
    float area(float r) {
        return (float)(pi * r * r);
    }

    // (c) area(int r) → 傳回 double
    double area(int r) {
        return pi * r * r;
    }
}

public class Ch03 {
    public static void main(String[] args){
        CCircle circle = new CCircle();

        // (d) 分別呼叫不同型別的 area
        double areaInt = circle.area(2);       // int 參數 → area(int)
        float areaFloat = circle.area(2.2f);   // float 參數 → area(float)
        double areaDouble = circle.area(2.2);  // double 參數 → area(double)

        // 印出結果
        System.out.println("area(2int) = " + areaInt);
        System.out.println("area(2.2float) = " + areaFloat);
        System.out.println("area(2.2double) = " + areaDouble);
    }
}
