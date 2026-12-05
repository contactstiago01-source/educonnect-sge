package br.com.educonnect.model;
import java.util.*;
public class Turma implements Relatorio {
 private final String codigo;private final Professor professor;private final Curso curso;private final List<Aluno> alunos=new ArrayList<>();private final List<Avaliacao> avaliacoes=new ArrayList<>();
 public Turma(String c,Professor p,Curso curso){if(c==null||c.isBlank())throw new IllegalArgumentException("O código da turma é obrigatório.");if(p==null||curso==null)throw new IllegalArgumentException("Professor e curso são obrigatórios.");codigo=c.trim().toUpperCase();professor=p;this.curso=curso;}
 public boolean adicionarAluno(Aluno a){if(a==null)throw new IllegalArgumentException("Aluno inválido.");if(!a.getCurso().getCodigo().equals(curso.getCodigo()))throw new IllegalArgumentException("O aluno não pertence ao curso desta turma.");if(alunos.stream().anyMatch(x->x.getMatricula().equals(a.getMatricula())))return false;alunos.add(a);return true;}
 public boolean removerAluno(String m){boolean ok=alunos.removeIf(a->a.getMatricula().equals(m));if(ok)avaliacoes.removeIf(v->v.getAluno().getMatricula().equals(m));return ok;}
 public Avaliacao registrarAvaliacao(String m,String d,double n){Aluno a=alunos.stream().filter(x->x.getMatricula().equals(m)).findFirst().orElseThrow(()->new IllegalArgumentException("Aluno não matriculado nesta turma."));Avaliacao v=new Avaliacao(d,a,this,n);avaliacoes.add(v);return v;}
 public OptionalDouble mediaDoAluno(String m){return avaliacoes.stream().filter(a->a.getAluno().getMatricula().equals(m)).mapToDouble(Avaliacao::getNota).average();}
 public String getCodigo(){return codigo;}public Professor getProfessor(){return professor;}public Curso getCurso(){return curso;}
 public List<Aluno> getListaAlunos(){return List.copyOf(alunos);}public List<Avaliacao> getAvaliacoes(){return List.copyOf(avaliacoes);}
 public String resumo(){return "Turma "+codigo+" | Professor: "+professor.getNome()+" | Curso: "+curso.getNome()+" | Alunos: "+alunos.size();}
 @Override public String gerarRelatorio(){if(avaliacoes.isEmpty())return resumo()+" | Avaliações: nenhuma";double m=avaliacoes.stream().mapToDouble(Avaliacao::getNota).average().orElse(0);return resumo()+" | Avaliações: "+avaliacoes.size()+" | Média: "+String.format(java.util.Locale.forLanguageTag("pt-BR"),"%.2f",m);}
}
