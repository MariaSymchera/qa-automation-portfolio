# Maria Symchera | QA Automation & CRM Portfolio

Mobile and web QA automation, visual UI testing, and a service-business CRM. This repository brings together three project areas with code samples, screenshots, and short explanations.

[![Planner checks](https://github.com/MariaSymchera/qa-automation-portfolio/actions/workflows/planner-checks.yml/badge.svg)](https://github.com/MariaSymchera/qa-automation-portfolio/actions/workflows/planner-checks.yml)

| Project | What it demonstrates |
| --- | --- |
| [**1. CRM Project**](#1-crm-project) | AI-assisted equipment-label reading, printable invoices, and service workflows |
| [**2. Web Automation**](#2-web-automation) | Selenium, HTTP link diagnostics, and live-stream failure investigation |
| [**3. Mobile / Visual Automation**](#3-mobile--visual-automation) | Appium screen objects, YOLO detections, bounded action selection, and reporting |

The images below are publication copies: equipment serials are masked, invoice identity/contact fields are anonymized, and application headers or identifiers are removed. The code is independently written portfolio material; recorded evidence is identified separately.

---

## 1. CRM Project

A service-business CRM connecting job intake, scheduling, technician assignment, equipment details, estimates, invoices, deposits, and earnings calculations.

**My contribution:** requirements, workflow design, implementation iterations, and validation of service and financial processes, including AI-assisted data entry.

### AI-assisted equipment-label reading

All four input photographs are shown below. The archived test extracted brand, model, and serial information; serial values are withheld from the public images and report.

| General Electric refrigerator | True commercial refrigerator |
| :---: | :---: |
| <img src="crm-project/assets/label-01.jpg" alt="GE label with serial identifier masked" width="300"> | <img src="crm-project/assets/label-02.jpg" alt="True refrigerator label with serial and barcode masked" width="300"> |
| Recorded model: **PFS22SISDSS** | Recorded model: **GDM-43F** |

| General Electric refrigerator | Whirlpool dryer |
| :---: | :---: |
| <img src="crm-project/assets/label-03.jpg" alt="Second GE label with serial identifier masked" width="300"> | <img src="crm-project/assets/label-04.jpg" alt="Whirlpool label with serial and barcodes masked" width="300"> |
| Recorded model: **PSC23MGPA BB** | Recorded model: **WED5605MW0** |

*These are redacted photographs from an earlier four-image extraction test, not generated application screens. No new inference was run on the masked images. The saved results demonstrate extraction; they do not document applying the values to a CRM job.*

### Printable invoice

<img src="crm-project/assets/qa-invoice-preview.png" alt="Anonymized CRM invoice showing Demo Service CRM, Demo Customer, charges, deposit and balance" width="650">

*Anonymized historical QA invoice: **$308 total**, including **$8 tax**, a **$100 test deposit**, and **$208 remaining**. The displayed business and customer identity/contact fields are demonstration labels.*

[Invoice PDF](crm-project/assets/qa-invoice.pdf) · [Saved extraction results](crm-project/evidence/label-extraction-recorded.json) · [CRM architecture and code examples](crm-project/README.md)

---

## 2. Web Automation

Browser checks using Selenium and explicit waits, HTTP HEAD/GET diagnostics, and video-player observations that support failure investigation.

### Live-stream startup error

![Cropped video player displaying a live-stream startup error](web-automation/assets/live-stream-error.png)

*Recorded player error: “Live Stream not available.” The publication crop excludes the participant name, scores, application header, and navigation. This illustrates a visible startup error; it is not evidence of black-frame detection or proof of the root cause.*

**Selected code:**

- [CatalogPage.java](web-automation/examples/CatalogPage.java) — screen interactions and explicit waits.
- [LinkHealthChecker.java](web-automation/examples/LinkHealthChecker.java) — HEAD requests, limited GET fallback, and transport outcomes.
- [video-readiness.js](web-automation/examples/video-readiness.js) — distinguish playback progress, paused media, and error observations.

[Web automation case study](web-automation/README.md)

---

## 3. Mobile / Visual Automation

Native Android/iOS screen objects and a visual-action policy for UI surfaces without reliable accessibility locators.

### YOLO error detection

![Cropped YOLO detection evidence with an error region and confidence result](mobile-automation/assets/yolo-error-confidence.png)

*Recorded detection: class **error**, confidence **0.84808 (84.8%)**, with a structured bounding box. The application header is cropped out and the call ID is masked. Confidence describes this detection, not overall model accuracy. Coordinates shown in the recorded response refer to the original capture before publication cropping.*

### From observation to a bounded decision

Capture the screen → detect candidate objects → select a permitted action → tap → verify the next state.

[VisualActionPlanner.java](mobile-automation/examples/VisualActionPlanner.java) limits elapsed time, observation count, and tap attempts. Thresholds are configurable: the recorded confidence is below the default **0.85** error threshold, but qualifies when a caller explicitly sets **0.84**. Both cases are covered by the checks.

**Selected code:**

- [SearchScreen.java](mobile-automation/examples/SearchScreen.java) — platform-specific locators behind one screen interface.
- [VisualActionPlannerTest.java](mobile-automation/tests/VisualActionPlannerTest.java) — **16 deterministic unit checks**, including repeated WAIT states and deadline boundaries.
- [FailureClassifier.java](mobile-automation/examples/FailureClassifier.java) — classify observations without inventing a root cause.

[Mobile case study](mobile-automation/README.md) · [Architecture](docs/architecture.md) · [Synthetic investigation summary](reporting/sample-summary.md)

### Optional planner checks

With a full JDK 11+ and Bash, from the repository root:

```bash
bash scripts/check-planner.sh
```

GitHub Actions checks the isolated Java planner on JDK **11 and 21**. This is not a full Appium/Selenium run and does not start devices, browsers, or model inference.

[Validation scope](docs/validation.md) · [Sample boundaries](docs/sample-boundaries.md)
