//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase que maneja la información que se le muestra al usuario durante la batalla
import java.util.List;

public class VistaBatalla {
    public void mostrarInicioBatalla() {
        System.out.println("=".repeat(50));
        System.out.println("          ¡BATALLA INICIADA!");
        System.out.println("=".repeat(50));
    }
    
    //Muestro el estado actual de la batalla

    public void mostrarEstadoBatalla(ModeloBatalla modelo) {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("ESTADO DE LA BATALLA");
        System.out.println("=".repeat(30));

        //Muestro la info del jugador
        Combatiente jugador = modelo.getJugador();
        System.out.println("JUGADOR: " + jugador.getNombre());
        System.out.println("Vida: " + jugador.getPuntosVida() + " | Ataque: " + jugador.getPoderAtaque());
        
        // Muestro info enemigos
        System.out.println("\nENEMIGOS:");
        List<Combatiente> enemigos = modelo.getEnemigos();
        for (int i = 0; i < enemigos.size(); i++) {
            Combatiente enemigo = enemigos.get(i);
            String estado = enemigo.estaVivo() ? "VIVO" : "MUERTO";
            System.out.println((i + 1) + ". " + enemigo.getNombre() + 
                             " - Vida: " + enemigo.getPuntosVida() + 
                             " | Ataque: " + enemigo.getPoderAtaque() + 
                             " | Estado: " + estado);
        }
        
        System.out.println("\nTurno actual: " + modelo.getTurnoActual());
        System.out.println("Estado: " + modelo.getEstadoBatalla());
    }

    //Muestro el menú de acciones disponibles
    public void mostrarMenuAcciones() {
        System.out.println("\n" + "-".repeat(25));
        System.out.println("¿Qué deseas hacer?");
        System.out.println("-".repeat(25));
        System.out.println("1. Atacar");
        System.out.println("2. Usar habilidad especial");
        System.out.println("3. Usar item");
        System.out.println("4. Pasar turno");
        System.out.print("Elige una opción (1-4): ");
    }

    //Muestro los enemigos disponibles para seleccionar como objetivo
    public void mostrarEnemigosObjetivo(List<Combatiente> enemigosVivos) {
        if (enemigosVivos.isEmpty()) {
            System.out.println("No hay enemigos vivos disponibles.");
            return;
        }
        
        System.out.println("\nSelecciona tu objetivo:");
        for (int i = 0; i < enemigosVivos.size(); i++) {
            Combatiente enemigo = enemigosVivos.get(i);
            System.out.println((i + 1) + ". " + enemigo.getNombre() + 
                             " (Vida: " + enemigo.getPuntosVida() + ")");
        }
        System.out.print("Elige objetivo (1-" + enemigosVivos.size() + "): ");
    }

    //Muestro los items disponibles en el inventario
    public void mostrarInventario(List<Item> inventarioDisponible) {
        if (inventarioDisponible.isEmpty()) {
            System.out.println("No tienes items disponibles.");
            return;
        }
        
        System.out.println("\nInventario disponible:");
        for (int i = 0; i < inventarioDisponible.size(); i++) {
            Item item = inventarioDisponible.get(i);
            System.out.println((i + 1) + ". " + item.getNombre() + 
                             " x" + item.getCantidad() + 
                             " - " + item.getDescripcion());
        }
        System.out.print("Elige item (1-" + inventarioDisponible.size() + "): ");
    }

    //Muestro info de la habilidad especial del jugador
    public void mostrarHabilidadEspecial(Combatiente jugador) {
        System.out.println("\nUsando habilidad especial: " + jugador.getDescripcionHabilidad());
    }
    
    //Muestro el resultado de una acción
    public void mostrarResultadoAccion(String mensaje) {
        System.out.println("\n>>> " + mensaje);
    }

    //Muestro el resultado final de la batalla
    public void mostrarResultadoFinal(ModeloBatalla modelo) {
        System.out.println("\n" + "=".repeat(37));
        if (modelo.jugadorGano()) {
            System.out.println("          ¡¡¡VICTORIA!!!");
            System.out.println("¡Has derrotado a todos los enemigos!");
        } else {
            System.out.println("          DERROTA...");
            System.out.println("Has sido vencido en combate.");
        }
        System.out.println("\nTurnos transcurridos: " + modelo.getTurnoActual());
        System.out.println("=".repeat(37));
    }

    //Muestro las opciones de clase disponibles
    public void mostrarSeleccionClase() {
        System.out.println("\n" + "=".repeat(35));
        System.out.println("    SELECCIÓN DE PERSONAJE");
        System.out.println("=".repeat(35));
        System.out.println("1. Guerrero");
        System.out.println("   - Vida: 100 | Ataque: 25");
        System.out.println("   - Habilidad: Golpe Devastador");
        System.out.println();
        System.out.println("2. Explorador");
        System.out.println("   - Vida: 80 | Ataque: 20");
        System.out.println("   - Habilidad: Ataque Certero");
        System.out.print("\nElige tu clase (1-2): ");
    }

    //Muestro mensaje de entrada inválida
    public void mostrarEntradaInvalida() {
        System.out.println("Entrada inválida. Intenta de nuevo.");
    }

    //Muestro mensaje de acción inválida
    public void mostrarAccionInvalida() {
        System.out.println("Acción no válida en este momento.");
    }

    //Muestro separador
    public void mostrarSeparador() {
        System.out.println("\n" + "~".repeat(50));
    }

    //Solicito el nombre del jugador
    public void solicitarNombreJugador() {
        System.out.print("Ingresa tu nombre: ");
    }
}
