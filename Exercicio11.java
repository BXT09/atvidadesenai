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

// Exercício 11 - Ler umidade (%) até valor no intervalo [30,55]
import java.util.Scanner;
public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int um;
        do {
            System.out.print("Digite umidade (%): ");
            um = sc.nextInt();
        } while (um < 30 || um > 55);
        System.out.println("Umidade aceita: " + um + "%");
        sc.close();
    }
}
