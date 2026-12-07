package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.option.DataInsertOption;
import com.oplus.aiunit.vision.h8l;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes7.dex */
public class kal {
    public static final String a = "kal";

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
        }
    }

    public void a(List<h8l.a> list, int i) {
        if (list == null || list.isEmpty()) {
            f2b.o(a, "sport detail is null");
            return;
        }
        ArrayList arrayList = new ArrayList();
        ListIterator<h8l.a> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            h8l.a next = listIterator.next();
            SportDataDetail sportDataDetail = new SportDataDetail();
            sportDataDetail.setSsoid(hnh.l().t("user_ssoid"));
            sportDataDetail.setDeviceUniqueId(xim.i());
            sportDataDetail.setStartTimestamp(h55.h(next.d * 1000));
            sportDataDetail.setEndTimestamp(h55.h(next.d * 1000) + 60000);
            sportDataDetail.setSteps(next.a);
            sportDataDetail.setCalories((long) (next.b * 1000.0d));
            sportDataDetail.setDistance((int) (next.c * 1000.0d));
            sportDataDetail.setAltitudeOffset(0);
            sportDataDetail.setSportMode(i);
            sportDataDetail.setDeviceType("Phone");
            arrayList.add(sportDataDetail);
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1001);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new a());
    }
}
