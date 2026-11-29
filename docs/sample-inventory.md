# Sample inventory

| File | Kind | Included boundary |
| --- | --- | --- |
| `mobile-automation/examples/SearchScreen.java` | Appium excerpt | Locators and explicit waits; no driver setup |
| `mobile-automation/examples/search.feature` | Gherkin specification | Scenario only; no step bindings |
| `mobile-automation/examples/VisualActionPlanner.java` | Java policy | Detection input to action decision; no inference or tap execution |
| `mobile-automation/examples/FailureClassifier.java` | Java classification | Explicit observed signals to category |
| `mobile-automation/examples/ocr-observation.json` | Synthetic fixture | Example of a review-required OCR observation |
| `web-automation/examples/CatalogPage.java` | Selenium excerpt | UI interactions and waits |
| `web-automation/examples/CatalogScenario.java` | TestNG assertion excerpt | Intent and assertion; no runner |
| `web-automation/examples/LinkHealthChecker.java` | Java HTTP excerpt | HEAD/GET and transport-result handling |
| `web-automation/examples/video-readiness.js` | Browser JavaScript | Observation and playback assessment |
| `crm-project/examples/invoice-calculation.js` | JavaScript calculation | Cents, parts tax, deposit, labor earnings |
| `crm-project/examples/role-permissions.md` | Design example | Role/field boundaries and authorization outline |
| `crm-project/examples/equipment-label-review.json` | Synthetic fixture | Suggested values and review state |
| `crm-project/examples/synthetic-job.json` | Synthetic fixture | Non-personal job and charge data |
| `reporting/sample-summary.md` | Synthetic report | Example totals and triage directions |

## Recorded visual evidence

| File | Kind | Included boundary |
| --- | --- | --- |
| `crm-project/assets/label-01.jpg` through `label-04.jpg` | Redacted input photographs | Archived four-image test; serials and barcodes masked |
| `crm-project/evidence/label-extraction-recorded.json` | Recorded extraction report | Saved responses with serial values removed; no new inference |
| `crm-project/assets/qa-invoice.pdf` | Anonymized historical QA output | Identity and contacts removed; not a payment request |
| `crm-project/assets/qa-invoice-preview.png` | PDF rendering | Preview rendered from the anonymized PDF |
| `mobile-automation/assets/yolo-error-confidence.png` | Recorded detection screenshot | Call ID masked; one detection, not a benchmark |
| `web-automation/assets/live-stream-error.png` | Cropped recorded player error | Participant name, scores, header and navigation excluded; not root-cause evidence |
