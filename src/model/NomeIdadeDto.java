package model;

public record NomeIdadeDto(String nome, int idade) {
    @Override
    public String toString() {
        return "NomeIdadeDto{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }
}
