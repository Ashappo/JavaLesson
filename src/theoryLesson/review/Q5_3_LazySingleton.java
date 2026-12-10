package theoryLesson.review;

/**
 * 对应考点：懒汉式单例设计模式。
 * 练习要求：
 * 1. 将 Manager 的静态实例初始值设为 null；
 * 2. 将构造方法声明为 private；
 * 3. 提供 public static getInstance()，首次调用时创建对象；
 * 4. 后续调用返回同一个对象；
 * 5. 在 main 中连续获取两次对象并比较是否为同一对象。
 */
public class Q5_3_LazySingleton {
    public static void main(String[] args) {
        Manager first = Manager.getInstance();
        Manager second = Manager.getInstance();
        System.out.println(first == second);
    }
}

class Manager {
    private static Manager instance = null;

    private Manager() {
        // 私有构造方法，禁止外部直接 new
    }

    public static Manager getInstance() {
        if (instance == null) {
            instance = new Manager();
        }
        return instance;
    }
}

/*
 * 参考答案：
 * true
 */
