import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Инициализируем
        System.out.print("Введите кол-во чисел в массиве: ");
        int n = scanner.nextInt();
        if (n > 0) {
            int[] a = new int[n];
            int sum = 0;
            int index = 0;

            a = arrayEasy(a);
            System.out.print("Элементы массива из простых чисел: ");
            for (int el : a) {
                System.out.print(el + " ");
            }
            System.out.println();
            sum = Easy.arraySum(sum, a, index);
            System.out.print("Сумма элементов массива = " + sum + "\n");

            System.out.print("Введите до каких чисел делать сумму: ");
            int number = scanner.nextInt();
            int sum2 = Easy.arraySumAnother(0, a, number);
            System.out.println(sum2);

        }
        else {
            System.out.println("Длинна массива < 1");
        }
    }


    //Для удобства, функции присваивания для а
    static int[] arrayEasy(int[] a) {
        int index = 0;
        a = arrayEasy(index, a);
        return a;
    }

    static int[] arrayEasy(int index, int[] a) {
        if (index == (a.length - 1)) {
            if (index == 0) {
                a[index] = Easy.foundEasy(a[index]);
                return a;
            }
            a[index] = Easy.foundEasy(a[index - 1]);
            return a;
        }
        else if (index == 0) {
            a[index] = Easy.foundEasy(a[index]);
            index += 1;
            return arrayEasy(index, a);
        }
        a[index] = Easy.foundEasy(a[index - 1]);
        index += 1;
        return arrayEasy(index, a);
    }
}