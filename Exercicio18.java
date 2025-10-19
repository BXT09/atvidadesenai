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

// Exercício 18 - Recebe tempos por estação, calcula média até média <= takt
// Takt Time = tempo alvo por peça para atender demanda
import java.util.Scanner;
import java.util.ArrayList;
public class Exercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite Takt (segundos): ");
        double takt = sc.nextDouble();
        ArrayList<Double> tempos = new ArrayList<>();
        double soma = 0;
        double media = Double.MAX_VALUE;
        do {
            System.out.print("Digite tempo da estação (s): ");
            double t = sc.nextDouble();
            tempos.add(t);
            soma += t;
            media = soma / tempos.size();
            System.out.println("Média atual: " + media);
        } while (media > takt);
        System.out.println("Média final: " + media + " | Estações: " + tempos.size());
        sc.close();
    }
}
