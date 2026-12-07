package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.core.util.Consumer;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.base.switchManager.SpecialSwitchBean;
import com.heytap.health.core.router.providers.IOperatorProvider;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes10.dex */
public class sn6 {

    public class a extends yb1<SpecialSwitchBean> {
        public final /* synthetic */ MutableLiveData i;

        public a(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            un6.b("ECGCardRepository", "querySpecialSwitch, " + str);
            this.i.postValue(null);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(SpecialSwitchBean specialSwitchBean) {
            un6.a("ECGCardRepository", specialSwitchBean != null ? specialSwitchBean.toString() : " SpecialSwitchBean is null");
            if (specialSwitchBean == null) {
                sn6.this.d(0);
            } else {
                hnh.l().z("ecg_measure_type", specialSwitchBean.getSwitchStatus());
            }
            this.i.postValue(specialSwitchBean);
        }
    }

    public class b extends yb1<String> {
        public final /* synthetic */ int i;

        public b(int i) {
            this.i = i;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            un6.b("ECGCardRepository", "syncSpecialSwitch" + str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(String str) {
            hnh.l().z("ecg_measure_type", this.i);
        }
    }

    public static /* synthetic */ void a(Map map, MutableLiveData mutableLiveData, Pair pair) {
        List list = (List) map.get(Boolean.TRUE);
        if ((list == null || list.isEmpty()) && !((Boolean) pair.getFirst()).booleanValue()) {
            un6.b("ECGCardRepository", "ecgRecords 没绑定3代表 取旧数据");
            list = (List) map.get(Boolean.FALSE);
        }
        if (list == null || list.isEmpty()) {
            mutableLiveData.postValue(new ECGRecord());
        } else {
            mutableLiveData.postValue((ECGRecord) list.get(0));
        }
    }

    @SuppressLint({"CheckResult"})
    public void b(final MutableLiveData<ECGRecord> mutableLiveData) {
        final HashMap map = new HashMap();
        ((IOperatorProvider) u1.c().g(IOperatorProvider.class)).H2(new Consumer() { // from class: com.oplus.aiunit.vision.qn6
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                map.putAll((Map) obj);
            }
        }).d(new a04() { // from class: com.oplus.aiunit.vision.rn6
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                sn6.a(map, mutableLiveData, (Pair) obj);
            }
        });
    }

    public void c(MutableLiveData<SpecialSwitchBean> mutableLiveData, int i) {
        String strT = hnh.l().t("user_ssoid");
        String strC = ifi.c(jf8.a(), "oobe_current_mac");
        HashMap map = new HashMap();
        map.put("ssoid", strT);
        map.put("deviceUniqueId", strC);
        map.put("switchType", Integer.valueOf(i));
        ((syl) k3h.b(syl.class)).f(map).D0(mqh.d()).subscribe(new a(mutableLiveData));
    }

    public void d(int i) {
        String strT = hnh.l().t("user_ssoid");
        String strC = ifi.c(jf8.a(), "oobe_current_mac");
        HashMap map = new HashMap();
        map.put("ssoid", strT);
        map.put("deviceUniqueId", strC);
        map.put("switchType", 50);
        map.put("switchStatus", Integer.valueOf(i));
        map.put("customConfig", "");
        ((syl) k3h.b(syl.class)).b(map).D0(mqh.d()).subscribe(new b(i));
    }
}
