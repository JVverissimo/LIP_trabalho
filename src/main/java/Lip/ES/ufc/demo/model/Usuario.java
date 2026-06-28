package Lip.ES.ufc.demo.model;

public class Usuario{
	private Long id;
	private String nome;
	private String email;
	private String senhaCriptografada;

	public Usuario(){

	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setSenhaCriptografada(String senhaCriptografada) {
		this.senhaCriptografada = senhaCriptografada;
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}

	public String getSenhaCriptografada() {
		return senhaCriptografada;
	}


}