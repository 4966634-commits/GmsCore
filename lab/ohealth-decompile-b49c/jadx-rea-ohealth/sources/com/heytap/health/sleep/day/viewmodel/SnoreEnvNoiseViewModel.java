package com.heytap.health.sleep.day.viewmodel;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.snore.SnoreEnvNoise;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.hkj;
import com.oplus.aiunit.vision.ukj;
import com.oplus.aiunit.vision.xkj;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/SnoreEnvNoiseViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "startTime", "endTime", "", "ssoid", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/hkj;", TtmlNode.TAG_P, "(JJLjava/lang/String;)Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/base/livedata/OLiveData;", "o", "()Lcom/heytap/health/base/livedata/OLiveData;", "mObservableSnoreEnvNoise", "Lcom/oplus/aiunit/vision/ukj;", "j", "Lcom/oplus/aiunit/vision/ukj;", "snoreEnvNoiseRepository", "Lcom/oplus/aiunit/vision/xkj;", "k", "Lcom/oplus/aiunit/vision/xkj;", "snoreEnvNoiseTransform", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreEnvNoiseViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<hkj> mObservableSnoreEnvNoise = new OLiveData<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ukj snoreEnvNoiseRepository = new ukj();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final xkj snoreEnvNoiseTransform = new xkj();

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
        public final void accept(List<SnoreEnvNoise> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SnoreEnvNoiseViewModel.this.o().postValue(SnoreEnvNoiseViewModel.this.snoreEnvNoiseTransform.b(it, this.j, this.k));
        }
    }

    public static /* synthetic */ OLiveData r(SnoreEnvNoiseViewModel snoreEnvNoiseViewModel, long j, long j2, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return snoreEnvNoiseViewModel.p(j, j2, str);
    }

    @NotNull
    public final OLiveData<hkj> o() {
        return this.mObservableSnoreEnvNoise;
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final OLiveData<hkj> p(long startTime, long endTime, @Nullable String ssoid) {
        ukj ukjVar = this.snoreEnvNoiseRepository;
        if (ssoid == null) {
            ssoid = bm.a().getSsoid();
        }
        String str = ssoid;
        Intrinsics.checkNotNull(str);
        ukjVar.b(str, startTime, endTime).d(new a(startTime, endTime));
        return this.mObservableSnoreEnvNoise;
    }
}
