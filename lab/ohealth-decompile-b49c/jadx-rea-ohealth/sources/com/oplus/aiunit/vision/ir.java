package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.health.operations.router.MedalPublicService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class ir implements io {
    public Context i;
    public jo j;
    public kq3 k = new kq3();
    public List<MedalListBean> l = new ArrayList();
    public LiveData<List<MedalListBean>> m;

    public ir(Context context, jo joVar) {
        this.i = context;
        this.j = joVar;
        joVar.setPresenter(this);
    }

    public final void O(List<MedalListBean> list) {
        this.l = list;
        this.j.D5(list);
    }

    @Override // com.oplus.aiunit.vision.io
    public void W(MedalListBean medalListBean) {
        String strT = hnh.m("health_share_preference_medal").t("AllMedalState");
        if (strT == null || strT.equals("")) {
            iin.d(this.i.getString(com.heytap.health.home.impl.R$string.home_achievement_error));
            hnh.m("health_share_preference_medal").B("AllMedalState", "");
        } else {
            u1.c().a("/operation/MedalDetailsActivity").withSerializable("singleMedal", medalListBean).withString("biEventType", "0").navigation(v9k.a());
        }
        if (medalListBean == null || !medalListBean.homeNeedRedDot()) {
            return;
        }
        medalListBean.setAckStatus(1);
        ((MedalPublicService) u1.c().a(ymd.a()).navigation()).T0(medalListBean.getCode());
        this.j.D5(this.l);
    }

    @Override // com.oplus.aiunit.vision.io
    public void k0() {
        f2b.u("AchievementPresenter", "getAchievements()");
        if (this.m != null) {
            ((MedalPublicService) u1.c().a(ymd.a()).navigation()).N();
            return;
        }
        LiveData<List<MedalListBean>> liveDataN = ((MedalPublicService) u1.c().a(ymd.a()).navigation()).N();
        this.m = liveDataN;
        Object obj = this.i;
        if (obj instanceof LifecycleOwner) {
            liveDataN.observe((LifecycleOwner) obj, new Observer() { // from class: com.oplus.aiunit.vision.hr
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    this.i.O((List) obj2);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.io
    public void onDestroy() {
        this.j = null;
        this.k.d();
    }

    public final void u() {
        ArrayList arrayList = new ArrayList();
        for (MedalListBean medalListBean : this.l) {
            if (medalListBean.homeNeedRedDot()) {
                medalListBean.setAckStatus(1);
                arrayList.add(medalListBean.getCode());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((MedalPublicService) u1.c().a(ymd.a()).navigation()).T0((String) it.next());
        }
        if (arrayList.size() > 0) {
            this.j.D5(this.l);
        }
    }

    @Override // com.oplus.aiunit.vision.io
    public void w() {
        u1.c().a("/operation/MedalWallActivity").navigation(this.i);
        u();
    }
}
