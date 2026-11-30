# ACID 示範（MySQL 8.4＋InnoDB）

教學影片「MySQL 交易四大特性 ACID」用的實測程式。四個場景都是真實執行結果。

## 需要
- Docker（Docker Desktop 或 Docker Engine）
- 一個 POSIX shell（Linux／macOS／Windows 的 Git Bash）

## 執行
```sh
docker compose up -d      # 啟動 MySQL，等約 30 秒
sh run.sh                 # 跑四個場景，輸出與 out.txt 相同
docker compose down -v    # 用完清掉
```

## 四個場景
| 場景 | 示範什麼 |
|---|---|
| A 原子性 | 轉帳到一半 ROLLBACK，餘額回到原狀 |
| C 一致性 | CHECK 約束擋下讓餘額變負數的修改 |
| I 隔離性 | 交易 T1 讀到快照，T2 提交後 T1 仍讀到舊值（REPEATABLE READ） |
| D 持久性 | 提交後 `docker kill`（SIGKILL）強制中斷，重啟後資料還在 |

資料表是自己建的 `account`，與任何真實專案無關。
