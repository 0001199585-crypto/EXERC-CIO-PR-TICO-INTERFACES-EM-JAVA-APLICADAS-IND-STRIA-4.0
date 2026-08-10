package Industria_Interface4_0;

public class CLP extends DispositivoIoT implements Contratos_de_Comportamentos, ConectavelIoT {
    public CLP(String codigo, String nome) {
        super(codigo, nome);
    }

    @Override
    public String status() {
        return "CLP " + nome + " [" + codigo + "] executando lógica.";
    }

    @Override
    public String coletarDado() {
        return "Sinais processados.";
    }

    @Override
    public void agendarManutencao() {
        System.out.println("-> Manutenção do CLP agendada.");
    }

    @Override
    public void registrarFalha(String descricao) {
        System.out.println("-> Alerta no CLP: " + descricao);
    }

    @Override
    public void diagnosticar() {
        System.out.println("-> Diagnóstico do CLP: Memória OK.");
    }

    @Override
    public void enviarDadosNuvem() {
        System.out.println("-> CLP fazendo backup de logs na nuvem.");
    }

    @Override
    public void receberComando(String comando) {
        System.out.println("-> CLP executando parada: " + comando);
    }
}
