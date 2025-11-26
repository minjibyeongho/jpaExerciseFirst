package jpa.example.min.layered.team.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jpa.example.min.layered.team.model.Team;

public interface TeamRepository extends JpaRepository<Team, Long> {

	// team 이름으로 조회
	Team findByTeamName(String teamName);
}
