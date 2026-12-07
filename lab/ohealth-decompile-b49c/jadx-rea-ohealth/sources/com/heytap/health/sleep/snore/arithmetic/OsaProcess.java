package com.heytap.health.sleep.snore.arithmetic;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.g0j;
import com.oplus.aiunit.vision.grd;
import com.oplus.aiunit.vision.p76;
import com.oplus.aiunit.vision.tnj;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.ypd;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0002\u0010\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/health/sleep/snore/arithmetic/OsaProcess;", "", "<init>", "()V", "Lcom/heytap/health/base/livedata/OLiveData;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/base/livedata/OLiveData;", "", "startTime", "endTime", "", "g", "(JJ)V", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/sleep/snore/arithmetic/OsaTimeProcess;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sleep/snore/arithmetic/OsaTimeProcess;", "process", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlinx/coroutines/CoroutineScope;", "mScope", "Lcom/oplus/aiunit/vision/g0j;", "c", "Lcom/oplus/aiunit/vision/g0j;", "sleepDayDataRepository", "Lkotlinx/coroutines/sync/Mutex;", "d", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lcom/oplus/aiunit/vision/ypd;", "e", "Lcom/oplus/aiunit/vision/ypd;", "transform", "Lcom/oplus/aiunit/vision/grd;", "f", "Lcom/oplus/aiunit/vision/grd;", "osaResultTransform", "Lcom/heytap/health/base/livedata/OLiveData;", "observableResult", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OsaProcess {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final OsaTimeProcess process = new OsaTimeProcess();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mScope = CoroutineScopeKt.CoroutineScope(new CoroutineName("calculate-snore-osa").plus(fw8.a.e()));

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final g0j sleepDayDataRepository = new g0j();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Mutex mutex = MutexKt.Mutex$default(false, 1, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ypd transform = new ypd();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final grd osaResultTransform = new grd();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Boolean> observableResult = new OLiveData<>();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/sleep/snore/arithmetic/OsaProcess$a;", "", "<init>", "()V", "Lcom/heytap/health/sleep/snore/arithmetic/OsaProcess;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/sleep/snore/arithmetic/OsaProcess;", "", "TAG", "Ljava/lang/String;", "", "TIME_OUT", "J", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.snore.arithmetic.OsaProcess$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OsaProcess a() {
            return b.a.a();
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/health/sleep/snore/arithmetic/OsaProcess$b;", "", "<init>", "()V", "Lcom/heytap/health/sleep/snore/arithmetic/OsaProcess;", "b", "Lcom/heytap/health/sleep/snore/arithmetic/OsaProcess;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/sleep/snore/arithmetic/OsaProcess;", "sSingle", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        @NotNull
        public static final b a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final OsaProcess sSingle = new OsaProcess();
        public static final int c = 8;

        @NotNull
        public final OsaProcess a() {
            return sSingle;
        }
    }

    @FlowPreview
    public final void g(long startTime, long endTime) {
        boolean zO = new p76().o(DevicesAbilityEnum.SNORE);
        f2b.o("OsaProcess", "calculate isSupportSnore:" + zO);
        if (zO) {
            h(startTime, endTime);
        }
    }

    @FlowPreview
    public final void h(long startTime, long endTime) {
        wv8 wv8Var = wv8.a;
        f2b.o("OsaProcess", "processTimeRange: ,startTime: " + wv8Var.x(startTime, "yyyy/MM/dd HH:mm:ss") + ",endTime: " + wv8Var.x(endTime, "yyyy/MM/dd HH:mm:ss"));
        tnj.a();
        BuildersKt__Builders_commonKt.launch$default(this.mScope, fw8.a.e(), null, new OsaProcess$calculate2$1(this, startTime, endTime, null), 2, null);
    }

    @NotNull
    public final OLiveData<Boolean> i() {
        return this.observableResult;
    }
}
