// Siglas e termos (Indústria 4.0) - explicações em português:
// CNC  = Controle Numérico Computadorizado (Computer Numerical Control)
// RFID = Identificação por Rádio Frequência (Radio Frequency Identification)
// MES  = Sistema de Execução da Manufatura (Manufacturing Execution System)
// AGV  = Veículo Guiado Automaticamente (Autonomous Guided Vehicle)
// WMS  = Sistema de Gerenciamento de Armazém (Warehouse Management System)
// OEE  = Eficiência Geral do Equipamento (Overall Equipment Effectiveness)
// AS/RS = Sistema de Armazenamento/Recuperação Automatizado (Automated Storage and Retrieval System)
// RMS  = Root Mean Square (usado em medições de vibração)
// Takt Time = Ritmo de produção necessário para atender demanda (tempo alvo por peça)
// ============================================================================

// Exercício 14 - Contagem de códigos de defeito (ex: D01, D02, D03) até FIM
import java.util.Scanner;
import java.util.HashMap;
public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String codigo;
        HashMap<String, Integer> map = new HashMap<>();
        do {
            System.out.print("Digite código de defeito (ou FIM): ");
            codigo = sc.nextLine().trim().toUpperCase();
            if (!codigo.equals("FIM")) map.put(codigo, map.getOrDefault(codigo, 0) + 1);
        } while (!codigo.equals("FIM"));
        for (String chave : map.keySet()) System.out.println(chave + ": " + map.get(chave));
        sc.close();
    }
}
