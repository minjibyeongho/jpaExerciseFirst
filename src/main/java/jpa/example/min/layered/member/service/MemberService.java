package jpa.example.min.layered.member.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jpa.example.min.layered.member.model.Member;
import jpa.example.min.layered.member.repository.MemberRepository;
import jpa.example.min.layered.team.model.Team;
import jpa.example.min.layered.team.repository.TeamRepository;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
public class MemberService {

	private final MemberRepository memberRepository;
	private final TeamRepository teamRepository;
	
	public MemberService(MemberRepository memberRepository, TeamRepository teamRepository) {
		super();
		this.memberRepository = memberRepository;
		this.teamRepository = teamRepository;
	}
	
	// ¸â¹ö »ý¼º(ÆÀ¿¡ »õ ¸â¹ö Ãß°¡?)
	public Member createMember(String username, int age, String teamName) {
        Team team = teamRepository.findByTeamName(teamName);
        if (team == null) {
            team = new Team(teamName);
            teamRepository.save(team);
        }
        Member member = new Member(username, age);
        member.changeTeam(team);
        return memberRepository.save(member);
    }

    @Transactional(readOnly = true)
    public List<Member> findMembersByTeam(String teamName) {
        Team team = teamRepository.findByTeamName(teamName);
        if (team == null) {
            return List.of();
        }
        return team.getMembers();
    } 
	
}
