import java.util.Random;
import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
         System.out.println("Desafio da adivinhacao!");

        int randomNumber = new Random().nextInt(100);
         Scanner scanner = new Scanner(System.in);
         int guess = 0;
         int tentativasrestantes = 5;

         while (guess != randomNumber && tentativasrestantes > 0) {
            System.out.print("Digite seu palpite (0-99): ");
            guess = scanner.nextInt();

            tentativasrestantes--;

            if (guess < randomNumber) {
                System.out.println("Muito baixo! Tente novamente.");
            } else if (guess > randomNumber) {
                System.out.println("Muito alto! Tente novamente.");
            } else {
                System.out.println("Parabéns! Você adivinhou o número.");
            }



            System.out.println("Número de tentativas restantes: " + tentativasrestantes);

            if (tentativasrestantes == 0) {
                System.out.println("Você excedeu o número máximo de tentativas.");
                break;
            }

        }
        scanner.close();
    }   

}
