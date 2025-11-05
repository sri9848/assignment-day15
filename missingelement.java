package com.codegnan.assignment15;

import java.util.Scanner;

public class missingelement {
    
    public static int miss(int[] arr) {
        int i;
        for(i = 0; i < arr.length; i++) {
            int mis = 0;
            for(int j = 0; j < arr.length-1; j++) {
                if(arr[j] == i) {
                    mis = 1;
                }
            }
            if(mis == 0) {
                return i;
            }
        }
        return -1;  
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        
        int ele = miss(arr);
        System.out.println(ele);
    }
}
