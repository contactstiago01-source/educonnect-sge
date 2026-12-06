package br.com.educonnect.model;
public class Aluno extends Usuario implements Autenticacao {
 private final String matricula; private final Curso curso;
 public Aluno(String nome,String matricula,Curso curso,String senha){super(nome,validar(matricula),senha);if(curso==null)throw new IllegalArgumentException("O aluno precisa estar vinculado a um curso.");this.matricula=matricula.trim();this.curso=curso;}
 private static String validar(String m){if(m==null||!m.matches("(?:\\d{4,10}|\\d{8}-\\d)"))throw new IllegalArgumentException("Informe de 4 a 10 números ou no formato 12345678-9.");return m.trim();}
 public String getMatricula(){return matricula;} public Curso getCurso(){return curso;} public String getPerfil(){return "ALUNO";}
 public boolean autenticar(String l,String s){return getLogin().equals(l)&&senhaConfere(s);}
 @Override public String gerarRelatorio(){return super.gerarRelatorio()+" | Matrícula: "+matricula+" | Curso: "+curso.getNome();}
 @Override public String toString(){return getNome()+" ("+matricula+")";}
}
