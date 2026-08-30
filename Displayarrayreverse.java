import java.util.Scanner;

public class Displayarrayreverse{
    public static void main(String[] args){
        
        Scanner scn = new Scanner(System.in);
        
        System.out.println("Enter the no.of elements in your array : ");
        int n = scn.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter the elements of your array : ");
        
        for(int i=0 ; i<n ; i++){
            arr[i] = scn.nextInt();
        }
        
        display(arr, 0);
    }
    
    public static void display(int[] arr , int idx){
        
        if(idx == arr.length){
            return;
        }
        
        
        display(arr , idx + 1);
        System.out.print(arr[idx]);
    }
}