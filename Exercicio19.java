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

// Exercício 19 - Informe falhas e peças por ciclo até taxa de falhas <= 2%
import java.util.Scanner;
public class Exercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalPecas = 0, totalFalhas = 0;
        double taxa = 100.0;
        do {
            System.out.print("Digite peças inspecionadas neste ciclo: ");
            int pecas = sc.nextInt();
            System.out.print("Digite número de falhas neste ciclo: ");
            int falhas = sc.nextInt();
            totalPecas += pecas;
            totalFalhas += falhas;
            taxa = (totalFalhas * 100.0) / totalPecas;
            System.out.printf("Taxa atual: %.2f%%%n", taxa);
        } while (taxa > 2.0);
        System.out.printf("Taxa final: %.2f%%%n", taxa);
        sc.close();
    }
}
