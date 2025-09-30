import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        int pasos = 0;
        int personas = 0;

        Scanner araña = new Scanner(System.in);

        System.out.println("Ingrese el nombre de tu araña: ");

        String nombre = araña.next();

        System.out.println("La araña " + nombre + " ha entrado a una clase, ¿qué hará ahora?");

        Scanner op1 = new Scanner(System.in);

        System.out.println("a)Caminar por el techo \nb)Esperar en la puerta \nc)Entrar en una chaqueta");

        char opcion1 = op1.nextLine().charAt(0);


        if (opcion1 == 'a') {
            pasos = pasos + 30;
            personas = personas + 4;
            Scanner op2 = new Scanner(System.in);
            System.out.println("Has caminado un poco por el techo y estas en el medio de la clase, ¿Qúe haces? \n a)Salir por la ventana\n b)Saltarle a alguien en la cabeza\n c)Tejer una telaraña");
            char opcion2 = op2.nextLine().charAt(0);
            if (opcion2 == 'a') {
                pasos = pasos + 20;
                personas = personas + 2;
                System.out.println("FIN DEL JUEGO \nSaliste por la ventana");
            }
            if (opcion2 == 'b') {
                pasos = pasos + 20;
                personas = personas + 2;
                System.out.println("FIN DEL JUEGO \n Le saltaste a alguien en la cabeza y se asustó, te lanzó al suelo y te aplastó");
            }
            if (opcion2 == 'c') {
                pasos = pasos + 20;
                personas = personas + 2;
                System.out.println("FIN DEL JUEGO \nS Tejiste una telaraña y te quedaste a vivir ahí");
            }
        }

        if (opcion1 == 'b') {
            pasos = pasos + 0;
            personas = personas + 3;
            Scanner opB = new Scanner(System.in);
            System.out.println("Te quedaste en el techo esperando, ¿Qué haces? \n a)Seguir esperando\n b)Irte \n c)Tejer una telaraña en la puerta");
            char opcionB = opB.nextLine().charAt(0);
            if (opcionB == 'a') {
                pasos = pasos + 0;
                personas = personas + 0;
                System.out.println("FIN DEL JUEGO \n Te quedaste esperando a...algo");
            }
            if (opcionB == 'b') {
                pasos = pasos + 50;
                personas = personas + 6;
                System.out.println("FIN DEL JUEGO \n Te fuiste fuera del edificio y volviste al monte");
            }
            if (opcionB == 'c') {
                pasos = pasos + 5;
                personas = personas + 2;
                System.out.println("FIN DEL JUEGO \nS Tejiste una telaraña pero al salir de clase te vieron y te la quitaron");
            }

        }
        if (opcion1 == 'c') {
            pasos = pasos + 30;
            personas = personas + 0;
            Scanner opC = new Scanner(System.in);
            System.out.println("Entraste en la chaqueta del profesor, ¿Qué haces? \n a)Robar la chaqueta\n b)Seguir esperando \n c)Robar su cartera");
            char opcionC = opC.nextLine().charAt(0);
            if (opcionC == 'a') {
                pasos = pasos + 30;
                personas = personas + 0;
                System.out.println("FIN DEL JUEGO \n Robaste su chaqueta sin que nadie se diese cuenta");
            }
            if (opcionC == 'b') {
                pasos = pasos + 50;
                personas = personas + 6;
                System.out.println("FIN DEL JUEGO \n Te quedaste esperando y te llevó a otra clase, ahí te vieron y te aplastaron");
            }
            if (opcionC == 'c') {
                pasos = pasos + 5;
                personas = personas + 2;
                System.out.println("FIN DEL JUEGO \n Robaste la cartera del profesor con la que pudiste comprar 4 pares de zapatos");
            }
        }
        System.out.println("Tus estadísticas finales son: \n" + pasos + " pasos recorridos \n" + personas + " personas asustadas");
    }
}




