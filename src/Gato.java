public class Gato extends Animal {
    //hacemos un override para sustituir lo que pone en hacer sonido por lo que hace el gato
    @Override
    public void hacerSonido() {
        System.out.println("El gato hace miau!");
    }
}
