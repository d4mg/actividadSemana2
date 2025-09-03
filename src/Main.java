import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // creamos la lista de 6 números
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);
        numeros.add(6);

        // sumamos usando un foreach
        int suma = 0;
        for (int numero : numeros) {
            suma += numero;
        }
        System.out.println("La suma es: " + suma);

        // creamos una lista con nombres
        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Carlos");
        nombres.add("Diego");

        // mostramos los nombres usando un for, foreach y un while
        System.out.println("Nombres usando for:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println(nombres.get(i));
        }

        System.out.println("Nombres usando foreach:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }

        System.out.println("Nombres usando while:");
        int j = 0;
        while (j < nombres.size()) {
            System.out.println(nombres.get(j));
            j++;
        }
    }
}