package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes10.dex */
public class a9h extends nb1 {
    public TrackMetaData d;
    public List<MedalListBean> e = new ArrayList();

    public class a implements Comparator<MedalListBean> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MedalListBean medalListBean, MedalListBean medalListBean2) {
            return cao.e(medalListBean.getCode()) - cao.e(medalListBean2.getCode());
        }
    }

    public a9h(TrackMetaData trackMetaData) {
        this.d = trackMetaData;
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        TrackMetaData trackMetaData = this.d;
        if (trackMetaData != null) {
            if ((trackMetaData.getSportMode() == 2 || this.d.getSportMode() == 10) && this.d.getTotalDistance() >= 1000) {
                MedalListBean medalListBeanG = g();
                int iE = cao.e(medalListBeanG.getCode());
                long jF = xmb.f(medalListBeanG.getRemark());
                if (this.d.getAvgPace() <= iE * 60 && cao.a(medalListBeanG)) {
                    list.add(cao.f(medalListBeanG, jF, 1, 0));
                    this.e.add(medalListBeanG);
                    k();
                }
                f(list, list2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void l(List<MedalUploadBean> list, List<MedalListBean> list2) {
        if (this.e.size() <= 0) {
            return;
        }
        Collections.sort(this.e, new a());
        f2b.b("RunSpeed: " + this.e);
        list2.add(this.e.get(0));
        if (this.e.size() > 1) {
            for (int i = 1; i < this.e.size(); i++) {
                this.e.get(i).setAckStatus(1);
            }
            smb smbVarA = smb.a();
            List<MedalListBean> list3 = this.e;
            smbVarA.c(list3.subList(1, list3.size()));
        }
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_run_speed");
    }
}
