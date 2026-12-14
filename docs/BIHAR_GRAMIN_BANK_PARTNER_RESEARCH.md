# AuraPay — Bihar Gramin Bank partner research

Research checked: 14 December 2026.

## What public official information confirms
- Bihar Gramin Bank's official website advertises "UPI BHIM" and "Mobile Banking Services".
- The bank's official "At a Glance" page says Bihar Gramin Bank was formed on 1 May 2025 by amalgamation of Dakshin Bihar Gramin Bank and Uttar Bihar Gramin Bank.
- The bank's official website identifies Punjab National Bank (PNB) as its sponsor.
- The Ministry of Finance RRB listing also identifies Bihar Gramin Bank's sponsor bank as Punjab National Bank.
- NPCI's public live-member-bank list was checked. It lists Punjab National Bank, but Bihar Gramin Bank was not visible in the retrieved list. This alone does not prove the bank is unable to support UPI; its current role/status must be confirmed directly with the bank/NPCI.

## What is NOT confirmed publicly
- No public developer API/SDK or self-service TPAP onboarding package for AuraPay was found.
- No evidence was found that AuraPay can connect directly to a Bihar Gramin Bank server.
- Public availability of the bank's own UPI/mobile banking service does not grant a third-party app permission to initiate UPI payments.

## Safe next step
Ask Bihar Gramin Bank's Digital Banking / IT / UPI team, and if required its sponsor bank PNB, for written answers:
1. Does the bank sponsor or onboard third-party UPI applications (TPAP / partner apps)?
2. Is there a formal partner application process and who is the sponsor PSP bank?
3. Is a bank-approved SDK / NPCI-certified integration available to partners?
4. What legal entity, adult authorized signatories, due diligence, KYC, security audit, NPCI certification and commercial terms are required?
5. Is a sandbox available, and what documentation can be shared securely?

## Development boundary
Until written authorization, approved integration documentation and sandbox access are provided, AuraPay remains a UI prototype. Do not connect to guessed/private bank endpoints, scrape the bank's mobile app, or collect banking credentials, OTPs or UPI PINs. Any UPI PIN entry must be through the bank/PSP-approved secure flow and never be stored by AuraPay.
