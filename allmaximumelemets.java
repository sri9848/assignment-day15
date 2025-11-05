package com.codegnan.assignment15;

import java.util.Scanner;

public class allmaximumelemets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		int max=Integer.MIN_VALUE;
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		for(int i=0;i<arr.length;i++) {
			
				System.out.print(max+" ");
			
		}
	}

}
