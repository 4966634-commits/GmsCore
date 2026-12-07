package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSportStat;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class s8h extends nb1 {
    public TrackMetaData d;

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ long i;
        public final /* synthetic */ MedalListBean j;
        public final /* synthetic */ List k;
        public final /* synthetic */ List l;

        public a(long j, MedalListBean medalListBean, List list, List list2) {
            this.i = j;
            this.j = medalListBean;
            this.k = list;
            this.l = list2;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            List list = (List) commonBackBean.getObj();
            long totalDistance = 0;
            if (list != null && list.size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    totalDistance += ((OneTimeSportStat) it.next()).getTotalDistance();
                }
            }
            if (totalDistance < this.i * 1000 || !cao.a(this.j)) {
                return;
            }
            this.k.add(cao.f(this.j, (int) totalDistance, 1, 0));
            this.l.add(this.j);
            s8h.this.k();
        }
    }

    public s8h(TrackMetaData trackMetaData) {
        this.d = trackMetaData;
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) throws InterruptedException {
        TrackMetaData trackMetaData = this.d;
        if (trackMetaData != null) {
            if (trackMetaData.getSportMode() == 2 || this.d.getSportMode() == 10) {
                MedalListBean medalListBeanG = g();
                long jE = cao.e(medalListBeanG.getCode());
                String ssoid = bm.a().getSsoid();
                DataReadOption dataReadOption = new DataReadOption();
                dataReadOption.setSsoid(ssoid);
                dataReadOption.setStartTime(0L);
                dataReadOption.setEndTime(System.currentTimeMillis());
                dataReadOption.setReadSportMode(11);
                dataReadOption.setDataTable(1005);
                dataReadOption.setGroupUnitType(8);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new a(jE, medalListBeanG, list, list2));
                try {
                    countDownLatch.await(200L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    f2b.g(this.a, e.toString());
                }
                f(list, list2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_all_runmile");
    }
}
