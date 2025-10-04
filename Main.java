import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        task3and4();
    }
    public static void task1(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Привет, как тебя зовут? ");
        String name = scanner.nextLine();
        System.out.println("Привет " + name +"! Как дела?");
        String dela = scanner.nextLine();
        System.out.println("У меня тоже " + dela +"! Что ты думаешь о Израильско-Палестиском конфликте?");
        String dymau = scanner.nextLine();
        System.out.println("Пока");
    }
    public static void task2(){
        System.out.println("Введите х1: ");
        Scanner scanner = new Scanner(System.in);
        int x1 = scanner.nextInt();
        System.out.println("Введите х2: ");
        int x2 = scanner.nextInt();
        System.out.println("Выебри операцию -");
        System.out.println("1. Сложение: ");
        System.out.println("2. Вычитание: ");
        System.out.println("3. Умножение: ");
        System.out.println("4. Деление: ");
        int operacia = scanner.nextInt();
        int otvet = 0;
        switch (operacia) {
            case 1:
                otvet = x1 + x2;
                System.out.println("= " +otvet);
                break;
            case 2:
                otvet = x1 - x2;
                System.out.println("= " +otvet);
                break;
            case 3:
                otvet = x1 * x2;
                System.out.println("= " +otvet);
                break;
            case 4:
                otvet = x1 / x2;
                System.out.println("= " +otvet);
                break;
            default:
                System.out.println("Хрень пишешь");
                break;
        }
    }

    public static void task3and4(){
        System.out.println("Введите число:");
        Scanner scanner = new Scanner(System.in);
        int x1 = scanner.nextInt();
        if (x1%2==0){
            System.out.println("Число четное");
            for (int x2 = 0; x2<=x1; x2+=2){
                System.out.println(x2);}
        }
        else{
            System.out.println("Число нечетное");
            for (int x2 = 1; x2<=x1; x2+=2){
                System.out.println(x2);}
            }

    }
}
// Сделали Третьяков и Писарев