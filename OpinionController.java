@RestController
@RequestMapping("/api/v1/opinion")
public class OpinionController {

    @Autowired
    private OpinionWorkflowService workflowService;

    @PostMapping("/dispatch")
    public ResponseEntity<OpinionTicket> createTicket(@RequestBody Map<String, String> request) {
        return ResponseEntity.ok(
            workflowService.autoProcessOpinion(request.get("content"), request.get("url"))
        );
    }

    @PostMapping("/{id}/feedback")
    public ResponseEntity<Void> submitFeedback(@PathVariable Long id, @RequestBody String evidence) {
        // 职能部门上传证据，申请办结 (SOP 步骤 3) 
        // 逻辑省略：更新状态并触发满意度回访 
        return ResponseEntity.ok().build();
    }
}