# AuraPay — Product & Integration Readiness Plan

## Current repository status
AuraPay is an Android UI prototype built with Kotlin and Jetpack Compose. The current app includes a purple home screen, quick-action placeholders, recharge/bill categories, and demo-only balance/activity messaging.

It is **not a live UPI app**. It currently has no bank connection, UPI registration, QR payment flow, payment gateway, wallet ledger, OTP authentication, transaction backend, or live recharge provider.

## Phase 1 — App foundation (safe prototype)
- Home dashboard and navigation
- Transaction history and receipt UI using clearly labelled sample data
- Bank accounts screen with no real account collection
- Recharge and bill category screens with provider integration marked unavailable
- Offers and rewards catalogue using sample offers
- Profile, security, notifications, help and complaint screens
- Recharge reminders stored locally only after user consent
- Hindi and English language support
- Accessibility, loading, empty, success and error states

All payment-related actions must remain disabled or use sandbox/test data until a regulated partner authorizes the integration.

## Phase 2 — Partner discovery and sandbox
Before implementation, obtain written confirmation from an authorised bank/UPI partner or an appropriately authorised payment service provider covering:
- Whether they onboard a new third-party app / TPAP and who the sponsor bank is
- Their NPCI and RBI approval / authorization responsibilities
- Sandbox access, API documentation, SDK, test credentials and test cases
- App branding, domain, security, device binding and app-distribution requirements
- Dispute handling, refunds, reconciliation, customer support and service-level obligations
- Data storage, retention, privacy, consent and security audit requirements
- Commercial terms, minimum guarantees, transaction fees and settlement arrangements

Do not assume a generic payment gateway provides UPI TPAP sponsorship or permission to operate a UPI app.

## Phase 3 — Production readiness
Only after partner approval and successful sandbox certification:
- Implement partner-approved account discovery and linking
- Use the partner's approved UPI PIN / authentication interface; AuraPay must never collect, transmit, log or store a UPI PIN
- Implement payment initiation, status verification, reversals, refunds and reconciliation using partner APIs
- Add server-side risk controls, idempotency, audit logs, monitoring and incident response
- Complete security testing, privacy review, partner certification and production sign-off

## Non-negotiable safety and security rules
- Never ask users to send OTPs, UPI PINs, passwords, card PINs or full banking credentials to the developer or support staff.
- Never put API secrets, signing keys, private keys or production credentials in this public GitHub repository or in the Android app.
- Never display a locally fabricated payment success screen as proof of a real transfer.
- Clearly label all sample balances, transactions, QR codes, rewards and offers as demo data.
- Do not accept or hold customer funds until the correct legal structure and approvals are confirmed.

## Questions for the partner meeting
1. Do you onboard a new UPI third-party app / TPAP, or only merchants?
2. Which sponsor bank and NPCI approval path applies?
3. Can you provide a sandbox SDK and test environment?
4. What company/entity, age, KYC, compliance and security-audit requirements apply?
5. What are the one-time, recurring and per-transaction costs?
6. Who handles complaints, failed payments, refunds, fraud reports and reconciliation?
7. What approvals are needed before a public Play Store launch?

## Release labels
- Prototype: UI only; no money movement.
- Sandbox: test transactions only; no real funds.
- Production: only after written partner authorization, certification and go-live approval.
