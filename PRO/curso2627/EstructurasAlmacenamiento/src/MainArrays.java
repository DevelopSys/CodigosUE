public class MainArrays {

    public static void main(String[] args) {

        int[] numeros = new int[5]; // 0,0,0,0,0
        numeros = new int[]{1, 2, 3, 4, 5}; // 1,2,3,4,5

        System.out.println("Tamaño " + numeros.length);

        numeros[0] = 18;
        numeros[3] = 9;

        /*System.out.println(numeros[0]);
        System.out.println(numeros[3]);
        System.out.println(numeros[numeros.length-1]);

         */

        for (int i = 0; i < numeros.length; i++) {
            int item = numeros[i];
            if (item % 2 == 0) {
                System.out.println(item);
            }
        }

        for (int item : numeros) {
            if (item%2==0){
                System.out.println(item);
            }
        }

    }
}
