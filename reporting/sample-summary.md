# Synthetic QA Summary

**Illustrative report only. No tests were run to produce these results.**

| Platform | Total | Passed | Failed |
| --- | ---: | ---: | ---: |
| Android | 6 | 5 | 1 |
| iOS | 6 | 5 | 1 |
| Web | 8 | 7 | 1 |
| **Total** | **20** | **17** | **3** |

| Check | Platform | Observed category | Next investigation step |
| --- | --- | --- | --- |
| Open catalog item | Android | EXPECTED_STATE_TIMEOUT | Review the last captured state and transition timing |
| Open item details | iOS | APP_ERROR_OBSERVED | Inspect the captured message and device/application logs |
| Video playback progress | Web | NO_PLAYBACK_PROGRESS_OBSERVED | Inspect media state, player context and network evidence |

## Example notification body

> Demo QA summary: 17/20 passed; 3 failures across Android, iOS and Web. Two checks require UI evidence review; one needs player/network investigation. See the result table for observed categories and next steps.

This is a rendered example of a notification body. It was not sent to Slack. Categories support triage and do not establish a common root cause.
