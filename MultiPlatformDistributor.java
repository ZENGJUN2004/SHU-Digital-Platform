@Component
public class MultiPlatformDistributor {

    /**
     * 执行分发 (SOP 步骤 4)
     */
    public void distribute(Long contentId, List<String> platforms) {
        // 1. 从数据库读取已审核的内容 
        ContentDraft content = contentRepository.findById(contentId).orElseThrow();

        // 2. 遍历勾选的平台，执行自动适配分发 [cite: 37, 39]
        for (String platform : platforms) {
            switch (platform) {
                case "WECHAT":
                    distributeToWeChat(content); // 适配公众号长文格式
                    break;
                case "WEIBO":
                    distributeToWeibo(content); // 适配微博图文格式（限制字数）
                    break;
                case "DOUYIN":
                    distributeToDouyin(content); // 适配短视频/封面格式 [cite: 37]
                    break;
            }
        }
    }

    private void distributeToWeChat(ContentDraft content) {
        // 调用微信公众号后台 API，实现定时发布 [cite: 37]
    }
}