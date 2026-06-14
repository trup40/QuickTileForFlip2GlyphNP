# Flip to Glyph (Nothing OS)

A lightweight, native Quick Settings tile for Nothing OS that allows you to instantly toggle the "Flip to Glyph" feature directly from your status bar—**without root**.

Built specifically for Nothing Phones, this app avoids the need for heavy automation tools (like Tasker or MacroDroid) and acts as a native system component.

## ✨ Features

* **Native Integration:** Runs as a standard Android `TileService`. It seamlessly blends with your existing Quick Settings panel.
* **Zero Battery Drain:** Uses a `ContentObserver` that only listens to system changes when the Quick Settings panel is pulled down. It sleeps completely in the background.
* **Ultra Lightweight:** The entire APK is around **140KB**. No bloated UI libraries, no background tracking, no unnecessary dependencies.
* **Two-Way Sync:** If you toggle the setting from the device's main Settings menu, the Quick Settings tile immediately updates its visual state.
* **Rootless Operation:** Only requires a one-time ADB permission grant.

## 🚀 Installation

1. Download the latest `app-release.apk` from the [Releases](../../releases) tab.
2. Install the APK on your Nothing Phone.
3. Open the app once to view the setup instructions.

## 🔑 Granting Permission (Required)

Because the "Flip to Glyph" setting resides in Android's protected `Settings.Global` database, the app needs the `WRITE_SECURE_SETTINGS` permission. **This cannot be granted via a standard prompt.**

You must grant this permission using ADB from your computer (or locally via an app like aShell/Termux if rooted):

adb shell pm grant com.eagle.fliptoglyph android.permission.WRITE_SECURE_SETTINGS

*(Tip: You can just open the app and tap the command to instantly copy it to your clipboard without any blank spaces!)*

## ⚙️ How to Add the Tile

1. Pull down your notification shade twice to reveal the full Quick Settings panel.
2. Tap the **Edit (Pencil)** icon.
3. Scroll down to find the **"Flip to Glyph"** tile.
4. Drag and drop it into your active tiles area.

## 🛠️ Technical Details for Nerds

The Nothing OS system framework uses a specific, hardcoded key for this feature. Interestingly, it contains a typo from the original developers: `led_effect_gestures_flip_ebable` (notice the "ebable"). This app targets that exact Global database key to toggle the feature directly.


## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

**Disclaimer:** This application modifies global system settings. It is provided "as is", without warranty of any kind. The developer is not responsible for any unexpected system behavior.
---

## ☕ Donate

This project is free and open-source. If you find this useful and would like to support the development process, you can buy me a coffee using the crypto addresses below! 🚀

### 🪙 Crypto Donations

| Coin | Network | Wallet Address |
| :--- | :--- | :--- |
| **USDT (Tether)** | **TRC20** (Tron) | `TWxJVQ3PBCd8ZJJVkX2joe8WRGcSCdh8Ws` |
| **BTC (Bitcoin)** | Bitcoin (Bech32)| `bc1q7207qk3wk94a94xvxx43lxawsg69zpm0atvtd8` |
| **ETH (Ethereum)** | ERC20 | `0x1f5A2e35752c6f01c753F334292Fc7635Caeef56` |
| **BNB** | **BSC** (BEP20) | `0x93845c5Fb889C36E072B5683f1616C625C2deBe7` |

> [!IMPORTANT]
> Please ensure that the **Network** selection matches the table exactly. Using the wrong network may result in a permanent loss of funds.

---
**⭐ Star this repository if you find it useful!**
