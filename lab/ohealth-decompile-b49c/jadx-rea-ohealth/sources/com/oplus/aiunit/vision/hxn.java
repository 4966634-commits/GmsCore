package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBTypicalFragment;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class hxn extends e8k<DBTypicalFragment, TypicalFragmentBean> {
    public final bxn d = this.c.e1();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<TypicalFragmentBean> list) {
        wm4.c("TypicalFragmentStore", "saveSportHealthData size is " + list.size());
        List<DBTypicalFragment> listD = nk8.d(nk8.g(list), DBTypicalFragment.class);
        if (l80.b(listD)) {
            wm4.d("TypicalFragmentStore", "save data dataStatList is null or empty!");
            return 0;
        }
        DBTypicalFragment dBTypicalFragment = listD.get(0);
        int date = dBTypicalFragment.getDate();
        String ssoid = dBTypicalFragment.getSsoid();
        if (date <= 0) {
            wm4.d("TypicalFragmentStore", "date should big than 0, date is " + date);
            return 101001;
        }
        List<DBTypicalFragment> listE = this.d.e(ssoid, date, date);
        if (!l80.b(listE)) {
            wm4.a("TypicalFragmentStore", "current day typicalFragmentList " + listE);
            this.d.j(listE);
        }
        return listD.isEmpty() ? true : true ^ this.d.a(listD).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<TypicalFragmentBean> g(List<DBTypicalFragment> list, DataReadOption dataReadOption) {
        return i25.a.V(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBTypicalFragment> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        wm4.c("TypicalFragmentStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("TypicalFragmentStore", sb.toString());
        return this.d.e(ssoid, h55.i(startTime), h55.i(endTime));
    }
}
