package com.wagner.helpdesk.domain.enums;

public enum Status {

	/*
	 * Considerando que este enum funciona com um array, a visualização a nível de banco os posicionaria de acordo
	 * com  sequência definida aqui iniciando por 0. Dessa forma, caso fosse adicionado mais um item ao enum, esta
	 * classificação poderia perder a ordem definida inicialmente. A solução mais simoples é adicionar um código
	 * com valor fixo e uma descrição, conforme feito a seguir. Assim a equencia definida inicialmente não se perde
	 * e pode-se adicionar mais status ao enum sem prejuízos.
	 */
	
	ABERTO(0, "ABERTO"),
	ANDAMENTO(1, "ANDAMENTO"),
	ENCERRADO(2, "ENCERRADO");
	
	private Integer codigo;
	private String descricao;
	private Status(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}
	public Integer getCodigo() {
		return codigo;
	}
	public String getDescricao() {
		return descricao;
	}
	
	public static Status toEnum(Integer codigo) {
		if(codigo == null) {
			return null;
		}
		
		for(Status x : Status.values()) {
			if(codigo.equals(x.getCodigo())) {
				return x;
			}
		}
		
		throw new IllegalArgumentException("Status Inválido");
	}
	
}
