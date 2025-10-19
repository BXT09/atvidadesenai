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

// Exercício 6 - Leitura de resultados 'A' ou 'R' até 'FIM'
import java.util.Scanner;
public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String entrada;
        int aprovadas = 0, reprovadas = 0;
        do {
            System.out.print("Digite resultado (A=aprovada, R=reprovada, FIM=para encerrar): ");
            entrada = sc.nextLine().trim().toUpperCase();
            if (entrada.equals("A")) aprovadas++;
            else if (entrada.equals("R")) reprovadas++;
        } while (!entrada.equals("FIM"));
        System.out.println("Aprovadas: " + aprovadas + " | Reprovadas: " + reprovadas);
        sc.close();
    }
}
