package com.codegnan.assignment15;

import java.util.Scanner;

public class ElementCheck {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=sc.nextInt();
		int[] arr1=new int[n];
		for(int i=0;i<n;i++) {
			arr1[i]=sc.nextInt();
		}
		int[] arr2=new int[m];
		for(int i=0;i<m;i++) {
			arr2[i]=sc.nextInt();
		}
		if(arr1[0]==arr2[0]||arr1[n-1]==arr2[m-1]) {
			System.out.println(true);
		}
		else {
			System.out.println(false);
		}
		
	}

}
