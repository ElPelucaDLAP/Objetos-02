public class Animal {
    protected String nombreCientifico;
    protected String ruidoAnimal;
    public Animal (){
    }
    public Animal (String nombreCientifico,String ruido){
        this.nombreCientifico=nombreCientifico;
        this.ruidoAnimal=ruido;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }
    public String getRuidoAnimal(){
        return ruidoAnimal;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }
    public void setRuidoAnimal (String ruido){
        this.ruidoAnimal = ruido;
    }
    public void hacerSonido (){
        System.out.println(ruidoAnimal);
    }
}
