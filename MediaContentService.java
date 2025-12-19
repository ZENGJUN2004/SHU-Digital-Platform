@Service
public class MediaContentService {

    @Autowired
    private AiGenerationClient aiClient; // 封装的 AI 引擎调用

    /**
     * 一键生成稿件初稿 (SOP 步骤 2)
     */
    public ContentDraft generateDraft(String topic, String keywords) {
        // 1. 调用 AI 生成符合上海大学文风的新闻稿 
        String aiArticle = aiClient.generateText(topic, keywords, "SHU_NEWS_STYLE");
        
        // 2. 自动生成配图提示词并调用绘图接口 [cite: 37]
        String imageUrl = aiClient.generateImage(topic + " 校园风光");
        
        ContentDraft draft = new ContentDraft();
        draft.setTitle(topic);
        draft.setBody(aiArticle);
        draft.setCoverImage(imageUrl);
        draft.setStatus("DRAFT_PENDING_REVIEW"); // 初始状态为待审 
        
        return draft;
    }
}