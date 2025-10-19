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

// Exercício 7 - Soma consumo por turno até entrada 0
import java.util.Scanner;
public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double consumo, soma = 0;
        int turnos = 0;
        do {
            System.out.print("Digite consumo do turno (kWh) - digite 0 para encerrar: ");
            consumo = sc.nextDouble();
            if (consumo > 0) { soma += consumo; turnos++; }
        } while (consumo != 0);
        double media = (turnos > 0) ? soma / turnos : 0;
        System.out.println("Total: " + soma + " | Média: " + media);
        sc.close();
    }
}
