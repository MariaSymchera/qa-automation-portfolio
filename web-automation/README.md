# Web Automation

## Context and contribution

My web QA work includes Selenium-based browser checks, link validation, streamed-video checks, and investigation summaries. A useful check should tell the reviewer what was observed and what evidence to inspect next.

These independent examples use fictional routes and a generic page model.

| Sample | Decision illustrated |
| --- | --- |
| [CatalogPage.java](examples/CatalogPage.java) | Keep explicit waits and selectors in the page object |
| [CatalogScenario.java](examples/CatalogScenario.java) | Express an assertion independently of interaction details |
| [LinkHealthChecker.java](examples/LinkHealthChecker.java) | Use HEAD first, fall back for 405/501, retain the final URI and method |
| [video-readiness.js](examples/video-readiness.js) | Distinguish playback progress from loading, buffering and media errors |

## Recorded player error

![Cropped player startup error](assets/live-stream-error.png)

*The player displays a live-stream startup error. The publication crop removes the participant name, scores, application header and navigation. It illustrates the error state only; it does not prove the failure cause or that an automated black-frame check ran.*

## Link health

The HTTP example follows normal redirects and bounds connect/request duration. A successful response means that the endpoint responded successfully to that method, not that its UI is correct. A 401 or 403 is retained as an HTTP result; it is not automatically interpreted as a broken link. Transport failures have no fabricated HTTP status.

GET fallback is limited to servers reporting that HEAD is unsupported. The sample does not handle authenticated sessions, JavaScript navigation, response-body validation, or retry policies.

## Video investigation

The browser excerpt compares two observations of the same video element. Advancing playback time with adequate readyState is useful evidence, but does not prove that frames contain visible content or that audio plays. Pixel analysis would be a separate check, with permissions, cross-origin restrictions, expected dark scenes, and content variation taken into account.

For an embedded player, an integration would first select the correct iframe. This excerpt assumes that the caller already has access to the video element. It does not bypass cross-origin restrictions.

## Evidence

Preserve the URL or synthetic route, observation timestamps, playback state, HTTP result where relevant, and a screenshot/video reference. A media error does not by itself prove which vendor or network component caused it.

These are code-review samples. Dependencies, driver setup, browser execution, and live stream access are intentionally outside this repository.
