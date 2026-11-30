# Spring 交易示範（Spring Boot 3.3.5＋H2）

教學影片「Java面試 02｜Spring 交易：明明 catch 了例外，為什麼還是回滾？」用的示範專案，7 個場景（A～F＋受檢例外）都是真實執行結果。

## 需要
Java 17、Maven。

## 執行
```sh
mvn spring-boot:run
```
程式啟動後依序跑 7 個場景並印出結果，用的是記憶體資料庫 H2，不需要另外安裝資料庫。

程式碼在 `src/main/java/demo/`（`OrderService`、`CouponService`、`TxDemoApplication`）。訂單與優惠券是自己編的範例，與任何真實專案無關。
