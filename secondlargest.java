package com.codegnan.assignment15;

import java.util.*;

public class secondlargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int sl=secondlar(arr);
        System.out.println(sl);

    }
    static int secondlar(int[] arr){
        int lar=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>lar){
                lar=arr[i];

            }
        }
        int seclar=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>seclar && arr[i]!=lar){
                seclar=arr[i];
            }
        }
       return seclar;
    }
}

