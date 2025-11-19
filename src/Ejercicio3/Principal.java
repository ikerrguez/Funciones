package Ejercicio3;

public class Principal {

    public static void main(String[] args) {

        int[] arrNotas = {5, 6, 7, 8, 9, 10, 3, 4, 1, 8};
        pintarContenidoArrayNotas(arrNotas);
        System.out.println("La media de la clase es: " + calcularLaMedia(arrNotas));
    }

    public static int calcularLaMayorNota() {

    }


    public static double calcularLaMedia(int[]arrNotas){
        int sumaNotas=0;
        for(int i=0;i<arrNotas.length;i++){
            sumaNotas=sumaNotas+arrNotas[i];
        }
        return(double) sumaNotas/arrNotas.length;

    }
    public static boolean calificarAlumno(int[]arrNotas,int pos,int nota){
        if((nota>=0 && nota<=10) && (pos<arrNotas.length)){
            arrNotas[pos]=nota;
            return true;
        }else{
            System.out.println("La nota insertada no es válida");
            return false;
        }
    }

    public static void pintarContenidoArrayNotas(int[]arrNotas){
        for(int i=0;i<arrNotas.length;i++){
            System.out.print(arrNotas[i] + " | ");
        }
    }
}
