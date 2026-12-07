package com.heytap.health.wrist_temperature.viewmodel;

import android.annotation.SuppressLint;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jwp;
import com.oplus.aiunit.vision.syp;
import io.reactivex.rxjava3.disposables.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u0004¢\u0006\u0004\b\n\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000b\u0010\bJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0017\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0019\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/heytap/health/wrist_temperature/viewmodel/WristHistoryViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Lcom/heytap/health/base/livedata/OLiveData;", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "v", "()Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/jwp;", "u", "t", "", "startTime", "endTime", "", "type", "", "z", "(JJI)V", "w", "(JJ)V", "liveData", "x", "(Lcom/heytap/health/base/livedata/OLiveData;JJ)V", "y", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/syp;", "j", "Lcom/oplus/aiunit/vision/syp;", "wristTemperatureRepository", "k", "Lcom/heytap/health/base/livedata/OLiveData;", "mObservableWristDataStatList", CmcdData.STREAM_TYPE_LIVE, "mObservableWristDataList", CmcdData.OBJECT_TYPE_MANIFEST, "mObservableLastWristData", "", "n", "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "ssoid", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristHistoryViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public syp wristTemperatureRepository = new syp();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public OLiveData<List<WristTemperatureStat>> mObservableWristDataStatList = new OLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public OLiveData<List<jwp>> mObservableWristDataList = new OLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public OLiveData<WristTemperatureStat> mObservableLastWristData = new OLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(WristTemperatureStat it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WristHistoryViewModel.this.mObservableLastWristData.postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<WristTemperatureStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WristHistoryViewModel.this.mObservableWristDataStatList.postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ OLiveData<List<WristTemperatureStat>> i;

        public d(OLiveData<List<WristTemperatureStat>> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<WristTemperatureStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.i.postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public final /* synthetic */ OLiveData<List<WristTemperatureStat>> i;

        public e(OLiveData<List<WristTemperatureStat>> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<WristTemperatureStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.i.postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<jwp> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WristHistoryViewModel.this.mObservableWristDataList.postValue(it);
        }
    }

    public WristHistoryViewModel() {
        String strT = hnh.l().t("user_ssoid");
        Intrinsics.checkNotNullExpressionValue(strT, "getString(...)");
        this.ssoid = strT;
    }

    public final void A(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ssoid = str;
    }

    public final void s() {
        a aVarD = this.wristTemperatureRepository.c().d(new b());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    @NotNull
    public final OLiveData<WristTemperatureStat> t() {
        return this.mObservableLastWristData;
    }

    @NotNull
    public final OLiveData<List<jwp>> u() {
        return this.mObservableWristDataList;
    }

    @NotNull
    public final OLiveData<List<WristTemperatureStat>> v() {
        return this.mObservableWristDataStatList;
    }

    @SuppressLint({"CheckResult"})
    public final void w(long startTime, long endTime) {
        a aVarD = this.wristTemperatureRepository.f(4, startTime, endTime, false, this.ssoid).d(new c());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    public final void x(@NotNull OLiveData<List<WristTemperatureStat>> liveData, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        a aVarD = this.wristTemperatureRepository.f(4, startTime, endTime, true, this.ssoid).d(new d(liveData));
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    public final void y(@NotNull OLiveData<List<WristTemperatureStat>> liveData, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        a aVarD = this.wristTemperatureRepository.g(6, startTime, endTime, true, this.ssoid).d(new e(liveData));
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    public final void z(long startTime, long endTime, int type) {
        a aVarD = this.wristTemperatureRepository.e(type, startTime, endTime, this.ssoid).d(new f());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }
}
