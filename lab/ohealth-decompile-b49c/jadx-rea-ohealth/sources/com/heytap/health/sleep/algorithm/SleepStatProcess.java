package com.heytap.health.sleep.algorithm;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sleep.algorithm.SleepStatTimeProcess;
import com.oplus.aiunit.vision.cfj;
import com.oplus.aiunit.vision.efj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.g0j;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.wv8;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 32\u00020\u0001:\u0002\u0015\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/heytap/health/sleep/algorithm/SleepStatProcess;", "", "<init>", "()V", "", "startTime", "endTime", "", "k", "(JJ)V", "", "calibration", CmcdData.STREAM_TYPE_LIVE, "(JJZ)V", "time", CmcdData.OBJECT_TYPE_MANIFEST, "(J)V", "hasCurDaySleepData", "n", "(Z)V", "Lcom/heytap/health/sleep/algorithm/SleepStatTimeProcess;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sleep/algorithm/SleepStatTimeProcess;", "process", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlinx/coroutines/CoroutineScope;", "mScope", "Lcom/oplus/aiunit/vision/g0j;", "c", "Lcom/oplus/aiunit/vision/g0j;", "sleepDayDataRepository", "Lcom/oplus/aiunit/vision/efj;", "d", "Lcom/oplus/aiunit/vision/efj;", "sleepStatTransform", "Lcom/oplus/aiunit/vision/cfj;", "e", "Lcom/oplus/aiunit/vision/cfj;", "sleepStatRepository", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/heytap/health/sleep/algorithm/SleepStatTimeProcess$SleepNeedSyncTime;", "f", "Ljava/util/concurrent/CopyOnWriteArrayList;", "sleepTimeList", "Lkotlinx/coroutines/sync/Mutex;", "g", "Lkotlinx/coroutines/sync/Mutex;", "mutex", CmcdData.STREAMING_FORMAT_HLS, "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepStatProcess {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SleepStatTimeProcess process = new SleepStatTimeProcess();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mScope = CoroutineScopeKt.CoroutineScope(new CoroutineName("calculate-sleepStat-data").plus(fw8.a.e()));

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final g0j sleepDayDataRepository = new g0j();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final efj sleepStatTransform = new efj();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final cfj sleepStatRepository = new cfj();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<SleepStatTimeProcess.SleepNeedSyncTime> sleepTimeList = new CopyOnWriteArrayList<>();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Mutex mutex = MutexKt.Mutex$default(false, 1, null);

    /* renamed from: h, reason: from kotlin metadata */
    public boolean hasCurDaySleepData;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/sleep/algorithm/SleepStatProcess$a;", "", "<init>", "()V", "Lcom/heytap/health/sleep/algorithm/SleepStatProcess;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/sleep/algorithm/SleepStatProcess;", "", "TAG", "Ljava/lang/String;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SleepStatProcess a() {
            return b.a.a();
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/health/sleep/algorithm/SleepStatProcess$b;", "", "<init>", "()V", "Lcom/heytap/health/sleep/algorithm/SleepStatProcess;", "b", "Lcom/heytap/health/sleep/algorithm/SleepStatProcess;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/sleep/algorithm/SleepStatProcess;", "sSingle", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        @NotNull
        public static final b a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final SleepStatProcess sSingle = new SleepStatProcess();
        public static final int c = 8;

        @NotNull
        public final SleepStatProcess a() {
            return sSingle;
        }
    }

    @FlowPreview
    public final void k(long startTime, long endTime) {
        l(startTime, endTime, false);
    }

    @FlowPreview
    public final void l(long startTime, long endTime, boolean calibration) {
        BuildersKt__Builders_commonKt.launch$default(this.mScope, fw8.a.e(), null, new SleepStatProcess$calculate$1(this, startTime, endTime, calibration, null), 2, null);
    }

    public final void m(long time) {
        long jO = wv8.a.o(time);
        Iterator<SleepStatTimeProcess.SleepNeedSyncTime> it = this.sleepTimeList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SleepStatTimeProcess.SleepNeedSyncTime next = it.next();
            if (next.getStartDayTime() == jO) {
                f2b.o("SleepStatProcess", "remove time");
                this.sleepTimeList.remove(next);
                return;
            }
        }
    }

    public final void n(boolean hasCurDaySleepData) {
        Context contextA = jf8.a();
        Intent intent = new Intent("com.heytap.health.sleep.ACTION_SLEEP_STAT_REFRESH");
        intent.setPackage(contextA.getPackageName());
        intent.putExtra("hasCurDaySleepData", hasCurDaySleepData);
        contextA.sendBroadcast(intent);
    }
}
