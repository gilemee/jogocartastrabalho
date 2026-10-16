package com.cefet.jogocartastrabalho.entity;

import org.springframework.beans.factory.annotation.Value;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_monstro_deck")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MonstroDeck {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "monstro_id", nullable = false)
	private Monstro monstro;

	@ManyToOne
	@JoinColumn(name = "deck_id", nullable = false)
	private Deck deck;
	
    @Value("${some.key:1}")
	@Column(nullable = false)
	private Integer quantidade;
}
