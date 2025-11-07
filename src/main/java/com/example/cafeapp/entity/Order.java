package com.example.cafeapp.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn; // 外部キー指定
import jakarta.persistence.ManyToOne; // 多対一のリレーションシップ
import jakarta.persistence.OneToMany; // 一対多のリレーションシップ
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "CustomerOrder") // 'Order'は SQL の予約語なのでテーブル名を変更
	public class Order {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
			private Long id;
			private LocalDateTime orderDate;
			private double totalAmount;
			private String status; // 例: "受付済", "準備中", "完了"
			// 注文は一人の顧客に属する (ManyToOne リレーション)
		@ManyToOne
		@JoinColumn(name = "customer_id") // 外部キーのカラム名を指定
			private Customer customer;
			// 一つの注文は複数の注文詳細アイテムを持つ (OneToMany リレーション)
			// cascade = CascadeType.ALL: Order が保存/削除されると OrderItem も連動
			// orphanRemoval = true: 親から参照がなくなった子エンティティを削除
		@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
			private List<OrderItem> orderItems;
	}