package com.heytap.health.hrv.hrv.model;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.hrv.hrv.model.HrvMonthViewModel;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ck9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.mi9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/hrv/hrv/model/HrvMonthViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "chartVisibleTime", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/heytap/health/hrv/hrv/model/HrvSharedDayStatViewModel;", "sharedDayStatViewModel", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/mi9;", "r", "(JLcom/heytap/health/hrv/hrv/util/HrvDataType;Lcom/heytap/health/hrv/hrv/model/HrvSharedDayStatViewModel;)Lcom/heytap/health/base/livedata/OLiveData;", "j", "Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/base/livedata/OLiveData;", "setChartObservable", "(Lcom/heytap/health/base/livedata/OLiveData;)V", "chartObservable", "Lcom/oplus/aiunit/vision/ck9;", "k", "Lkotlin/Lazy;", "t", "()Lcom/oplus/aiunit/vision/ck9;", "monthTransform", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvMonthViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public OLiveData<mi9> chartObservable = new OLiveData<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy monthTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dk9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HrvMonthViewModel.u();
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public final /* synthetic */ long j;
        public final /* synthetic */ HrvDataType k;

        public a(long j, HrvDataType hrvDataType) {
            this.j = j;
            this.k = hrvDataType;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final mi9 apply(List<PhysicalMentalStat> dataStatList) {
            Intrinsics.checkNotNullParameter(dataStatList, "dataStatList");
            return HrvMonthViewModel.this.t().a(dataStatList, this.j, this.k);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final mi9 apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("HrvMonthViewModel", "fetchSleepHRStatData error:" + it.getMessage());
            return new mi9(new ArrayList(), new ArrayList(), true, 0L, 0L);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(mi9 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            HrvMonthViewModel.this.s().postValue(it);
        }
    }

    public static final ck9 u() {
        return new ck9();
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final OLiveData<mi9> r(long chartVisibleTime, @NotNull HrvDataType hrvDataType, @NotNull HrvSharedDayStatViewModel sharedDayStatViewModel) {
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        Intrinsics.checkNotNullParameter(sharedDayStatViewModel, "sharedDayStatViewModel");
        io.reactivex.rxjava3.disposables.a aVarD = sharedDayStatViewModel.p(hrvDataType).e0(new a(chartVisibleTime, hrvDataType)).n0(b.i).d(new c());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
        return this.chartObservable;
    }

    @NotNull
    public final OLiveData<mi9> s() {
        return this.chartObservable;
    }

    public final ck9 t() {
        return (ck9) this.monthTransform.getValue();
    }
}
