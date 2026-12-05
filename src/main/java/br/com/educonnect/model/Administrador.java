package br.com.educonnect.model;
public class Administrador extends Usuario implements Autenticacao {
 public Administrador(String n,String l,String s){super(n,l,senhaForte(s));}
 private static String senhaForte(String s){if(s==null||s.length()<8)throw new IllegalArgumentException("A senha do administrador deve ter pelo menos 8 caracteres.");return s;}
 public String getPerfil(){return "ADMINISTRADOR";}
 public boolean autenticar(String l,String s){return getLogin().equals(l)&&senhaConfere(s);}
}
