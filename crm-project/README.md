# Service Business CRM | Project Case Study

## Business problem

An appliance-service business needs to carry a job from an initial call through technician assignment, a visit, parts, an estimate or invoice, payment tracking, and technician earnings. Information spread across messages and spreadsheets makes handoffs and financial reconciliation difficult.

## My contribution

I have worked on the CRM's requirements, workflows, implementation iterations, and validation: job intake, scheduling and reassignment, technician visibility, estimates and invoices, deposits, payroll views, and AI-assisted equipment-label recognition. The work connects business rules to practical screens and calculations.

This public section is a case study with independent examples. It does not expose the private application source, customer database, deployment, or account access. Redacted label-test evidence and an anonymized historical QA invoice are presented below. The private application itself is not published.

## Visual showcase

### AI-assisted equipment-label reading

The following are **redacted copies of original photographs and saved extraction results** from an earlier four-image test. Opaque masks cover serial identifiers and related barcodes; image metadata is removed. These are not generated product screens. Results were recorded before redaction; no new AI requests were made on the public images.

| General Electric refrigerator | True commercial refrigerator |
| :---: | :---: |
| <img src="assets/label-01.jpg" alt="Redacted General Electric label photograph" width="340"> | <img src="assets/label-02.jpg" alt="Redacted True commercial refrigerator label photograph" width="340"> |
| **Extracted model:** `PFS22SISDSS` | **Extracted model:** `GDM-43F` |

*Different layouts, viewing angles and printed fields require the reader to distinguish model and serial information from electrical and refrigerant specifications.*

| General Electric refrigerator | Whirlpool dryer |
| :---: | :---: |
| <img src="assets/label-03.jpg" alt="Redacted GE label with spaced model and serial text" width="340"> | <img src="assets/label-04.jpg" alt="Redacted Whirlpool dryer label with MOD and SER fields" width="340"> |
| **Extracted model:** `PSC23MGPA BB` | **Extracted model:** `WED5605MW0` |

| Input | Recorded brand | Recorded model | Serial identifier |
| --- | --- | --- | --- |
| [Label 01](assets/label-01.jpg) | General Electric Company | `PFS22SISDSS` | `[REDACTED]` |
| [Label 02](assets/label-02.jpg) | True | `GDM-43F` | `[REDACTED]` |
| [Label 03](assets/label-03.jpg) | General Electric | `PSC23MGPA BB` | `[REDACTED]` |
| [Label 04](assets/label-04.jpg) | Whirlpool | `WED5605MW0` | `[REDACTED]` |

**Evidence:** the source archive reports **8 of 8 model/serial identifiers matching expected values when whitespace is ignored**, across four photos only. Serial values are withheld here, so their matches cannot be independently rechecked from this public copy. This small historical sample is not a general accuracy benchmark. [Read the saved extraction report](evidence/label-extraction-recorded.json).

**Workflow boundary:** the archive demonstrates image-to-structured-data extraction. It does not document clicking Apply or saving fields into a CRM job. Human review is the intended control before applying suggestions to an equipment record.

### Printable service invoice

<img src="assets/qa-invoice-preview.png" alt="Historical QA service invoice showing charges, tax, deposit and balance due" width="720">

*Anonymized historical CRM QA output dated November 5, 2026: repair total **$308**, including **$8 tax**, less a **$100 test deposit**, leaving **$208 due**. The customer is Demo Customer; original business identity/contact details and trace identifiers were removed. The test address, QA technician and QA model remain.*

[Open the anonymized invoice PDF](assets/qa-invoice.pdf)

This is a redacted copy of the saved test invoice, not a customer payment request or a claim about the latest invoice template. It is separate from the synthetic financial calculation below, which uses different sample amounts. An estimate document and an in-app AI review screen are not included in the supplied archive.

## Workflow and architecture

```mermaid
flowchart TD
    Intake["Job intake"] --> Schedule["Schedule and assign"]
    Schedule --> Visit["Technician visit"]
    Visit --> Quote["Estimate or invoice"]
    Quote --> Payments["Payment tracking"]
    Payments --> Reconcile["Reconciliation and earnings"]
    Visit --> Equipment["Equipment label capture"]
    Equipment --> Review["Review AI suggestions"]
    Review --> Quote
```

| Area | Design concern |
| --- | --- |
| Job management | Allow minimal intake, then add assignment and visit details |
| Technician workflow | Make the address, issue description and visit information easy to reach |
| Scheduling | Preserve reassignment/reschedule history and surface overlaps |
| Financials | Distinguish charges, deposits, remaining balance, and technician earnings |
| Access | Enforce resource ownership and field permissions at the server boundary |
| AI assistance | Suggest model/serial values from a label photo, then require human review |

## Selected independent examples

- [Invoice calculation](examples/invoice-calculation.js): integer cents, tax on parts, a deposit, and a labor-only technician split.
- [Role boundaries](examples/role-permissions.md): a proposed access matrix and server-side enforcement outline.
- [Equipment-label review](examples/equipment-label-review.json): fictional extraction with an uncertain serial number left for review.
- [Synthetic job](examples/synthetic-job.json): a non-personal record illustrating relevant fields.

## Financial assumptions in this sample

The sample uses a configurable demonstration tax rate of 8% on parts only. Labor and service fee are untaxed in this example; this is a sample business rule, not a jurisdictional tax determination. Technician earnings are 50% of labor only. Parts, tax, service fee, and deposits do not increase that amount. A deposit reduces the customer balance; it does not reduce invoice charges or technician earnings. Earnings shown are calculated earnings, not approval to pay.

Refunds, discounts, multiple technicians, payment reversals, and revisits require additional ledger and allocation rules. This simplified excerpt does not represent the complete private payroll implementation.

## AI review boundary

An extracted model is a suggestion. If the model is missing, the user must enter it; an uncertain serial number remains unverified. Save the reviewed value and its provenance rather than silently replacing a confirmed equipment record. The repository includes redacted label-test photographs and sanitized saved extraction results, but no API implementation, API key, or production customer database.

## Scope of evidence

The case study explains the project and the samples illustrate design choices. The four-image archived extraction test is narrowly scoped evidence; it does not establish general model accuracy. No new inference, production audit or security review was performed for this update.
