# Changelog

<!--
「## <バージョン>」の節が、そのバージョンの更新履歴として Modrinth・CurseForge・GitHub Releases に
公開されます（.github/workflows/publish.yml）。見出しは gradle.properties の mod_version と同じ文字列に
してください。リリースするときは「## Unreleased」をそのバージョンに書き換えます。
0.4.2 が Minecraft 1.18.2 版の最初のリリースです。
0.4.1 は 1.20.1 版だけの修正（Mekanism Neutron Activator 連携）でしたが、1.18.2 版には 0.4.2 で同じ連携を入れています。
-->

## 0.4.2

- First release for Minecraft 1.18.2 (Mekanism 10.2.5).
- The Compact Fusion Reactor works with the Fusion Neutron Activator from Mekanism: Neutron Activator (1.2.3 for Minecraft 1.18.2) placed two blocks below it, like the 1.20.1 version.
- Fixed water and superheated coolant disappearing from the Thermoelectric Boiler.
- Fixed the Thermoelectric Boiler's shape resetting to the default when it is broken and placed again. Configuration Cards now copy the boiler's shape too.
