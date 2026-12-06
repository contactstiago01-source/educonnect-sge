package br.com.educonnect.model;
public class Aluno extends Usuario implements Autenticacao {
 private final String matricula; private final Curso curso;
 public Aluno(String nome,String matricula,Curso curso,String senha){super(nome,validar(matricula),senha);if(curso==null)throw new IllegalArgumentException("O aluno precisa estar vinculado a um curso.");this.matricula=matricula.trim();this.curso=curso;}
 private static String validar(String m){if(m==null||!m.matches("\\d{4,10}"))throw new IllegalArgumentException("A matrícula deve conter somente números e deve conter de 4 a 10 dígitos.");return m.trim();}
 public String getMatricula(){return matricula;} public Curso getCurso(){return curso;} public String getPerfil(){return "ALUNO";}
 public boolean autenticar(String l,String s){return getLogin().equals(l)&&senhaConfere(s);}
 @Override public String gerarRelatorio(){return super.gerarRelatorio()+" | Matrícula: "+matricula+" | Curso: "+curso.getNome();}
 @Override public String toString(){return getNome()+" ("+matricula+")";}
}
