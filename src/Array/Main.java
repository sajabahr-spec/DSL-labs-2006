package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Arraayss arr= new Arraayss();
        int []numbers={1,2,3,4,5};
        int []numbers2=new int[5];
        arr.input(numbers2);
        arr.traversal(numbers2);
        numbers2[0]=scanner.nextInt();
        arr.traversal(numbers);
        System.out.println(Arrays.toString(numbers2));
        for(int i=0; i<numbers2.length;i++)
            System.out.println(numbers[i]);
        for(int e:numbers)
            System.out.println(e);
    }
    }

