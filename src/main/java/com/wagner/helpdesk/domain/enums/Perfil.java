package com.wagner.helpdesk.domain.enums;

public enum Perfil {

	/*
	 * Considerando que este enum funciona com um array, a visualização a nível de banco os posicionaria de acordo
	 * com  sequência definida aqui iniciando por 0. Dessa forma, caso fosse adicionado mais um item ao enum, esta
	 * classificação poderia perder a ordem definida inicialmente. A solução mais simoples é adicionar um código
	 * com valor fixo e uma descrição, conforme feito a seguir. Assim a equencia definida inicialmente não se perde
	 * e pode-se adicionar mais perfil ao enum sem prejuízos.
	 */
	
	ADMIN(0, "ROLE_ADMIN"),
	CLIENTE(1, "ROLE_CLIENTE"),
	TECNICO(2, "ROLE_TECNICO");
	
	private Integer codigo;
	private String descricao;
	private Perfil(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}
	public Integer getCodigo() {
		return codigo;
	}
	public String getDescricao() {
		return descricao;
	}
	
	public static Perfil toEnum(Integer codigo) {
		if(codigo == null) {
			return null;
		}
		
		for(Perfil x : Perfil.values()) {
			if(codigo.equals(x.getCodigo())) {
				return x;
			}
		}
		
		throw new IllegalArgumentException("Perfil Inválido");
	}
	
}
