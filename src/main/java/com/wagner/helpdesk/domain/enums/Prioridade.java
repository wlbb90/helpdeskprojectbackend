package com.wagner.helpdesk.domain.enums;

/**
 * The Enum Prioridade.
 * @author wagner.braga
 */
public enum Prioridade {

	/*
	 * Considerando que este enum funciona com um array, a visualização a nível de banco os posicionaria de acordo
	 * com  sequência definida aqui iniciando por 0. Dessa forma, caso fosse adicionado mais um item ao enum, esta
	 * classificação poderia perder a ordem definida inicialmente. A solução mais simoples é adicionar um código
	 * com valor fixo e uma descrição, conforme feito a seguir. Assim a equencia definida inicialmente não se perde
	 * e pode-se adicionar mais prioridades ao enum sem prejuízos.
	 */
	
	/** The baixa. */
	BAIXA(0, "BAIXA"),
	
	/** The media. */
	MEDIA(1, "MEDIA"),
	
	/** The alta. */
	ALTA(2, "ALTA");
	
	/** The codigo. */
	private Integer codigo;
	
	/** The descricao. */
	private String descricao;
	
	/**
	 * Instantiates a new prioridade.
	 *
	 * @param codigo the codigo
	 * @param descricao the descricao
	 */
	private Prioridade(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}
	
	/**
	 * Gets the codigo.
	 *
	 * @return the codigo
	 */
	public Integer getCodigo() {
		return codigo;
	}
	
	/**
	 * Gets the descricao.
	 *
	 * @return the descricao
	 */
	public String getDescricao() {
		return descricao;
	}
	
	/**
	 * To enum.
	 * 
	 * Este método, chamado toEnum, serve como um conversor.
	 * Ele recebe um código numérico (Integer) e o transforma na sua constante de enum Prioridade correspondente.
	 * Se o código não existir, ele lança um erro para indicar que o valor é inválido.
	 * 
	 * @param codigo the codigo
	 * @return the prioridade
	 */
	public static Prioridade toEnum(Integer codigo) {
		if(codigo == null) {
			return null;
		}
		
		for(Prioridade x : Prioridade.values()) {
			if(codigo.equals(x.getCodigo())) {
				return x;
			}
		}
		
		throw new IllegalArgumentException("Prioridade Inválida");
	}
	
}
