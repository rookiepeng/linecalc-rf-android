<img src="./play-store/graphics/feature_graphic.png" width="720" alt="LineCalc RF">

# LineCalc RF

<a href="https://play.google.com/store/apps/details?id=com.rookiedev.microwavetools"><img src="https://play.google.com/intl/en_us/badges/images/generic/en-play-badge.png" height="70"></a>

A transmission line calculator for RF/microwave engineers.

## Background

This project started as a part-time hobby during my undergraduate studies. I was taking an RF/Microwave circuits course at the time, and Android was just emerging as a mobile platform. It was a natural exercise to combine what I was learning in class — transmission line theory and microwave circuit design — with the challenge of building an Android app from scratch.

The project has been kept alive and occasionally updated ever since.

## Features

- **Analyze** mode: calculate electrical parameters from physical dimensions
- **Synthesize** mode: calculate physical dimensions from electrical parameters, solving for the dimension you pick
- **Interactive diagrams**: editing a field highlights the matching part of the line; tap a label on the diagram to jump to its field
- **Loss**: effective dielectric constant, conductor loss (Wheeler's incremental inductance rule, with Hammerstad surface roughness) and dielectric loss, in dB per length and over the line
- **More results**: guided wavelength, propagation delay and skin depth
- **Frequency sweep**: plot Z0, εeff or loss against frequency, with a tap-and-drag cursor; export the data as CSV
- **Saved designs**: name and keep any calculator's inputs, then reopen, rename or delete them
- **Share**: send a text summary of the inputs and results
- **Quick tools**: VSWR / return loss / reflection coefficient / mismatch loss, dBm / mW / volts (50 Ω), and a quarter-wave transformer that hands off to microstrip synthesis
- **Presets**: common substrates, metals and copper weights fill in εr, tanδ, H, σ and T
- **Units**: mil, mm or cm for dimensions; MHz or GHz for frequency
- **Coupled lines**: synthesize from Z0 and k, or from the even and odd mode impedances
- Values are saved between sessions; Material 3 design with dark mode and dynamic color

## Supported Transmission Lines

- Microstrip Line
- Coupled Microstrip Line
- Stripline
- Coupled Stripline
- Coplanar Waveguide
- Grounded Coplanar Waveguide
- Coaxial
- Asymmetric (Offset) Stripline
- Coupled (Edge-Coupled) Coplanar Waveguide, with differential and common mode impedance
- Twisted Pair and parallel wires, with wire gauge presets
- Rectangular Waveguide (TE10, with standard WR sizes)

## Screenshots

<img src="./play-store/screenshots/phone/phone_1.png" width="200" alt="Microstrip line after Synthesize">
<img src="./play-store/screenshots/phone/phone_2.png" width="200" alt="Editing the substrate height highlights it on the diagram">
<img src="./play-store/screenshots/phone/phone_3.png" width="200" alt="Coupled microstrip line parameters">
<img src="./play-store/screenshots/phone/phone_4.png" width="200" alt="Coaxial line in dark mode">
<img src="./play-store/screenshots/phone/phone_5.png" width="200" alt="Navigation drawer listing the line types">
<img src="./play-store/screenshots/phone/phone_6.png" width="200" alt="Results with loss, guided wavelength and delay">
<img src="./play-store/screenshots/phone/phone_7.png" width="200" alt="Frequency sweep of loss with a cursor">

<img src="./play-store/screenshots/tablet/tablet_1.png" width="400" alt="Microstrip line on a tablet">
<img src="./play-store/screenshots/tablet/tablet_2.png" width="400" alt="Coupled coplanar waveguide on a tablet with the gap highlighted">
<img src="./play-store/screenshots/tablet/tablet_3.png" width="400" alt="Frequency sweep on a tablet">
<img src="./play-store/screenshots/tablet/tablet_4.png" width="400" alt="Coaxial line on a tablet in dark mode">
<img src="./play-store/screenshots/tablet/tablet_5.png" width="400" alt="Quick tools on a tablet">

## Requirements

- Android 11 (API level 30) or higher
- Java 17 to build

## Building the Project

This project requires the Android SDK and Java 17. Build using the Gradle wrapper scripts provided:

```sh
./gradlew build
```

On Windows, use:

```sh
gradlew.bat build
```

Run the calculator tests with:

```sh
./gradlew :mobile:testDebugUnitTest
```

Every calculator is checked against independent implementations of the published theory, exact closed forms, textbook examples and physical limits; see the [validation report](docs/validation.md).

## Project Structure

- `mobile/src/main/java/.../libs/` — the transmission line models and calculators
- `mobile/src/main/java/.../ui/` — the Jetpack Compose UI: one shared calculator screen, line diagrams and theme
- `play-store/` — Google Play listing: `listing.md` (store text), `graphics/` (icon and feature graphic) and `screenshots/` (phone and tablet)
- `design/` — source artwork: the logo and the SVGs behind some of the app icons
- `docs/` — the calculator validation report

## Privacy

The app collects no personal data. See the [Privacy Policy](PRIVACY.md).

## License

Copyright © Zhengyu Peng. All rights reserved. This project is no longer open source; the source code may not be used, copied, modified or distributed without permission.
