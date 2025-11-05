package com.codegnan.assignment15;

import java.util.Scanner;

public class MiddleElements {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr1=new int[n];
		int[] arr2=new int[n];
		int start1=0;
		int end1=arr1.length-1;
		int mid1=0;
		for(int i=0;i<n;i++) {
			arr1[i]=sc.nextInt();
			mid1=arr1[(start1+end1)/2];
		}
		int start2=0;
		int end2=arr2.length-1;
		int mid2=0;
				
		for(int i=0;i<n;i++) {
			arr2[i]=sc.nextInt();
			mid2=arr2[(start2+end2)/2];
		}
		System.out.print(mid1+" "+mid2);
		
	}

}
