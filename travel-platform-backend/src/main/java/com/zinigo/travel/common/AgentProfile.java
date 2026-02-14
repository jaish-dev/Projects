package com.zinigo.travel.common;

import java.util.UUID;

public record AgentProfile(
        UUID agentId,
        String agencyName,
        String relationshipManager,
        String supportEmail
) {
}
