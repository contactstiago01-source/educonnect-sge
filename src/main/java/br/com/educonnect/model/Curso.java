package br.com.educonnect.model;
public class Curso implements Relatorio {
 private final String nome,codigo; private final int cargaHoraria;
 public Curso(String nome,String codigo,int cargaHoraria){
  if(nome==null||nome.isBlank())throw new IllegalArgumentException("O nome do curso é obrigatório.");
  if(codigo==null||codigo.isBlank())throw new IllegalArgumentException("O código do curso é obrigatório.");
  if(cargaHoraria<=0)throw new IllegalArgumentException("A carga horária deve ser maior que zero.");
  this.nome=nome.trim();this.codigo=codigo.trim().toUpperCase();this.cargaHoraria=cargaHoraria;
 }
 public String getNome(){return nome;} public String getCodigo(){return codigo;} public int getCargaHoraria(){return cargaHoraria;}
 public String detalharCurso(){return "Curso: "+nome+" | Código: "+codigo+" | Carga horária: "+cargaHoraria+"h";}
 public String gerarRelatorio(){return detalharCurso();} public String toString(){return detalharCurso();}
}
