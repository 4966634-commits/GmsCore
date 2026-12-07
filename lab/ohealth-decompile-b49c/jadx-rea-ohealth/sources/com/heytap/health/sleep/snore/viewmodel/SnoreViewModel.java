package com.heytap.health.sleep.snore.viewmodel;

import android.annotation.SuppressLint;
import android.text.format.DateFormat;
import androidx.lifecycle.ViewModel;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.sleep.bean.SleepBloodDayBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g0j;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pij;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.qpj;
import java.util.List;

/* loaded from: classes11.dex */
public class SnoreViewModel extends ViewModel {
    public final String i = "SnoreViewModel";
    public final OLiveData<SleepBloodDayBean> m = new OLiveData<>();
    public final qpj j = new qpj();
    public final g0j k = new g0j();
    public final pij l = new pij();

    @SuppressLint({"CheckResult"})
    public OLiveData<SleepBloodDayBean> p(long j, long j2) {
        f2b.o("SnoreViewModel", "getSleepBloodDayBean: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", j2)));
        this.j.c(j, j2).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.xqj
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.r((List) obj);
            }
        });
        return this.m;
    }

    public final /* synthetic */ void r(List list) throws Throwable {
        this.m.postValue(this.l.c(list));
    }

    public final /* synthetic */ Boolean s(Throwable th) throws Throwable {
        f2b.o("SnoreViewModel", "saveSnoreDbList throwable:" + th.getMessage());
        return Boolean.FALSE;
    }

    public ocd<Boolean> t(List<SnoreDbBuff> list) {
        return this.k.h1(list).n0(new g98() { // from class: com.oplus.aiunit.vision.yqj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.s((Throwable) obj);
            }
        });
    }
}
