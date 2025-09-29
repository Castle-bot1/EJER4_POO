//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase que representa una poción de curación en el juego
public class PocionCuracion extends Item {
    private int puntosCuracion;
    
    public PocionCuracion(int cantidad) {
        super("Poción de Curación", "Restaura 40 puntos de vida", cantidad);
        this.puntosCuracion = 40;
    }
    
    @Override
    public void usar(Combatiente objetivo) {
        if (this.tieneUsos() && objetivo != null && objetivo.estaVivo()) {
            int vidaActual = objetivo.getPuntosVida();
            objetivo.setPuntosVida(vidaActual + puntosCuracion);
            this.consumir();
        }
    }
    
    public int getPuntosCuracion() {
        return puntosCuracion;
    }
}