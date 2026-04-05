public class Easy {
    static boolean flag;
    static int count;


    static boolean finalFoundEasy(int number) {
        count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0 && i != 1) {
                count += 1;
                if (i == number && count == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    static int foundEasy(int number) {
        flag = false;
        number += 1;
        for (int i = number; ; i++) {
            flag = finalFoundEasy(i);
            if (flag) {
                return i;
            }
        }
    }


    static int arraySum(int sum, int[] a, int index) {
        if (index == (a.length - 1)) {
            sum += a[index];
            return sum;
        }
        sum += a[index];
        index += 1;
        return arraySum(sum, a, index);
    }

    static int arraySumAnother(int sum, int[] a, final int NUMBER) {
        for (int i = 0; i < NUMBER; i++) {
            sum += a[i];
        }
        return sum;
    }
}
