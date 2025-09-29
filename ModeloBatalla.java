//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase que modela la lógica de la batalla

import java.util.*;

public class ModeloBatalla {
    private Combatiente jugador;
    private List<Combatiente> enemigos;
    private List<Item> inventario;
    private int turnoActual;
    private boolean batallaTerminada;
    private boolean jugadorGano;
    
    public ModeloBatalla() {
        this.enemigos = new ArrayList<>();
        this.inventario = new ArrayList<>();
        this.turnoActual = 0;
        this.batallaTerminada = false;
        this.jugadorGano = false;
        inicializarInventario();
    }
    
    private void inicializarInventario() {
        inventario.add(new PocionCuracion(3));
        inventario.add(new Bomba(2));
    }
    
    public void establecerJugador(Combatiente jugador) {
        this.jugador = jugador;
    }
    
    public void agregarEnemigo(Combatiente enemigo) {
        if (enemigos.size() < 3) { // Máximo 3 enemigos
            enemigos.add(enemigo);
        }
    }
    
    public void iniciarBatalla() {
        turnoActual = 0;
        batallaTerminada = false;
        jugadorGano = false;
    }
    
    public void ejecutarTurnoJugador(int accion, int objetivo, int itemIndex) {
        if (batallaTerminada || !jugador.estaVivo()) return;
        
        switch (accion) {
            case 1: // Atacar
                if (objetivo >= 0 && objetivo < enemigos.size()) {
                    Combatiente enemigoObjetivo = enemigos.get(objetivo);
                    if (enemigoObjetivo.estaVivo()) {
                        jugador.atacar(enemigoObjetivo);
                    }
                }
                break;
                
            case 2: // Habilidad especial
                if (objetivo >= 0 && objetivo < enemigos.size()) {
                    Combatiente enemigoObjetivo = enemigos.get(objetivo);
                    if (enemigoObjetivo.estaVivo()) {
                        jugador.habilidadEspecial(enemigoObjetivo);
                    }
                }
                break;
                
            case 3: // Usar item
                if (itemIndex >= 0 && itemIndex < inventario.size()) {
                    Item item = inventario.get(itemIndex);
                    if (item.tieneUsos()) {
                        if (item instanceof Bomba) {
                            ((Bomba) item).usarContraEnemigos(enemigos);
                        } else if (item instanceof PocionCuracion) {
                            item.usar(jugador);
                        }
                    }
                }
                break;
        }
        
        verificarEstadoBatalla();
        if (!batallaTerminada) {
            ejecutarTurnosEnemigos();
            turnoActual++;
        }
    }
    
    private void ejecutarTurnosEnemigos() {
        for (Combatiente enemigo : enemigos) {
            if (enemigo.estaVivo() && jugador.estaVivo()) {
                Random random = new Random();
                if (random.nextDouble() < 0.7) {
                    enemigo.atacar(jugador);
                } else {
                    enemigo.habilidadEspecial(jugador);
                }
            }
        }
        verificarEstadoBatalla();
    }
    
    public void pasarTurno() {
        if (!batallaTerminada) {
            ejecutarTurnosEnemigos();
            turnoActual++;
        }
    }
    
    private void verificarEstadoBatalla() {
        // Verifico si el jugador murió
        if (!jugador.estaVivo()) {
            batallaTerminada = true;
            jugadorGano = false;
            return;
        }
        
        // Verifico si todos los enemigos murieron
        boolean todosEnemigosmuertos = true;
        for (Combatiente enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                todosEnemigosmuertos = false;
                break;
            }
        }
        
        if (todosEnemigosmuertos) {
            batallaTerminada = true;
            jugadorGano = true;
        }
    }
    
    public Combatiente getJugador() {
        return jugador;
    }
    
    public List<Combatiente> getEnemigos() {
        return new ArrayList<>(enemigos);
    }
    
    public List<Combatiente> getEnemigosVivos() {
        List<Combatiente> vivos = new ArrayList<>();
        for (Combatiente enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                vivos.add(enemigo);
            }
        }
        return vivos;
    }
    
    public List<Item> getInventario() {
        return new ArrayList<>(inventario);
    }
    
    public List<Item> getInventarioDisponible() {
        List<Item> disponibles = new ArrayList<>();
        for (Item item : inventario) {
            if (item.tieneUsos()) {
                disponibles.add(item);
            }
        }
        return disponibles;
    }
    
    public int getTurnoActual() {
        return turnoActual;
    }
    
    public boolean isBatallaTerminada() {
        return batallaTerminada;
    }
    
    public boolean jugadorGano() {
        return jugadorGano;
    }
    
    public String getEstadoBatalla() {
        if (batallaTerminada) {
            return jugadorGano ? "¡Victoria!" : "Derrota...";
        }
        return "Batalla en curso - Turno: " + turnoActual;
    }
}