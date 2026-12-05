\# Auth OS – Device Compatibility Research



\## Target Device



| Property | Value |

|---|---|

| Device | Vivo Y33T |

| Model | V2146 |

| Internal Device Identifier | 2135 |

| Platform | Qualcomm Bengal |

| Android Version | 13 |

| Architecture | ARM64 |



\## Research Findings



\### 1. Device Identification



\- The device reports model V2146.

\- The internal device identifier is 2135.

\- The board platform reports `bengal`.

\- The firmware build is `PD2142F\_EX\_A\_13.1.20.0.W30.V000L1`.

\- SM6225 (Snapdragon 680) is a likely chipset identification, but requires further confirmation from authoritative hardware sources.



\### 2. Device Tree



\- No verified device tree for the exact V2146 / 2135 variant has been located.

\- Device trees for related Vivo models must not be assumed compatible.

\- Exact hardware configuration and partition information require further investigation.



\### 3. Kernel Source



\- The device currently runs kernel version `4.19.157-perf+`.

\- No verified matching kernel source repository has been located.

\- Kernel compatibility and build configuration remain unknown.



\### 4. Vendor Files



\- Matching vendor blobs have not been located or verified.

\- Hardware-specific components such as camera, modem, graphics and sensors require further investigation.



\### 5. Bootloader Status



\- The device currently reports a locked bootloader.

\- Verified Boot state is green.

\- OEM unlocking setting is enabled, but actual bootloader unlocking has not been completed.

\- A safe, documented unlocking procedure for the exact V2146 variant has not been verified.



\## Development Strategy



Until device compatibility is established:



1\. Continue Auth OS development using AOSP source code.

2\. Investigate Android framework customisation.

3\. Use an Android Emulator for initial testing.

4\. Research exact device-specific source code and hardware support.

5\. Avoid bootloader unlocking, firmware flashing and partition modifications until a verified procedure and recovery plan are available.



\## Compatibility Assessment



| Requirement | Status |

|---|---|

| Device identification | Identified |

| Chipset | Likely SM6225; confirmation pending |

| Device tree | Not located |

| Kernel source | Not located |

| Vendor blobs | Not verified |

| Bootloader unlocking | Not verified |

| Safe installation procedure | Not established |

| Emulator development | Planned |



\## Research Conclusion



The Vivo Y33T (V2146) is the intended physical test device for Auth OS. However, a compatible device tree, kernel source, vendor files and safe bootloader unlocking procedure have not yet been established.



Therefore, initial Auth OS development will target the Android Emulator rather than the physical device.



\## Important Safety Note



No bootloader unlocking, firmware flashing or partition modification has been performed as part of this project.



Device compatibility must be independently verified before attempting any physical-device installation.



\## Research Status



Phase 1: Device investigation – In progress.

