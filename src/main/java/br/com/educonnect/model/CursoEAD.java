package br.com.educonnect.model;
public class CursoEAD extends Curso {
 private final String plataformaVirtual;
 public CursoEAD(String n,String c,int h,String p){super(n,c,h);if(p==null||p.isBlank())throw new IllegalArgumentException("A plataforma virtual é obrigatória.");plataformaVirtual=p.trim();}
 public String getPlataformaVirtual(){return plataformaVirtual;}
 @Override public String detalharCurso(){return super.detalharCurso()+" | Modalidade: EAD | Plataforma: "+plataformaVirtual;}
}
