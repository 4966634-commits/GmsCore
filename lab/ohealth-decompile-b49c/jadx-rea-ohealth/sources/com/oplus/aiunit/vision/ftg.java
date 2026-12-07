package com.oplus.aiunit.vision;

import com.heytap.health.relax.bean.RelaxDayBean;
import java.util.List;

/* loaded from: classes11.dex */
public class ftg extends et8<RelaxDayBean> {
    public ftg(int i, long j, ct8 ct8Var) {
        super(i, j, ct8Var);
    }

    @Override // com.oplus.aiunit.vision.et8
    public void j() {
        if (this.n.size() > 0) {
            RelaxDayBean relaxDayBean = (RelaxDayBean) this.n.get(0);
            if (relaxDayBean.isUndue()) {
                rtg.a("RelaxDayPaging", "restore first data");
                relaxDayBean.setStyle(0);
            }
            RelaxDayBean relaxDayBean2 = (RelaxDayBean) this.n.get(r4.size() - 1);
            if (relaxDayBean2.isUndue()) {
                rtg.a("RelaxDayPaging", "restore end data");
                relaxDayBean2.setStyle(0);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.et8
    public void p() {
        if (!this.p) {
            rtg.a("RelaxDayPaging", "add left loading data bean");
            ((RelaxDayBean) this.n.get(0)).setStyle(1);
        }
        if (this.q || this.n.size() < 30) {
            return;
        }
        rtg.a("RelaxDayPaging", "add right loading data bean");
        List<T> list = this.n;
        ((RelaxDayBean) list.get(list.size() - 1)).setStyle(1);
    }
}
