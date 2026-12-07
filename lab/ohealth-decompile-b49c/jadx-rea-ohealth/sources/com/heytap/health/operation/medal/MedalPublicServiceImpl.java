package com.heytap.health.operation.medal;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.health.operations.router.MedalPublicService;
import com.oplus.aiunit.vision.a9h;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bog;
import com.oplus.aiunit.vision.cr0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iv4;
import com.oplus.aiunit.vision.iz4;
import com.oplus.aiunit.vision.jv4;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.l7l;
import com.oplus.aiunit.vision.ltb;
import com.oplus.aiunit.vision.mf7;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.omb;
import com.oplus.aiunit.vision.pr;
import com.oplus.aiunit.vision.s8h;
import com.oplus.aiunit.vision.shk;
import com.oplus.aiunit.vision.smb;
import com.oplus.aiunit.vision.upi;
import com.oplus.aiunit.vision.vpi;
import com.oplus.aiunit.vision.vro;
import com.oplus.aiunit.vision.vtc;
import com.oplus.aiunit.vision.wa3;
import com.oplus.aiunit.vision.wld;
import com.oplus.aiunit.vision.yb1;
import com.oplus.aiunit.vision.yjn;
import com.oplus.aiunit.vision.zjn;
import com.oplus.aiunit.vision.ztc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Route(path = "/operation/medal")
/* loaded from: classes10.dex */
public class MedalPublicServiceImpl implements MedalPublicService {
    public static final String k = "MedalPublicServiceImpl";
    public Context i;
    public long j = 0;

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void D(String str) {
        l7l l7lVar = new l7l();
        l7lVar.b(new bog(str));
        l7lVar.f(this.i);
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public LiveData<List<MedalListBean>> N() {
        f2b.c(k, "getAchievements()");
        final MutableLiveData<List<MedalListBean>> mutableLiveDataB = smb.a().b();
        HashMap map = new HashMap();
        map.put("ssoid", bm.a().getSsoid());
        ((omb) k3h.b(omb.class)).d(map).D0(mqh.d()).h0(oc0.b()).subscribe(new yb1<List<MedalListBean>>() { // from class: com.heytap.health.operation.medal.MedalPublicServiceImpl.1
            @Override // com.oplus.aiunit.vision.yb1
            public void b(Throwable th, String str) {
                String strT = hnh.m("health_share_preference_medal").t("NewGetMedal");
                if (strT != null && !"".equals(strT)) {
                    try {
                        mutableLiveDataB.setValue((List) new Gson().fromJson(strT, new TypeToken<List<MedalListBean>>() { // from class: com.heytap.health.operation.medal.MedalPublicServiceImpl.1.1
                        }.getType()));
                        return;
                    } catch (Throwable unused) {
                        f2b.b("getHistoryAchievementBeanStrs: fail: " + strT);
                    }
                }
                mutableLiveDataB.setValue(new ArrayList());
            }

            @Override // com.oplus.aiunit.vision.yb1
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public void d(List<MedalListBean> list) {
                if (list == null) {
                    b(new Exception("null body"), "null body");
                    return;
                }
                hnh.m("health_share_preference_medal").B("NewGetMedal", new Gson().toJson(list));
                mutableLiveDataB.setValue(list);
            }
        });
        return mutableLiveDataB;
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void S2() {
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void T0(String str) {
        f2b.c(k, "ackUserMedal: " + str);
        MedalUploadSaveManager.e().u(str);
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void Y0() {
        MedalUploadSaveManager.e().c();
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void h1() {
        MedalUploadSaveManager.e().s(new ArrayList());
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.i = context.getApplicationContext();
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void n(TrackMetaData trackMetaData) {
        l7l l7lVar = new l7l();
        l7lVar.b(new mf7(trackMetaData));
        l7lVar.b(new s8h(trackMetaData));
        l7lVar.b(new a9h(trackMetaData));
        l7lVar.b(new shk());
        l7lVar.b(new vro(trackMetaData));
        l7lVar.b(new vpi(trackMetaData));
        l7lVar.b(new upi(trackMetaData));
        l7lVar.f(this.i);
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void p2(boolean z) {
        f2b.o(k, "setMedalHome start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.j;
        if (z || (j > 1000 && MedalUploadSaveManager.e().k())) {
            this.j = jCurrentTimeMillis;
            l7l l7lVar = new l7l();
            l7lVar.b(new pr());
            l7lVar.b(new wa3());
            l7lVar.b(new iz4());
            l7lVar.b(new oj5());
            l7lVar.b(new ltb());
            l7lVar.b(new vtc());
            l7lVar.b(new ztc());
            l7lVar.b(new wld());
            l7lVar.b(new yjn());
            l7lVar.b(new zjn());
            l7lVar.b(new cr0());
            l7lVar.b(new iv4());
            l7lVar.b(new jv4());
            l7lVar.f(this.i);
        }
    }
}
