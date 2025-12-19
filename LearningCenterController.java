@RestController
@RequestMapping("/api/v1/learning")
public class LearningCenterController {

    @Autowired
    private AiLearningAnalysisService analysisService;

    /**
     * 上传学习记录并触发 AI 分析
     */
    @PostMapping("/analyze")
    public ResponseEntity<LearningAnalysisResult> analyze(@RequestBody Map<String, String> payload) {
        String content = payload.get("content");
        // 立即执行 AI 生成与风险标红
        LearningAnalysisResult result = analysisService.processMeetingRecord(content);
        return ResponseEntity.ok(result);
    }

    /**
     * 审核通过，正式归档进入“电子台账”
     */
    @PostMapping("/archive/{id}")
    public ResponseEntity<String> archive(@PathVariable Long id) {
        // 更新状态逻辑...
        return ResponseEntity.ok("记录已正式归档至上海大学理论学习库");
    }
}