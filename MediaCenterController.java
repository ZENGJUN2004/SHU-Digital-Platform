@RestController
@RequestMapping("/api/v1/media")
public class MediaCenterController {

    @Autowired
    private MediaContentService contentService;

    @Autowired
    private MultiPlatformDistributor distributor;

    /**
     * 智能写稿接口 [cite: 37]
     */
    @PostMapping("/ai/write")
    public ResponseEntity<ContentDraft> aiWrite(@RequestBody Map<String, String> params) {
        return ResponseEntity.ok(contentService.generateDraft(params.get("topic"), params.get("keywords")));
    }

    /**
     * 一键分发接口 
     */
    @PostMapping("/distribute")
    public ResponseEntity<String> publish(@RequestBody PublishRequest request) {
        distributor.distribute(request.getContentId(), request.getPlatforms());
        return ResponseEntity.ok("分发指令已下发，各端适配中...");
    }
}