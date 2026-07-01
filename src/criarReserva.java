import java.util.Scanner;
public class criarReserva {

    public static reserva iniciar(Scanner scanner) {



        System.out.println("SEJA BEM-VINDO AO CADASTRO DE RESERVA");

        System.out.print("Nome do hóspede: ");
        String nomeDoHospede = scanner.nextLine();

        System.out.print("Tipo do quarto: ");
        String tipoDoQuarto = scanner.nextLine();

        System.out.print("Número de dias: ");
        int diasDaDiaria = scanner.nextInt();

        System.out.print("Valor da diária: ");
        double valorDaDiaria = scanner.nextDouble();
        scanner.nextLine();

        try {
            return new reserva (nomeDoHospede, tipoDoQuarto, diasDaDiaria, valorDaDiaria);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar Reserva" + e.getMessage());
            return null;
        }

    }

}

