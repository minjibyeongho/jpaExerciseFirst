package jpa.example.min.layered.member;

import java.util.List;

import org.apache.coyote.Response;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jpa.example.min.layered.member.model.Member;
import jpa.example.min.layered.member.service.MemberService;

@EnableJpaRepositories(basePackages = {"jpa.example.min.layered"}) 
@EntityScan(basePackages = {"jpa.example.min.layered"})
@RestController
@RequestMapping("/api/v1/members")
public class MemberController {
	
	private final MemberService memberService;
	
	public MemberController(MemberService memberService) {
		super();
		this.memberService = memberService;
	}

	@GetMapping("/{memberId}")
	public ResponseEntity<?> getMember(
		@PathVariable(name = "memberId") String memberId
	){
		
		System.out.println(Long.valueOf(memberId));
		
		return ResponseEntity.ok(null);
	}
	
	// ÆÀ ¸¸µé±â
	@PostMapping
    public Member create(@RequestParam String username,
                         @RequestParam int age,
                         @RequestParam String teamName) {
        return memberService.createMember(username, age, teamName);
    }

	// ÆÀ ¸â¹ö Ã£±â
    @GetMapping("/by-team")
    public List<Member> findByTeam(@RequestParam String teamName) {
        return memberService.findMembersByTeam(teamName);
    }


}
