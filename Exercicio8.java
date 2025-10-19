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

// Exercício 8 - AGV entrega caixas até atingir 50 caixas
// AGV = Veículo Guiado Automaticamente (Autonomous Guided Vehicle)
import java.util.Scanner;
public class Exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        int viagens = 0;
        do {
            System.out.print("Digite quantidade de caixas na viagem: ");
            int caixas = sc.nextInt();
            total += caixas;
            viagens++;
        } while (total < 50);
        System.out.println("Viagens: " + viagens + " | Caixas: " + total);
        sc.close();
    }
}
