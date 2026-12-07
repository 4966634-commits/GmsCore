package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.snore.SnoreResultBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreResult;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class ypj extends e8k<DBSnoreResult, SnoreResultBean> {
    public final rpj d = this.c.M0();
    public final ijj e = new ijj();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SnoreResultBean> list) {
        if (l80.b(list)) {
            wm4.d("SnoreResultStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SnoreResultStore", "saveSportHealthData size is " + list.size());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (SnoreResultBean snoreResultBean : list) {
            DBSnoreResult dBSnoreResult = new DBSnoreResult();
            dBSnoreResult.setSsoid(snoreResultBean.getSsoid());
            dBSnoreResult.setDate(snoreResultBean.getDate());
            dBSnoreResult.setTimezone(snoreResultBean.getTimezone());
            dBSnoreResult.setSnoreDbBuff(nk8.g(snoreResultBean.getSnoreDbBuff()));
            dBSnoreResult.setSnoreDbBuffLen(snoreResultBean.getSnoreDbBuffLen());
            dBSnoreResult.setSnoreMeanDb(snoreResultBean.getSnoreMeanDb());
            dBSnoreResult.setSnoreMaxDb(snoreResultBean.getSnoreMaxDb());
            dBSnoreResult.setSnoreSumTimeMs(snoreResultBean.getSnoreSumTimeMs());
            dBSnoreResult.setSnoreSumNum(snoreResultBean.getSnoreSumNum());
            dBSnoreResult.setExtension(snoreResultBean.getExtension());
            copyOnWriteArrayList.add(dBSnoreResult);
            if (snoreResultBean.getSnoreDbBuff() != null) {
                this.e.c(new CopyOnWriteArrayList(snoreResultBean.getSnoreDbBuff()));
            }
        }
        return copyOnWriteArrayList.isEmpty() ? true : true ^ this.d.a(copyOnWriteArrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SnoreResultBean> g(List<DBSnoreResult> list, DataReadOption dataReadOption) {
        if (l80.b(list)) {
            wm4.d("SnoreResultStore", "convertList dbList is null or empty!");
            return null;
        }
        wm4.b("SnoreResultStore", "convertList:" + list.size());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (DBSnoreResult dBSnoreResult : list) {
            SnoreResultBean snoreResultBean = new SnoreResultBean();
            snoreResultBean.setSsoid(dBSnoreResult.getSsoid());
            snoreResultBean.setSsoid(dBSnoreResult.getSsoid());
            snoreResultBean.setDate(dBSnoreResult.getDate());
            snoreResultBean.setTimezone(dBSnoreResult.getTimezone());
            snoreResultBean.setSnoreDbBuff(nk8.d(dBSnoreResult.getSnoreDbBuff(), SnoreResultBean.class));
            snoreResultBean.setSnoreDbBuffLen(dBSnoreResult.getSnoreDbBuffLen());
            snoreResultBean.setSnoreMeanDb(dBSnoreResult.getSnoreMeanDb());
            snoreResultBean.setSnoreMaxDb(dBSnoreResult.getSnoreMaxDb());
            snoreResultBean.setSnoreSumTimeMs(dBSnoreResult.getSnoreSumTimeMs());
            snoreResultBean.setSnoreSumNum(dBSnoreResult.getSnoreSumNum());
            snoreResultBean.setExtension(dBSnoreResult.getExtension());
            copyOnWriteArrayList.add(snoreResultBean);
        }
        return copyOnWriteArrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSnoreResult> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        wm4.c("SnoreResultStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SnoreResultStore", sb.toString());
        return this.d.e(ssoid, h55.i(startTime), h55.i(endTime));
    }
}
