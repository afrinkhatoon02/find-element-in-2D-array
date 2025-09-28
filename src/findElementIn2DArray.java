import java.util.*;
public class findElementIn2DArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no of rows in array:");
        int rows=sc.nextInt();
        System.out.println("enter no of columns in array:");
        int columns=sc.nextInt();
        int arr[][]=new int[rows][columns];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.println("enter element at index "+"("+i+","+j+")");
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("which element you wan to find:");
        int key=sc.nextInt();
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if(arr[i][j]==key){
                    System.out.println("found element at index:"+ i +"," + j);
                }
            }
        }
    }
}
