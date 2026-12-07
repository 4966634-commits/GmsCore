package com.oplus.aiunit.vision;

import com.coui.appcompat.reddot.COUIHintRedDot;
import com.heytap.health.operation.weekreport.reportlist.WeeklyDetailBean;
import com.heytap.health.operation.weekreport.reportlist.WeeklyListActivity;
import com.heytap.health.operation.weekreport.reportlist.WeeklyListBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class zgp implements ygp {
    public WeeklyListActivity i;

    public class a extends yb1<List<WeeklyListBean>> {
        public final /* synthetic */ ArrayList i;

        public a(ArrayList arrayList) {
            this.i = arrayList;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            zgp.this.i.ua();
            f2b.c("WeeklyListPresenter", "onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<WeeklyListBean> list) {
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    HashMap map = new HashMap();
                    map.put("startTime", list.get(i).getStartTime());
                    map.put("endTime", list.get(i).getEndTime());
                    map.put("weekCode", list.get(i).getWeekCode());
                    this.i.add(map);
                }
                zgp.this.i.sa(this.i);
                zgp.this.i.va();
            }
        }
    }

    public class b extends yb1<WeeklyDetailBean> {
        public final /* synthetic */ COUIHintRedDot i;

        public b(COUIHintRedDot cOUIHintRedDot) {
            this.i = cOUIHintRedDot;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(WeeklyDetailBean weeklyDetailBean) {
            if (weeklyDetailBean.getStatus() != 0) {
                this.i.setVisibility(8);
            } else {
                this.i.setPointMode(1);
                this.i.setVisibility(0);
            }
        }
    }

    public zgp(WeeklyListActivity weeklyListActivity) {
        this.i = weeklyListActivity;
        weeklyListActivity.wa(this);
    }

    @Override // com.oplus.aiunit.vision.ygp
    public void h0(String str, COUIHintRedDot cOUIHintRedDot) {
        HashMap map = new HashMap();
        map.put("ssoid", bm.a().getSsoid());
        map.put("weekCode", str);
        ((wdd) ((bhp) k3h.b(bhp.class)).a(map).D0(mqh.d()).h0(oc0.b()).P0(kfh.a(this.i))).subscribe(new b(cOUIHintRedDot));
    }

    @Override // com.oplus.aiunit.vision.ygp
    public void x(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        map.put("ssoid", bm.a().getSsoid());
        map.put("pageNo", Integer.valueOf(i));
        map.put("pageSize", Integer.valueOf(i2));
        ((wdd) ((bhp) k3h.b(bhp.class)).b(map).D0(mqh.d()).h0(oc0.b()).P0(kfh.a(this.i))).subscribe(new a(arrayList));
    }
}
