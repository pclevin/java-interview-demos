#!/bin/sh
# MySQL 8.4 ACID demo (Docker). Output is pasted into the video as real results.
M="docker exec -i acid-demo mysql -uroot -pdemo123 --table bank"
q(){ echo "$1" | $M 2>&1 | grep -v Warning; }
echo "### 0 setup"
q "DROP TABLE IF EXISTS account; CREATE TABLE account(id INT PRIMARY KEY, owner VARCHAR(10), balance INT NOT NULL, CONSTRAINT chk_balance CHECK (balance >= 0)) ENGINE=InnoDB; INSERT INTO account VALUES (1,'Amy',1000),(2,'Ben',500);"
q "SELECT * FROM account;"
echo "### A atomicity: transfer then rollback"
q "START TRANSACTION; UPDATE account SET balance=balance-300 WHERE id=1; SELECT id,owner,balance FROM account; ROLLBACK; SELECT id,owner,balance FROM account;"
echo "### C consistency: constraint rejects negative"
q "UPDATE account SET balance=balance-2000 WHERE id=1;"
q "SELECT id,owner,balance FROM account;"
echo "### I isolation: snapshot read"
( echo "START TRANSACTION; SELECT 'T1 first read' AS step, balance FROM account WHERE id=1; DO SLEEP(4); SELECT 'T1 second read' AS step, balance FROM account WHERE id=1; COMMIT; SELECT 'T1 after commit' AS step, balance FROM account WHERE id=1;" | $M 2>&1 | grep -v Warning ) &
sleep 2
q "UPDATE account SET balance=900 WHERE id=1; SELECT 'T2 committed' AS step, balance FROM account WHERE id=1;"
wait
echo "### D durability: one transaction (2 UPDATE + COMMIT), then kill -9"
q "START TRANSACTION; UPDATE account SET balance=balance-100 WHERE id=1; UPDATE account SET balance=balance+100 WHERE id=2; COMMIT; SELECT id,owner,balance FROM account;"
docker kill acid-demo >/dev/null && echo "mysqld killed (SIGKILL)"
docker start acid-demo >/dev/null; sleep 25
q "SELECT id,owner,balance FROM account;"
echo "### D2 crash recovery log (tail)"
docker logs acid-demo 2>&1 | grep -i -E "crash|recover|redo|InnoDB: Starting|Applying batch|rolled back|ready for connections" | tail -12
q "SELECT @@autocommit AS autocommit, @@transaction_isolation AS isolation, @@innodb_flush_log_at_trx_commit AS flush_log, @@sync_binlog AS sync_binlog;"
