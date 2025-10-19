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

// Exercício 13 - Mistura por no mínimo 10 minutos, depois confirmação para encerrar
import java.util.Scanner;
public class Exercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minutos = 0;
        char confirma = 'N';
        do {
            System.out.print("Digite minutos de mistura acumulados: ");
            minutos = sc.nextInt();
            if (minutos >= 10) {
                System.out.print("Deseja encerrar? (S/N): ");
                confirma = sc.next().trim().toUpperCase().charAt(0);
            } else System.out.println("Ainda faltam minutos mínimos de mistura.");
        } while (minutos < 10 || confirma != 'S');
        System.out.println("Mistura encerrada aos " + minutos + " minutos");
        sc.close();
    }
}
