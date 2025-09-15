import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] pares = new int[17];
        System.out.println("Введите голоса через пробел: ");
        String voices = sc.nextLine();
        String[] voice = voices.split(" ");
        for(int i = 0; i<voice.length; i++){
            try{
                int v = Integer.parseInt(voice[i]);
                if(v<17 && v>0){
                    pares[v]++;
                }
            }catch (Exception e){
                e.getMessage();
            }
        }
        int[] indexes = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16};
        int[] sortPares = pares.clone();
        sorting(sortPares, indexes);
        for(int i = 0; i<sortPares.length; i++){
            if(indexes[i]>0){
                System.out.println("Пара "+indexes[i]+": "+sortPares[i]);
            }
        }
    }
    public static void sorting(int[] orig, int[] index){
        boolean swapped;
        int start = 0;
        int end = orig.length - 1;

        do {
            swapped = false;
            for (int i = start; i < end; i++) {
                if (orig[i] < orig[i + 1]) {
                    swap(orig, i, i + 1);
                    swap(index, i, i+1);
                    swapped = true;
                }
            }
            if (!swapped) break;

            swapped = false;
            for (int i = end - 1; i >= start; i--) {
                if (orig[i] < orig[i + 1]) {
                    swap(orig, i, i + 1);
                    swap(index, i, i+1);
                    swapped = true;
                }
            }
            start++;

        } while (swapped);
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}