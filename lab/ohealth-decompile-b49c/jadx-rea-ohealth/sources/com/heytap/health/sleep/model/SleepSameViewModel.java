package com.heytap.health.sleep.model;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.sleep.model.SleepSameViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ea9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.uaj;
import com.oplus.aiunit.vision.waj;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/heytap/health/sleep/model/SleepSameViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "startTime", "endTime", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "type", "", "r", "(JJLcom/heytap/health/healthbase/util/HealthFrgType;)V", "Lcom/oplus/aiunit/vision/uaj;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "t", "()Lcom/oplus/aiunit/vision/uaj;", "sleepSameRepository", "Lcom/oplus/aiunit/vision/waj;", "j", "u", "()Lcom/oplus/aiunit/vision/waj;", "transform", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/ea9;", "k", "Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/base/livedata/OLiveData;", "setHeartRateWarnObservable", "(Lcom/heytap/health/base/livedata/OLiveData;)V", "heartRateWarnObservable", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepSameViewModel extends ViewModel {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepSameRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xaj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SleepSameViewModel.v();
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy transform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yaj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SleepSameViewModel.w();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public OLiveData<ea9> heartRateWarnObservable = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public final /* synthetic */ HealthFrgType j;
        public final /* synthetic */ long k;
        public final /* synthetic */ long l;

        public b(HealthFrgType healthFrgType, long j, long j2) {
            this.j = healthFrgType;
            this.k = j;
            this.l = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ea9 apply(List<SleepIndex> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ea9 ea9VarB = SleepSameViewModel.this.u().b(it, this.j);
            long j = this.k;
            long j2 = this.l;
            HealthFrgType healthFrgType = this.j;
            ea9VarB.f(j);
            ea9VarB.e(j2);
            ea9VarB.g(healthFrgType);
            return ea9VarB;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public final /* synthetic */ HealthFrgType i;
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public c(HealthFrgType healthFrgType, long j, long j2) {
            this.i = healthFrgType;
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ea9 apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("SleepSameViewModel", "fetchSleepHeartRateWarningList error:" + it.getMessage() + " ,type:" + this.i);
            ea9 ea9Var = new ea9();
            long j = this.j;
            long j2 = this.k;
            HealthFrgType healthFrgType = this.i;
            ea9Var.f(j);
            ea9Var.e(j2);
            ea9Var.g(healthFrgType);
            return ea9Var;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ea9 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SleepSameViewModel.this.s().setValue(it);
        }
    }

    public static final uaj v() {
        return new uaj(null, 1, null);
    }

    public static final waj w() {
        return new waj();
    }

    @SuppressLint({"CheckResult"})
    public final void r(long startTime, long endTime, @NotNull HealthFrgType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        f2b.o("SleepSameViewModel", "fetchSleepHeartRateWarningList type:" + type);
        t().a(startTime, endTime).h0(oc0.b()).e0(new b(type, startTime, endTime)).n0(new c(type, startTime, endTime)).d(new d());
    }

    @NotNull
    public final OLiveData<ea9> s() {
        return this.heartRateWarnObservable;
    }

    public final uaj t() {
        return (uaj) this.sleepSameRepository.getValue();
    }

    public final waj u() {
        return (waj) this.transform.getValue();
    }
}
