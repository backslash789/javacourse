package java1202;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Java1202 {

    // 定義一個學生類別來儲存資料，方便排序
    static class Student {
        String id;
        String name;
        int score1, score2, score3;
        double average;
        int rank;
        
        //	定義建構子
        public Student(String id, String name, int s1, int s2, int s3) {
            this.id = id;
            this.name = name;
            this.score1 = s1;
            this.score2 = s2;
            this.score3 = s3;
            this.average = (s1 + s2 + s3) / 3.0;
        }

        // 產生輸出的字串格式(自定義文字格式中間用tab分開)
        @Override
        public String toString() {
            // 使用 String.format 保持平均分數有兩位小數
            return id + "\t" + name + "\t" + score1 + "\t" + score2 + "\t" + score3 + "\t" + String.format("%.2f", average) + "\t" + rank;
        }
    }

    public static void main(String[] args) {
        
        // --- 1. 根據作業系統設定檔案路徑 ---
        String inputPath;
        String outputPath;
        
        // 取得當前作業系統名稱
        String os = System.getProperty("os.name").toLowerCase();

        if (os.contains("windows")) {
            // Windows 路徑: D:\score(1).txt 和 D:\score(2).txt
            inputPath = "D:" + File.separator + "score(1).txt";
            outputPath = "D:" + File.separator + "score(2).txt";
        } else {
            // macOS 或其他 Unix-like 路徑: /Users/username/Downloads/score(1).txt
            String userHome = System.getProperty("user.home");
            inputPath = userHome + File.separator + "Downloads" + File.separator + "score(1).txt";
            outputPath = userHome + File.separator + "Downloads" + File.separator + "score(2).txt";
        }

        ArrayList<Student> students = new ArrayList<>();    //創造一個students動態陣列大小比較彈性 不想算有幾筆資料

        System.out.println("開始讀取檔案: " + inputPath);

        // --- 2. 讀取檔案 ---
        try (FileReader fr = new FileReader(inputPath);
             BufferedReader br = new BufferedReader(fr)) {

            String line = br.readLine(); // 讀取第一行標題 (不處理)
            
            while ((line = br.readLine()) != null) { //該行非空就繼續讀
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split("\t");    //因為每欄是用tab分開的 將每筆資料拆開存入data陣列
                
                // 讀取資料建立學生物件 (假設前5欄是資料)
                String id = data[0];
                String name = data[1];
                int s1 = Integer.parseInt(data[2]);
                int s2 = Integer.parseInt(data[3]);
                int s3 = Integer.parseInt(data[4]);

                students.add(new Student(id, name, s1, s2, s3));   //創造students entity 一筆筆加入動態陣列students內
            }
        } catch (IOException e) {
            System.out.println("讀取檔案發生錯誤 (請確認 路徑是否有 score(1).txt): " + e.getMessage());
            return;
        }

        // --- 3. 使用 Bubble Sort (氣泡排序) 進行排序 (平均分數高 -> 低) ---
        bubbleSort(students);     //run完這行 陣列就按照rank排序完成

        // --- 4. 填寫名次 ---
        for (int i = 0; i < students.size(); i++) {
            students.get(i).rank = i + 1;      // 因陣列是0起算 改成1起算
        }

        // --- 5. 寫入檔案 ---
        try (FileWriter fw = new FileWriter(outputPath);
             BufferedWriter bw = new BufferedWriter(fw)) {

            // 寫入標題
            bw.write("學號\t姓名\t計算機概論\t統計學\t物件導向\t平均\t名次");
            bw.newLine();

                for (Student s : students) {    //foreach將每列改成我們前面定義的toString()格式
                bw.write(s.toString());
                bw.newLine();          //寫完一列換行
            }
            
            bw.flush();
            System.out.println("處理完成！檔案已寫入至: " + outputPath);

        } catch (IOException e) {
            System.out.println("寫入檔案發生錯誤: " + e.getMessage());
        }
    }

    // --- Bubble Sort 實作 ---
    // 依照平均分數由高到低排序 (降序)
    public static void bubbleSort(ArrayList<Student> list) {
        int n = list.size();
        // 外層迴圈：控制回合數
        for (int i = 0; i < n - 1; i++) {
            // 內層迴圈：進行比較與交換
            for (int j = 0; j < n - i - 1; j++) {
                // 如果前面的平均分數 < 後面的平均分數 (則交換)
                if (list.get(j).average < list.get(j + 1).average) {
                    // 交換 (Swap)
                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }
}