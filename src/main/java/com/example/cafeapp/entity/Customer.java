package com.example.cafeapp.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
	public class Customer {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
			private Long id;
			private String name;
			private String email;
			// 一人の顧客は複数の注文を持つ (OneToMany リレーション)
			// mappedBy: Order エンティティの customer フィールドがマッピングを管理
		@OneToMany(mappedBy = "customer")
			private List<Order> orders;
			// Customer 側からは Order のリストを持つ (optional: 双方向の場合)
	}