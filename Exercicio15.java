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

// Exercício 15 - Ler medições até valor na faixa 4.0 a 20.0 mA
import java.util.Scanner;
public class Exercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double val;
        do {
            System.out.print("Digite medição (mA): ");
            val = sc.nextDouble();
        } while (val < 4.0 || val > 20.0);
        System.out.println("Calibração OK: " + val + " mA");
        sc.close();
    }
}
