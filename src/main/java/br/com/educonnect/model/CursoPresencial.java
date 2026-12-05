package br.com.educonnect.model;
public class CursoPresencial extends Curso {
 private final String salaDeAula;
 public CursoPresencial(String n,String c,int h,String sala){super(n,c,h);if(sala==null||sala.isBlank())throw new IllegalArgumentException("A sala de aula é obrigatória.");salaDeAula=sala.trim();}
 public String getSalaDeAula(){return salaDeAula;}
 @Override public String detalharCurso(){return super.detalharCurso()+" | Modalidade: Presencial | Sala: "+salaDeAula;}
}
