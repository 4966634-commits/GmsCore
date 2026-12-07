package com.heytap.health.sleep.disturb.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.sleep.disturb.bean.DisturbDayBean;
import com.heytap.health.sleep.disturb.viewmodel.DisturbDayViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oe6;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.u4o;
import com.oplus.aiunit.vision.uc6;
import com.oplus.aiunit.vision.wv8;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import io.reactivex.rxjava3.disposables.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/heytap/health/sleep/disturb/viewmodel/DisturbDayViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Lcom/heytap/health/base/livedata/OLiveData;", "", "Lcom/heytap/health/sleep/disturb/bean/DisturbDayBean;", "v", "()Lcom/heytap/health/base/livedata/OLiveData;", "", "startTime", "endTime", "", "u", "(JJ)V", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "sleepDayDataList", "t", "(Ljava/util/List;JJ)V", "Lcom/oplus/aiunit/vision/oe6;", "j", "Lcom/oplus/aiunit/vision/oe6;", "repository", "Lcom/oplus/aiunit/vision/u4o;", "k", "Lkotlin/Lazy;", "w", "()Lcom/oplus/aiunit/vision/u4o;", "transform", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/livedata/OLiveData;", "dayBeanListLiveData", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisturbDayViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisturbDayViewModel.kt\ncom/heytap/health/sleep/disturb/viewmodel/DisturbDayViewModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n13472#2:114\n13473#2:116\n1#3:115\n*S KotlinDebug\n*F\n+ 1 DisturbDayViewModel.kt\ncom/heytap/health/sleep/disturb/viewmodel/DisturbDayViewModel\n*L\n95#1:114\n95#1:116\n*E\n"})
/* loaded from: classes11.dex */
public final class DisturbDayViewModel extends BaseViewModel {
    public static final int n = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final oe6 repository = new oe6();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy transform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ed6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DisturbDayViewModel.x();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<DisturbDayBean>> dayBeanListLiveData = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public final /* synthetic */ List<SleepMainData> i;
        public final /* synthetic */ DisturbDayBean[] j;

        public b(List<SleepMainData> list, DisturbDayBean[] disturbDayBeanArr) {
            this.i = list;
            this.j = disturbDayBeanArr;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<DisturbDayBean> apply(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return uc6.e(it, this.i, this.j);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<DisturbDayBean> list) {
            jd6.c("DisturbDayViewModel", "doFetchDayData, " + list.size());
            DisturbDayViewModel.this.dayBeanListLiveData.postValue(list);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public d(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.b("DisturbDayViewModel", "doFetchDayData error, " + it.getMessage());
            DisturbDayViewModel.this.dayBeanListLiveData.postValue(uc6.p(this.j, this.k));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public e(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<SleepMainData> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            List<SleepMainData> listA = DisturbDayViewModel.this.w().a(this.j, this.k, it);
            jd6.c("DisturbDayViewModel", "sleepDayData, " + it.size() + " ," + listA.size());
            if (it.isEmpty()) {
                DisturbDayViewModel.this.dayBeanListLiveData.postValue(uc6.p(this.j, this.k));
            } else {
                DisturbDayViewModel.this.t(listA, this.j, this.k);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public f(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.c("DisturbDayViewModel", "fetchDisturbDayData error sleepDayData, " + it.getMessage());
            DisturbDayViewModel.this.dayBeanListLiveData.postValue(uc6.p(this.j, this.k));
        }
    }

    public static final u4o x() {
        return new u4o();
    }

    public final void t(List<SleepMainData> sleepDayDataList, long startTime, long endTime) {
        int size = sleepDayDataList.size();
        DisturbDayBean[] disturbDayBeanArr = new DisturbDayBean[size];
        ArrayList arrayList = new ArrayList();
        int size2 = sleepDayDataList.size();
        for (int i = 0; i < size2; i++) {
            SleepMainData sleepMainData = sleepDayDataList.get(i);
            long jF = wv8.a.f(sleepMainData.getDate());
            if (sleepMainData.getTotalSleepTime() <= 0) {
                DisturbDayBean disturbDayBean = new DisturbDayBean();
                disturbDayBean.setCurrentDayStartTime(jF);
                disturbDayBean.setCurPageTimestamp(jF);
                long jQ = h55.q(jF);
                long j = GlobalBean.ACCOUNT_INTERVAL_TIME + jQ;
                long j2 = jQ + 43200000;
                disturbDayBean.insertEmptyData(j, j2);
                disturbDayBean.inertUndueData(j, j2);
                disturbDayBeanArr[i] = disturbDayBean;
            } else {
                long jMax = Math.max(h55.q(jF), sleepMainData.getSleepInTime() - 10800000);
                arrayList.add(this.repository.c(11, jMax - (jMax % 1800000), sleepMainData.getSleepOutTime()));
            }
        }
        if (!arrayList.isEmpty()) {
            a aVarB = ocd.c1(arrayList, new b(sleepDayDataList, disturbDayBeanArr)).D0(pz8.a()).b(new c(), new d(startTime, endTime));
            Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
            n(aVarB);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            DisturbDayBean disturbDayBean2 = disturbDayBeanArr[i2];
            if (disturbDayBean2 != null) {
                arrayList2.add(disturbDayBean2);
            }
        }
        this.dayBeanListLiveData.postValue(arrayList2);
    }

    public final void u(long startTime, long endTime) {
        wv8 wv8Var = wv8.a;
        jd6.c("DisturbDayViewModel", "fetchDisturbDayData:" + wv8Var.x(startTime, "yyyy-MM-dd HH:mm:ss") + "/:" + wv8Var.x(endTime, "yyyy-MM-dd HH:mm:ss"));
        a aVarB = this.repository.f(startTime, endTime).b(new e(startTime, endTime), new f(startTime, endTime));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    @NotNull
    public final OLiveData<List<DisturbDayBean>> v() {
        return this.dayBeanListLiveData;
    }

    public final u4o w() {
        return (u4o) this.transform.getValue();
    }
}
