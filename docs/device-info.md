# Auth OS – Device Information
## Device Identification
| Property | Value |
|---|---|
| Device | Vivo Y33T |
| Model | V2146 |
| Internal Device Identifier | 2135 |
| Board Platform | Bengal |
| Architecture | ARM64 (aarch64) |
| Chipset | Qualcomm Snapdragon 680 (SM6225) — provisional |
| GPU | Adreno 610 — provisional |
## Current Software
| Property | Value |
|---|---|
| Android Version | 13 |
| Firmware Build | PD2142F_EX_A_13.1.20.0.W30.V000L1 |
| Kernel Version | 4.19.157-perf+ |
| Verified Boot State | Green |
| Bootloader Status | Locked |
## Development Access
| Property | Status |
|---|---|
| ADB | Working |
| USB Debugging | Authorized |
| Fastboot Detection | Not working yet |
| OEM Unlocking Setting | Enabled |
| Actual Bootloader Unlock | Not completed |
## Development Notes
* Device communicates with the Windows development environment through ADB.
* Full AOSP compilation will require a remote Linux build environment.
* Device-specific custom ROM compatibility has not yet been verified.
* No bootloader unlocking or firmware flashing has been performed.
## Important
These details describe the currently observed device configuration. The exact chipset, device tree, kernel source availability, and safe bootloader unlocking procedure still require verification.
