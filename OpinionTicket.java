@Data
@Entity
@Table(name = "yq_opinion_ticket")
public class OpinionTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sourceUrl; // 原始帖文链接 
    private String content;   // 舆情内容摘要 
    
    @Enumerated(EnumType.STRING)
    private RiskLevel level;  // 风险等级：RED, YELLOW, BLUE 

    private String assignedDept; // AI匹配的责任部门 
    
    private LocalDateTime createdAt;
    private LocalDateTime deadline; // SLA响应截止时间 [cite: 46]
    
    @Enumerated(EnumType.STRING)
    private TicketStatus status; // 待处理、处置中、已办结 
}

enum RiskLevel { RED, YELLOW, BLUE }
enum TicketStatus { PENDING, PROCESSING, COMPLETED }