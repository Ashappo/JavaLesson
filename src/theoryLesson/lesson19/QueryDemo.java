package theoryLesson.lesson19;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class QueryDemo {
    static final String URL = "jdbc:mysql://localhost:3306/jdbc?useSSL=false&serverTimezone=Asia/Shanghai";
    static final String USER = "root";
    static final String PWD = "root";
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PWD)) {
            System.out.println("===== 1. 插入1条学生记录 =====");
            String insertSql = "INSERT INTO student(id,name,gender,score) VALUES (?,?,?,?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                // 第1条
                pstmt.setInt(1, 1);
                pstmt.setString(2, "张三");
                pstmt.setString(3, "男");
                pstmt.setDouble(4, 55);
                pstmt.executeUpdate();
                System.out.println("插入完成");}
            System.out.println("\n===== 2. 将score<60的更新为60 =====");
            String updateSql = "UPDATE student SET score=60 WHERE score < 60";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                int count = pstmt.executeUpdate();
                System.out.println("更新了 " + count + " 条记录");}
            System.out.println("\n===== 3. 删除id=2的记录 =====");
            String deleteSql = "DELETE FROM student WHERE id=?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
                pstmt.setInt(1, 2);
                int count = pstmt.executeUpdate();
                System.out.println("删除了 " + count + " 条记录");}
            System.out.println("\n===== 4. 查询全部学生并打印 =====");
            String selectSql = "SELECT * FROM student";
            try (PreparedStatement pstmt = conn.prepareStatement(selectSql);
                 ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String gender = rs.getString("gender");
                    double score = rs.getDouble("score");
                    System.out.println(id + "\t" + name + "\t" + gender + "\t" + score);}}
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

