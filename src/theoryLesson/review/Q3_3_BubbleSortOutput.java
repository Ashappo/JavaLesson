package theoryLesson.review;
public class Q3_3_BubbleSortOutput {
    public static void main(String[] args) {
        int[] values = {6, 1, 8, 3, 10, 2};

        for (int value : values) {
            System.out.print(value + " ");
        }
        System.out.println();

        for (int i = 1; i < values.length; i++) {
            for (int j = 0; j < values.length - i; j++) {
                if (values[j] > values[j + 1]) {
                    int temp = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = temp;
                }
            }
        }

        for (int value : values) {
            System.out.print(value + " ");
        }
    }
}

/*
 * 参考答案：
 * 第一行：6 1 8 3 10 2
 * 第二行：1 2 3 6 8 10
 *
 * 解析：
 * 第一行输出排序前的数组。第二行使用冒泡排序按升序排列：
 * 每轮把当前未排序部分的最大值交换到末尾，共执行 length - 1 轮。
 */
