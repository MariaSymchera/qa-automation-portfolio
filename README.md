# Maria Symchera | QA Automation & Business Applications

I build mobile and web test automation and tools that help teams understand failures. My experience includes Java, Appium, Selenium, TestNG, Cucumber, computer vision, OCR, and test reporting. I also work on a service-business CRM covering scheduling, invoices, technician workflows, and AI-assisted data entry.

This portfolio presents independently authored, illustrative code samples and engineering case studies. It is designed for code review and discussion; it is not a complete application or test framework. The isolated visual planner has executable unit checks. Code examples use fictional data. The visual showcase below also includes user-supplied evidence: redacted CRM test photographs, an anonymized historical QA invoice, and a redacted YOLO detection screenshot. No private source repository or customer database is included.

[![Planner checks](https://github.com/MariaSymchera/qa-automation-portfolio/actions/workflows/planner-checks.yml/badge.svg)](https://github.com/MariaSymchera/qa-automation-portfolio/actions/workflows/planner-checks.yml)

## Explore the work

| Project | Engineering focus | Start here |
| --- | --- | --- |
| **Mobile Automation** | Appium screen objects, bounded waits, visual action selection, failure classification | [Mobile case study](mobile-automation/README.md) |
| **Web Automation** | Selenium page objects, HTTP link diagnostics, video readiness and evidence | [Web case study](web-automation/README.md) |
| **Service Business CRM** | Role boundaries, job lifecycle, financial calculations, human review of AI output | [CRM case study](crm-project/README.md) |
| **Reporting** | Structured failure categories and a concise investigation summary | [Synthetic report](reporting/sample-summary.md) |

## How visual automation works

Capture the screen and detect candidate controls or error regions.
Choose a permitted action within explicit time, observation and tap budgets.
Capture the next state, verify the outcome, and preserve evidence when a check stops.

```mermaid
flowchart TD
    Capture["Capture screen"] --> Detect["Detect objects"]
    Detect --> Decide{"Evaluate policy"}
    Decide -->|Eligible control| Tap["Tap control"]
    Tap --> Verify{"Verify next state"}
    Verify -->|Continue sequence| Capture
    Verify -->|Expected state| Done["Complete check"]
    Decide -->|Wait within limits| Capture
    Decide -->|Error or budget reached| Evidence["Stop and retain evidence"]
```

The Java planner demonstrates the decision step; the device adapter owns capture, inference, coordinate conversion, tap execution, and verification. [Architecture details](docs/architecture.md).

## Project highlights

### Visual UI automation — error detection

![YOLO error detection with confidence and a structured bounding-box result](mobile-automation/assets/yolo-error-confidence.png)

**From screenshot to structured evidence:** the detector identifies an `error` region with confidence **0.84808 (84.8%)**, returning a class label and bounding box. This is one recorded detection, not an overall model-accuracy result. [Explore the mobile automation case study →](mobile-automation/README.md#recorded-visual-detection)

### Service CRM — AI-assisted label reading and invoice output

| Redacted equipment-label input | CRM invoice produced during QA |
| :---: | :---: |
| <img src="crm-project/assets/label-01.jpg" alt="GE label with its serial masked, from an archived extraction test" width="300"> | <img src="crm-project/assets/qa-invoice-preview.png" alt="QA invoice with a 308 dollar total, 100 dollar deposit and 208 dollar balance" width="400"> |
| Recorded extraction: **General Electric Company · PFS22SISDSS** | **$308 total · $100 test deposit · $208 balance** |

Four redacted label photographs and a sanitized extraction report show the input-to-structured-data step. Serial identifiers are withheld. The historical test invoice has anonymized identity and contact fields. [View all four examples and the anonymized invoice PDF →](crm-project/README.md#visual-showcase)

## Selected examples

- [VisualActionPlanner.java](mobile-automation/examples/VisualActionPlanner.java): chooses an action from detections and stops repeated input when the screen does not change.
- [SearchScreen.java](mobile-automation/examples/SearchScreen.java): keeps platform-specific locators behind one screen interface.
- [LinkHealthChecker.java](web-automation/examples/LinkHealthChecker.java): separates HTTP failures from network errors and falls back from HEAD to GET only for unsupported HEAD requests.
- [video-readiness.js](web-automation/examples/video-readiness.js): observes playback progress without treating readiness as proof of visible content.
- [invoice-calculation.js](crm-project/examples/invoice-calculation.js): calculates invoices and technician earnings using integer cents and explicit business assumptions.

## How I approach engineering work

I separate test intent from device interaction, use bounded waits, preserve evidence before cleanup, and distinguish a failed check from its possible cause. For business workflows, I make permissions and financial rules explicit. AI-extracted values remain suggestions until a person reviews them.

The case studies describe my experience and design decisions. The code shows simplified demonstrations of selected ideas; the code's interfaces, labels, thresholds, amounts, and identifiers were created for this portfolio. The visual showcase is separately identified as recorded evidence. No accuracy, coverage, or performance claims are inferred from the samples.

## Review or run the planner checks

The portfolio can be reviewed without setup. To check the isolated Java policy, use a **full JDK 11 or newer** and Bash from the repository root:

```bash
bash scripts/check-planner.sh
```

The script compiles only the planner and its dependency-free test harness. It runs **16 unit checks** covering bounded waits, deadlines, tap budgets, terminal states, detection validation, and confidence thresholds. No Appium, devices, browsers, model weights, credentials, or external libraries are required. [Test source](mobile-automation/tests/VisualActionPlannerTest.java) · [Validation details](docs/validation.md).


GitHub Actions runs these isolated checks on JDK 11 and 21 for pushes and pull requests. The badge links to actual workflow results; it is not a claim that the full mobile or web framework was executed.

## Professional context

My professional work includes building mobile and web automation frameworks, introducing visual UI checks for surfaces without useful locators, investigating real-device failures, and producing regular test summaries. The CRM extends that experience into scheduling, financial workflows, and AI-assisted data entry. This portfolio demonstrates selected approaches with independent code; it does not publish the private frameworks or claim their results as measurements of these samples.

## Reading notes

No credentials, device access, or installation is required to read the examples. The optional planner checks require a full JDK. Java samples use Java 11 language features; the screen examples reference Appium/Selenium/TestNG APIs but omit dependency wiring and driver setup. The code's detector inputs and OCR fixture are illustrative; the selected screenshot and CRM extraction archive are recorded evidence. Trained weights and training datasets are not included.

See [architecture](docs/architecture.md), [sample boundaries](docs/sample-boundaries.md), and [sample inventory](docs/sample-inventory.md).
