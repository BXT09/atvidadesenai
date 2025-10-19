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

// Exercício 10 - Cálculo de disponibilidade simplificado (OEE)
// OEE = Overall Equipment Effectiveness (Eficiência Geral do Equipamento)
import java.util.Scanner;
public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double ciclos, paradas;
        char opc;
        double totalCiclos = 0, totalParadas = 0;
        do {
            System.out.print("Digite ciclos válidos (>0): ");
            ciclos = sc.nextDouble();
            System.out.print("Digite paradas (>=0): ");
            paradas = sc.nextDouble();
            totalCiclos += ciclos;
            totalParadas += paradas;
            System.out.print("Deseja inserir mais? (S/N): ");
            opc = sc.next().trim().toUpperCase().charAt(0);
        } while (opc == 'S');
        double disponibilidade = (totalCiclos) / (totalCiclos + totalParadas);
        System.out.printf("Disponibilidade: %.2f%n", disponibilidade);
        sc.close();
    }
}
