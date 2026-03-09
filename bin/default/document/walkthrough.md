# Ecuador E-Invoicing Microservice — Walkthrough

## Overview

Created a complete Java Quarkus microservice that replicates Ecuador's electronic invoicing logic from Odoo Enterprise's `l10n_ec_edi` module, using **gRPC** and **Hexagonal Architecture**.

## Architecture

```mermaid
graph LR
    A[gRPC Client] -->|proto messages| B[EcInvoicingGrpcService<br/>Inbound Adapter]
    B --> C[AccessKeyGenerator<br/>Domain Service]
    B --> D[XmlBuilders<br/>Outbound Adapter]
    B --> E[XadesBesSigner<br/>Outbound Adapter]
    B --> F[SriSoapClient<br/>Outbound Adapter]
    D --> G[SRI-compliant XML]
    E --> H[Signed XML]
    F --> I[SRI Web Service]
```

## Project Structure

| Layer | Package | Key Files |
|-------|---------|-----------|
| **Domain** | `domain.model.*` | `DocumentType`, `VatRate`, `TaxSupport`, `TaxInfo`, `Company`, `Partner`, `AccessKey`, `AuthorizationResult` |
| **Domain Services** | `domain.service` | `AccessKeyGenerator`, `CheckDigitCalculator` (mod-11) |
| **Ports** | `domain.port.in/out` | `SriClientPort`, `XmlSignerPort`, `XmlGeneratorPort`, `CheckAuthorizationUseCase` |
| **XML Builders** | `infrastructure.adapter.out.xml` | `InvoiceXmlBuilder`, `CreditNoteXmlBuilder`, `DebitNoteXmlBuilder`, `PurchaseLiquidationXmlBuilder`, `WithholdXmlBuilder`, `CommonXmlHelper` |
| **Signature** | `infrastructure.adapter.out.signature` | `XadesBesSigner` (XAdES-BES / RSA-SHA1) |
| **SRI Client** | `infrastructure.adapter.out.sri` | `SriSoapClient` (SOAP reception + authorization) |
| **gRPC** | `infrastructure.adapter.in.grpc` | `EcInvoicingGrpcService` (9 endpoints) |
| **Config** | `infrastructure.config` | `SriConfig` (test/production URLs) |

## gRPC Endpoints (9 total)

| Endpoint | Document Type |
|----------|--------------|
| `GenerateInvoice` | Factura (01) |
| `GenerateCreditNote` | Nota de Crédito (04) |
| `GenerateDebitNote` | Nota de Débito (05) |
| `GeneratePurchaseLiquidation` | Liquidación de Compra (03) |
| `GenerateWithhold` | Comprobante de Retención (07) |
| `CheckAuthorization` | Query SRI authorization status |
| `CancelDocument` | Check if still authorized |
| `GenerateAccessKey` | Generate 49-digit access key only |
| `GenerateSignedXml` | Generate + sign without sending |

## Build Verification

```
> Task :quarkusGenerateCode
> Task :compileJava

BUILD SUCCESSFUL in 2m 25s
6 actionable tasks: 6 executed
```

## Key Logic Ported from Odoo

- **Access Key** (49 digits): `date(8) + docType(2) + RUC(13) + env(1) + entity(3) + emission(3) + seq(9) + filler(8) + type(1) + checkDigit(1)`
- **Check Digit**: Modulo 11 weighted sum algorithm
- **VAT Rates**: 0%, 5%, 8%, 12%, 13%, 14%, 15% with SRI subtax codes
- **Withhold VAT codes**: 0%→7, 10%→9, 20%→10, 30%→1, 50%→11, 70%→2, 100%→3
- **SRI Flow**: Send XML → `validarComprobante` (RECIBIDA/DEVUELTA) → `autorizacionComprobante` (AUTORIZADO/NO AUTORIZADO)
- **Digital Signature**: XAdES-BES with RSA-SHA1, C14N canonicalization, PKCS12 keystore

## How to Run

```bash
cd ec-einvoicing-service
conda run -n ocr ./gradlew quarkusDev
# gRPC server starts on port 9090
```
