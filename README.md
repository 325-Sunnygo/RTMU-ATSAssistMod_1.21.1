# RTMU-ATSAssistMod_1.21.1

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62b47a)](https://www.minecraft.net/)
[![RTMUnofficial](https://img.shields.io/badge/RTMUnofficial-1.1.0%EF%BD%9E-ffb6ca)](https://github.com/325-Sunnygo/RealTrainModUnofficial)
[![NeoForge](https://img.shields.io/badge/NeoForge-21.1%EF%BD%9E-e07a2e)](https://neoforged.net/)
[![Fabric](https://img.shields.io/badge/Fabric-0.16.14%EF%BD%9E-c6a97a)](https://fabricmc.net/)
[![Release](https://img.shields.io/github/v/release/325-Sunnygo/RTMU-ATSAssistMod_1.21.1?label=Release&color=2ea44f)](https://github.com/325-Sunnygo/RTMU-ATSAssistMod_1.21.1/releases/latest)

## 概要 / About

地上子や保安装置を使った列車制御を、簡単に組むことができるmodです。<br>
ATSAssistModの1.21.1移植版で、RealTrainModUnofficialの追加modです。<br>
<br>
Lets you easily build train control using ground units and train protection systems.<br>
This is a port of ATSAssistMod to 1.21.1 and an add-on for RealTrainModUnofficial.<br>
<br>
このmodは Claude Code、Codex を使用して制作しています。<br>
This mod was made using Claude Code and Codex.

## 注意事項 / Notice

導入や更新の前に、**必ずワールドデータのバックアップを取ってください**。<br>
このmodの使用によって生じた損害や損失について、作者は一切責任を負いません。<br>
<br>
**Make sure to back up your world data** before installing or updating this mod.<br>
The author is not responsible for any damage or loss caused by using this mod.

## ダウンロード / Download

- [最新リリース / Latest Release](https://github.com/325-Sunnygo/RTMU-ATSAssistMod_1.21.1/releases/latest)
- [RTMU本体 / RealTrainModUnofficial](https://github.com/325-Sunnygo/RealTrainModUnofficial/releases/latest) (必須 / Required)

## 機能 / Features

### ● 地上子

通過した列車へ、速度制限や停止位置などの情報を送ります。右クリックで種類と設定を選びます<br>
Sends information such as speed limits and stop positions to passing trains. Right-click to choose its type and settings.

- ATC : 速度制限の予告、解除、リセット / Speed limit notice, cancel and reset
- TASC : 停止位置の予告、補正、停止位置、解除 / Stop position notice, correction, stop position and cancel
- ATO : 出発信号、速度変更、解除 / Departure signal, speed change and cancel
- 列車の状態設定、保安装置の切り替え、ATACSの無効化 / Set train state, switch protection system, disable ATACS

### ● 保安装置セレクター

列車に乗って使い、保安装置を選びます<br>
Use it while riding a train to select the train protection system.

構内、ATACS、ATS-Ps、R-ATS、Rn-ATS、開放 (なし) から選べます。

### ● IFTTTブロック

「条件」と「動作」を組み合わせて、自動の仕掛けを作ります<br>
Combines conditions and actions to build automatic mechanisms.

- 条件 / Conditions : RS信号入力、列車検知、両数、速度、TrainDataMap、進行方向、踏切障検
- 動作 / Actions : RS信号出力、音声再生、コマンド実行、ブロック設置、TrainDataMap、信号、JavaScript

### ● DataMapエディタ

列車に乗って使い、その列車のDataMapを編集します<br>
Use it while riding a train to edit its DataMap.

## 導入方法 / How to install

[RTMU本体](https://github.com/325-Sunnygo/RealTrainModUnofficial) **1.1.0以降**を導入した状態で、使うローダーに合う `.jar` を同じ `mods` フォルダに入れます。<br>
Install [RealTrainModUnofficial](https://github.com/325-Sunnygo/RealTrainModUnofficial) **1.1.0 or later** first, then put the `.jar` for your loader into the same `mods` folder.

- NeoForge : `RTMU-ATSAssistMod_1.21.1-neoforge-x.x.x.jar`
- Fabric : `RTMU-ATSAssistMod_1.21.1-fabric-x.x.x.jar` ※1

※1:[Fabric API](https://modrinth.com/mod/fabric-api) も必要です。<br>
[Fabric API](https://modrinth.com/mod/fabric-api) is also required.

## 開発 / Development

[RTMU本体のリポジトリ](https://github.com/325-Sunnygo/RealTrainModUnofficial)の直下に、`atsa` という名前で置いてビルドします。Java 21が必要です。<br>
Clone this repository into the [RealTrainModUnofficial repository](https://github.com/325-Sunnygo/RealTrainModUnofficial) as `atsa` and build it there. Java 21 is required.

```sh
git clone https://github.com/325-Sunnygo/RealTrainModUnofficial.git
cd RealTrainModUnofficial
git clone https://github.com/325-Sunnygo/RTMU-ATSAssistMod_1.21.1.git atsa
./gradlew :atsa:assemble                 # NeoForge
(cd fabric && ./gradlew :atsa:assemble)  # Fabric
```

## クレジット / Credits

- ATSAssistMod : Kaiz_JP
- 1.21.1への移植 / Port to 1.21.1 : [325-Sunnygo](https://github.com/325-Sunnygo)

## License

原作のライセンスと著作者表示を引き継いでいます。<br>
This port keeps the original **GPL-3.0** license and author attribution. See [LICENSE](LICENSE) for details.
