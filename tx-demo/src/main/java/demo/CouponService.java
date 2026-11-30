package demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class CouponService {
    private final JdbcTemplate jdbc;

    public CouponService(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    static String tx() { return String.valueOf(TransactionSynchronizationManager.getCurrentTransactionName()); }

    /** 預設 REQUIRED：加入外層交易。先寫入一筆再丟 RuntimeException。 */
    @Transactional
    public void sendCoupon() {
        System.out.println("    [inner] sendCoupon 交易名稱 = " + tx());
        jdbc.update("insert into coupons(note) values('coupon')");
        throw new IllegalStateException("發券失敗");
    }

    /** REQUIRES_NEW：獨立交易。 */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void sendCouponNew() {
        System.out.println("    [inner] sendCouponNew 交易名稱 = " + tx());
        jdbc.update("insert into coupons(note) values('coupon')");
        throw new IllegalStateException("發券失敗");
    }

    /** NESTED：儲存點。 */
    @Transactional(propagation = Propagation.NESTED)
    public void sendCouponNested() {
        System.out.println("    [inner] sendCouponNested 交易名稱 = " + tx());
        jdbc.update("insert into coupons(note) values('coupon')");
        throw new IllegalStateException("發券失敗");
    }

    /** REQUIRES_NEW 且成功提交。 */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void sendCouponNewOk() {
        jdbc.update("insert into coupons(note) values('coupon')");
    }
}
