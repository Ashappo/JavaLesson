package theoryLesson.review;

public class Q3_2_StaticInitializationOrder {
    static {
        System.out.println("main-class-init");
    }

    public static void main(String[] args) {
        Product product = new Product();
        System.out.println("main-body");
    }
}

class Product {
    static {
        System.out.println("product-class-init");
    }

    public Product() {
        System.out.println("product-created");
    }
}

/*
 * 参考答案（按执行顺序）：
 * main-class-init
 * product-class-init
 * product-created
 * main-body
 *
 * 解析：
 * 1. 主类加载时先执行主类的静态代码块。
 * 2. 第一次主动使用 Product 类时执行 Product 的静态代码块。
 * 3. 调用 new Product() 时执行 Product 的构造方法。
 * 4. 构造方法返回后，继续执行 main 方法中的下一条输出语句。
 */
