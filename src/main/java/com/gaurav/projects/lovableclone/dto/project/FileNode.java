package com.gaurav.projects.lovableclone.dto.project;

import java.time.Instant;

public record FileNode(
        String path,
        Instant modifiedAt
) {
}
