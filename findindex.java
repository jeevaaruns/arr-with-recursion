import java.util.Scanner;

public class findindex{
    public static void main(String[] args){
        
        Scanner scn = new Scanner(System.in);
        
        System.out.println("Enter the no.of elements in your array : ");
        int n = scn.nextInt();
        
        int[] arr = new int[n];
        
        System.out.println("Enter the elements of your array : ");
        
        for(int i =0 ; i<n ; i++){
            arr[i] = scn.nextInt();
        }
        System.out.print("Enter the number you want to find in your array : ");
        int f =scn.nextInt();
        
        Indicesarray(arr , n , f);
    }
    
    public static int IndicesarrayRecursion(int[] input , int size , int f , int[] output){
        
        if(size == 0){
            return 0;
        }
        
        int smallans = IndicesarrayRecursion(input , size - 1 , f , output);
        
        if(size - 1 == f){
            
            output[smallans++] = size - 1;
        }
        return smallans;
        
        
    }
    
    public static void Indicesarray(int[] input , int n , int f){
        
        int[] output = new int[n];
        
        int size = IndicesarrayRecursion(input , n , f , output);
        
        for(int i = 0 ; i<size ; i++){
            System.out.print(output[i] + " ");
        }
    }
    
}