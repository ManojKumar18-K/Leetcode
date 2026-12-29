#BRUTE #TC->O(n+m)+O(n+m) #SC->O(n+m)
public class Main
{
    public static void main(String[] args){
        int[] arr1=new int[]{1,3,5,7};
        int[] arr2=new int[]{0,2,6,8,9};
        int m=4;
        int n=5;
        merge(arr1,arr2,m,n);
    }
	public static void merge(int[] arr1,int[] arr2,int m,int n){
	    int arr3[]=new int[m+n];
	    int i=0;
	    int left=0;
	    int right=0;
	    while(left<m && right<n){
	        if(arr1[left]<=arr2[right]){
	            arr3[i]=arr1[left];
	            i++;
	            left++;
	        }
	        else{
	            arr3[i]=arr2[right];
	            i++;
	            right++;
	        }
	    }
	    while(left<m){
	        arr3[i]=arr2[left];
	        i++;
	        left++;
	    }
	    while(right<n){
	        arr3[i]=arr2[right];
	        i++;
	        right++;
	    }
	    for(int j=0;j<n+m;j++){
	        System.out.println(arr3[j]);
	    }
	}
}

#OPTIMAL!

import java.util.*;
public class Main
{
    public static void main(String[] args){
        int[] arr1=new int[]{1,3,5,7};
        int[] arr2=new int[]{0,2,6,8,9};
        int n=4;
        int m=5;
        merge(arr1,arr2,n,m);
    }
	public static void merge(int[] arr1,int[] arr2,int n,int m){
	    int i=0;
	    int left=n-1;
	    int right=0;
	    while(left>=0 && right<m){
	        if(arr1[left]>arr2[right]){
	            int temp=arr1[left];
	            arr1[left]=arr2[right];
	            arr2[right]=temp;
	            left--;
	            right++;
	        }
	        else{
	            left--;
	            right++;
	        }
	    }
	    Arrays.sort(arr1);
	    Arrays.sort(arr2);
	    for(int j=0;j<n;j++){
	        System.out.print(arr1[j]);
	    }
	    for(int j=0;j<m;j++){
	        System.out.print(arr2[j]);
	    }
	}
}
#TC->O(min(n,m))+O(nlogn)+O(mlogm)
#SC->O(1)

#OPTIMAL2

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] arr1 = new int[]{1, 3, 5, 7};
        int[] arr2 = new int[]{0, 2, 6, 8, 9};

        int n = 4;
        int m = 5;

        merge(arr1, arr2, n, m);

        for (int i = 0; i < n; i++) {
            System.out.print(arr1[i] + " ");
        }

        for (int j = 0; j < m; j++) {
            System.out.print(arr2[j] + " ");
        }
    }

    public static void merge(int[] arr1, int[] arr2, int n, int m) {
        int len = m + n;
        int gap = (len / 2) + (len % 2);

        while (gap > 0) {
            int left = 0;
            int right = left + gap;

            while (right < len) {

                if (left < n && right >= n) {
                    if (arr1[left] > arr2[right - n]) {
                        int temp = arr1[left];
                        arr1[left] = arr2[right - n];
                        arr2[right - n] = temp;
                    }
                }

                else if (left >= n) {
                    if (arr2[left - n] > arr2[right - n]) {
                        int temp = arr2[left - n];
                        arr2[left - n] = arr2[right - n];
                        arr2[right - n] = temp;
                    }
                }

                else {
                    if (arr1[left] > arr1[right]) {
                        int temp = arr1[left];
                        arr1[left] = arr1[right];
                        arr1[right] = temp;
                    }
                }

                left++;
                right++;
            }

            if (gap == 1) break;

            gap = (gap / 2) + (gap % 2);
        }
    }
}

TC->O(log2(n+m))xO(n+m)
SC->O(1)
