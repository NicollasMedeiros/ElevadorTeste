import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Elevador meuElevador = new Elevador(5, 10);
        
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = -1;

            while (opcao != 0) {
                System.out.println("\n--- STATUS: Andar " + meuElevador.getAndarAtual() + 
                                   " | Pessoas: " + meuElevador.getPessoasPresentes() + 
                                   " | Porta: " + meuElevador.getStatusPorta() + " ---");
                
                System.out.println("1. Abrir Porta | 2. Fechar Porta");
                System.out.println("3. Subir       | 4. Descer");
                System.out.println("5. Entrar      | 6. Sair");
                System.out.println("0. Sair do Programa");
                System.out.print("Escolha: ");

                if (scanner.hasNextInt()) {
                    opcao = scanner.nextInt();
                    switch (opcao) {
                        case 1 -> meuElevador.abrirPorta();
                        case 2 -> meuElevador.fecharPorta();
                        case 3 -> meuElevador.subir();
                        case 4 -> meuElevador.descer();
                        case 5 -> meuElevador.entrar();
                        case 6 -> meuElevador.sair();
                        case 0 -> System.out.println("Encerrando...");
                    }
                } else {
                    scanner.next();
                }
            }
        }
    }
}