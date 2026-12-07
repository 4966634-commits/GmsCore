package com.heytap.health.sleep.day.viewmodel;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g0j;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.mgi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/SignsViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "startTime", "endTime", "", "r", "(JJ)V", "Lcom/oplus/aiunit/vision/g0j;", "j", "Lcom/oplus/aiunit/vision/g0j;", "repository", "Lcom/oplus/aiunit/vision/mgi;", "k", "Lcom/oplus/aiunit/vision/mgi;", "transform", "Lcom/heytap/health/base/livedata/OLiveData;", "", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/livedata/OLiveData;", "mObservableTemperatureHasData", "", CmcdData.OBJECT_TYPE_MANIFEST, TtmlNode.TAG_P, "()Lcom/heytap/health/base/livedata/OLiveData;", "mObservableTemperature", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SignsViewModel extends BaseViewModel {
    public static final int o = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final g0j repository = new g0j();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final mgi transform = new mgi();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Boolean> mObservableTemperatureHasData = new OLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Float> mObservableTemperature = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(List<WristTemperatureStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            float fA = SignsViewModel.this.transform.a(it);
            f2b.o("SignsViewModel", "getWristTemperatureStat temperatureOffset:" + fA);
            return Float.valueOf(fA);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("SignsViewModel", "getWristTemperatureStat error:" + it.getMessage());
            return Float.valueOf(-10000.0f);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SignsViewModel.this.p().postValue(it);
        }
    }

    @NotNull
    public final OLiveData<Float> p() {
        return this.mObservableTemperature;
    }

    @SuppressLint({"CheckResult"})
    public final void r(long startTime, long endTime) {
        io.reactivex.rxjava3.disposables.a aVarD = this.repository.q0(startTime, endTime, 0).e0(new b()).n0(c.i).d(new d());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }
}
