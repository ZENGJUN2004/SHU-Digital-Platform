@Service
@Slf4j
public class OpinionWorkflowService {

    @Autowired
    private OpinionTicketRepository ticketRepository;
    
    @Autowired
    private AiEngineClient aiEngine; // 模拟集成 DeepSeek/Qwen 引擎 [cite: 69]

    /**
     * 处理新感知的舆情信息 (SOP 步骤 1 & 2)
     */
    @Transactional
    public OpinionTicket autoProcessOpinion(String rawContent, String url) {
        // 1. AI 情感分析与风险分级 
        RiskLevel level = aiEngine.analyzeRiskLevel(rawContent);
        
        // 2. AI 自动匹配责任部门 
        String dept = aiEngine.matchResponsibleDept(rawContent);
        
        OpinionTicket ticket = new OpinionTicket();
        ticket.setContent(rawContent);
        ticket.setSourceUrl(url);
        ticket.setLevel(level);
        ticket.setAssignedDept(dept);
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setStatus(TicketStatus.PENDING);

        // 3. 设定 SLA 响应标准 [cite: 46]
        // 红色工单24小时响应，黄色72小时
        if (level == RiskLevel.RED) {
            ticket.setDeadline(LocalDateTime.now().plusHours(24));
        } else if (level == RiskLevel.YELLOW) {
            ticket.setDeadline(LocalDateTime.now().plusHours(72));
        }

        log.info("AI自动生成工单：等级={}, 派单部门={}", level, dept);
        return ticketRepository.save(ticket);
    }
}