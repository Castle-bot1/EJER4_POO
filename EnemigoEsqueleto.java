//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase que representa un enemigo esqueleto

public class EnemigoEsqueleto extends Combatiente {
    private boolean esJefe;
    
    public EnemigoEsqueleto(String nombre, boolean esJefe) {
        super(nombre, esJefe ? 100 : 45, esJefe ? 28 : 15, false);
        this.esJefe = esJefe;
    }
    
    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        // Drenar vida: se cura mientras hace daño
        if (objetivo != null && this.estaVivo()) {
            int danio = esJefe ? 20 : 12;
            objetivo.recibirDanio(danio);
            // Se cura la mitad del daño causado
            this.setPuntosVida(this.puntosVida + (danio / 2));
        }
    }
    
    @Override
    public String getDescripcionHabilidad() {
        return esJefe ? "Drenar Alma (20 daño + cura 10)" : "Drenar Vida (12 daño + cura 6)";
    }
    
    public boolean esJefe() {
        return esJefe;
    }
}
