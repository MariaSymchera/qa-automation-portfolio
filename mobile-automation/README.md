# Mobile Automation

## Context and contribution

My mobile QA work includes building automation for native Android and iOS applications, organizing repeatable checks, and investigating failures on remote real devices. I have worked with Java, Appium, TestNG, Cucumber, visual object detection, and OCR, as well as device-cloud and reporting integrations.

This section demonstrates selected design ideas on a fictional application. The examples were independently written for this portfolio.

## Recorded visual detection

![Detected error region with a structured YOLO response](assets/yolo-error-confidence.png)

*User-supplied detection screenshot, with its application header cropped out and call ID masked: the model identifies an error-message region and returns a structured result for downstream automation or reporting.*

| Returned field | Observed value | Meaning |
| --- | --- | --- |
| Label | `error` | Predicted object class |
| Class ID | `3` | Numeric class identifier in this model |
| Confidence | `0.84808` (**84.8%**) | Confidence score for this particular detection |
| Bounding box | `x1=0, y1=0.08842, x2=0.99485, y2=0.18215` | Recorded normalized coordinates from the original capture, before publication cropping |

Confidence is not the percentage of tests passed or a measured probability that the application is broken. This one observation is not a Precision/Recall/mAP evaluation. The result establishes that an error region was detected; it does not establish the error's root cause.

The published screenshot has been cropped for privacy; the recorded coordinates refer to the original capture, not the cropped display. The screenshot uses normalized coordinates, while the independent Java planner below accepts pixel-space boxes. An adapter would convert coordinates against the same screenshot dimensions before applying that policy. The default error threshold is the named constant `DEFAULT_ERROR_THRESHOLD = 0.85`, so this recorded `0.84808` result is below it. A caller can explicitly choose `0.84`, in which case this result qualifies. Unit checks cover both decisions. Thresholds are demonstration policy choices, not tuned recommendations; the screenshot is evidence of detection, not a recording of this independent policy executing.

## Design decisions

| Problem | Approach | Example |
| --- | --- | --- |
| Android and iOS expose different locators | Keep locators inside screen objects and share scenario intent | [SearchScreen.java](examples/SearchScreen.java) |
| A rendered surface has no useful accessibility locators | Select actions from bounding boxes supplied by a detector adapter | [VisualActionPlanner.java](examples/VisualActionPlanner.java) |
| Repeated taps make a slow screen harder to diagnose | Wait for a caller-supplied stable state signature to change; cap attempts | [VisualActionPlanner.java](examples/VisualActionPlanner.java) |
| OCR can misread text | Treat recognition as evidence for review, with an explicit confidence gate | [OCR example](examples/ocr-observation.json) |
| Generic failures hide useful context | Preserve structured outcomes without pretending to know the root cause | [FailureClassifier.java](examples/FailureClassifier.java) |
| Scenarios become implementation-heavy | Keep the feature focused on observable behavior | [search.feature](examples/search.feature) |

## Bounded sequence and configurable policy

| Limit | Default or source | Behavior |
| --- | --- | --- |
| Error confidence | `DEFAULT_ERROR_THRESHOLD = 0.85` | An eligible error stops the sequence |
| Control confidence | `DEFAULT_CONTROL_THRESHOLD = 0.80` | Gates Continue and Start candidates |
| Elapsed time | `DEFAULT_TIMEOUT = 30 seconds` | Stops on the next observation at or after the deadline |
| Observations | `DEFAULT_MAX_OBSERVATIONS = 60` | Every decision, including WAIT, consumes this budget |
| Taps | Constructor argument | Issued tap decisions consume the tap budget |

Create one planner per sequence. Terminal decisions stay terminal. The planner never sleeps or polls by itself; its caller must bound capture/inference calls and polling intervals. A deadline cannot interrupt a blocked device or detector API call.

[16 deterministic unit checks](tests/VisualActionPlannerTest.java) use an injected monotonic clock, so no test sleeps. From the repository root: `bash scripts/check-planner.sh`. See [validation scope](../docs/validation.md).

## Visual interaction flow

A device adapter captures a screenshot. A detector returns labels, confidence values, and pixel-space boxes. A policy selects a candidate or asks the caller to wait. The device adapter performs an allowed tap, captures another screenshot, and checks the expected outcome.

The planner has no YOLO runtime or Appium dependency. It demonstrates the decision boundary between detection and interaction. An actual integration must validate capture freshness, orientation, image scaling, and device coordinates before tapping. Its state signature should represent meaningful UI change, not animated pixels.

The example gives error detection priority, then Continue, then Start. It deliberately avoids speculative center taps. Thresholds and labels are fictional choices for the sample.

## Investigation and evidence

For a failed check, I would retain the scenario name, platform, elapsed time, failure category, and a screenshot reference. A reported error is an observed symptom; an application log or network trace may still be needed to determine its cause. Screenshots must be captured before the session is cleaned up.

## Scope

The code samples are excerpts for review. They do not start sessions, enroll passkeys, access real user accounts, or run inference. A user-selected screenshot documents one previous visual detection; no training collage, trained weights, source application, or internal log archive is included. The independent planner has executable unit checks; no mobile sessions or new inference were performed for this portfolio update.
