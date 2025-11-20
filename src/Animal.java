import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Animal {

    public static void main(String[] args) {
        //Creamos un array de animales con los objetos de las dos subclases
        Animal [] animales={
                new Perro(),
                new Gato(),

        };
        //Con este bucle invocaremos el metodo sobrescribiendo el metodo hacerSonido()
        for (Animal a : animales) {
            a.hacerSonido();

        }
        }
        public void hacerSonido(){
            System.out.println("Sonido generico");

        }
    }
