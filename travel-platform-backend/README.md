# Travel Platform Backend (Spring Boot)

Backend foundation for Zinigo's B2B travel platform with:
- **Agent module**
- **Corporate module**
- **Admin module**
- **Quote lifecycle + booking conversion**
- **Wallet, payout and reporting APIs**
- **Integration-ready placeholders** for Payment Gateway, DLT/SMTP, Google Maps, MMT, EaseMyTrip, chatbot

## Tech Stack
- Java 17
- Spring Boot 3 (Web + Validation)
- Modular service boundaries (prepared for microservice split)
- MySQL-ready service design (in-memory store used for bootstrap demo)

## Implemented API Surface

### Auth and account onboarding
- `POST /api/v1/auth/corporate/register` (KYC-based corporate onboarding)
- `POST /api/v1/auth/agent/register`

### Corporate module
- `POST /api/v1/corporates/{corporateId}/sub-users`
- `GET /api/v1/corporates/{corporateId}/services` (catalog-only access, no live inventory)
- `POST /api/v1/corporates/{corporateId}/quotes`

### Agent module
- `POST /api/v1/agents/{agentId}/sub-users`
- `GET /api/v1/agents/{agentId}/inventory` (real-time style inventory view)
- `GET /api/v1/agents/{agentId}/custom-offers`
- `POST /api/v1/agents/{agentId}/bulk-bookings`

### Quote and booking workflow
- `POST /api/v1/admin/quotes/{quoteId}/respond`
- `POST /api/v1/quotes/{quoteId}/accept` (accept quote -> create booking)

### Wallet, payouts and reports
- `POST /api/v1/wallets/{corporateId}/load`
- `GET /api/v1/wallets/{corporateId}`
- `GET /api/v1/reports/corporates/{corporateId}/expenses`
- `GET /api/v1/admin/corporates/payouts`

### Admin module
- `GET /api/v1/admin/users`
- `PATCH /api/v1/admin/users/{userId}/kyc?status=APPROVED|REJECTED|PENDING`
- `GET /api/v1/admin/quotes`
- `GET /api/v1/admin/bookings`

### Notifications and support
- `POST /api/v1/notifications/booking-status`
- `POST /api/v1/support/tickets`

## Suggested production split (microservices)
1. Identity & Access Service
2. Corporate Service
3. Agent Service
4. Quote & Booking Service
5. Billing/Wallet Service
6. Notification Service
7. Reporting Service
8. CMS Service (for corporate/agent shared landing page)

## Run
```bash
mvn spring-boot:run
```

## Test
```bash
mvn test
```
