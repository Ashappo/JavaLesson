package theoryLesson.review;

import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;

/**
 * 对应考点：Comparator 接口、compare 方法、自定义比较器、Iterator 遍历。
 */
public class Q4_2_ComparatorFillPractice {
    public static void main(String[] args) {
        TreeSet numbers = new TreeSet(new NumberComparator());
        numbers.add(15);
        numbers.add(8);
        numbers.add(21);
        numbers.add(6);
        numbers.add(12);

        Iterator iterator = numbers.iterator();
        while (iterator.hasNext()) {
            Object number = iterator.next();
            System.out.println(number);
        }
    }
}

class NumberComparator implements Comparator {
    @Override
    public int compare(Object obj1, Object obj2) {
        Integer number1 = (Integer) obj1;
        Integer number2 = (Integer) obj2;
        // 返回正数表示 number1 排在 number2 后面，因此为降序
        return number2 - number1;
    }
}

/*
 * 运行输出：
 * 21
 * 15
 * 12
 * 8
 * 6
 *
 * 解析：
 * 1. 自定义比较器需要实现 Comparator 接口并重写 compare 方法。
 * 2. TreeSet 构造时传入比较器对象，元素按比较器定义的规则排序。
 * 3. compare 返回 number2 - number1，因此按整数降序排列。
 * 4. Iterator 通过 iterator() 获取，hasNext() 判断是否还有元素，next() 取得元素。
 */
