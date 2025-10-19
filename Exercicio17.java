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

// Exercício 17 - Ler níveis RMS até 3 leituras consecutivas abaixo de 2.5
// RMS = Root Mean Square, usado para medir vibração
import java.util.Scanner;
public class Exercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int consecutivos = 0;
        int total = 0;
        do {
            System.out.print("Digite nível RMS de vibração: ");
            double v = sc.nextDouble();
            total++;
            if (v < 2.5) consecutivos++; else consecutivos = 0;
        } while (consecutivos < 3);
        System.out.println("Leituras totais: " + total);
        sc.close();
    }
}
