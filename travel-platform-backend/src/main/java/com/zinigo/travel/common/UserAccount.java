package com.zinigo.travel.common;

import java.util.UUID;

public record UserAccount(
        UUID id,
        String name,
        String email,
        Role role,
        UUID parentAccountId,
        UUID organizationId,
        KycStatus kycStatus
) {
}
