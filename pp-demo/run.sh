#!/bin/sh
# 三個場景都跑一次。需要 Java 17 與 Maven。輸出存 out.txt。
mvn -q -DskipTests package || exit 1
for p in normal nonstatic bppdep initorder; do
  echo "### 場景：$p"
  java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -jar target/pp-demo-1.0.0.jar --spring.profiles.active=$p 2>&1 | grep -v -E "Starting PpDemoApplication|Started PpDemoApplication"
done
