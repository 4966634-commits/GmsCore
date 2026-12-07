package com.heytap.health.sleep.snore.week.viewmodel;

import android.annotation.SuppressLint;
import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.brj;
import com.oplus.aiunit.vision.drj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.zqj;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreWeekViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "startTime", "endTime", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/zqj;", "t", "(JJ)Lcom/heytap/health/base/livedata/OLiveData;", "", "leftIndex", "rightIndex", "", "Lcom/heytap/health/core/widget/charts/data/SnoreLevelData;", "dataList", "r", "(IILjava/util/List;)I", "", "j", "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/brj;", "k", "Lcom/oplus/aiunit/vision/brj;", "snoreWeekRepository", "Lcom/oplus/aiunit/vision/drj;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/drj;", "snoreWeekTransform", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/base/livedata/OLiveData;", "setSnoreWeekOLiveData", "(Lcom/heytap/health/base/livedata/OLiveData;)V", "snoreWeekOLiveData", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreWeekViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SnoreWeekViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final brj snoreWeekRepository = new brj(null, 1, 0 == true ? 1 : 0);

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final drj snoreWeekTransform = new drj();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public OLiveData<zqj> snoreWeekOLiveData = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public final /* synthetic */ Ref.LongRef j;
        public final /* synthetic */ long k;

        public a(Ref.LongRef longRef, long j) {
            this.j = longRef;
            this.k = j;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final zqj apply(List<OsaResultBean> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return SnoreWeekViewModel.this.snoreWeekTransform.b(this.j.element, this.k, it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public final /* synthetic */ Ref.LongRef j;
        public final /* synthetic */ long k;

        public b(Ref.LongRef longRef, long j) {
            this.j = longRef;
            this.k = j;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final zqj apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.g(SnoreWeekViewModel.this.TAG, "querySnoreWeekData error: " + it.getMessage());
            return SnoreWeekViewModel.this.snoreWeekTransform.b(this.j.element, this.k, new ArrayList());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(zqj it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SnoreWeekViewModel.this.s().postValue(it);
        }
    }

    public final int r(int leftIndex, int rightIndex, @NotNull List<SnoreLevelData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return this.snoreWeekTransform.c(leftIndex, rightIndex, dataList);
    }

    @NotNull
    public final OLiveData<zqj> s() {
        return this.snoreWeekOLiveData;
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final OLiveData<zqj> t(long startTime, long endTime) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Ref.LongRef longRef = new Ref.LongRef();
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), zoneIdSystemDefault).minusDays(6L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        longRef.element = epochMilli;
        if (epochMilli > startTime) {
            longRef.element = startTime;
        }
        f2b.o(this.TAG, "querySnoreWeekData startTime:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(longRef.element))) + "/endTime:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(endTime))));
        this.snoreWeekRepository.b(longRef.element, endTime).e0(new a(longRef, endTime)).D0(pz8.a()).n0(new b(longRef, endTime)).d(new c());
        return this.snoreWeekOLiveData;
    }
}
