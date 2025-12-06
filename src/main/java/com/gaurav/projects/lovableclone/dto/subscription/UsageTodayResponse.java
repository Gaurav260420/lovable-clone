package com.gaurav.projects.lovableclone.dto.subscription;

public record UsageTodayResponse(
        int tokensUsed,
        int tokensLimit,
        int previewsRunning,
        int PreviewsLimit
) {
}
