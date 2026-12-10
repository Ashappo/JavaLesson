package theoryLesson.review;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * 对应考点：Swing 事件源、事件监听器、匿名内部类、JFrame 大小、FlowLayout、模式/非模式对话框。
 * 练习要求：阅读程序后回答：
 * 1. 程序中有哪些事件源？监听器对象是什么？
 * 2. 主窗口大小是多少？使用什么布局管理器？
 * 3. 模式和非模式对话框分别通过什么方法设置？
 * 4. addActionListener(...) 方法的作用是什么？按钮被点击时会调用哪个方法？
 * 5. dialog 对话框使用什么布局管理器？通过哪条语句设置？
 */
public class Q6_GuiEventPractice {
    public static void main(String[] args) {
        JButton normalButton = new JButton("显示普通提示");
        JButton modalButton = new JButton("显示模式提示");
        JButton closeButton = new JButton("关闭对话框");

        JFrame frame = new JFrame("ReminderDemo");
        frame.setSize(360, 240);
        frame.setLocation(180, 160);
        frame.setLayout(new FlowLayout());
        frame.add(normalButton);
        frame.add(modalButton);
        frame.add(closeButton);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        final JLabel messageLabel = new JLabel();
        final JDialog dialog = new JDialog(frame, "提示", false);
        dialog.setSize(240, 140);
        dialog.setLocation(240, 220);
        dialog.setLayout(new FlowLayout());
        dialog.add(closeButton);

        normalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.setModal(false);
                if (dialog.getComponents().length == 1) {
                    dialog.add(messageLabel);
                }
                messageLabel.setText("这是非模式对话框");
                dialog.setVisible(true);
            }
        });

        modalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.setModal(true);
                if (dialog.getComponents().length == 1) {
                    dialog.add(messageLabel);
                }
                messageLabel.setText("这是模式对话框");
                dialog.setVisible(true);
            }
        });

        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
    }
}

/*
 * 参考答案：
 * 1. 事件源是 normalButton、modalButton、closeButton 三个 JButton 对象；
 *    监听器对象是三个匿名 ActionListener 实现类的对象。
 * 2. 主窗口大小为 360 × 240 像素；使用 FlowLayout 布局管理器。
 * 3. 模式对话框通过 dialog.setModal(true) 设置；
 *    非模式对话框通过 dialog.setModal(false) 设置。
 * 4. addActionListener(...) 用于给按钮注册事件监听器；
 *    按钮被点击时调用 ActionListener 的 actionPerformed(ActionEvent e) 方法。
 * 5. dialog 使用 FlowLayout 布局管理器，通过 dialog.setLayout(new FlowLayout()) 设置。
 *
 * 解析：
 * 1. 按钮通过 addActionListener(...) 注册监听器；
 * 2. 匿名内部类实现 ActionListener，并重写 actionPerformed() 处理点击事件；
 * 3. setSize() 设置窗口尺寸，setLayout() 设置布局；
 * 4. setModal() 控制对话框是否阻塞父窗口的操作；
 * 5. frame 和 dialog 都使用 FlowLayout，但分别通过各自的 setLayout() 方法设置。
 */
