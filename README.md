# AuraPay

A purple-themed Android UPI app prototype built with Kotlin and Jetpack Compose.

## Current prototype
- Premium purple home screen and custom AuraPay mark
- Quick-action tiles for Scan & Pay, Send Money and Bank
- Recharge and bill categories
- History, Offers and Profile navigation preview
- Clearly labelled demo-only balance and empty transaction state

## Product roadmap
See [Product & Real UPI Readiness](docs/PRODUCT_AND_REAL_UPI_READINESS.md) for the staged feature plan, partner questions, security requirements and production launch gates.

## Build
Open this repository in Android Studio, allow Gradle sync, then run the `app` configuration on an Android device or emulator.

## Important
This repository is a UI prototype only. It does not connect to banks, create UPI IDs, scan payment QR codes, store money, or initiate real transactions. A real UPI launch requires an authorized partner, applicable regulatory/NPCI approvals, security review, certification and written production sign-off. Never add real credentials, OTPs, API secrets, UPI PINs or private keys to this public repository.
