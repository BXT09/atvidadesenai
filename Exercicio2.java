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

// Exercício 2 - Soma produção até atingir meta (ex: meta 120 peças) - CNC citado
import java.util.Scanner;
public class Exercicio2 {
    public static void main(String[] args) {
        // CNC = Controle Numérico Computadorizado
        Scanner sc = new Scanner(System.in);
        int meta = 120;
        int soma = 0;
        int ciclos = 0;
        do {
            System.out.print("Digite peças produzidas neste ciclo: ");
            int produzidas = sc.nextInt();
            soma += produzidas;
            ciclos++;
        } while (soma < meta);
        System.out.println("Ciclos: " + ciclos + " | Total: " + soma);
        sc.close();
    }
}
