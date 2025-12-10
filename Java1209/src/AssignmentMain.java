import java.io.*;
import java.util.*;

public class AssignmentMain {

    public static void main(String[] args) {
        String sourceFileName = "stu1209.txt";

        // 1. 設定作業系統路徑
        String workDir = "D:" + File.separator;

        // mac
        String currentOS = System.getProperty("os.name").toLowerCase();
        if (currentOS.indexOf("mac") >= 0) {
            workDir = System.getProperty("user.home") + File.separator + "Downloads" + File.separator;
        }

        String fullInputPath = workDir + sourceFileName;

        // 2. 輸出檔案命名邏輯 (避免覆蓋舊檔)
        int counter = 1;
        File targetFile;
        do {
            targetFile = new File(workDir + "result_data(" + counter + ").txt");
            counter++;
        } while (targetFile.exists());

        String fullOutputPath = targetFile.getAbsolutePath();

        System.out.println(">>> 系統開始運作");
        System.out.println(">>> 讀取路徑: " + fullInputPath);
        System.out.println(">>> 寫入路徑: " + fullOutputPath);

        // 儲存學生成績的列表
        ArrayList<GradeData> roster = new ArrayList<>();

        try (FileReader reader = new FileReader(fullInputPath);
                BufferedReader bufReader = new BufferedReader(reader)) {

            String textLine;
            while ((textLine = bufReader.readLine()) != null) {
                // 跳過空行
                if (textLine.trim().length() == 0)
                    continue;

                // 使用正則表達式切割空白字符 +表示匹配多個空白直到遇到文字
                String[] tokens = textLine.split("\\s+");
                String action = tokens[0].toUpperCase();

                // 根據指令分派給對應的處理類別
                switch (action) {
                    case "I":
                        CommandAdd adder = new CommandAdd();
                        adder.execute(roster, tokens);
                        break;

                    case "D":
                        CommandRemove remover = new CommandRemove();
                        remover.execute(roster, tokens);
                        break;

                    case "M":
                        CommandUpdate updater = new CommandUpdate();
                        updater.execute(roster, tokens);
                        break;

                    case "S":
                        CommandSort sorter = new CommandSort();
                        sorter.execute(roster);
                        break;

                    case "P":
                        CommandReport reporter = new CommandReport(fullOutputPath);
                        reporter.execute(roster);
                        break;

                    default:
                        System.out.println("[警告] 無法識別的指令代碼: " + action);
                }
            }
            System.out.println(">>> 所有指令處理完成。");

        } catch (IOException ex) {
            System.out.println("檔案存取發生異常: " + ex.getMessage());
        }
    }
}

// 功能模組 1: 新增資料
class CommandAdd {
    public void execute(ArrayList<GradeData> db, String[] args) {
        if (args.length >= 5) {
            String tempId = args[1];
            // 檢查是否重複，只有當 ID 不存在時才寫入
            if (GradeData.search(db, tempId) == null) {
                int v1 = Integer.parseInt(args[2]);
                int v2 = Integer.parseInt(args[3]);
                int v3 = Integer.parseInt(args[4]);
                db.add(new GradeData(tempId, v1, v2, v3));
            }
        }
    }
}

// 功能模組 2: 移除資料
class CommandRemove {
    public void execute(ArrayList<GradeData> db, String[] args) {
        if (args.length >= 2) {
            String targetId = args[1];
            GradeData target = GradeData.search(db, targetId);

            // 確認目標存在後進行移除
            if (target != null) {
                db.remove(target);
            }
        }
    }
}

// 功能模組 3: 修改成績
class CommandUpdate {
    public void execute(ArrayList<GradeData> db, String[] args) {
        if (args.length >= 4) {
            String targetId = args[1];
            GradeData target = GradeData.search(db, targetId);

            if (target != null) {
                int examType = Integer.parseInt(args[2]);
                int newVal = Integer.parseInt(args[3]);

                // 依據科目代號更新分數
                if (examType == 1)
                    target.scoreA = newVal;
                else if (examType == 2)
                    target.scoreB = newVal;
                else if (examType == 3)
                    target.scoreC = newVal;
            }
        }
    }
}

// 功能模組 4: 排序 (依平均分數高低)
class CommandSort {
    public void execute(ArrayList<GradeData> db) {
        // 排序前必須更新平均值以確保準確
        for (GradeData g : db) {
            g.refreshMean();
        }

        int size = db.size();
        // 2. 採用氣泡排序法 (Bubble Sort) 進行降冪排序
        // 外層迴圈：控制回合數，每跑完一回合，最小的數就會「浮」到最右邊
        for (int i = 0; i < size - 1; i++) {

            // 內層迴圈：進行相鄰元素的比較與交換
            // 減去 i 是因為最後 i 個元素已經排序好了，不需要再比較
            for (int j = 0; j < size - 1 - i; j++) {

                GradeData d1 = db.get(j);
                GradeData d2 = db.get(j + 1);

                // 比較邏輯：如果要降冪 (高的在左邊)，當「左邊 < 右邊」時就需要交換
                if (d1.getMean() < d2.getMean()) {
                    // 交換位置 (Swap)
                    db.set(j, d2);
                    db.set(j + 1, d1);
                }
            }
        }
    }
}

// 功能模組 5: 輸出報表
class CommandReport {
    private String fileName;

    public CommandReport(String f) {
        this.fileName = f;
    }

    public void execute(ArrayList<GradeData> db) {
        // 確保數據最新
        for (GradeData g : db) {
            g.refreshMean();
        }

        try (FileWriter fWriter = new FileWriter(fileName, true);
                BufferedWriter writer = new BufferedWriter(fWriter)) {

            // 標題列：移除平均與名次
            String head = "學號 科目1 科目2 科目3";
            System.out.println(head);
            writer.write(head);
            writer.newLine();

            for (GradeData g : db) {
                // 套用每行的輸出格式並逐行印出到檔案和輸出到console
                String row = g.toString();
                System.out.println(row);
                writer.write(row);
                writer.newLine();
            }

            // 分隔線區分不同次P
            String separator = "==========================================";
            System.out.println(separator);
            writer.write(separator);
            writer.newLine();

        } catch (IOException ex) {
            System.out.println("寫入檔案時發生錯誤: " + ex.getMessage());
        }
    }
}

// 資料物件類別
class GradeData {
    String studentId;
    int scoreA, scoreB, scoreC;
    private double meanValue; // 內部保留平均值供排序使用，但不輸出

    public GradeData(String uid, int a, int b, int c) {
        this.studentId = uid;
        this.scoreA = a;
        this.scoreB = b;
        this.scoreC = c;
        this.meanValue = 0.0;
    }

    // 更新平均數值
    public void refreshMean() {
        this.meanValue = (scoreA + scoreB + scoreC) / 3.0;
    }

    // 取得平均值 (供排序使用)
    public double getMean() {
        return this.meanValue;
    }

    // 靜態搜尋方法
    public static GradeData search(ArrayList<GradeData> list, String uid) {
        for (GradeData data : list) {
            if (data.studentId.equals(uid)) {
                return data;
            }
        }
        return null;
    }

    // 覆寫 toString，只回傳學號與分數，隱藏平均與名次
    @Override
    public String toString() {
        return String.format("%s %d %d %d", studentId, scoreA, scoreB, scoreC);
    }
}