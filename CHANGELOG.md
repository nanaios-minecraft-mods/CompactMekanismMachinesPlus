# Changelog

<!--
「## <バージョン>」の節が、そのバージョンの更新履歴として Modrinth・CurseForge・GitHub Releases に
公開されます（.github/workflows/publish.yml）。見出しは gradle.properties の mod_version と同じ文字列に
してください。リリースするときは「## Unreleased」をそのバージョンに書き換えます。
Minecraft 1.21.1 版の 0.4.0 までの履歴は CurseForge の各ファイルのページにあります。
0.4.1 は 1.20.1 版だけの修正（Mekanism Neutron Activator 連携）なので、1.21.1 版にはありません。
-->

## 0.4.2

- Fixed a server crash (that came back every time the world was opened) when a compact machine was placed on a corner of a Thermal Evaporation Plant's top.
- Fixed water disappearing from the Compact Fusion Reactor and the Compact Thermoelectric Boiler when they are broken.
- Mekanism and Mekanism: Generators are now declared as required dependencies, so a missing one is reported by NeoForge instead of causing a crash on startup.
- Fixed water and superheated coolant disappearing from the Thermoelectric Boiler.
- Fixed the Thermoelectric Boiler's shape resetting to the default when it is broken and placed again. Configuration Cards now copy the boiler's shape too.
