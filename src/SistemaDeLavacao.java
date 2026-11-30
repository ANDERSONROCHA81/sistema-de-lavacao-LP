/*
 * Autores: Anderson Bezerra da Rocha
 *          Denise Pires de Souza
 *          Marcos Antônio Custódio
 * */

public class SistemaDeLavacao {
    //Declaração das variáveis

    static String[] nomesDosClientes;
    static String[] veiculosDosClientes;
    static String[] servicosEscolhidosPelosClientes;
    static String[] tiposDeVeiculos = {"Pequeno", "Médio", "Grande"};
    static String[] tiposDeServicos = {"Lavação externa", "Lavação externa + interna",
            "Lavação externa + interna + cera"};
    static int[][] valoresPorTipoDeVeiculoEServico =
            {{80, 100, 120}, {100, 120, 140}, {120, 140, 160}};
    static int veiculoEscolhido;
    static int servicoEscolhido;
    static double[] valorASerPago;
    static int[] quantidadeDeVeiculosPorTipo = {0, 0, 0};
    static int[] quantidadeDeServicosPorTipo = {0, 0, 0};
    static int qtdAtendimentos;
    static double valorTotalArrecadado = 0;

    public static void main(String[] args) {

        //Estrutura de repetição do-while para receber e validar a quantidade de atendimentos que serão processados

        do {
            qtdAtendimentos = Integer.parseInt(IO.readln("Quantos atendimentos serão processados? Informe uma quantidade maior que zero: "));
        } while (qtdAtendimentos <= 0);

        //Inicialização de variáveis vetores

        nomesDosClientes = new String[qtdAtendimentos];
        veiculosDosClientes = new String[qtdAtendimentos];
        servicosEscolhidosPelosClientes = new String[qtdAtendimentos];
        valorASerPago = new double[qtdAtendimentos];

        //Estrutura de repetição for para auxiliar na entrada dos dados dos usuários do sistema

        for (int i = 0; i < qtdAtendimentos; i++) {
            System.out.printf("Informe o nome do %dº cliente: ", i + 1);
            nomesDosClientes[i] = IO.readln();

            veiculoEscolhido = escolherTipoDeVeiculo(i);
            servicoEscolhido = escolherTipoDeServico(i);

            valorASerPago[i] = valoresPorTipoDeVeiculoEServico[veiculoEscolhido - 1][servicoEscolhido - 1];

            //Cálculo do valor total arrecadado de todos os atendimentos

            valorTotalArrecadado += valorASerPago[i];

            //Imprime na tela os dados de cada cliente, junto com os serviços utilizados por cada um

            System.out.printf("Cliente: %s%nTipo de veículo: %s%nServiço contratado: %s%nValor a ser pago: R$ %.2f%n%n",
                    nomesDosClientes[i], veiculosDosClientes[i], servicosEscolhidosPelosClientes[i], valorASerPago[i]);
        }

        System.out.println("##################################################\n");
        System.out.println("Relação geral dos clientes: nome, tipo, serviço e valor pago");
        for (int i = 0; i < nomesDosClientes.length; i++) {
            System.out.printf("Cliente: %s%nTipo de veículo: %s%nServiço contratado: %s%nValor a ser pago: R$ %.2f%n%n",
                    nomesDosClientes[i], veiculosDosClientes[i], servicosEscolhidosPelosClientes[i], valorASerPago[i]);
        }
        System.out.println("\n##################################################");

        //Imprime na tela os percentuais dos atendimentos

        imprimirPercentuais("Percentuais dos atendimentos pelo tipo do veículo: ", tiposDeVeiculos, quantidadeDeVeiculosPorTipo);
        imprimirPercentuais("Percentuais dos atendimentos pelo serviço: ", tiposDeServicos, quantidadeDeServicosPorTipo);

        //Imprime na tela o valor total arrecadado

        System.out.println("##################################################\n");
        System.out.printf("Valor total arrecadado: R$ %.2f%n", valorTotalArrecadado);
        System.out.println("\n##################################################");

        //Compara e imprime na tela quais os tipos de veículos e serviços foram os mais atendidos e utilizados

        imprimirOsMaisAtendidos("Tipo(s) de veículo(s) mais atendido(s): ", tiposDeVeiculos, quantidadeDeVeiculosPorTipo);
        imprimirOsMaisAtendidos("Tipo(s) de serviço(s) mais utilizado(s): ", tiposDeServicos, quantidadeDeServicosPorTipo);

        // Imprime relatório específico sobre determinado tipo de veículo

        int encontrado = 0;
        int tipoEscolhido;
        char escolhido = IO.readln("Deseja imprimir um relatório específico sobre determinado tipo de veículo? s/n ").charAt(0);
        if (escolhido == 's') {
            do {
                tipoEscolhido = Integer.parseInt(IO.readln("Escolha o tipo: 1, 2 ou 3: "));
                for (int i = 0; i < veiculosDosClientes.length; i++) {
                    if (veiculosDosClientes[i].equals(tiposDeVeiculos[tipoEscolhido - 1])) {
                        encontrado++;
                        System.out.printf("%nCliente: %s%nServiço contratado: %s%nValor pago: R$ %.2f%n",
                                nomesDosClientes[i], servicosEscolhidosPelosClientes[i], valorASerPago[i]);
                    }
                }
            } while (tipoEscolhido <= 0 || tipoEscolhido > 3);
            if (encontrado == 0) {
                System.out.println("Veículo não encontrado.");
            }
        } else {
            System.out.println("Obrigado e até logo!");
        }

    }

    public static void imprimirOsMaisAtendidos(String texto, String[] tipos, int[] quantidades) {
        String tipoComMaiorQuantidade = "";

        if (quantidades[0] > quantidades[1] && quantidades[0] > quantidades[2]) {
            tipoComMaiorQuantidade = tipos[0];
        } else if (quantidades[1] > quantidades[0] && quantidades[1] > quantidades[2]) {
            tipoComMaiorQuantidade = tipos[1];
        } else if (quantidades[2] > quantidades[0] && quantidades[2] > quantidades[1]) {
            tipoComMaiorQuantidade = tipos[2];
        } else if (quantidades[0] == quantidades[1] && quantidades[0] == quantidades[2]) {
            tipoComMaiorQuantidade = String.format("%s, %s e %s", tipos[0], tipos[1], tipos[2]);
        } else if (quantidades[0] == quantidades[1]) {
            tipoComMaiorQuantidade = String.format("%s e %s", tipos[0], tipos[1]);
        } else if (quantidades[0] == quantidades[2]) {
            tipoComMaiorQuantidade = String.format("%s e %s", tipos[0], tipos[2]);
        } else if (quantidades[1] == quantidades[2]) {
            tipoComMaiorQuantidade = String.format("%s e %s", tipos[1], tipos[2]);
        }
        System.out.println("##################################################\n");
        System.out.printf("%s%n%s%n", texto, tipoComMaiorQuantidade);
        System.out.println("\n##################################################");
    }

    public static int escolherTipoDeVeiculo(int indice) {
        //Estrutura de repetição do-while para receber e validar o tipo de veículo
        int escolha;
        do {
            System.out.println("Informe o tipo do veículo, escolhendo uma das opções abaixo: ");
            System.out.println("1 - Pequeno (populares)");
            System.out.println("2 - Médio (SUV e picape)");
            System.out.println("3 - Grande (van e micro-ônibus)");

            escolha = Integer.parseInt(IO.readln());

            if (escolha >= 1 && escolha <= 3) {
                veiculosDosClientes[indice] = tiposDeVeiculos[escolha - 1];
                quantidadeDeVeiculosPorTipo[escolha - 1]++;
            } else {
                System.out.println("Opção inválida! Escolha novamente:");
            }
        } while (escolha < 1 || escolha > 3);
        return escolha;
    }

    public static int escolherTipoDeServico(int indice) {
        //Estrutura de repetição do-while para receber e validar o tipo de serviço
        int escolha;
        do {
            System.out.println("Informe o serviço a ser realizado, escolhendo uma das opções abaixo: ");
            System.out.println("1 - Lavação externa");
            System.out.println("2 - Lavação externa + interna");
            System.out.println("3 - Lavação externa + interna + cera");

            escolha = Integer.parseInt(IO.readln());

            if (escolha >= 1 && escolha <= 3) {
                servicosEscolhidosPelosClientes[indice] = tiposDeServicos[escolha - 1];
                quantidadeDeServicosPorTipo[escolha - 1]++;
            } else {
                System.out.println("Opção inválida! Escolha novamente:");
            }
        } while (escolha < 1 || escolha > 3);
        return escolha;
    }

    public static void imprimirPercentuais(String texto, String[] tipos, int[] quantidades) {
        System.out.println("##################################################\n");
        System.out.println(texto);
        for (int i = 0; i < quantidades.length; i++) {
            System.out.printf("%s: %.2f%s%n",
                    tipos[i], ((double) quantidades[i] / qtdAtendimentos) * 100, "%");
        }
        System.out.println("\n##################################################");
    }
}
