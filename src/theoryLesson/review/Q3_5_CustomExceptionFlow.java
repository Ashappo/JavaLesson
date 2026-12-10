package theoryLesson.review;

/**
 * 对应考点：自定义受检异常、throw、throws、try-catch-finally 执行流程。
 */
public class Q3_5_CustomExceptionFlow {
    public static void main(String[] args) {
        try {
            System.out.println("begin");
            int result = checkAge(-3);
            System.out.println(result);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("end");
        }
    }

    public static int checkAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("年龄不能为负数");
        }
        return age;
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

/*
 * 参考答案：
 * begin
 * 年龄不能为负数
 * end
 *
 * 解析：
 * 1. 首先执行 try 块中的 begin 输出。
 * 2. checkAge(-3) 抛出 InvalidAgeException，try 块后续语句不再执行。
 * 3. catch 捕获异常并输出异常消息。
 * 4. finally 无论是否出现异常都会执行，因此最后输出 end。
 */
