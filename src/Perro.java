public class Perro extends Animal {
    //hacemos un override para sustituir lo que pone en hacer sonido por lo que hace el perro.
    @Override
    public void hacerSonido() {
        System.out.println("El perro hace guau!");
    }
}
