package br.com.educonnect.model;
public class Avaliacao {
 private double nota; private final String descricao; private final Aluno aluno; private final Turma turma;
 public Avaliacao(String d,Aluno a,Turma t,double n){if(d==null||d.isBlank())throw new IllegalArgumentException("A descrição é obrigatória.");if(a==null||t==null)throw new IllegalArgumentException("Aluno e turma são obrigatórios.");descricao=d.trim();aluno=a;turma=t;atribuirNota(n);}
 public void atribuirNota(double n){if(!Double.isFinite(n)||n<0||n>10)throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");nota=n;}
 public double getNota(){return nota;}public String getDescricao(){return descricao;}public Aluno getAluno(){return aluno;}public Turma getTurma(){return turma;}
 @Override public String toString(){return descricao+" | "+aluno.getNome()+" | "+String.format(java.util.Locale.forLanguageTag("pt-BR"),"%.1f",nota);}
}
