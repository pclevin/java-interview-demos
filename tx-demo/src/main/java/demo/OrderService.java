package demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final JdbcTemplate jdbc;
    private final CouponService inner;

    public OrderService(JdbcTemplate jdbc, CouponService inner) { this.jdbc = jdbc; this.inner = inner; }

    private void saveOrder() { jdbc.update("insert into orders(note) values('order')"); }

    /** 場景 A：內層 REQUIRED 丟例外，外層 catch 吃掉。 */
    @Transactional
    public void outerSwallow() {
        System.out.println("  [outer] outerSwallow 交易名稱 = " + CouponService.tx());
        saveOrder();
        try { inner.sendCoupon(); }
        catch (Exception e) { System.out.println("  [outer] 捕捉到：" + e.getMessage() + "（只記 log，略過）"); }
    }

    /** 場景 B：內層改 REQUIRES_NEW，外層再 catch。 */
    @Transactional
    public void outerNewTx() {
        saveOrder();
        try { inner.sendCouponNew(); }
        catch (Exception e) { System.out.println("  [outer] 捕捉到：" + e.getMessage()); }
    }

    /** 場景 C：外層不 catch，例外往外傳。 */
    @Transactional
    public void outerNoCatch() {
        saveOrder();
        inner.sendCoupon();
    }

    /** 場景 D：NESTED 儲存點。 */
    @Transactional
    public void outerNested() {
        saveOrder();
        try { inner.sendCouponNested(); }
        catch (Exception e) { System.out.println("  [outer] 捕捉到：" + e.getMessage()); }
    }

    /** 場景 E：REQUIRES_NEW 內層已成功提交，之後外層失敗回滾。 */
    @Transactional
    public void outerFailsAfterNewOk() {
        saveOrder();
        inner.sendCouponNewOk();
        throw new IllegalStateException("外層後面失敗");
    }

    /** 場景 F：同類別自我呼叫，REQUIRES_NEW 不會生效。 */
    @Transactional
    public void outerSelfCall() {
        System.out.println("  [outer] outerSelfCall 交易名稱 = " + CouponService.tx());
        saveOrder();
        try { this.selfInner(); }
        catch (Exception e) { System.out.println("  [outer] 捕捉到：" + e.getMessage()); }
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void selfInner() {
        System.out.println("    [self ] selfInner（標了 REQUIRES_NEW）交易名稱 = " + CouponService.tx());
        jdbc.update("insert into coupons(note) values('coupon')");
        throw new IllegalStateException("發券失敗");
    }

    /** 場景 G：受檢例外預設不回滾。 */
    @Transactional
    public void checkedException() throws Exception {
        saveOrder();
        throw new Exception("受檢例外");
    }
}
