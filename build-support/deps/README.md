# 編譯用 API

此目錄的 JAR 供 Maven 編譯器解析外部型別與成員簽章。它們使用 `system` scope，不得由 shade、assembly 或其他封裝步驟加入 ArcadeGames 成品。

`provided-api-stubs.jar` 提供共用的 Bukkit、外掛及第三方 API metadata，不含 `net.minecraft`、CraftBukkit 或 ArcadeGames 類別。平台模組另外選用對應的 `stubs-*.jar`，同次編譯只能使用一份平台 stub。伺服器執行時仍由實際 API／伺服器提供這些類別。

| 平台群組 | 編譯用 JAR |
| --- | --- |
| LATEST，CraftBukkit `v1_18_R2` | `stubs-latest-v1_18_R2.jar` |
| LATEST，CraftBukkit `v1_19_R3` | `stubs-latest-v1_19_R3.jar` |
| LATEST，CraftBukkit `v1_20_R4` | `stubs-latest-v1_20_R4.jar` |
| LATEST，CraftBukkit `v1_21_R7` | `stubs-latest-v1_21_R7.jar` |
| LATEST，未帶版本的 CraftBukkit 第一組 | `stubs-latest-modern-a.jar` |
| LATEST，未帶版本的 CraftBukkit 第二組 | `stubs-latest-modern-b.jar` |
| LEGACY，CraftBukkit `v1_8_R3` | `stubs-legacy-v1_8_R3.jar` |
| LEGACY，CraftBukkit `v1_12_R1` | `stubs-legacy-v1_12_R1.jar` |

`modern-a` 與 `modern-b` 只是區分兩套不同 NMS API 的建置群組名稱。這兩組都直接參照未帶版本的 CraftBukkit 套件；名稱不推定 Minecraft 版本。

## 來源與驗證

API metadata 以本機快取中的 Spigot API 1.8.8／1.20.1、Paper API 1.20.1、BungeeCord Chat、Guava、Netty、Gson、Authlib、Brigadier、Commons Lang 等真實依賴為底稿，另參考既有 MBedwars、HBedwars 重建專案的編譯用繼承定義。缺少的第三方類別及 NMS 成員，從兩版原始 ArcadeGames JAR 的 descriptor、`invokeinterface`、`new`、父類別與介面等 bytecode 證據補入。這些補入定義只滿足編譯，沒有實作外部服務行為。

產生器位於 `tools/dependencies/ArcadeStubGenerator.java`。`GenProvidedStubs.java` 改編自既有 MBedwars 工具，使用 ASM 9.9.1 以讀取 Java 21 classfile。ASM 的 `asm-util` 與 `asm-analysis` 取自 Maven Central；其餘 ASM 套件取自同版 Maven 快取。

已觀察到原始 LATEST 含有 11 組同 owner、方法名稱與參數，卻具有不同回傳型別的跨版本 NMS 方法。隔離平台 stub 可讓每組保留自己的精確 JVM descriptor，避免單份 union API 改變呼叫目標。

產出時已以 ASM 檢查全部類別結構；`CheckStubCoverage.java` 另確認兩版全部非 NMS 呼叫，以及八組平台中的外部方法／欄位，都能在所選 stub 及其父型別鏈找到精確 descriptor。這項檢查不代表外部 API 的執行行為已驗證，也不取代重建 JAR 的 ABI、語意及差異行為驗證。

原始名稱分組與依賴閉包見 `tools/dependencies/adapter-groups-with-suppliers.json`；類別與成員參照清單見同目錄的 `inventory.json`、`nms-usage.json`，產物雜湊見 `artifact-inventory.json`。

## 最終來源編譯檢查

`tools/dependencies/verify_platform_sources.py` 以 `javac --release 17 -encoding UTF-8 -proc:none -implicit:none -Xpkginfo:always` 分別編譯八組正式平台來源。每組 classpath 使用已從來源編出的 `common`、對應 `platform-api-*`，以及本目錄的共用 stub 與單一平台 stub。結果保存在 `tools/dependencies/final-source-compile.json` 和 `final-check/<group>/javac.log`。

2026-12-03 已觀察八組皆為 `exit=0`、`errors=0`。LATEST 各組 19 個來源檔，LEGACY 兩組各 23 個來源檔。這項檢查不使用原始外掛 JAR 作為編譯 classpath。

最後修復了三種編譯 metadata 問題。Guava `Predicate.test(T)` 依真實 Guava 21 API 保持 default 方法，避免合併 stub 產生第二個抽象 SAM；舊版 `PacketPlay*.a(PacketDataSerializer)` 保留 `IOException` 宣告，使原來源的 catch 可編譯；NMS 建構子與 Java 關鍵字編譯別名依各組原 bytecode 的精確 descriptor 剪裁，避免不同映射版本的多載歧義。

平台 stub 仍保留 seed 簽章解析需要的其他 namespaced 型別定義，供 javac 完成泛型與繼承 metadata 解析。這不代表重建外掛引用了那些伺服器版本；實際引用由成品 bytecode 驗證。同一編譯 classpath 仍只能選一份平台 stub。
