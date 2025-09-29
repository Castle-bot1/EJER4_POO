//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase que representa una bomba en el juego
import java.util.List;

public class Bomba extends Item {
    private int danio;
    
    public Bomba(int cantidad) {
        super("Bomba", "Causa 35 de daño a todos los enemigos", cantidad);
        this.danio = 35;
    }
    
    @Override
    public void usar(Combatiente objetivo) {
        // Este método se mantiene por compatibilidad, pero la bomba debería usarse con el método especial
        if (this.tieneUsos() && objetivo != null && objetivo.estaVivo()) {
            objetivo.recibirDanio(danio);
            this.consumir();
        }
    }
    
    // Método especial para usar contra múltiples enemigos
    public void usarContraEnemigos(List<Combatiente> enemigos) {
        if (this.tieneUsos() && enemigos != null) {
            for (Combatiente enemigo : enemigos) {
                if (enemigo.estaVivo() && !enemigo.esJugador()) {
                    enemigo.recibirDanio(danio);
                }
            }
            this.consumir();
        }
    }
    
    public int getDanio() {
        return danio;
    }
}
