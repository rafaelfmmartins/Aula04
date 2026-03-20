package br.com.fiapride.main;

import br.com.fiapride.model.Geladeira;

public class SistemaPrincipal {
    public static void main(String[] args) {

        // TESTE 1: A forma correta (Nascimento legalizado)
        // Criamos o objeto passando os argumentos exigidos pelo construtor.
        Geladeira minhaGeladeira = new Geladeira("Preta", "Eletrolux", 500);

        // TESTE 2: Tentando burlar o sistema
        // Veiculo carroFantasma = new Veiculo();

        /* * ERRO DE COMPILAÇÃO!
         * O Java vai sublinhar de vermelho e dizer: "The constructor Veiculo() is undefined".
         * * Por quê? Porque assim que você cria um construtor com regras (parâmetros),
         * o Java DESTRÓI aquele construtor vazio padrão.
         * Agora, você é OBRIGADO a passar a placa e o modelo no momento da criação!
         */

        System.out.println("\n--- Consulta de Dados ---");
        System.out.println("Modelo da Geladeira: " + minhaGeladeira.getModelo());
        System.out.println("Cor da Geladeira: " + minhaGeladeira.getCor());
        System.out.println("Capacidade da geladeira: " + minhaGeladeira.getCapacidade());
    }
}