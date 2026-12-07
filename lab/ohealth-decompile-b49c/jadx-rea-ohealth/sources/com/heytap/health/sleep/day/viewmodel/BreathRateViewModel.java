package com.heytap.health.sleep.day.viewmodel;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.BreathRate;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.g12;
import com.oplus.aiunit.vision.p02;
import com.oplus.aiunit.vision.s12;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/BreathRateViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "startTime", "endTime", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/p02;", "o", "(JJ)Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/base/livedata/OLiveData;", "mObservableBreathRate", "Lcom/oplus/aiunit/vision/g12;", "j", "Lcom/oplus/aiunit/vision/g12;", "breathRateRepository", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class BreathRateViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<p02> mObservableBreathRate = new OLiveData<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final g12 breathRateRepository = new g12();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public a(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<BreathRate> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BreathRateViewModel.this.mObservableBreathRate.postValue(new s12().c(it, this.j, this.k));
        }
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final OLiveData<p02> o(long startTime, long endTime) {
        this.breathRateRepository.a(startTime, endTime).d(new a(startTime, endTime));
        return this.mObservableBreathRate;
    }
}
