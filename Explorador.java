//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase que representa un explorador en el juego
public class Explorador extends Combatiente {
    
    public Explorador(String nombre, boolean esJugador) {
        super(nombre, 80, 20, esJugador); // Vida normal, ataque normal
    }
    
    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        // Ataque certero: ignora defensa y hace daño fijo alto
        if (objetivo != null && this.estaVivo()) {
            int danioEspecial = 30; // Daño fijo alto
            objetivo.recibirDanio(danioEspecial);
        }
    }
    
    @Override
    public String getDescripcionHabilidad() {
        return "Ataque Certero (30 de daño fijo)";
    }
}