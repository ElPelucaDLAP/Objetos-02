public class Mamifero extends Animal{
private String tipoEsqueleto;
public Mamifero (String ruido, String nombre, String esqueleto){
    super(nombre,ruido);
    this.tipoEsqueleto = esqueleto;
}

    public String getTipoEsqueleto() {
        return tipoEsqueleto;
    }

    public void setTipoEsqueleto(String tipoEsqueleto) {
        this.tipoEsqueleto = tipoEsqueleto;
    }

    @Override
    public void hacerSonido() {
    int i = 0;
    while (i<=4){
        super.hacerSonido();
        i++;
    }
    }
}
