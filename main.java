import java.util.Scanner;
public class main{
    public static void main (String[] args){
    Scanner entrada = new Scanner(System.in);
    
    int numper;

    System.out.println("BIENVENIDO A EL SISTEMA DEL CINE");
    System.out.println("INGRESE SU NOMBRE ENCUESTADOR: ");
    String name = entrada.next();

    String [] peli = {"1. La Monja", "2. Crepusculo", "3. Harry Potter", "4. 365 Días", "5. 50 Sombras de Gray", "6. Lilo y Stich", "7. El Conjuro", "8. Payaso It", "9. Up", "10. Anabelle"};
    
    System.out.println("¿CUÁNTAS PERSONAS VOTARÁN?");
    numper = entrada.nextInt();
    entrada.nextLine();

    int [][] votos = new int [numper][peli.length];
    for (int i = 0; i < numper; i++){
        System.out.println("NUMERO DE VOTANTES: # " + (i + 1));
        for (int j = 0; j < peli.length; j++){
            int voto;
            do{
                System.out.println("CALIFIQUE SU PELICULA FAVORITA " + peli[j] + "(1 al 5): ");
                voto = entrada.nextInt();
            }while(voto < 1 || voto > 5);
            votos[i][j] = voto;
        }
    }
    int [] total = new
    int [peli.length];
    double [] prom = new
    double [peli.length];  
        for (int j = 0; j < peli.length; j++){
            int suma = 0;
            for(int i = 0; i < numper; i++){
                suma += votos[i][j];
            }
                total[j] = suma;
                prom[j] = (double) suma / numper;
            }
        int max = 0, min = 0;
        for (int j = 1; j < peli.length; j++){
            if (total[j] > total [max]) max = j;
            if (total[j] < total [min]) min = j;
        }
        System.out.println("-----REPORTE FINAL-----");
        System.out.println("ENCUESTADOR: " + name);
        for (int i = 0; i < numper; i++){
            System.out.println("VOTANTE #" + (i+1) + ": ");
            for (int j = 0; j < peli.length; j++ ){
                System.out.println(peli[j] += "=" + votos [i][j] + " ");
            }
            int mejor = 0, peor = 0;
            for (int j = 1; j < peli.length; j++){
                if (votos [i][j] > votos [i][mejor]) mejor = j;
                if (votos [i][j] < votos [i][peor]) peor = j;
            }
            System.out.println(" ! Mejor: " + peli[mejor] + " ! Peor: " + peli[peor]);
            System.out.println();
        }

        System.out.println("-----TOTAL PROMEDIOS-----");
        for(int j = 0; j < peli.length; j++){
            System.out.println(peli[j] + "= TOTAL VOTOS: " + total[j] + "\n PROMEDIO: " + prom[j]);
        }
        System.out.println("PELICULA MÁS VOTADA: " + peli[max]);
        System.out.println("PELICULA MENOS VOTADA: " + peli[min]);

        for (int i = 0; i < peli.length -1; i++){
            for (int j = 0; j < peli.length -1 -i; j++){
                if(total[j] < total[j + 1]){
                    int n1 = total[j];
                    total[j] = total[j + 1];
                    total[j + 1] = n1;

                    String n2 = peli[j];
                    peli[j] = peli[j + 1];
                    peli[j + 1] = n2;
                }
            }
        }
        System.out.println("PELICULAS DEMAYOR A MENOR ");
        for(int j = 0; j < peli.length; j++){
            System.out.println(peli[j] + "= " + total[j]);
        }
        System.out.println("-----GRAFICA DE VOTOS-----");
        for(int j = 0; j < peli.length; j++){
            System.out.println(peli[j] + ": ");
            for (int k = 0; k < total[j]; k++){
                System.out.println("*");
            }
            System.out.println("("+ total [j] + ")");
        }

    }
}