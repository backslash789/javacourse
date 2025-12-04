
//設計一個圓形類別Circle。此類別內含圓周率(pi)與半徑(radius)二個資料成員，
//以及show_periphery()函數成員用來列印圓是周長。
//
//在main()函數裡建立一個Circle類別型別的物件c1，並在將c1資料成員radius的值設為3.0，然後呼
//叫show_periphery()函數列印出c1物件的周長
class Circle {
    // 資料成員
    public double pi = 3.14;  //假設圓周率3.14
    public double radius;     //半徑

    // 函數成員：列印圓的周長
    public void show_periphery() {
    	double periphery = 2 * pi * radius;
        System.out.println("圓的周長為: " + periphery);
    }
}

public class Ch01 {
    public static void main(String[] args){
        // 建立 Circle 類別的物件
        Circle c1 = new Circle();
        
        // 設定半徑
        c1.radius = 3.0;

        // 呼叫成員函數列印周長
        c1.show_periphery();
    }
}
