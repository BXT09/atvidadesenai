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

// Exercício 20 - Inventário cíclico cobrindo todas as prateleiras informadas (AS/RS)
// AS/RS = Automated Storage and Retrieval System (Sistema de Armazenamento/Recuperação Automatizado)
import java.util.Scanner;
public class Exercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite quantidade de prateleiras a conferir: ");
        int total = sc.nextInt();
        int conf = 0;
        do {
            System.out.print("Digite prateleira conferida (ou 0 se nenhuma nesta iteração): ");
            int p = sc.nextInt();
            if (p != 0) conf++;
            System.out.println("Conferidas até agora: " + conf + " / " + total);
        } while (conf < total);
        System.out.println("Inventário concluído");
        sc.close();
    }
}
