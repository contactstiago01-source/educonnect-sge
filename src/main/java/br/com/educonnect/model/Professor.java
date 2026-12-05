package br.com.educonnect.model;
public class Professor extends Usuario implements Autenticacao {
 private final String especialidade,registro;
 public Professor(String nome,String especialidade,String registro,String senha){super(nome,validar(registro),senha);if(especialidade==null||especialidade.isBlank())throw new IllegalArgumentException("A especialidade é obrigatória.");this.especialidade=especialidade.trim();this.registro=registro.trim();}
 private static String validar(String r){if(r==null||r.isBlank())throw new IllegalArgumentException("O registro do professor é obrigatório.");return r.trim();}
 public String getEspecialidade(){return especialidade;}public String getRegistro(){return registro;}public String getPerfil(){return "PROFESSOR";}
 public boolean autenticar(String l,String s){return getLogin().equals(l)&&senhaConfere(s);}
 @Override public String gerarRelatorio(){return super.gerarRelatorio()+" | Registro: "+registro+" | Especialidade: "+especialidade;}
}
