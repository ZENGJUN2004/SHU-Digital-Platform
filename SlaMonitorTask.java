@Component
public class SlaMonitorTask {

    @Autowired
    private OpinionTicketRepository ticketRepository;

    // 每15分钟检查一次即将超时的红色工单 [cite: 46]
    @Scheduled(fixedRate = 900000)
    public void checkRedTicketSla() {
        List<OpinionTicket> approachingDeadline = ticketRepository
            .findByLevelAndStatusAndDeadlineBefore(
                RiskLevel.RED, 
                TicketStatus.PENDING, 
                LocalDateTime.now().plusHours(2)
            );

        for (OpinionTicket ticket : approachingDeadline) {
            // 触发高频预警：推送至“部长驾驶舱”或移动端控制台 [cite: 26, 43]
            log.warn("SLA预警：工单 #{} 距离24h响应截止仅剩2小时！", ticket.getId());
        }
    }
}