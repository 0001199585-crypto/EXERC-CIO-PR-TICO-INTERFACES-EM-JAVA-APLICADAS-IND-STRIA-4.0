package Industria_Interface4_0;
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        // Criando os equipamentos
        Robo robo = new Robo("R-001", "Kuka KR1000");
        EsteiraTransportadora esteira = new EsteiraTransportadora("ET-200", "Correia");
        SensorTemperatura sensor = new SensorTemperatura("ST-050", "PT100");
        CLP clp = new CLP("C-099", "Siemens S7");

        System.out.println("=== 1. STATUS GERAL DA FÁBRICA ===");
        List<Equipamento> equipamentos = new ArrayList<>();
        equipamentos.add(robo);
        equipamentos.add(esteira);
        equipamentos.add(sensor);
        equipamentos.add(clp);

        for (Equipamento eq : equipamentos) {
            System.out.println(eq.status());
        }

        System.out.println("\n=== 2. ROTINA DE MANUTENÇÃO (Apenas Manuteníveis) ===");
        List<Contratos_de_Comportamentos> manuteniveis = new ArrayList<>();
        manuteniveis.add(robo);
        manuteniveis.add(esteira);
        manuteniveis.add(clp);

        for (Contratos_de_Comportamentos m : manuteniveis) {
            m.diagnosticar();
            m.agendarManutencao();
        }

        System.out.println("\n=== 3. TRANSMISSÃO IoT (Apenas Conectáveis) ===");
        List<ConectavelIoT> conectados = new ArrayList<>();
        conectados.add(robo);
        conectados.add(sensor);
        conectados.add(clp);

        for (ConectavelIoT iot : conectados) {
            iot.enviarDadosNuvem();
        }
    }
}