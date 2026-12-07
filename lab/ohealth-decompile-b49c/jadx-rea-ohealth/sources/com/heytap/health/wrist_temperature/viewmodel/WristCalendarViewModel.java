package com.heytap.health.wrist_temperature.viewmodel;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.syp;
import java.time.LocalDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R(\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/wrist_temperature/viewmodel/WristCalendarViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Lcom/heytap/health/base/livedata/OLiveData;", "", "Ljava/time/LocalDate;", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/base/livedata/OLiveData;", "", "t", "", "ssoid", "", "u", "(Ljava/lang/String;)V", "r", "Lcom/oplus/aiunit/vision/syp;", "j", "Lcom/oplus/aiunit/vision/syp;", "wristTemperatureRepository", "k", "Lcom/heytap/health/base/livedata/OLiveData;", "mObservableAllStatData", CmcdData.STREAM_TYPE_LIVE, "mObservableFirstDataTime", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristCalendarViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public syp wristTemperatureRepository = new syp();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public OLiveData<Map<LocalDate, WristTemperatureStat>> mObservableAllStatData = new OLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public OLiveData<Long> mObservableFirstDataTime = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Long it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WristCalendarViewModel.this.mObservableFirstDataTime.postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Map<LocalDate, WristTemperatureStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WristCalendarViewModel.this.mObservableAllStatData.postValue(it);
        }
    }

    public static /* synthetic */ void v(WristCalendarViewModel wristCalendarViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hnh.l().t("user_ssoid");
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        wristCalendarViewModel.u(str);
    }

    public final void r(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        io.reactivex.rxjava3.disposables.a aVarD = this.wristTemperatureRepository.b(ssoid).d(new a());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    @NotNull
    public final OLiveData<Map<LocalDate, WristTemperatureStat>> s() {
        return this.mObservableAllStatData;
    }

    @NotNull
    public final OLiveData<Long> t() {
        return this.mObservableFirstDataTime;
    }

    public final void u(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        io.reactivex.rxjava3.disposables.a aVarD = this.wristTemperatureRepository.d(ssoid).d(new b());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }
}
