//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        System.out.println("\nЗадача 1");
        int[] inputArray1 = new int[]{122000, 142000, 35000, 65000, 78000};
        int sum = 0;
        int max = 0;
        int min = 100000000;
        for (int element : inputArray1) {
            sum += element;
            if (element < min){
                min = element;
            }
            if (element > max){
                max = element;
            }

        }
        float average = (float) sum/inputArray1.length;
        float [] outputArray1 = new float[4];
        outputArray1[0] = sum;
        outputArray1[1] = min;
        outputArray1[2] = max;
        outputArray1[3] = average;
        System.out.println("\nВходной массив:");
        for (int i = 0; i < inputArray1.length; i++){
            System.out.print(inputArray1[i]);
            if (i < inputArray1.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\nВыходной массив:");
        for (int i = 0; i < outputArray1.length; i++){
            System.out.print(outputArray1[i]);
            if (i < outputArray1.length - 1) {
                System.out.print(", ");
            }
        }

        //Задача 2
        System.out.println("\n\nЗадача 2");
        int[] inputArray2 = {150000, 75000, 65000, 25000, 50000};
        float[] outputArray2 = new float[inputArray2.length];
        for(int i = 0; i < inputArray2.length; i++){
            outputArray2[i] = inputArray2[i] * 0.13f;
        }
        System.out.println("\nВходной массив:");
        for (int i = 0; i < inputArray2.length; i++){
            System.out.print(inputArray2[i]);
            if (i < inputArray2.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\nВыходной массив:");
        for (int i = 0; i < outputArray2.length; i++){
            System.out.print(outputArray2[i]);
            if (i < outputArray2.length - 1) {
                System.out.print(", ");
            }
        }



        //Задача 3
        System.out.println("\n\nЗадача 3");
        int[] inputArray3 = {5500, 10000, 3000, 7000, 4000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int index = 0;
        for (int bonus : inputArray3){
            outputArray3[index] = bonus > 5000;
            index++;
        }
        System.out.println("\nВходной массив:");
        for (int i = 0; i < inputArray3.length; i++){
            System.out.print(inputArray3[i]);
            if (i < inputArray3.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\nВыходной массив:");
        for (int i = 0; i < outputArray3.length; i++){
            System.out.print(outputArray3[i]);
            if (i < outputArray3.length - 1) {
                System.out.print(", ");
            }
        }


        //Задача 4
        System.out.println("\n\nЗадача 4");
        int[] inputArray4 = {1000, 2000, -500, -400, 1000};
        boolean[] outputArray4 = new  boolean[1];
        boolean hasDelay = false;
        for (int balance : inputArray4){
            if(balance < 0){
                hasDelay = true;
                break;
            }
        }
        outputArray4[0] = hasDelay;
        System.out.println("\nВходной массив:");
        for (int i = 0; i < inputArray4.length; i++){
            System.out.print(inputArray4[i]);
            if (i < inputArray4.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\nВыходной массив:");
        for (int i = 0; i < outputArray4.length; i++){
            System.out.print(outputArray4[i]);
            if (i < outputArray4.length - 1) {
                System.out.print(", ");
            }
        }

        //Задача 5
        System.out.println("\n\nЗадача 5");
        int[] inputArray5 = {10000, -5000, 0, 20000, 3000};
        int costEffectiveMonth = 0;
        int[] outputArray5 = new int[1];
        for(int element : inputArray5){
            if (element > 0){
                costEffectiveMonth ++;
            }
        }
        outputArray5[0] = costEffectiveMonth;
        System.out.println("\nВходной массив:");
        for (int i = 0; i < inputArray5.length; i++){
            System.out.print(inputArray5[i]);
            if (i < inputArray5.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\nВыходной массив:");
        for (int i = 0; i < outputArray5.length; i++){
            System.out.print(outputArray5[i]);
            if (i < outputArray5.length - 1) {
                System.out.print(", ");
            }
        }
    }
}
