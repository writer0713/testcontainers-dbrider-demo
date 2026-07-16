package com.example.shop.order

import org.springframework.data.jpa.repository.JpaRepository

interface ShopOrderRepository : JpaRepository<ShopOrder, Long> {

    fun findAllByMemberIdOrderByOrderedAtAsc(memberId: Long): List<ShopOrder>
}
