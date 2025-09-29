//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase que representa un guerrero en el juego
public class Guerrero extends Combatiente {
    
    public Guerrero(String nombre, boolean esJugador) {
        super(nombre, 100, 25, esJugador); // Bastante vida, bastante ataque
    }
    
    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        // Golpe devastador: doble daño
        if (objetivo != null && this.estaVivo()) {
            int danioEspecial = this.poderAtaque * 2;
            objetivo.recibirDanio(danioEspecial);
        }
    }
    
    @Override
    public String getDescripcionHabilidad() {
        return "Golpe Devastador (doble daño)";
    }
}