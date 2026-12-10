package theoryLesson.review;

public class Q3_1_StringComparison {
    public static void main(String[] args) {
        String text1 = "SERVLET";
        String text2 = "SERVLET";
        System.out.println(text1 == text2);

        String text3 = new String("SERVLET");
        System.out.println(text1 == text3);
        System.out.println(text1.equals(text3));

        StringBuffer buffer = new StringBuffer("SERVLET");
        System.out.println(buffer.equals(text3));

        StringBuilder builder = new StringBuilder("SERVLET");
        System.out.println(builder.equals(text3));
        System.out.println(builder.toString().equals(text3));
    }
}

/*
 * 参考答案：
 * true
 * false
 * true
 * false
 * false
 * true
 *
 * 解析：
 * 1. 两个内容相同的字符串字面量通常引用常量池中的同一对象，== 为 true。
 * 2. new String(...) 创建新的 String 对象，== 比较对象地址，因此为 false。
 * 3. String.equals() 比较字符内容，text1 与 text3 内容相同，因此为 true。
 * 4. StringBuffer 没有重写 equals()，buffer.equals(text3) 最终按对象地址比较，为 false。
 * 5. StringBuilder 也没有重写 equals()，builder.equals(text3) 同样按对象地址比较，为 false。
 * 6. builder.toString() 将内容转换为 String，再调用 String.equals() 比较内容，因此为 true。
 */
