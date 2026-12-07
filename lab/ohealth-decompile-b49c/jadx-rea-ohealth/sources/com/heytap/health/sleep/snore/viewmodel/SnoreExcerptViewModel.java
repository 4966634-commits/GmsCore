package com.heytap.health.sleep.snore.viewmodel;

import android.annotation.SuppressLint;
import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h98;
import com.oplus.aiunit.vision.mlj;
import com.oplus.aiunit.vision.nt1;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.omj;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.ykj;
import java.util.List;
import java.util.Objects;

/* loaded from: classes11.dex */
public class SnoreExcerptViewModel extends BaseViewModel {
    public final String j = "SnoreExcerptViewModel";
    public final OLiveData<List<ykj>> m = new OLiveData<>();
    public final OLiveData<Boolean> n = new OLiveData<>();
    public final mlj k = new mlj();
    public final omj l = new omj();

    @SuppressLint({"CheckResult"})
    public OLiveData<Boolean> p(String str) {
        f2b.o("SnoreExcerptViewModel", "deleteAudio:" + str);
        ocd<Boolean> ocdVarI = this.k.i(str);
        final OLiveData<Boolean> oLiveData = this.n;
        Objects.requireNonNull(oLiveData);
        ocdVarI.d(new a04() { // from class: com.oplus.aiunit.vision.olj
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                oLiveData.postValue((Boolean) obj);
            }
        });
        return this.n;
    }

    @SuppressLint({"CheckResult"})
    public OLiveData<List<ykj>> r(long j, long j2, final long j3, @NonNull final List<TypicalFragmentBean> list) {
        f2b.o("SnoreExcerptViewModel", "fetalDataFromDB: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j2)) + ",firstSpo2Time: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j3)) + ",size:" + list.size());
        ocd ocdVarD0 = ocd.X0(this.k.o(j, j2), this.k.m(j, j2), this.k.n(j2), new h98() { // from class: com.oplus.aiunit.vision.nlj
            @Override // com.oplus.aiunit.vision.h98
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.a.s(j3, list, (List) obj, (List) obj2, (List) obj3);
            }
        }).D0(pz8.a());
        OLiveData<List<ykj>> oLiveData = this.m;
        Objects.requireNonNull(oLiveData);
        ocdVarD0.d(new nt1(oLiveData));
        return this.m;
    }

    public final /* synthetic */ List s(long j, List list, List list2, List list3, List list4) throws Throwable {
        return this.l.a(j, list, list2, list3, list4);
    }
}
