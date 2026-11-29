"use strict";

// Browser-context excerpts. The caller owns scheduling and iframe selection.
function captureVideoState(video) {
  if (!video || video.tagName !== "VIDEO") {
    throw new TypeError("Expected a video element");
  }
  return {
    observedAtMs: performance.now(),
    currentTime: video.currentTime,
    readyState: video.readyState,
    paused: video.paused,
    ended: video.ended,
    seeking: video.seeking,
    width: video.videoWidth,
    height: video.videoHeight,
    errorCode: video.error ? video.error.code : null
  };
}

function assessPlayback(before, after) {
  if (after.errorCode !== null) return "MEDIA_ERROR_OBSERVED";
  if (after.ended) return "ENDED";
  if (after.paused) return "PAUSED";
  if (after.seeking || before.seeking) return "SEEK_IN_PROGRESS";
  if (after.observedAtMs - before.observedAtMs < 1000) return "OBSERVATION_TOO_SHORT";
  if (after.readyState < 2 || after.width === 0 || after.height === 0) {
    return "WAITING_FOR_MEDIA_DATA";
  }
  return after.currentTime - before.currentTime > 0.1
    ? "PLAYBACK_PROGRESS_OBSERVED"
    : "NO_PLAYBACK_PROGRESS_OBSERVED";
}

// Neither result proves that rendered frames are non-black or audio is audible.
