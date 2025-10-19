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

// Exercício 5 - Soma pesos até atingir limite (500 g) - Impressão 3D
import java.util.Scanner;
public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        double soma = 0;
        do {
            System.out.print("Digite o peso da peça (g): ");
            double peso = sc.nextDouble();
            soma += peso;
            count++;
        } while (soma < 500);
        System.out.println("Peças: " + count + " | Peso total: " + soma + " g");
        sc.close();
    }
}
