//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase principal que inicia el juego

public class Main {
    public static void main(String[] args) {
        // Mostrar mensaje de bienvenida
        mostrarBienvenida();
        
        try {
            //Creo y ejecuto el sistema de batalla
            ControladorBatalla controlador = new ControladorBatalla();
            
            //Inicio el sistema
            controlador.iniciarSistema();
            
        } catch (Exception e) {
            System.err.println("Error durante la ejecución: " + e.getMessage());
            e.printStackTrace();
        }
        
        mostrarDespedida();
    }
    
    
    //Muestra el mensaje de bienvenida al juego
    
    private static void mostrarBienvenida() {
        System.out.println("|||||||||||||||||||||||||||||||||||||");
        System.out.println("|          JUEGO DE BATALLA         |");
        System.out.println("|                                   |");
        System.out.println("|     Prepárate para el combate...  |");
        System.out.println("|||||||||||||||||||||||||||||||||||||");
        System.out.println();
        System.out.println("¡Que comience la aventura!");
        System.out.println("=".repeat(37));
    }
    
    
    //Muestro el mensaje de despedida
    
    private static void mostrarDespedida() {
        System.out.println();
        System.out.println("=".repeat(45));
        System.out.println("¡GRACIAS POR JUGAR, HASTA LA PROXIMA BATALLA!");
        System.out.println("=".repeat(45));
    }
}

