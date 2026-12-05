package br.com.educonnect.model;
public abstract class Usuario implements Relatorio {
 private final String nome, login, senha;
 protected Usuario(String nome,String login,String senha){
  this.nome=obrigatorio(nome,"O nome é obrigatório."); this.login=obrigatorio(login,"O login é obrigatório.");
  if(senha==null||senha.length()<4)throw new IllegalArgumentException("A senha deve ter pelo menos 4 caracteres."); this.senha=senha;
 }
 private static String obrigatorio(String v,String m){if(v==null||v.isBlank())throw new IllegalArgumentException(m);return v.trim();}
 public String getNome(){return nome;} public String getLogin(){return login;}
 protected boolean senhaConfere(String s){return s!=null&&senha.equals(s);}
 public abstract String getPerfil();
 public String gerarRelatorio(){return "Perfil: "+getPerfil()+" | Nome: "+nome+" | Login: "+login;}
}
