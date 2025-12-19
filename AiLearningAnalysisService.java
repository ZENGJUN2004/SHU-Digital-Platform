@Service
@Slf4j
public class AiLearningAnalysisService {

    @Autowired
    private AiEngineClient aiClient; // 集成 DeepSeek 或校内私有化大模型

    /**
     * 处理理论学习记录：生成纪要并扫描政治风险
     */
    public LearningAnalysisResult processMeetingRecord(String rawText) {
        // 1. 调用 AI 生成结构化会议纪要 (包含：时间、地点、议题、决议)
        String summary = aiClient.generateSummary(rawText, "THEORY_STUDY_TEMPLATE");

        // 2. 政治风险扫描与标红逻辑
        // 返回结果包含：处理后的 HTML（风险处加 <mark> 标签）和 风险等级
        RiskAnalysis riskResult = scanPoliticalRisk(summary);

        LearningAnalysisResult result = new LearningAnalysisResult();
        result.setStructuredSummary(riskResult.getMarkedHtml()); // 带标红的纪要
        result.setRiskLevel(riskResult.getLevel());             // 风险等级：SAFE, WARN, DANGER
        result.setRiskSuggestions(riskResult.getSuggestions()); // AI 修改建议

        return result;
    }

    private RiskAnalysis scanPoliticalRisk(String text) {
        // 调用 AI 审计模型，检查：政治表述规范性、敏感词、逻辑偏差
        // 模拟逻辑：若发现“钱伟长教育思想”表述错误或特定词汇，则进行标红
        return aiClient.auditPoliticalContent(text);
    }
}