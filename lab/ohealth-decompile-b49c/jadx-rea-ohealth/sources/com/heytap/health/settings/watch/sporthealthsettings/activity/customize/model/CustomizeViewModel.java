package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.model;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.protocol.workout.WorkoutProto$CustomSportsId;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeDataBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeNameBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.model.CustomizeViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.ch4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.zg4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class CustomizeViewModel extends BaseViewModel {
    public MutableLiveData<List<CustomizeBean>> j = new MutableLiveData<>();

    public class a implements Observer<Map<Integer, String>> {
        public final /* synthetic */ CustomizeBean i;
        public final /* synthetic */ List j;
        public final /* synthetic */ int k;
        public final /* synthetic */ MutableLiveData l;
        public final /* synthetic */ LiveData m;

        public a(CustomizeBean customizeBean, List list, int i, MutableLiveData mutableLiveData, LiveData liveData) {
            this.i = customizeBean;
            this.j = list;
            this.k = i;
            this.l = mutableLiveData;
            this.m = liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Map<Integer, String> map) {
            this.i.getCustomizeDataBeans().addAll(CustomizeViewModel.this.D(this.j, this.k, map));
            this.l.postValue(this.i);
            this.m.removeObserver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void o(String str, String str2, String str3, add addVar) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean z = !zIsEmpty;
        boolean z2 = true;
        if (zIsEmpty) {
            addVar.onNext(BaseApplication.a().getString(R$string.settings_customize_sport_name_notnull));
        } else {
            boolean z3 = str.getBytes("UTF-8").length <= 23;
            if (!z3) {
                addVar.onNext(BaseApplication.a().getString(R$string.settings_customize_sport_name_max_new, 23));
            }
            z = z3;
        }
        if (z) {
            List<CustomizeNameBean> listG = zg4.g(str2, str);
            if (listG.size() > 0) {
                if (TextUtils.isEmpty(str3)) {
                    z2 = false;
                    if (!z2) {
                    }
                    z = z2;
                } else {
                    Iterator<CustomizeNameBean> it = listG.iterator();
                    while (it.hasNext()) {
                        if (it.next().getSsid().equals(str3)) {
                            break;
                        }
                    }
                    z2 = false;
                    if (!z2) {
                        addVar.onNext(BaseApplication.a().getString(R$string.settings_customize_sport_name_repeat));
                    }
                    z = z2;
                }
            }
        }
        if (z) {
            addVar.onNext("");
        }
        f2b.c("CustomizeViewModel", "verifyContent()--->" + z);
        addVar.onComplete();
    }

    public static /* synthetic */ void r(CustomizeNameBean customizeNameBean, add addVar) {
        WorkoutProto$CustomSportsId workoutProto$CustomSportsIdBuild = WorkoutProto$CustomSportsId.newBuilder().setId(customizeNameBean.getSsid()).build();
        f2b.c("CustomizeViewModel", "deleteCustomize()--->" + workoutProto$CustomSportsIdBuild.toString());
        lo4.devicePrimary.messageApi.b(new MessageEvent(4, 19, workoutProto$CustomSportsIdBuild.toByteArray()));
        f2b.c("CustomizeViewModel", "deleteCustomize()--->" + zg4.b(customizeNameBean.getSsid()));
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public static /* synthetic */ void u(Runnable runnable, String str) {
        if (TextUtils.isEmpty(str)) {
            runnable.run();
        } else {
            iin.e(str);
        }
    }

    public String[] A() {
        return ch4.i();
    }

    public LiveData<List<CustomizeBean>> B(List<CustomizeBean> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.j.setValue(list);
        return this.j;
    }

    public LiveData<CustomizeBean> C(CustomizeBean customizeBean, List<CustomizeBean> list, int i) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        LiveData<Map<Integer, String>> liveDataG = ch4.g();
        liveDataG.observeForever(new a(customizeBean, list, i, mutableLiveData, liveDataG));
        return mutableLiveData;
    }

    public List<CustomizeDataBean> D(List<CustomizeBean> list, int i, Map<Integer, String> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<CustomizeBean> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getCustomizeDataBeans());
        }
        return ch4.d(arrayList, Integer.valueOf(i), map);
    }

    public void E(CustomizeBean customizeBean) {
        List<CustomizeBean> value = this.j.getValue();
        value.set(customizeBean.getIndex() - 1, customizeBean);
        f2b.c("CustomizeViewModel", "notifyItem()-->" + customizeBean.getIndex());
        this.j.postValue(value);
    }

    public void F(final String str, final String str2, final String str3, final Runnable runnable) {
        n(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.th4
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                CustomizeViewModel.o(str2, str, str3, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.uh4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                CustomizeViewModel.u(runnable, (String) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.vh4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.c("CustomizeViewModel", "verifyContent()--->" + ((Throwable) obj).getMessage());
            }
        }));
    }

    public void v(CustomizeBean customizeBean) {
        List<CustomizeBean> value = this.j.getValue();
        value.add(customizeBean);
        f2b.c("CustomizeViewModel", "addItem()-->" + customizeBean.getIndex());
        this.j.postValue(value);
    }

    public void w(int i, String str) {
        CustomizeBean customizeBeanJ = ch4.j(i, str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(customizeBeanJ);
        this.j.postValue(arrayList);
    }

    public void x(final CustomizeNameBean customizeNameBean) {
        n(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.qh4
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                CustomizeViewModel.r(customizeNameBean, addVar);
            }
        }).D0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.rh4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.c("CustomizeViewModel", "deleteCustomize-->" + ((Boolean) obj));
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.sh4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.g("CustomizeViewModel", "deleteCustomize-->" + ((Throwable) obj).getMessage());
            }
        }));
    }

    public void y(CustomizeBean customizeBean) {
        List<CustomizeBean> value = this.j.getValue();
        value.remove(customizeBean.getIndex() - 1);
        Iterator<CustomizeBean> it = value.iterator();
        int i = 1;
        while (it.hasNext()) {
            it.next().setIndex(i);
            i++;
        }
        f2b.c("CustomizeViewModel", "deleteItem()-->" + customizeBean.getIndex());
        this.j.postValue(value);
    }

    public List<Integer> z() {
        return ch4.h();
    }
}
