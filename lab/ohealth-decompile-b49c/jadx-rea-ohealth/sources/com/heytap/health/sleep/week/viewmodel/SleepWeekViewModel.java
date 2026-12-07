package com.heytap.health.sleep.week.viewmodel;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.newsleep.SleepAdvice;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.week.viewmodel.SleepWeekViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.cgj;
import com.oplus.aiunit.vision.dgj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g0j;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ggj;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.lxi;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.yfj;
import io.reactivex.rxjava3.disposables.a;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R(\u00104\u001a\b\u0012\u0004\u0012\u00020-0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u00109\u001a\b\u0012\u0004\u0012\u0002050,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010/\u001a\u0004\b7\u00101\"\u0004\b8\u00103R(\u0010>\u001a\b\u0012\u0004\u0012\u00020:0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010/\u001a\u0004\b<\u00101\"\u0004\b=\u00103R(\u0010C\u001a\b\u0012\u0004\u0012\u00020?0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010/\u001a\u0004\bA\u00101\"\u0004\bB\u00103¨\u0006F"}, d2 = {"Lcom/heytap/health/sleep/week/viewmodel/SleepWeekViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "ssoid", "", "B", "(Ljava/lang/String;)V", "", "startTime", "endTime", "", "sortOrder", "u", "(JJI)V", "chartLowestVisibleTime", "chartHighestVisibleTime", "", "Lcom/heytap/databaseengine/model/SleepDataStat;", "sleepDataStatList", "t", "(JJLjava/util/List;)V", "v", "(JJ)V", "Lcom/oplus/aiunit/vision/cgj;", "j", "Lkotlin/Lazy;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/oplus/aiunit/vision/cgj;", "sleepWeekDataRepository", "Lcom/oplus/aiunit/vision/g0j;", "k", "y", "()Lcom/oplus/aiunit/vision/g0j;", "sleepDayDataRepository", "Lcom/oplus/aiunit/vision/dgj;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/dgj;", "transform", "Lcom/oplus/aiunit/vision/ggj;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/ggj;", "sleepWeekLawTransform", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/kwi;", "n", "Lcom/heytap/health/base/livedata/OLiveData;", "w", "()Lcom/heytap/health/base/livedata/OLiveData;", "setChartObservable", "(Lcom/heytap/health/base/livedata/OLiveData;)V", "chartObservable", "Lcom/oplus/aiunit/vision/lxi;", "o", "x", "setSleepAverageDataObservable", "sleepAverageDataObservable", "Lcom/oplus/aiunit/vision/yfj;", TtmlNode.TAG_P, "z", "setSleepWeekCardDataObservable", "sleepWeekCardDataObservable", "", "q", "getSleepRCBeanObservable", "setSleepRCBeanObservable", "sleepRCBeanObservable", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepWeekViewModel extends BaseViewModel {
    public static final int s = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepWeekDataRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hgj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SleepWeekViewModel.D();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepDayDataRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.igj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SleepWeekViewModel.C();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public dgj transform = new dgj();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public ggj sleepWeekLawTransform = new ggj();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public OLiveData<kwi> chartObservable = new OLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public OLiveData<lxi> sleepAverageDataObservable = new OLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public OLiveData<yfj> sleepWeekCardDataObservable = new OLiveData<>();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public OLiveData<Object> sleepRCBeanObservable = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kwi apply(List<SleepDataStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("SleepWeekViewModel", "map:" + it.size());
            return SleepWeekViewModel.this.transform.a(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kwi apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("SleepWeekViewModel", "fetchSleepHistoryStatData error:" + it.getMessage());
            return new kwi(new ArrayList(), true, 0L, 0L);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(kwi it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SleepWeekViewModel.this.w().postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T1, T2, R> implements mk1 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;
        public final /* synthetic */ long l;
        public final /* synthetic */ long m;

        public e(long j, long j2, long j3, long j4) {
            this.j = j;
            this.k = j2;
            this.l = j3;
            this.m = j4;
        }

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final yfj apply(List<SleepDayBean> sleepDayBeanList, List<SleepAdvice> sleepAdviceList) {
            Intrinsics.checkNotNullParameter(sleepDayBeanList, "sleepDayBeanList");
            Intrinsics.checkNotNullParameter(sleepAdviceList, "sleepAdviceList");
            f2b.c("SleepWeekViewModel", "fetchSleepLawData map:" + sleepDayBeanList.size());
            return SleepWeekViewModel.this.sleepWeekLawTransform.d(this.j, this.k, this.l, this.m, sleepDayBeanList, sleepAdviceList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public static final f<T, R> i = new f<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final yfj apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("SleepWeekViewModel", "fetchSleepLawData error:" + it.getMessage());
            return new yfj();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(yfj it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SleepWeekViewModel.this.z().postValue(it);
        }
    }

    public static final g0j C() {
        return new g0j();
    }

    public static final cgj D() {
        return new cgj(null, 1, null);
    }

    public final cgj A() {
        return (cgj) this.sleepWeekDataRepository.getValue();
    }

    public final void B(@Nullable String ssoid) {
        cgj cgjVarA = A();
        if (ssoid == null) {
            ssoid = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        }
        cgjVarA.c(ssoid);
    }

    public final void t(long chartLowestVisibleTime, long chartHighestVisibleTime, @NotNull List<? extends SleepDataStat> sleepDataStatList) {
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        this.sleepAverageDataObservable.postValue(this.transform.e(chartLowestVisibleTime, chartHighestVisibleTime, sleepDataStatList));
    }

    @SuppressLint({"CheckResult"})
    public final void u(long startTime, long endTime, int sortOrder) {
        A().a(4, startTime, endTime, sortOrder).e0(new b()).n0(c.i).d(new d());
    }

    @SuppressLint({"CheckResult"})
    public final void v(long chartLowestVisibleTime, long chartHighestVisibleTime) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(7L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(8L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long epochMilli3 = LocalDateTime.ofInstant(Instant.ofEpochMilli(chartHighestVisibleTime), zoneIdSystemDefault).toLocalDate().minusDays(7L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        wv8 wv8Var = wv8.a;
        a aVarD = ocd.W0(y().d0(wv8Var.o(epochMilli), wv8Var.o(chartHighestVisibleTime), 0, false), A().b(epochMilli2, chartHighestVisibleTime), new e(epochMilli, epochMilli3, chartLowestVisibleTime, chartHighestVisibleTime)).n0(f.i).d(new g());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    @NotNull
    public final OLiveData<kwi> w() {
        return this.chartObservable;
    }

    @NotNull
    public final OLiveData<lxi> x() {
        return this.sleepAverageDataObservable;
    }

    public final g0j y() {
        return (g0j) this.sleepDayDataRepository.getValue();
    }

    @NotNull
    public final OLiveData<yfj> z() {
        return this.sleepWeekCardDataObservable;
    }
}
