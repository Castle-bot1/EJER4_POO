//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase controlador para el sistema de batalla, maneja la lógica ded control y comunicación entre el modelo y la vista.
//Para esta clase utilice nextLine, leerEntero para las entradas del usuario, acá dejo la documentación con la que me ayude https://www.programarya.com/Cursos/Java/Entrada-de-datos
//Para esta clase utilice instanceof para verificar el tipo de item que se está utilizando, acá dejo la documentación con la que me ayude https://www.datacamp.com/es/doc/java/instanceof
import java.util.*;
public class ControladorBatalla {
    private ModeloBatalla modelo;
    private VistaBatalla vista;
    private Scanner scanner;
    
    public ControladorBatalla() {
        this.modelo = new ModeloBatalla();
        this.vista = new VistaBatalla();
        this.scanner = new Scanner(System.in);
    }
    
    //Iniciar el sistema de la batalla
    public void iniciarSistema() {
        configurarJugador();
        configurarEnemigos();
        ejecutarBatalla();
        scanner.close();
    }
    
    //Configuración del personaje del jugador
    private void configurarJugador() {
        vista.solicitarNombreJugador();
        String nombre = scanner.nextLine().trim();
        
        if (nombre.isEmpty()) {
            nombre = "Héroe";
        }

        vista.mostrarSeleccionClase();
        int claseElegida = leerEntero(1, 2);
        
        Combatiente jugador;
        if (claseElegida == 1) {
            jugador = new Guerrero(nombre, true);
        } else {
            jugador = new Explorador(nombre, true);
        }
        
        modelo.establecerJugador(jugador);
    }

    //Configuración de los enemigos de la batalla
    private void configurarEnemigos() {
        Random random = new Random();
        
        // Genero entre 1 y 3 enemigos
        int numEnemigos = random.nextInt(3) + 1;
        
        for (int i = 0; i < numEnemigos; i++) {
            boolean esJefe = (i == numEnemigos - 1 && random.nextDouble() < 0.4); // 40% chance de jefe al final
            
            Combatiente enemigo;
            if (random.nextBoolean()) {
                enemigo = new EnemigoOrc("Orc " + (i + 1), esJefe);
            } else {
                enemigo = new EnemigoEsqueleto("Esqueleto " + (i + 1), esJefe);
            }
            
            modelo.agregarEnemigo(enemigo);
        }
    }

    //Ejecución del bucle principal de la batalla
    private void ejecutarBatalla() {
        modelo.iniciarBatalla();
        vista.mostrarInicioBatalla();

        boolean batallaActiva = true;

        do{
            vista.mostrarEstadoBatalla(modelo);

            if (modelo.isBatallaTerminada()) {
                batallaActiva = false;
                continue;
            }

            procesarTurnoJugador();

            //Verifico si la batalla terminó despues del turno del jugador
            if (modelo.isBatallaTerminada()) {
                batallaActiva = false;
            }
        } while (batallaActiva);

        //Con esto muestro el resultado final de la batalla
        vista.mostrarEstadoBatalla(modelo);
        vista.mostrarResultadoFinal(modelo);
    }

    //Proceso el trno del jugador
    private void procesarTurnoJugador() {
        if (!modelo.getJugador().estaVivo()) {
            return; // El jugador está muerto, no puede actuar
        }

        vista.mostrarMenuAcciones();
        int accion = leerEntero(1, 4);

        switch (accion) {
            case 1: 
                ejecutarAtaque();
                break;

            case 2:
                ejecutarHabilidadEspecial();
                break;

            case 3: 
                ejecutarUsoItem();
                break;

            case 4: 
                vista.mostrarResultadoAccion("El jugador ha decidido pasar su turno.");
                modelo.pasarTurno();
                break;
        }
    }

    //Ejecuto el ataque del jugador
    private void ejecutarAtaque() {
        List<Combatiente> enemigosVivos = modelo.getEnemigosVivos();

        if (enemigosVivos.isEmpty()) {
            vista.mostrarResultadoAccion("No hay enemigos vivos para atacar.");
            return;
        }

        vista.mostrarEnemigosObjetivo(enemigosVivos);
        int objetivo = leerEntero(1, enemigosVivos.size()) - 1 ;

        //Ebncuentro el índice del enemigo en la lista

        List<Combatiente> todosEnemigos = modelo.getEnemigos();
        int indiceReal = -1;
        for (int i = 0; i < todosEnemigos.size(); i++) {
            if (todosEnemigos.get(i) == enemigosVivos.get(objetivo)) {
                indiceReal = i;
                break;
            }
        }

        if (indiceReal != -1) {
            String nombreEnemigo = enemigosVivos.get(objetivo).getNombre();
            int ataqueJugador = modelo.getJugador().getPoderAtaque();

            modelo.ejecutarTurnoJugador(1, indiceReal, -1);
            vista.mostrarResultadoAccion("Atacas a " + nombreEnemigo + " causando " + ataqueJugador + " de daño!");
        }
    }

    //Ejecuto la habilidad especial del jugador
    private void ejecutarHabilidadEspecial() {
        List<Combatiente> enemigosVivos = modelo.getEnemigosVivos();

        if (enemigosVivos.isEmpty()) {
            vista.mostrarResultadoAccion("No hay enemigos para usar la habilidad especial.");
            return;
        }

        vista.mostrarHabilidadEspecial(modelo.getJugador());
        vista.mostrarEnemigosObjetivo(enemigosVivos);
        int objetivo = leerEntero(1, enemigosVivos.size()) - 1;

        //Encuentro el índice real del enemigo en la lita
        List<Combatiente> todosEnemigos = modelo.getEnemigos();
        int indiceReal = -1;
        for (int i = 0; i < todosEnemigos.size(); i ++) {
            if (todosEnemigos.get(i) == enemigosVivos.get(objetivo)) {
                indiceReal = i;
                break;
            }
        }

        if (indiceReal != -1) {
            String nombreEnemigo = enemigosVivos.get(objetivo).getNombre();
            modelo.ejecutarTurnoJugador(2, indiceReal, -1);
            vista.mostrarResultadoAccion("Usas " + modelo.getJugador().getDescripcionHabilidad() + " en contra de " + nombreEnemigo + "!");
        }
    }

    //Ejecuto el uso de un item 
    private void ejecutarUsoItem() {
        List<Item> inventarioDisponible = modelo.getInventarioDisponible();

        if (inventarioDisponible.isEmpty()) {
            vista.mostrarResultadoAccion("No tienes items disponibles para usar.");
            return;
        }

        vista.mostrarInventario(inventarioDisponible);
        int itemIndex = leerEntero(1, inventarioDisponible.size()) - 1;

        //Encuentro el indice del item en el inventario
        List<Item> inventarioCompleto = modelo.getInventario();
        int indiceReal = -1;
        Item itemSeleccionado = inventarioDisponible.get(itemIndex);
        
        for (int i = 0; i < inventarioCompleto.size(); i++) {
            if (inventarioCompleto.get(i) == itemSeleccionado) {
                indiceReal = i;
                break;
            }
        }
        
        if (indiceReal != -1) {
            String nombreItem = itemSeleccionado.getNombre();
            modelo.ejecutarTurnoJugador(3, -1, indiceReal);
            
            if (itemSeleccionado instanceof Bomba) {
                vista.mostrarResultadoAccion("¡Usas " + nombreItem + "! Todos los enemigos reciben daño!");
            } else {
                vista.mostrarResultadoAccion("Usas " + nombreItem + ".");
            }
        }
    }

    //Leo un entero dentro del rango
    private int leerEntero(int min, int max) {
        int numero = -1;
        boolean entradaValida = false;

        do {
            try {
                if (scanner.hasNextInt()) {
                    numero = scanner.nextInt();
                    scanner.nextLine();

                    if (numero >= min && numero <= max) {
                        entradaValida = true;
                    } else {
                        vista.mostrarEntradaInvalida();
                    }
                } else {
                    scanner.nextLine();
                    vista.mostrarEntradaInvalida();
                }
            } catch (Exception e) {
                scanner.nextLine();
                vista.mostrarEntradaInvalida();
            }
        } while (!entradaValida);

        return numero;
    }
}




