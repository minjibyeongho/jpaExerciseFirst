package jpa.example.min.layered.team.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jpa.example.min.layered.member.model.Member;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "team")
@Getter
@NoArgsConstructor
@RequiredArgsConstructor
public class Team {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long team_id;
	
	@Column(name = "team_name")
	private String teamName;
	
	@OneToMany(mappedBy = "team")
	private List<Member> members = new ArrayList<>();
	
	protected Team() {}
	
	public Team(String teamName) {
		this.teamName=teamName;
	}

	public List<Member> getMembers() {
		return this.members;
	};
	

	
	
}
