package com.example.shop.member

import com.example.shop.annotation.ShopIntegrationTest
import com.github.database.rider.core.api.dataset.DataSet
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

@ShopIntegrationTest
@DataSet(
    value = ["datasets/member/member-repository-it.yml"],
    cleanBefore = true, // 시드 전 member 테이블 비움 → 이전 테스트 잔여 제거
    disableConstraints = true, // 시드 중 FK 제약 잠시 해제
)
class MemberRepositoryIT(
    private val memberRepository: MemberRepository,
) {

    @Test
    fun `DORMANT 상태 회원만 조회된다`() {
        // when
        val dormant = memberRepository.findAllByStatus(MemberStatus.DORMANT)

        // then
        assertThat(dormant).hasSize(2)
        assertThat(dormant.map { it.email })
            .containsExactlyInAnyOrder("bob@example.com", "carol@example.com")
    }

    @Test
    fun `이메일로 회원을 찾는다`() {
        // when
        val member = memberRepository.findByEmail("alice@example.com")

        // then
        assertThat(member).isNotNull
        assertThat(member!!.name).isEqualTo("앨리스")
        assertThat(member.status).isEqualTo(MemberStatus.ACTIVE)
    }

    @Test
    fun `존재하지 않는 이메일은 null 을 반환한다`() {
        assertThat(memberRepository.findByEmail("nobody@example.com")).isNull()
    }
}
