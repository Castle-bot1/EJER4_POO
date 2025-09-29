//Creador Diego Castillo
//Fecha de Creación: 28/09/2025
//Última Modificación: 28/09/2025
//Clase para representar un enemigo Orc
public class EnemigoOrc extends Combatiente {
    private boolean esJefe;
    
    public EnemigoOrc(String nombre, boolean esJefe) {
        super(nombre, esJefe ? 120 : 60, esJefe ? 30 : 18, false);
        this.esJefe = esJefe;
    }
    
    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        // Rugido intimidante: reduce el ataque del oponente
        if (objetivo != null && this.estaVivo()) {
            int reduccion = esJefe ? 8 : 5;
            int nuevoAtaque = Math.max(1, objetivo.getPoderAtaque() - reduccion);
            objetivo.setPoderAtaque(nuevoAtaque);
        }
    }
    
    @Override
    public String getDescripcionHabilidad() {
        return esJefe ? "Rugido Terrorífico (reduce ataque -8)" : "Rugido Intimidante (reduce ataque -5)";
    }
    
    public boolean esJefe() {
        return esJefe;
    }
}