package theoryLesson.review;

/**
 * 对应考点：成员内部类访问外部类成员、外部类访问内部类成员、内部类对象创建。
 */
public class Q3_4_InnerClassAccess {
    public static void main(String[] args) {
        Company company = new Company();
        Company.Department department = company.new Department();
        department.showOuter();
        company.showInner();
    }
}

class Company {
    private String companyName = "启航科技";

    public void printDepartment() {
        System.out.println("公司业务部门：" + companyName);
    }

    class Department {
        private String departmentName = "研发部";

        public void showOuter() {
            System.out.println("外部成员变量：" + companyName);
            printDepartment();
        }

        public void showInner() {
            System.out.println("内部成员变量：" + departmentName);
        }
    }

    public void showInner() {
        Department department = new Department();
        System.out.println("内部成员变量：" + department.departmentName);
        department.showInner();
    }
}

/*
 * 参考答案：
 * 外部成员变量：启航科技
 * 公司业务部门：启航科技
 * 内部成员变量：研发部
 * 内部成员变量：研发部
 *
 * 解析：
 * 1. 非静态成员内部类可以直接访问外部类成员 companyName 和 printDepartment()。
 * 2. 外部类可以通过内部类对象访问内部类成员。
 * 3. 成员内部类对象必须依附一个外部类对象创建：company.new Department()。
 */
