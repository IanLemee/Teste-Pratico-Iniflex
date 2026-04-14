import model.Funcionario;
import model.NomeIdadeDto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;

public class Iniflex {
    static final double SALARIO_MININO = 1212.00;
    static final String FUNCIONARIO_REMOVIDO = "João";

    public static void main(String[] args) {
        final List<Funcionario> funcionarios = new ArrayList<>();
        final Map<String, List<Funcionario>> map = new HashMap<>();
        List<Integer> meses = new ArrayList<>(List.of(10, 12));

        adicionarFuncionariosLista(funcionarios);
        removerFuncionario(funcionarios, FUNCIONARIO_REMOVIDO);
        aumentoSalarial(funcionarios);
        adicionarFuncionariosMap(funcionarios, map);

        imprimirFuncionariosAgrupadosPorFuncoes(map, funcionarios);
        System.out.println("--------------------");

        imprimirFuncionariosAniversario(funcionarios, meses);
        System.out.println("--------------------");

        imprimirFuncionarioMaiorIdade(funcionarios);
        System.out.println("--------------------");

        imprimirListaOrdenadaCres(funcionarios);
        System.out.println("--------------------");

        imprimirTotalSalarios(funcionarios);
        System.out.println("--------------------");

        imprimirSalariosMinimos(funcionarios);
    }

    private static void imprimirSalariosMinimos(List<Funcionario> funcionarios) {
        funcionarios.forEach(funcionario -> {
            BigDecimal resultado = funcionario.getSalario().divide(BigDecimal.valueOf(SALARIO_MININO), 2, RoundingMode.HALF_UP);
            System.out.printf("Funcionario %s ganha %s salarios minimos%n", funcionario.getNome(), resultado);
        });
    }

    private static void imprimirTotalSalarios(List<Funcionario> funcionarios) {
        BigDecimal resultado = funcionarios.stream().map(Funcionario::getSalario).reduce(BigDecimal.ZERO, BigDecimal::add);
        DecimalFormat decimalFormat = new DecimalFormat("#,###.00");
        System.out.println(decimalFormat.format(resultado));
    }

    private static void imprimirListaOrdenadaCres(List<Funcionario> funcionarios) {
        List<Funcionario> list = funcionarios.stream().sorted().toList();
        System.out.println(list);
    }

    private static void imprimirFuncionarioMaiorIdade(List<Funcionario> funcionarios) {
        Funcionario f = funcionarios.getFirst();
        LocalDate max = f.getNascimento();
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getNascimento().isBefore(max)) {
                max = funcionario.getNascimento();
                f = funcionario;
            }
        }
        int years = Period.between(max, LocalDate.now()).getYears();
        System.out.println(new NomeIdadeDto(f.getNome(), years));
    }


    private static void imprimirFuncionariosAniversario(List<Funcionario> funcionarios, List<Integer> meses) {
        for (Integer mes : meses) {
            List<Funcionario> list = funcionarios.stream().filter(funcionario -> funcionario.getNascimento().getMonthValue() == mes).toList();
            if (list.isEmpty()) {
                System.out.println("Nenhum aniversariante encontrado para mes: %s".formatted(mes));
                continue;
            }
            System.out.println(list);
        }

    }

    private static void imprimirFuncionariosAgrupadosPorFuncoes(Map<String, List<Funcionario>> map, List<Funcionario> funcionarios) {
        List<String> funcoes = funcionarios.stream().map(Funcionario::getFuncao).distinct().toList();
        for (String funcao : funcoes) {
            System.out.println(map.get(funcao));
        }
    }

    private static void adicionarFuncionariosMap(List<Funcionario> funcionarios, Map<String, List<Funcionario>> map) {
        for (Funcionario funcionario : funcionarios) {
            if (map.containsKey(funcionario.getFuncao())) {
                map.get(funcionario.getFuncao()).add(funcionario);
            } else {
                map.put(funcionario.getFuncao(), new ArrayList<>(List.of(funcionario)));
            }
        }
    }

    private static void aumentoSalarial(List<Funcionario> funcionarios) {
        funcionarios.forEach(funcionario -> funcionario.setSalario(funcionario.getSalario().multiply(BigDecimal.valueOf(1.1))));
    }

    private static void removerFuncionario(List<Funcionario> funcionarios, String nome) {
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals(nome));
    }

    private static void adicionarFuncionariosLista(List<Funcionario> funcionarios) {
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), BigDecimal.valueOf(2009.44), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), BigDecimal.valueOf(2284.38), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), BigDecimal.valueOf(9836.14), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), BigDecimal.valueOf(19119.88), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), BigDecimal.valueOf(2234.68), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), BigDecimal.valueOf(1582.72), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), BigDecimal.valueOf(4071.84), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), BigDecimal.valueOf(3017.45), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), BigDecimal.valueOf(1606.85), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), BigDecimal.valueOf(2799.93), "Gerente"));
    }
}
