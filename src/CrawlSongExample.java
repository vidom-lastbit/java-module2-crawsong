import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CrawlSongExample {

    public static void main(String[] args) {
        try {
            // Bước 3: Khởi tạo URL
            URL url = new URL("https://www.nhaccuatui.com/bai-hat/nhac-tre-moi.html");

            // Bước 4: Mở stream và đưa vào Scanner để đọc nội dung
            Scanner scanner = new Scanner(new InputStreamReader(url.openStream()));
            scanner.useDelimiter("\\Z");
            String content = scanner.next();
            scanner.close();

            // Bước 5: Xóa tất cả các ký tự xuống dòng
            content = content.replaceAll("\\n+", "");

            // Bước 6: Lọc nội dung bằng Regex và in ra kết quả
            Pattern p = Pattern.compile("name_song\">(.*?)</a>");
            Matcher m = p.matcher(content);
            
            System.out.println("--- Danh sách bài hát (nhaccuatui.com) ---");
            while (m.find()) {
                System.out.println(m.group(1));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}