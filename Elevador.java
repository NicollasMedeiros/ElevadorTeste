public class Elevador {
    private int andarAtual = 0;
    private int totalAndares;
    private int capacidade;
    private int pessoasPresentes = 0;
    private boolean portaAberta = false; // Começa fechada por segurança

    public Elevador(int capacidade, int totalAndares) {
        this.capacidade = capacidade;
        this.totalAndares = totalAndares;
    }

    // Novos métodos de controle da porta
    public void abrirPorta() {
        this.portaAberta = true;
        System.out.println("Portas abrindo...");
    }

    public void fecharPorta() {
        this.portaAberta = false;
        System.out.println("Portas fechando...");
    }

    public void subir() {
        if (portaAberta) {
            System.out.println("ERRO: Não é possível subir com a porta aberta!");
            return;
        }
        if (andarAtual < totalAndares) {
            andarAtual++;
            System.out.println("Subindo... Andar atual: " + andarAtual);
        } else {
            System.out.println("Já está no último andar!");
        }
    }

    public void descer() {
        if (portaAberta) {
            System.out.println("ERRO: Não é possível descer com a porta aberta!");
            return;
        }
        if (andarAtual > 0) {
            andarAtual--;
            System.out.println("Descendo... Andar atual: " + andarAtual);
        } else {
            System.out.println("Já está no térreo!");
        }
    }

    // Métodos de entrar/sair só devem funcionar com porta aberta
    public void entrar() {
        if (!portaAberta) {
            System.out.println("ERRO: A porta está fechada! Abra a porta primeiro.");
            return;
        }
        if (pessoasPresentes < capacidade) {
            pessoasPresentes++;
            System.out.println("Pessoa entrou. Total: " + pessoasPresentes);
        } else {
            System.out.println("Elevador lotado!");
        }
    }

    public void sair() {
        if (!portaAberta) {
            System.out.println("ERRO: A porta está fechada! Abra a porta primeiro.");
            return;
        }
        if (pessoasPresentes > 0) {
            pessoasPresentes--;
            System.out.println("Pessoa saiu. Total: " + pessoasPresentes);
        }
    }

    // Getters
    public int getAndarAtual() { return andarAtual; }
    public int getPessoasPresentes() { return pessoasPresentes; }
    public String getStatusPorta() { return portaAberta ? "ABERTA" : "FECHADA"; }
}