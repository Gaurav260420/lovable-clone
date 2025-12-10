package com.gaurav.projects.lovableclone.dto.subscription;

public record UsageTodayResponse(
        Integer tokensUsed,
        Integer tokensLimit,
        Integer previewsRunning,
        Integer PreviewsLimit
) {
}
