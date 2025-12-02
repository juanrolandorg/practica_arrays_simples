public class App {
    public static void main(String[] args) throws Exception {
    //ejercicio 1 arrays
    //el array almacena muchos valores de un mismo tipo
    //truco según libro: imaginar como una cajita
    //ejemplo del libro
    System.out.println("------------------------------------");
    System.out.println("ESTE ES EL EJEMPLO 1");
    System.out.println("------------------------------------");
    System.out.println();
    
    int[] n;//definimos la n como un array de enteros
    n =new int [4]; //reserva el espacio para 4 enteros
    n [0]= 26;
    n [1] = -30;
    n [2] = 0;
    n [3] = 100;

    System.out.print("Los valores del array son: " +n[0] +", "+ n[1]+ ", "+ n[2]+ ", "+ n[3]);
    


    //ejemplo 2
    System.out.println();
    System.out.println();
    System.out.println("------------------------------------");
    System.out.println("ESTE ES EL EJEMPLO 2");
    System.out.println("------------------------------------");
    System.out.println();
    int [] x = {8, 33, 200, 150, 11};
    System.out.print("El array tiene 5 elementos");
    System.out.println(" ¿Cuál de ellos quiere ver?");
    System.out.println("Los valores del array son:"+ x[0]+", "+ x[1]+ ", "+ x[2]+ ", "+ x[3]+ ", "+ x[4]);
    System.out.println("Introduzca el índice del 1 al 5");
    int indice = Integer.parseInt(System.console().readLine()) -1;
    System.out.print("Según el índice: "+indice +"; el valor del array es de: "+ x[indice]);

//ejemplo 3
    System.out.println();
    System.out.println();
    System.out.println("------------------------------------");
    System.out.println("ESTE ES EL EJEMPLO 3");
    System.out.println("------------------------------------");
    System.out.println();

    //para este ejemplo se va a implementar el array con un bucle
    int [] num =new int [8];
    num[0]= 8;
    num[1]= 33;
    num[2]= 200;
    num[3]=  150;
    num[4]= num[1] *10;
    num[5]= num [1] /10;
    num[6]= num[0] + num[1] + num[2];
    num[7]= num[6 ]; 

    System.out.print("El array contiene el valor de los siguientes elementos: ");
    for (int i =0; i<8; i++){
        System.out.print(num[i]+ ", ");
    }//cierro for
    //ejemplo 4
    System.out.println();
    System.out.println();
    System.out.println("------------------------------------");
    System.out.println("ESTE ES EL EJEMPLO 4");
    System.out.println("------------------------------------");
    System.out.println();

    double nota [] = new double [4]; //creo el array
    System.out.print("Para calcular su nota final necesito las de sus exámenes");
    for (int i =0; i<4; i++){
        System.out.print("La nota del exámen nº "+ (i+1)+ ": ");
        nota [i] = Double.parseDouble(System.console().readLine()); //pido la nota
    }//cierro for

    System.out.print("Tus notas son: ");
    double sumiña =0;
    for ( int i =0; i<4; i++){
        System.out.print(nota[i]+ " ");
        sumiña = sumiña + nota[i];
    }//cierro for

    //para terminar doy la media
    System.out.println("Su media es de "+ (sumiña/4));

    }//cierro class
}//cierro app
