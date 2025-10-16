import java.util.Random;
import java.util.Arrays;
public class same {
    public static void bubble(int[] arr){
        int n = arr.length;
        boolean swapped;
        for(int i=0;i<n-1;i++){
            swapped=false;
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int a = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=a;
                    swapped=true;
                }
            }
            System.out.println("dry run per iteration "+(i+1)+": ");
            for(int k=0;k<n;k++){
                System.out.print(arr[k]+" ");
            }
            if(!swapped){
                break;
            }
        }
    }
    public static void main(String[] args) {
        Random random = new Random();
        int[] arr = new int[10];
        System.out.println("random array: ");
        for(int i = 0; i < arr.length; i++){
            arr[i]=random.nextInt(100);
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        long starttime1=System.currentTimeMillis();
        bubble(arr);
        long endTime1= System.currentTimeMillis();
        long timeUnsorted = endTime1-starttime1;
        System.out.println();
        System.out.println(timeUnsorted+"ms unsorted");
        

        long start2=System.currentTimeMillis();
        bubble(arr);
        long end2 = System.currentTimeMillis();
        long timeSorted = end2-start2;
        System.out.println();
        System.out.println(timeSorted+"ms sorted");
    }
}
