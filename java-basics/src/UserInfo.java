import java.util.Scanner;

public class UserInfo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入姓名：");
        String name = scanner.next();
        System.out.println("请输入年龄：");
        int age = scanner.nextInt();
        System.out.println("请输入身高：");
        double height = scanner.nextDouble();
        System.out.println("请输入是否在准备考研：");
        boolean isPreparing = scanner.nextBoolean();
        System.out.println("————个人信息————");
        System.out.println("姓名："+name);
        System.out.println("年龄："+age);
        System.out.println("身高"+height);
        System.out.println("是否准备考研："+isPreparing);
    }
}
