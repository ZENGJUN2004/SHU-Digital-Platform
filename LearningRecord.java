@Data
@Entity
@Table(name = "study_learning_record")
public class LearningRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String rawContent;      // 原始文本/语音转写
    
    @Column(columnDefinition = "TEXT")
    private String aiSummaryHtml;   // AI 生成并带标红的 HTML 文本

    private String riskLevel;       // 风险等级 (如：RED-存在表述错误)
    
    private Integer status;         // 0:待审核, 1:已备案(归入电子台账)
    
    private String auditOpinion;    // 人工审核意见
}