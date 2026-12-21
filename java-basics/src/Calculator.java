import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double result = 0;
        boolean isContinue = true;
        while(isContinue) {
            System.out.println("请输入第一个数字：");
            double num1 = scanner.nextDouble();
            System.out.println("请输入运算符：");
            String  operator = scanner.next();
            System.out.println("请输入第二个数字：");
            double num2 = scanner.nextDouble();
            switch (operator) {
                case "+":
                    result = num1 + num2;
                    System.out.println("结果是"+result);
                    break;
                case "-":
                    result = num1 - num2;
                    System.out.println("结果是"+result);
                    break;
                case "*":
                    result = num1 * num2;
                    System.out.println("结果是"+result);
                    break;
                case "/":
                    if(num2 == 0){
                        System.out.println("错误！除数不能为0");
                    }else {
                        result = num1 / num2;
                        System.out.println("结果是"+result);
                    }
                    break;
                default:
                    System.out.println("符号错误");
            }
            while (true) {
                System.out.println("请输入是否继续？(y/n或是否):");
                String answer = scanner.next();
                if(answer.equals("y") || answer.equals("是")) {
                    break;
                }else if(answer.equals("n") || answer.equals("否")) {
                    isContinue = false;
                    break;
                }else {
                    System.out.println("输入错误！请重新输入！");
                }
            }

        }

    }
}
