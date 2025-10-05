public class Main {
    public static void main(String[] args) {
        //Crea una clase animal con el método hacerSonido(). Luego crear dos animales que
        // hereden de la clase anterior y modificar el método creado.
        Ave Gorrion = new Ave("12","pio",48);
        Mamifero mono = new Mamifero("huhu","11","12-");
        Gorrion.hacerSonido();
        mono.hacerSonido();
    }
}