package com.example.shop.order

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "shop_order")
class ShopOrder(
    @Column(name = "member_id", nullable = false)
    var memberId: Long,

    @Column(name = "amount", nullable = false)
    var amount: Int,

    @Column(name = "ordered_at", nullable = false)
    var orderedAt: LocalDateTime = LocalDateTime.now(),

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Long? = null,
)
