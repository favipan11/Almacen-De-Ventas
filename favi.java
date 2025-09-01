import java.util.*;

public class favi {
    public static void main(String[] args) {
        Scanner gen = new Scanner(System.in);
        Scanner num = new Scanner(System.in);
        String genero;
        int est1 = 0, est2 = 0, est3 = 0, est4 = 0, est5 = 0, est6 = 0;
        int menor = 0, adolescente = 0, adulto = 0, adultoMayor = 0, terceraEdad = 0;
        System.out.println("digite el numero de personas");
        int maximo = num.nextInt();
        String[] Genero = new String[maximo];
        int[] Edad = new int[maximo];
        int[] estrato = new int[maximo];
        boolean valido;
        for (int a = 0; a < maximo; a++) {
            System.out.println("Digite el genero de la persona  (f) femenino o (m) masculino");
            genero = gen.next();
            if (genero.equalsIgnoreCase("f") || genero.equalsIgnoreCase("m")) {
                Genero[a] = genero;
                System.out.println("Digite la edad de la persona");
                Edad[a] = num.nextInt();
                if (Edad[a] <= 9) {
                    menor++;
                } else if (Edad[a] <= 17) {
                    adolescente++;
                } else if (Edad[a] <= 44) {
                    adulto++;
                } else if (Edad[a] >= 60) {
                    adultoMayor++;
                } else {
                    terceraEdad++;
                }
            } else {
                System.out.println("Genero no valido, por favor ingrese (f) o (m)");
                a = a - 1;
            }
        
        valido = true;
        do {
            System.out.println("Digite el estrato de la persona (1-6)");
            estrato[a] = num.nextInt(); 
          if(estrato[a]== 1){est1++; valido = true;}
          if(estrato[a]== 2){est2++; valido = true;}
          if(estrato[a]== 3){est3++; valido = true;}
          if(estrato[a]== 4){est4++; valido = true;}
          if(estrato[a]== 5){est5++; valido = true;}
          if(estrato[a]== 6){est6++; valido = true;}
        } while (!valido);
        }
        int contadorf = 0, contadorm = 0;
        for (int i = 0; i < maximo; i++) {
            if (Genero[i].equalsIgnoreCase("f")) {
                contadorf++;
            } else if (Genero[i].equalsIgnoreCase("m")) {
                contadorm++;
            }
        }
        System.out.println("El numero de mujeres es: " + contadorf);
        System.out.println("El numero de hombres es: " + contadorm);
        System.out.println("los datos ingresados son:" + Arrays.toString(Genero));
        System.out.println("Las edades ingresadas son: " + Arrays.toString(Edad));
        System.out.println("El numero de personas menores de 9 años es: " + menor);
        System.out.println("El numero de adolescentes es: " + adolescente);
        System.out.println("El numero de adultos es: " + adulto);
        System.out.println("El numero de adultos mayores es: " + adultoMayor);
        System.out.println("El numero de personas de tercera edad es: " + terceraEdad);

        System.out.println("los estratos son: " + Arrays.toString(estrato));
        System.out.println("tiene " + est1+" de estrato 1");
        System.out.println("tiene " + est2+" de estrato 2");
        System.out.println("tiene " + est3+" de estrato 3");
        System.out.println("tiene " + est4+" de estrato 4");
        System.out.println("tiene " + est5+" de estrato 5");
        System.out.println("tiene " + est6+" de estrato 6");
        gen.close();
        num.close();
    }
}
