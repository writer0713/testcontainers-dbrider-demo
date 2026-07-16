package com.example.shop.order

import com.example.shop.annotation.ShopIntegrationTest
import com.github.database.rider.core.api.dataset.DataSet
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

@ShopIntegrationTest
@DataSet(
    value = ["datasets/order/shop-order-repository-it.yml"],
    cleanBefore = true,
    disableConstraints = true,
)
class ShopOrderRepositoryIT(
    private val shopOrderRepository: ShopOrderRepository,
) {

    @Test
    fun `특정 회원의 주문만 주문시각 오름차순으로 조회된다`() {
        // when
        val orders = shopOrderRepository.findAllByMemberIdOrderByOrderedAtAsc(1001)

        // then
        assertThat(orders).hasSize(2)
        assertThat(orders.map { it.id }).containsExactly(5001, 5002) // 정렬 순서 검증
        assertThat(orders.sumOf { it.amount }).isEqualTo(23000)
    }

    @Test
    fun `주문이 없는 회원은 빈 리스트를 반환한다`() {
        assertThat(shopOrderRepository.findAllByMemberIdOrderByOrderedAtAsc(1001).size).isEqualTo(2)
        assertThat(shopOrderRepository.findAllByMemberIdOrderByOrderedAtAsc(7777)).isEmpty()
    }
}
