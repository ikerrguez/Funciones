package ValidadorFormularios;

import java.util.Scanner;

public class RegistroUsuario {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String email;
        System.out.println("Iniciando registro del usuario...");

        System.out.println("Introduce el nombre del usuario");
        String nombre = sc.nextLine();
        nombre = Validador.formatearNombre(nombre);

        do{
            System.out.println("Introduce el email");
            email = sc.nextLine();
            if (Validador.formatearEmail(email)==false) {
                Validador.mostrarErrores();
            }
        }while(Validador.formatearEmail(email)==false);

        String password;
        do {
            System.out.println("Introduce la contraseña");
            password = sc.nextLine();
            if (Validador.esPasswordSegura(password)==false) {
                Validador.mostrarErroresCont();
            }


        }while (!Validador.esPasswordSegura(password));
        System.out.println("Usuario: " + nombre + " registrado correctamente " + " con el email " + email);

    }
}
