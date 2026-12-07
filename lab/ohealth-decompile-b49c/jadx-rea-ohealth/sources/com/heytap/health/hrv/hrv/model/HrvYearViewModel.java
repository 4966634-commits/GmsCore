package com.heytap.health.hrv.hrv.model;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.hrv.hrv.model.HrvYearViewModel;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ai9;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ej9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fk9;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ll9;
import com.oplus.aiunit.vision.mi9;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001cR\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/heytap/health/hrv/hrv/model/HrvYearViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "ssoId", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "", "startTime", "endTime", "chartVisibleTime", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/mi9;", "t", "(JJJLcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/health/hrv/hrv/model/HrvSharedDayStatViewModel;", "sharedDayStatViewModel", "u", "(JJLcom/heytap/health/hrv/hrv/util/HrvDataType;Lcom/heytap/health/hrv/hrv/model/HrvSharedDayStatViewModel;)V", "j", "Lcom/heytap/health/base/livedata/OLiveData;", "v", "()Lcom/heytap/health/base/livedata/OLiveData;", "setChartObservable", "(Lcom/heytap/health/base/livedata/OLiveData;)V", "chartObservable", "Lcom/oplus/aiunit/vision/ai9;", "k", "x", "setYearAvgObservable", "yearAvgObservable", "Lcom/oplus/aiunit/vision/ej9;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/ej9;", "repository", "Lcom/oplus/aiunit/vision/ll9;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/Lazy;", "y", "()Lcom/oplus/aiunit/vision/ll9;", "yearTransform", "Lcom/oplus/aiunit/vision/fk9;", "n", "w", "()Lcom/oplus/aiunit/vision/fk9;", "sameTransform", "Lio/reactivex/rxjava3/disposables/a;", "o", "Lio/reactivex/rxjava3/disposables/a;", "yearAvgDisposable", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvYearViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public OLiveData<mi9> chartObservable = new OLiveData<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public OLiveData<ai9> yearAvgObservable = new OLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ej9 repository = new ej9(null, 1, null);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy yearTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ml9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HrvYearViewModel.B();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy sameTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nl9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HrvYearViewModel.z();
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a yearAvgDisposable;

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
            return HrvYearViewModel.this.y().a(dataStatList, this.j, this.k);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final mi9 apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("HrvYearViewModel", "fetchSleepHRStatData error:" + it.getMessage());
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
            HrvYearViewModel.this.v().postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHrvYearViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvYearViewModel.kt\ncom/heytap/health/hrv/hrv/model/HrvYearViewModel$fetchYearAvgHrv$disposable$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n774#2:83\n865#2,2:84\n*S KotlinDebug\n*F\n+ 1 HrvYearViewModel.kt\ncom/heytap/health/hrv/hrv/model/HrvYearViewModel$fetchYearAvgHrv$disposable$1\n*L\n64#1:83\n64#1:84,2\n*E\n"})
    public static final class d<T, R> implements g98 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;
        public final /* synthetic */ HrvYearViewModel k;
        public final /* synthetic */ HrvDataType l;

        public d(long j, long j2, HrvYearViewModel hrvYearViewModel, HrvDataType hrvDataType) {
            this.i = j;
            this.j = j2;
            this.k = hrvYearViewModel;
            this.l = hrvDataType;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ai9 apply(List<PhysicalMentalStat> dayStatList) {
            Intrinsics.checkNotNullParameter(dayStatList, "dayStatList");
            long j = this.i;
            long j2 = this.j;
            ArrayList arrayList = new ArrayList();
            for (T t : dayStatList) {
                long jF = wv8.a.f(((PhysicalMentalStat) t).getDate());
                if (j <= jF && jF <= j2) {
                    arrayList.add(t);
                }
            }
            ai9 ai9Var = new ai9();
            HrvYearViewModel hrvYearViewModel = this.k;
            ai9Var.f(hrvYearViewModel.w().a(arrayList, this.l));
            return ai9Var;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ai9 apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("HrvYearViewModel", "fetchYearAvgHrv error:" + it.getMessage());
            return new ai9();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ai9 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            HrvYearViewModel.this.x().postValue(it);
        }
    }

    public static final ll9 B() {
        return new ll9();
    }

    public static final fk9 z() {
        return new fk9();
    }

    public final void A(@Nullable String ssoId) {
        ej9 ej9Var = this.repository;
        if (ssoId == null) {
            ssoId = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoId, "getSsoid(...)");
        }
        ej9Var.e(ssoId);
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final OLiveData<mi9> t(long startTime, long endTime, long chartVisibleTime, @NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        io.reactivex.rxjava3.disposables.a aVarD = this.repository.c(startTime, endTime, 6, hrvDataType).e0(new a(chartVisibleTime, hrvDataType)).n0(b.i).d(new c());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
        return this.chartObservable;
    }

    @SuppressLint({"CheckResult"})
    public final void u(long startTime, long endTime, @NotNull HrvDataType hrvDataType, @NotNull HrvSharedDayStatViewModel sharedDayStatViewModel) {
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        Intrinsics.checkNotNullParameter(sharedDayStatViewModel, "sharedDayStatViewModel");
        io.reactivex.rxjava3.disposables.a aVar = this.yearAvgDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        io.reactivex.rxjava3.disposables.a aVarD = sharedDayStatViewModel.p(hrvDataType).e0(new d(startTime, endTime, this, hrvDataType)).n0(e.i).d(new f());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        this.yearAvgDisposable = aVarD;
        n(aVarD);
    }

    @NotNull
    public final OLiveData<mi9> v() {
        return this.chartObservable;
    }

    public final fk9 w() {
        return (fk9) this.sameTransform.getValue();
    }

    @NotNull
    public final OLiveData<ai9> x() {
        return this.yearAvgObservable;
    }

    public final ll9 y() {
        return (ll9) this.yearTransform.getValue();
    }
}
