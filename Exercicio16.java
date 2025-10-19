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

// Exercício 16 - Ler 10 amostras (A/R), repetir leitura se inválido
import java.util.Scanner;
public class Exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int aprov = 0, repro = 0;
        int i = 0;
        do {
            System.out.print("Digite resultado da amostra " + (i+1) + " (A/R): ");
            String r = sc.nextLine().trim().toUpperCase();
            if (r.equals("A")) { aprov++; i++; }
            else if (r.equals("R")) { repro++; i++; }
            else System.out.println("Entrada inválida, digite A ou R.");
        } while (i < 10);
        System.out.println("A: " + aprov + " | R: " + repro);
        sc.close();
    }
}
