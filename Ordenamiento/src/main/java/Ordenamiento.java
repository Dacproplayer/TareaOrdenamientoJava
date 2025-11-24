import java.util.Scanner;
public class Ordenamiento
{

    public static void main(String[] args)
    {
        int des;
        Scanner sc = new Scanner(System.in);
        System.out.println("que deseas hacer ");
        System.out.println("1. acomodar numeros\n2. acomodar cadenas\n3. saliendo");
        des = sc.nextInt();
        switch (des)
        {


            case 1:
                acomodarNumeros();
                break;
            case 2:
                acomodarCadenas();
                break;
            case 3:
                saliendo();
            case 4:
            default:
        }

    }

    private static void saliendo()
    {
        System.out.println("saliendo.....");
        System.out.println("3");
        System.out.println("2");
        System.out.println("1");
    }

    private static void acomodarCadenas()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cuántas palabras vas a ingresar?");
        int n = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        String[] palabras = new String[n];

        // Capturar palabras
        for (int i = 0; i < n; i++) {
            System.out.println("Palabra " + (i + 1) + ": ");
            palabras[i] = sc.nextLine();
        }

        // ORDENAR CON BURBUJA
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                char[] a = palabras[j].toCharArray();
                char[] b = palabras[j+1].toCharArray();


                boolean cambiar = false;

                int min = (a.length < b.length) ? a.length : b.length;

                for (int k = 0; k < min; k++) {
                    if (a[k] > b[k]) {
                        cambiar = true;
                        break;
                    } else if (a[k] < b[k]) {
                        break;
                    }
                }

                if (!cambiar && a.length > b.length) {
                    cambiar = true;
                }

                if (cambiar) {
                    String temp = palabras[j];
                    palabras[j] = palabras[j+1];
                    palabras[j+1] = temp;
                }
            }
        }

        System.out.println("\nPalabras ordenadas:");
        for (int i = 0; i < n; i++) {
            System.out.println(palabras[i]);
        }
    }

    private static void acomodarNumeros()
    {
        Scanner sc = new Scanner(System.in);
        int tam;
        System.out.println("cuantos numeros deseas ingresar?");
        tam = sc.nextInt();
        int[] arr = new int[tam];
        for (int x = 0; x<tam ; x++)
        {
            System.out.println("ingresa tu numero");
            int num;
            num = sc.nextInt();
            arr[x]= num;;
        }

        int aux=0;
        for (int i=0;i< arr.length; i++)
        {
            System.out.print( +arr[i]);
        }
        System.out.println();
        for( int i = 0; i< arr.length; i++)
        {
            for( int Y = i+1; Y< arr.length;Y++)
            {
                if (arr[Y]<arr[i])
                {
                    aux = arr[i];
                    arr[i]=arr[Y];
                    arr[Y]= aux;
                }
            }
        }
        for( int i = 0; i< arr.length; i++)
        {
            System.out.print(arr[i]);
        }
        System.out.println();
    }
}


