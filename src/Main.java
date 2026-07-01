import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    private static  reserva [] reservas = new reserva[10];
    private static  int contador = 0;
    private static  Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menuPrincipal();
    }



    public static void  menuPrincipal(){
        int menu ;
        boolean continuar = true;
        while(continuar){
        System.out.println("Seja bem vindo ao menu principal");

        System.out.println("Escolha 1 para Nova reserva");
        System.out.println("Escolha 2 para Lista de reserva");
        System.out.println("Escolha 3 para Buscar reserva por nome do hóspede");
        System.out.println("Escolha 4 para Ordernar reservas por número de dias (decrescente)");
        System.out.println("Escolha 5 para Sair");
        System.out.println("Escolha uma das opções");
             menu = scanner.nextInt();
             scanner.nextLine();

        switch (menu){
            case 1:
               cadastraReserva();
               break;
            case 2:
                listaReservas();
                break;
            case 3:
                buscarPorNome();
                break;
            case 4:
                ordernarPorDias();
                break;
            case 5:
                System.out.println("Saindo...");
                continuar = false;
                break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastraReserva(){
        if (contador == reservas.length){
            System.out.println("Capacidade máxima de reservas!");
            return;
        }
        reserva novaReserva = criarReserva.iniciar(scanner);
        reservas[contador] = novaReserva;
        contador++;
        System.out.println("Reserva cadastrada com sucesso!");
    }
    private static void cadastraReservas(){
        if (contador == reservas.length){
            System.out.println("Capacidade maxima de reservas!");
            return;
        }
        reserva novaReserva = criarReserva.iniciar(scanner);
        if (reservas == null){
            return;
        }
        reservas[contador] = novaReserva;
        contador++;
        System.out.println("Reserva cadastrada com sucesso!");
    }
    private static void listaReservas(){
        if (contador == 0){
            System.out.println("Nenhuma reserva encontrada!");
            return;
        }
        for (int i =0; i< contador; i++){
            System.out.println((i + 1) + ". " +  reservas[i]);
        }
    }
    private static void buscarPorNome(){
        if (contador == 0){
            System.out.println("Nenhuma reserva encontrada!");
            return;
        }
        System.out.println("Digite o nome do hóspede: ");
        String termoBuscar = scanner.nextLine().toLowerCase();

        boolean encontrou = false;

        for (int i =0; i< contador; i++){
            String nomeAtual = reservas[i].getnomeDoHospede().toLowerCase();
            if (nomeAtual.contains(termoBuscar)){
                System.out.println(reservas[i]);
                encontrou = true;
            }
        }
        if (!encontrou){
            System.out.println("Nenhum hóspede encontrado com esse nome.");
        }
    }
    private static void ordernarPorDias(){
        if (contador == 0){
            System.out.println("Nenhuma reserva encontrada!");
            return;
        }
        for (int i =0; i< contador - 1; i++){
            for (int j =i+1; j< contador; j++){
                if (reservas[j].getdiasDaDiaria() < reservas[i].getdiasDaDiaria()){
                    reserva temp = reservas[j];
                    reservas[j] = reservas[j + 1];
                    reservas[j + 1] = temp;
                }
            }
        }
        System.out.println("Reservas ordenadas por número de dias (decrescente): ");
        listaReservas();
    }

}