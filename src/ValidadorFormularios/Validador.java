package ValidadorFormularios;

public class Validador {
    public static boolean esPasswordSegura(String pass) {
        if (pass.length() >= 8) {
            return true;
        } else {
            return false;
        }
    }

    public static String formatearNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return nombre;
        }
        return nombre.substring(0, 1).toUpperCase().concat(nombre.substring(1));
    }

public static boolean formatearEmail(String email) {
    if (email != null && email.contains("@")) {
        return true;
    } else {
        return false;
    }
}
public static void mostrarErrores(){
    System.out.println("El email debe contener un arroba");
}

    public static void mostrarErroresCont(){
        System.out.println("La contraseña debe tener 8 o más caracteres");
    }
}


