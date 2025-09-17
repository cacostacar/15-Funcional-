package exercicio02;

public record Empregado(String nome, int anosExperiencia, double salario) {
}
//record é uma forma enxuta de criar classes imutáveis em Java.
//O compilador gera automaticamente: construtor, getters (nome(), anosExperiencia(), salario()), toString(), equals() e hashCode().
//Cada objeto Empregado tem nome, anosExperiencia e salario.