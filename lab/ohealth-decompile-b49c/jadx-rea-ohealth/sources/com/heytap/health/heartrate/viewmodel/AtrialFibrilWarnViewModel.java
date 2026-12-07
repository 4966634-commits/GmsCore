package com.heytap.health.heartrate.viewmodel;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.oq0;
import com.oplus.aiunit.vision.zq0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/heytap/health/heartrate/viewmodel/AtrialFibrilWarnViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "startTime", "endTime", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "healthFrgType", "", "o", "(JJLcom/heytap/health/healthbase/util/HealthFrgType;)V", "Lcom/oplus/aiunit/vision/zq0;", "j", "Lcom/oplus/aiunit/vision/zq0;", "repository", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/oq0;", "k", "Lcom/heytap/health/base/livedata/OLiveData;", TtmlNode.TAG_P, "()Lcom/heytap/health/base/livedata/OLiveData;", "measureLiveData", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "getMSsoid", "()Ljava/lang/String;", "r", "(Ljava/lang/String;)V", "mSsoid", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AtrialFibrilWarnViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final zq0 repository = new zq0();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<oq0> measureLiveData = new OLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String mSsoid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<AtrialFibrilWarn> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("AtrialFibrilWarnViewModel", "fetchAtrialFibrilWarn error:" + it.getMessage());
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ HealthFrgType i;
        public final /* synthetic */ AtrialFibrilWarnViewModel j;

        public c(HealthFrgType healthFrgType, AtrialFibrilWarnViewModel atrialFibrilWarnViewModel) {
            this.i = healthFrgType;
            this.j = atrialFibrilWarnViewModel;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<AtrialFibrilWarn> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            oq0 oq0Var = new oq0();
            oq0Var.a().addAll(it);
            oq0Var.c(this.i);
            this.j.p().postValue(oq0Var);
        }
    }

    public AtrialFibrilWarnViewModel() {
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.mSsoid = ssoid;
    }

    public final void o(long startTime, long endTime, @NotNull HealthFrgType healthFrgType) {
        Intrinsics.checkNotNullParameter(healthFrgType, "healthFrgType");
        this.repository.a(this.mSsoid, startTime, endTime).n0(b.i).d(new c(healthFrgType, this));
    }

    @NotNull
    public final OLiveData<oq0> p() {
        return this.measureLiveData;
    }

    public final void r(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mSsoid = str;
    }
}
