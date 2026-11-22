package theoryLesson.lesson18;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class StudentRegisterFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("学生信息登记");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(420, 260);
            frame.setLocationRelativeTo(null);

            // 表单区：三行（姓名 / 性别 / 学历）
            JPanel form = new JPanel(new GridLayout(3, 1, 5, 5));

            JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
            row1.add(new JLabel("姓名："));
            JTextField nameField = new JTextField(15);
            row1.add(nameField);

            JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
            row2.add(new JLabel("性别："));
            JRadioButton male = new JRadioButton("男", true);
            JRadioButton female = new JRadioButton("女");
            ButtonGroup group = new ButtonGroup();
            group.add(male);      // 加入组才互斥
            group.add(female);
            row2.add(male);
            row2.add(female);

            JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
            row3.add(new JLabel("学历："));
            JComboBox<String> edu = new JComboBox<>();
            edu.addItem("本科");
            edu.addItem("硕士");
            edu.addItem("博士");
            row3.add(edu);

            form.add(row1);
            form.add(row2);
            form.add(row3);

            // 按钮区
            JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
            JButton btn = new JButton("提交");
            btnRow.add(btn);

            // 结果区
            JLabel result = new JLabel("等待提交…", JLabel.CENTER);

            frame.add(form, BorderLayout.CENTER);
            frame.add(btnRow, BorderLayout.PAGE_END);
            frame.add(result, BorderLayout.SOUTH);

            // 提交逻辑：校验 + 组装结果
            btn.addActionListener(e -> {
                String name = nameField.getText().trim();
                if (name.isEmpty()) {                 // 简单校验
                    result.setText("姓名不能为空！");
                    return;                            // 提前返回，不再往下走
                }
                String sex = male.isSelected() ? "男" : "女";
                result.setText("姓名：" + name
                        + "，性别：" + sex
                        + "，学历：" + edu.getSelectedItem());
            });

            frame.setVisible(true);
        });
    }
}
