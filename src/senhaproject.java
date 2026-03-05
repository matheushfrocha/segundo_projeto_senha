import java.util.Scanner;

public class senhaproject {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("defina uma senha");
        int digita = leitura.nextInt();
        System.out.println("digite novamente");
        if (digita == leitura.nextInt())
        {
            System.out.println("senha correta");
        } else if (digita == 9999) {
            System.out.println("bem vindo bunbun guloso");
        } else {
            System.out.println("erro");
        }
    }
}
