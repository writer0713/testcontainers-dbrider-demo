package com.example.shop.member

import org.springframework.data.jpa.repository.JpaRepository

interface MemberRepository : JpaRepository<Member, Long> {

    fun findAllByStatus(status: MemberStatus): List<Member>

    fun findByEmail(email: String): Member?
}
