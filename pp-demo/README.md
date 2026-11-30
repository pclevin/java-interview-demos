# BFPP／BPP 執行順序示範（Spring Boot 3.4.4＋Spring Framework 6.2）

教學影片「Java面試 04｜面試題｜Spring BeanFactoryPostProcessor 與 BeanPostProcessor 有什麼不同？」用的示範專案。四個場景都是真實執行結果，輸出存在 `out.txt`。

## 需要
Java 17、Maven。

## 執行
```sh
sh run.sh
```
或自己選場景：
```sh
mvn -DskipTests package
java -jar target/pp-demo-1.0.0.jar --spring.profiles.active=normal
```

| 場景（profile） | 看什麼 |
|---|---|
| `normal` | BFPP 先執行並改 Bean 定義；Bean 實例化後，BPP 在初始化方法前後各呼叫一次 |
| `nonstatic` | 回傳 BFPP 的 `@Bean` 方法沒加 `static`，啟動時會印 INFO 提醒 |
| `bppdep` | BPP 的建構子依賴另一個 Bean，啟動時會印 WARN（not eligible for getting processed by all BeanPostProcessors） |
| `initorder` | 同一個 Bean 同時用 `@PostConstruct`、`afterPropertiesSet`、`init-method` 初始化，看與自訂 BPP 前後的實際順序 |

程式碼在 `src/main/java/demo/`。類別與例子都是自己編的，與任何真實專案無關。
