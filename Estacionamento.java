package com.mycompany.estacionamento;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Estacionamento {
    public static void main(String[] args){
        boolean ativo = true;
        int opcao = 0;
        ArrayList<String> historicoComprovantes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        LocalDateTime horarioEntrada = LocalDateTime.now();
        LocalDateTime horarioSaida = horarioEntrada.plusMinutes(15);
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm:ss dd-MM-yyyy");
        String horarioEntradaFormatado = formatador.format(horarioEntrada);
        String horarioSaidaFormatado = formatador.format(horarioSaida);
        System.out.println("Bem Vindo ao Shopping! Boas Compras!");
        System.out.printf("Horário de Entrada: %s | Horário de Saída Inicial sem Pagamento: %s", horarioEntradaFormatado, horarioSaidaFormatado);
        while(ativo){
            System.out.println("---BEM VINDO A CENTRAL DE ESTACIONAMENTO DO SHOPPING---");
            System.out.println("1 - Realizar Pagamento | 2 - Visualizar Horário de Entrada | 3 - Visualizar Horário de Saída Atual | 4 - Visualizar Hora Atual | 5 - Histórico de Comprovantes | 6 - Saiba Mais | 7 - Sair do Estacionamento");
            opcao = sc.nextInt();
            switch(opcao){
                case 1:
                    LocalDateTime hora = LocalDateTime.now();
                    if(hora.isAfter(horarioSaida)){
                        System.out.printf("Pagamento Disponível, escolha a opção de pagamento: %n 1 - Cartão de Crédito | 2 - PIX");
                        int opcaoPagamento = 0;
                        opcaoPagamento = sc.nextInt();
                        switch(opcaoPagamento){
                            case 1:
                                LocalDateTime horarioPagamento = LocalDateTime.now();
                                horarioSaida = horarioPagamento.plusHours(2);
                                String horarioPagamentoFormatado = formatador.format(horarioPagamento);
                                horarioSaidaFormatado = formatador.format(horarioSaida);
                                String formaPagamento = "Cartão de Crédito";
                                String comprovante = "---Comprovante de Pagamento--- \n Valor: R$ 15,00 \n Forma de Pagamento: " + formaPagamento + " \n Horário do Pagamento: " + horarioPagamentoFormatado + " \n Novo Horário de Saída: " + horarioSaidaFormatado;
                                historicoComprovantes.add(comprovante);
                                System.out.println("Comprovante:");
                                System.out.println(comprovante);
                                break;
                            case 2:
                                horarioPagamento = LocalDateTime.now();
                                horarioSaida = horarioPagamento.plusHours(2);
                                horarioSaidaFormatado = formatador.format(horarioSaida);
                                horarioPagamentoFormatado = formatador.format(horarioPagamento);
                                formaPagamento = "PIX";
                                comprovante = "---Comprovante de Pagamento--- \n Valor: R$ 15,00 \n Forma de Pagamento: " + formaPagamento + " \n Horário do Pagamento: " + horarioPagamentoFormatado + " \n Novo Horário de Saída: " + horarioSaidaFormatado;
                                historicoComprovantes.add(comprovante);
                                System.out.println("Comprovante:");
                                System.out.println(comprovante);
                                break;
                            default:
                                System.out.println("Opção Inválida! Você será redirecionado ao menu para tentar novamente");
                        }
                    } else{
                        System.out.println("Só é permitido o pagamento do estacionamento quando o horário de saída expira, saia do shopping para não ter que pagar ou espere dar o horário");
                    }
                    break;
                case 2:
                    System.out.printf("Horário de Entrada: %s %n", horarioEntradaFormatado);
                    break;
                case 3:
                    System.out.printf("Horário de Saída Atual: %s %n", horarioSaidaFormatado);
                    break;
                case 4:
                    LocalDateTime horaAtual = LocalDateTime.now();
                    String horaAtualFormatada = formatador.format(horaAtual);
                    System.out.printf("Hora Atual: %s %n", horaAtualFormatada);
                    break;
                case 5:
                    if(historicoComprovantes.isEmpty()){
                        System.out.println("Você não tem comprovantes disponíveis");
                    } else{
                        for(String historicoComprovante : historicoComprovantes){
                            System.out.println(historicoComprovante);
                        }
                    }
                    break;
                case 6:
                    System.out.printf("Regras de Negócio: %n 1 - Ao entrar no shopping o horário de tolerância para sair sem pagar é o horário de entrada mais 15 minutos %n 2 - Não é permitido realizar o pagamento se não houver terminado o perído de tolerância ou a hora de saída %n 3 - Cada pagamento concede duas horas a mais de permanência no estacionamento com base na hora do pagamento %n 4 - Ao sair do shopping a sessão do programa é encerrada e consequentemente os dados da sessão ficam indisponíveis %n Boas compras e um ótimo dia pra todos! %n ");
                    break;
                case 7:
                    hora = LocalDateTime.now();
                    if(hora.isAfter(horarioSaida)){
                        System.out.println("O horário de saída já passou, volte ao menu para pagar o estacionamento");
                    } else{
                        System.out.println("Muito obrigado, volte sempre!");
                        ativo = false;
                    }
                    break;
                default:
                    System.out.println("Opção Inválida! Você será redirecionado ao menu para tentar novamente");
                    break;
            }
        }
        sc.close();
}
}