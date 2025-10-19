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

// Exercício 12 - Conferência de paletes até digitar -1 (WMS)
// WMS = Warehouse Management System (Sistema de Gerenciamento de Armazém)
import java.util.Scanner;
public class Exercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int codigo;
        int cont = 0;
        do {
            System.out.print("Digite número do palete (-1 para encerrar): ");
            codigo = sc.nextInt();
            if (codigo != -1) cont++;
        } while (codigo != -1);
        System.out.println("Paletes conferidos: " + cont);
        sc.close();
    }
}
