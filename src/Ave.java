public class Ave extends Animal{
    private int cantidadPlumas;
    public Ave (String nombre, String ruido, int plumas){
    super(nombre, ruido);
    this.cantidadPlumas = plumas;
    }
    public int getCantidadPlumas() {
        return cantidadPlumas;
    }

    public void setCantidadPlumas(int cantidadPlumas) {
        this.cantidadPlumas = cantidadPlumas;
    }

    @Override
    public void hacerSonido() {
        int i = 0;
        while (i<=2){
            super.hacerSonido();
            i++;
        }
    }
}
