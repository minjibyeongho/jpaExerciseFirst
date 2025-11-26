package jpa.example.min.layered.member.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jpa.example.min.layered.member.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
	
	// 멤버 이름으로 조회
	List<Member> findByMemberName(String memberName);
	
	// 나이 비교로 조회
	List<Member> findByAgeGreaterThan(int age);
}
