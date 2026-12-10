package theoryLesson.review;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 对应考点：JDBC 编程六步法、Statement 的查询/更新/通用执行/批处理 API。
 */
public class Q4_1_JdbcFillPractice {
    public static void main(String[] args) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 1. 加载数据库驱动
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. 获取数据库连接
            String url = "jdbc:mysql://localhost:3306/school";
            String username = "root";
            String password = "root";
            conn = DriverManager.getConnection(url, username, password);

            // 3. 通过 Connection 对象获取 Statement 对象
            stmt = conn.createStatement();

            // 4. 使用 Statement 执行 SQL 语句
            String sql = "select student_id, student_name, score from tb_student";
            rs = stmt.executeQuery(sql);

            // 4.1 使用 executeUpdate 执行更新，返回受影响的行数
            Statement updateStmt = conn.createStatement();
            int affectedRows = updateStmt.executeUpdate(
                    "update tb_student set score = score + 1 where student_id = 1");

            // 4.2 使用 execute 通用执行；返回 true 表示结果是 ResultSet
            boolean hasResultSet = updateStmt.execute(
                    "select student_id, student_name, score from tb_student where student_id = 2");
            if (hasResultSet) {
                ResultSet updateRs = updateStmt.getResultSet();
                if (updateRs != null) {
                    updateRs.close();
                }
            }

            // 4.3 使用 addBatch 和 executeBatch 执行批量 SQL
            updateStmt.addBatch(
                    "insert into tb_student values(101, '赵六', 86)");
            updateStmt.addBatch(
                    "insert into tb_student values(102, '孙七', 89)");
            int[] batchCounts = updateStmt.executeBatch();
            updateStmt.close();

            // 5. 操作 ResultSet 结果集
            while (rs.next()) {
                int studentId = rs.getInt("student_id");
                String studentName = rs.getString("student_name");
                double score = rs.getDouble("score");
                System.out.println(studentId + " | " + studentName + " | " + score);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 6. 关闭资源，顺序与创建顺序相反
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

/*
 * 解析：
 * 1. Class.forName(...) 负责加载数据库驱动类。
 * 2. DriverManager.getConnection(...) 用于建立数据库连接。
 * 3. Connection.createStatement() 创建 Statement 对象。
 * 4. Statement.executeQuery(sql) 执行查询并返回 ResultSet，适用于 SELECT。
 * 5. ResultSet.getInt("student_id") 按列名读取 int 类型字段。
 * 6. Statement.executeUpdate(sql) 执行 INSERT、UPDATE、DELETE，返回受影响行数。
 * 7. Statement.execute(sql) 是通用执行方法，返回 boolean：
 *   true 表示有 ResultSet，false 表示只有更新计数或没有结果。
 * 8. Statement.addBatch(sql) 将 SQL 加入批处理。
 * 9. 批量添加多条 SQL 时，每条 SQL 都需要调用一次 addBatch()。
 * 10. Statement.executeBatch() 一次性执行批处理，返回 int[]，每个元素是对应 SQL 的影响行数。
 *
 * 易错点：
 * executeQuery 用于查询；executeUpdate 用于增删改；execute 用于不确定 SQL 类型的情况；
 * executeBatch 用于批量执行。不要将 executeUpdate 用于 SELECT 查询。
 */
