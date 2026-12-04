import java.util.Arrays;
import java.util.Scanner;

public class CommandController {
    private final Scanner sc;

    public CommandController(Scanner scanner) {
        this.sc = scanner;
    }




    void rightTriangle(int n, boolean numbers) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(symbol(j, numbers) + " ");
            }
            System.out.println();
        }
    }


    void printTriangles() {
        int size = readInt(sc, "Enter the size of the pattern (number of rows): ", 1, 100);
        System.out.println("\nChoose the pattern type:\n"
                + "1) Right Triangle\n"
                + "2) Inverted Right Triangle\n"
                + "3) Pyramid\n"
                + "4) Inverted Pyramid\n"
                + "5) Diamond");
        int typeOfTriangle = readInt(sc, "Your choice: ", 1, 5);

        System.out.println("\nChoose what to print:\n"
                + "1) Stars (*)\n"
                + "2) Numbers");
        boolean numbers = readInt(sc, "Your choice: ", 1, 2) == 2;
        System.out.println();
        switch (typeOfTriangle) {
            case 1 -> rightTriangle(size, numbers);
            case 2 -> invertedRightTriangle(size, numbers);
            case 3 -> pyramid(size, numbers);
            case 4 -> invertedPyramid(size, numbers);
            case 5 -> diamond(size, numbers);
        }
    }


    void invertedRightTriangle(int n, boolean numbers) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(symbol(j, numbers) + " ");
            }
            System.out.println();
        }
    }

    void pyramid(int n, boolean numbers) {
        for (int i = 1; i <= n; i++) {
            printPyramidRow(i, n, numbers);
        }
    }

    void invertedPyramid(int n, boolean numbers) {
        for (int i = n; i >= 1; i--) {
            printPyramidRow(i, n, numbers);
        }
    }

    void diamond(int n, boolean numbers) {
        for (int i = 1; i <= n; i++) {
            printPyramidRow(i, n, numbers);
        }
        for (int i = n - 1; i >= 1; i--) {
            printPyramidRow(i, n, numbers);
        }
    }

    void printPyramidRow(int i, int n, boolean numbers) {
        int width = numbers ? String.valueOf(n).length() + 1 : 2;

        for (int s = 1; s <= n - i; s++) {
            System.out.print(" ".repeat(width));
        }
        for (int j = 1; j <= i; j++) {
            System.out.print(pad(symbol(j, numbers), width));
        }
        for (int j = i - 1; j >= 1; j--) {
            System.out.print(pad(symbol(j, numbers), width));
        }
        System.out.println();
    }

    String symbol(int value, boolean numbers) {
        return numbers ? String.valueOf(value) : "*";
    }

    String pad(String s, int width) {
        return String.format("%-" + width + "s", s);
    }

    int readInt(Scanner sc, String input, int min, int max) {
        while (true) {
            System.out.print(input);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please enter a whole number between " + min + " and " + max + ".");
        }
    }

    public void howManyEvensOdds(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Массив не может быть пустым");
        }
        int even = 0;
        int odd = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        System.out.println("Количество нечетных чисел: " + odd);
        System.out.println("Количество четных чисел: " + even);
    }

    public int removeDuplicatesInSortedArr(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int slowPointer = 0;
        int fastPointer;
        for ( fastPointer = 1; fastPointer < nums.length; fastPointer++) {
            if (nums[slowPointer] != nums[fastPointer]) {
                slowPointer ++;
                nums[slowPointer] = nums[fastPointer];
            }

        }
        return slowPointer+1;
    }
    public void moveZeroes (int[] nums) {
        if (nums == null || nums.length == 0) {
            return;
        }
        int slow=0;
        int tmp;
        for (int fast=0; fast<nums.length; fast++) {
            if (nums[fast] != 0) {
                tmp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = tmp;
                slow++;
            }
        }
    }





}
