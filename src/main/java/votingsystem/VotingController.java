package votingsystem;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/voting")
public class VotingController {

    private final VotingSystem service = VotingSystem.getInstance();

    // 1. Register Voter
    @PostMapping("/voters")
    public String registerVoter(@RequestParam String voterId,
                                @RequestParam String name,
                                @RequestParam String password) {
        service.registerVoter(voterId, name, password);
        return "Voter registered successfully: " + name;
    }

    // 2. Register Candidate
    @PostMapping("/candidates")
    public String registerCandidate(@RequestParam String candidateId,
                                    @RequestParam String name,
                                    @RequestParam String party) {
        service.registerCandidate(candidateId, name, party);
        return "Candidate registered successfully: " + name + " (" + party + ")";
    }

    // 3. Start Voting
    @PostMapping("/start")
    public String startVoting() {
        service.startVoting();
        return "Voting started successfully.";
    }

    // 4. End Voting
    @PostMapping("/end")
    public String endVoting() {
        service.endVoting();
        return "Voting ended successfully.";
    }

    // 5. Cast Vote
    @PostMapping("/cast")
    public String castVote(@RequestParam String voterId,
                           @RequestParam String candidateId) {
        boolean success = service.castVote(voterId, candidateId);
        return success ? "Vote cast successfully by voter " + voterId
                : "Vote failed for voter " + voterId;
    }

    // 6. Get Current Results
    @GetMapping("/results")
    public Map<String, Integer> getResults() {
        return service.getCurrentResults();
    }

    // 7. Get Audit Log
    @GetMapping("/audit")
    public List<VoteRecord> getAuditLog() {
        return service.getAuditLog();
    }
}
