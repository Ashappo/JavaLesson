package theoryLesson.review;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * 对应考点：ArrayList、Random、循环添加元素、Collections.sort、Collections.binarySearch。
 * 练习要求：
 * 1. 创建 List<Integer>；
 * 2. 使用 Random 向列表中添加 1000 个随机整数；
 * 3. 按自然顺序排序；
 * 4. 使用二分法查找目标值 500 的索引并输出。
 *
 */
public class Q5_2_ListSortSearch {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<Integer>();
        Random random = new Random();

        for (int i = 0; i < 1000000; i++) {
            numbers.add(random.nextInt());
        }

        Collections.sort(numbers);

        int target = 500;
        int index = Collections.binarySearch(numbers, target);
        if (index >= 0) {
            System.out.println(target + " 的索引为：" + index);
        } else {
            System.out.println(target + " 不存在 ");
        }
    }
}

/*
 * 评分关注点：
 * 1. 是否正确创建 ArrayList/List；
 * 2. 是否正确创建 Random 并循环添加元素；
 * 3. 是否调用 Collections.sort(list)；
 * 4. 是否调用 Collections.binarySearch(list, target)。
 */
