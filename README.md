# Gquicktap

Quick Tap for GraphiumOS: double tap the back of the phone to run an action.
Settings > System > Gestures > Quick Tap. Off by default.

Add `Gquicktap` to `PRODUCT_PACKAGES` (done in `vendor/graphium/config/common.mk`).

## Origin and license

GPL-3.0, see `LICENSE`. Based on the Quick Tap service (Columbus) by The Proton AOSP Project
and TheParasiteProject, with contributions from DerpFest AOSP. Copyright notices are kept in
each file. Parts derive from ProtonAOSP's ElmyraService, PixelExperience and TapTap by
Kieron Quinn.

## Changes by GraphiumOS (December 2026)

- Renamed to `com.graphium.quicktap`.
- Uses the context hub detector by default.
- Fixed endless recursion and a client leak in the context hub sensor.
- Recents and assistant send key events; partial screenshot removed.
- Boot receiver is no longer exported.
