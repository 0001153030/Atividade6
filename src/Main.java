package src;

public class Main {
    public static void main(String[] args) {
        Funcionario[] funcionarios = new Funcionario[5];

        funcionarios[0] = new Desenvolvedor("Ana Silva", 5000.0, 3);
        funcionarios[1] = new Desenvolvedor("Carlos Santos", 4500.0, 5);
        funcionarios[2] = new Gerente("Maria Oliveira", 8000.0, 3000.0);
        funcionarios[3] = new Desenvolvedor("João Costa", 5500.0, 2);
        funcionarios[4] = new Gerente("Pedro Souza", 9000.0, 4500.0);

        System.out.println("===== FOLHA DE PAGAMENTO =====\n");

        for (Funcionario func : funcionarios) {
            System.out.println("Nome: " + func.getNome());
            System.out.println("Tipo: " + func.getClass().getSimpleName());
            System.out.println("Salário Base: R$ " + String.format("%.2f", func.getSalarioBase()));
            System.out.println("Salário Final: R$ " + String.format("%.2f", func.calcularSalario()));
            System.out.println("--------------------------------\n");
        }

        double folhaTotal = 0;
        for (Funcionario func : funcionarios) {
            folhaTotal += func.calcularSalario();
        }

        System.out.println("TOTAL DA FOLHA: R$ " + String.format("%.2f", folhaTotal));
    }
}
