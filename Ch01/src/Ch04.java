/*
 * 設有一CData類別，可以用來記錄好友的姓名、電子郵件信箱及生日，其定義如下：

class CData{

private String name; //姓名

private String email; //電子郵件信箱

private int mm;//生日的月

private int dd;//生日的日

private int yy;//生日的年

}

(a)試在CData類別裡加入setName()函數，可用來設定好友的姓名(型別：字串)。

(b)試在CData類別裡加入setEmail()函數，可用來設定電子郵件信箱(型別：字 串)。

(c)試在CData類別裡加入setBirthday(int m, int d, int y)函數，用來設定生日的年 份、月份與日期。

(d)試在 CData 類別裡加入 private boolean checkDate(int m, int d, int y)函數，用來判定生日的年、月、日是否在合法
的範圍，其中y的值要在西元1900~2099之間。為簡化程式，在此僅考慮2月有28天，不考慮閏年的問題。

(e)試在CData類別裡加入setAll()函數，使得在main()裡可以設定所有的資料成員。

(f)試在CData類別裡加入showData()函數，用來印出好友的所有資料。生日的 輸出格式為mm/dd/yyyy，例如2006年6月18出生，則印出
06/18/2006。
 * */

class CData {
    // 私有資料成員
    private String name;   // 姓名
    private String email;  // 電子郵件信箱
    private int mm;        // 月
    private int dd;        // 日
    private int yy;        // 年

    // (a) 設定姓名
    public void setName(String name) {
        this.name = name; //避免兩個同名變數混淆要加this
    }

    // (b) 設定電子郵件
    public void setEmail(String email) {
        this.email = email; //同上
    }
    
    // (c) 設定生日
    public boolean setBirthday(int m, int d, int y) { //設定生日前先檢查是否合法
        if (checkDate(m, d, y)) {
            mm = m;
            dd = d;
            yy = y;
            return true;
        } else {
            System.out.println("日期不合法！");
            return false;
        }
    }

    // (d) 檢查日期是否合法
    private boolean checkDate(int m, int d, int y) {
        if (y < 1899 || y > 2100) return false; //若年份不對直接回傳false
        if (m < 1 || m > 12) return false; //月份不正確也回傳false

        int[] daysInMonth = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 }; //建立一個各月有幾天的陣列
        if (d < 1 || d > daysInMonth[m - 1]) return false;

        return true; //若都成功經過上面的檢驗就沒問題回傳true
    }

    // (e) 設定所有資料
    public void setAll(String name, String email, int m, int d, int y) {
    	if(setBirthday(m, d, y)) {
        	setName(name);
            setEmail(email);
            System.out.printf(name+"設定成功!\n");
    	}
    }

    // (f) 顯示所有資料
    public void showData() {
        System.out.printf("姓名: %s\n", name);
        System.out.printf("電子郵件: %s\n", email);
        System.out.printf("生日: %02d/%02d/%04d\n", mm, dd, yy);
    }
}

public class Ch04 {
    public static void main(String[] args){
        CData friend = new CData();

        // 設定所有資料
        friend.setAll("小明", "xiaoming@example.com", 6, 31, 2006);

        // 顯示資料
        friend.showData();
    }
}
