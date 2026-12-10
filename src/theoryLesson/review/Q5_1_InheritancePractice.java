package theoryLesson.review;

/**
 * 对应考点：private 封装、构造方法、getter/setter、继承、super 调用、方法重写。
 * 练习要求：
 * 1. 设计 Device 类，包含 private 的 brand 和 price 属性；
 * 2. 提供含两个参数的构造方法、getter/setter 和 show() 方法；
 * 3. 设计 Phone 类继承 Device，增加 private 的 memory 属性；
 *
 */

class Device {
    private String brand;
    private double price;

    public Device(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void show() {
        System.out.println("品牌：" + brand + "，价格：" + price);
    }
}

class Phone extends Device {
    private int memory;

    public Phone(String brand, double price, int memory) {
        super(brand, price);
        this.memory = memory;
    }

    public int getMemory() {
        return memory;
    }

    public void setMemory(int memory) {
        this.memory = memory;
    }

    @Override
    public void show() {
        System.out.println("品牌：" + getBrand()
                + "，价格：" + getPrice()
                + "，内存：" + memory + "GB");
    }
}

/*public class Q5_1_InheritancePractice {
    public static void main(String[] args) {
        Phone phone = new Phone("星河", 3299.0, 256);
        phone.show();

        phone.setPrice(2999.0);
        phone.setMemory(512);
        System.out.println("修改后：");
        phone.show();
    }
}*/

/*
 * 评分关注点：
 * 1. Device 的 brand、price 是否为 private；
 * 2. 是否提供构造方法和 getter/setter；
 * 3. Phone 是否使用 extends 继承 Device；
 * 4. 子类构造方法首行是否使用 super(...)；
 * 5. 是否重写 show() 并能访问父类属性；
 * 6. main 中是否完成对象创建和方法调用。
 */
