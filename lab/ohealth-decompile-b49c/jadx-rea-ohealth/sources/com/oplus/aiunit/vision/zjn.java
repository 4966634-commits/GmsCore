package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class zjn extends nb1 {

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ List i;
        public final /* synthetic */ List j;
        public final /* synthetic */ CountDownLatch k;

        public a(List list, List list2, CountDownLatch countDownLatch) {
            this.i = list;
            this.j = list2;
            this.k = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            List list = (List) commonBackBean.getObj();
            MedalListBean medalListBeanG = zjn.this.g();
            int iE = cao.e(medalListBeanG.getCode());
            int totalSteps = (list == null || list.size() <= 0) ? 0 : ((SportDataStat) list.get(0)).getTotalSteps();
            if (totalSteps >= iE * 10000 && cao.a(medalListBeanG)) {
                if (k48.k().l()) {
                    this.i.add(cao.f(medalListBeanG, totalSteps, 1, 0));
                    this.j.add(medalListBeanG);
                    zjn.this.k();
                } else {
                    f2b.o(zjn.this.a, "MedalNotificationHelper");
                    new rmb(jf8.a(), medalListBeanG.getName());
                }
            }
            this.k.countDown();
        }
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) throws InterruptedException {
        String ssoid = bm.a().getSsoid();
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(System.currentTimeMillis());
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setDataTable(1002);
        dataReadOption.setGroupUnitType(8);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new a(list, list2, countDownLatch));
        try {
            countDownLatch.await(200L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            f2b.g(this.a, e.toString());
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_day_step");
    }
}
