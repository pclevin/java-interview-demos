package demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TxDemoApplication {
    public static void main(String[] args) { SpringApplication.run(TxDemoApplication.class, args); }

    interface Body { void run() throws Exception; }

    @Bean
    CommandLineRunner run(OrderService o, JdbcTemplate jdbc) {
        return args -> {
            scenario(jdbc, "A 內層 REQUIRED 丟例外，外層 catch 吃掉", o::outerSwallow);
            scenario(jdbc, "B 內層改 REQUIRES_NEW，外層 catch", o::outerNewTx);
            scenario(jdbc, "C 外層不 catch，例外往外傳", o::outerNoCatch);
            scenario(jdbc, "D 內層 NESTED（儲存點），外層 catch", o::outerNested);
            scenario(jdbc, "E 內層 REQUIRES_NEW 已提交，之後外層失敗", o::outerFailsAfterNewOk);
            scenario(jdbc, "F 同類別自我呼叫（標了 REQUIRES_NEW）", o::outerSelfCall);
            scenario(jdbc, "G 外層丟受檢例外（預設不回滾）", o::checkedException);
        };
    }

    static void scenario(JdbcTemplate jdbc, String name, Body b) {
        jdbc.update("delete from orders");
        jdbc.update("delete from coupons");
        System.out.println("\n=== 場景 " + name + " ===");
        try { b.run(); System.out.println("  結果：呼叫端正常返回"); }
        catch (Exception e) { System.out.println("  結果：呼叫端收到 " + e.getClass().getSimpleName() + "：" + e.getMessage()); }
        int orders = jdbc.queryForObject("select count(*) from orders", Integer.class);
        int coupons = jdbc.queryForObject("select count(*) from coupons", Integer.class);
        System.out.println("  資料庫：orders=" + orders + "，coupons=" + coupons);
    }
}
