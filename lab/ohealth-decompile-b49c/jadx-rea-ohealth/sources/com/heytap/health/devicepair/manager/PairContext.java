package com.heytap.health.devicepair.manager;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.params.PairParams;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.zwg;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010'R#\u0010.\u001a\n **\u0004\u0018\u00010)0)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001b\u00100\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b!\u0010/R\u0017\u00104\u001a\u0002018\u0006¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\b\u001d\u00103R\"\u00108\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010'\u001a\u0004\b5\u0010/\"\u0004\b6\u00107R\"\u0010;\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010'\u001a\u0004\b9\u0010/\"\u0004\b:\u00107R\"\u0010>\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010'\u001a\u0004\b<\u0010/\"\u0004\b=\u00107R\"\u0010A\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010'\u001a\u0004\b?\u0010/\"\u0004\b@\u00107R\"\u0010D\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010'\u001a\u0004\b&\u0010/\"\u0004\bC\u00107R$\u0010K\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010M\u001a\u0004\bN\u0010O\"\u0004\bB\u0010PR\u0014\u0010U\u001a\u00020R8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, d2 = {"Lcom/heytap/health/devicepair/manager/PairContext;", "Lkotlinx/coroutines/CoroutineScope;", "Landroid/content/Context;", "context", "Lcom/heytap/health/devicepair/manager/params/PairParams;", "pairParams", "<init>", "(Landroid/content/Context;Lcom/heytap/health/devicepair/manager/params/PairParams;)V", "Lkotlin/Function0;", "", "block", TtmlNode.TAG_P, "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "x", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", "q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resultData", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/devicepair/manager/ResultData;)V", "", "o", "()Z", "r", "()V", "j", "Landroid/content/Context;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/content/Context;", "k", "Lcom/heytap/health/devicepair/manager/params/PairParams;", "n", "()Lcom/heytap/health/devicepair/manager/params/PairParams;", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "TAG", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/Lazy;", "()Ljava/util/concurrent/ExecutorService;", "executorService", "()Ljava/lang/String;", "deviceSerect", "Lcom/oplus/aiunit/vision/zwg;", "Lcom/oplus/aiunit/vision/zwg;", "()Lcom/oplus/aiunit/vision/zwg;", "deviceInfoReq", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "u", "(Ljava/lang/String;)V", "deviceImei", "getDeviceSn", "v", "deviceSn", "getBindKey", "setBindKey", "bindKey", "getSign", "setSign", "sign", "t", "w", "deviceSsoid", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "getCurrTaskJob", "()Lkotlinx/coroutines/Job;", "setCurrTaskJob", "(Lkotlinx/coroutines/Job;)V", "currTaskJob", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/CancellableContinuation;", "getCurrTaskSuspend", "()Lkotlinx/coroutines/CancellableContinuation;", "(Lkotlinx/coroutines/CancellableContinuation;)V", "currTaskSuspend", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPairContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PairContext.kt\ncom/heytap/health/devicepair/manager/PairContext\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n351#2,11:114\n1#3:125\n*S KotlinDebug\n*F\n+ 1 PairContext.kt\ncom/heytap/health/devicepair/manager/PairContext\n*L\n89#1:114,11\n*E\n"})
/* loaded from: classes10.dex */
public final class PairContext implements CoroutineScope {
    public final /* synthetic */ CoroutineScope i;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final PairParams pairParams;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy executorService;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy deviceSerect;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final zwg deviceInfoReq;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public String deviceImei;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String deviceSn;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String bindKey;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public String sign;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public String deviceSsoid;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Job currTaskJob;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public CancellableContinuation<? super ResultData> currTaskSuspend;

    public PairContext(@NotNull Context context, @NotNull PairParams pairParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pairParams, "pairParams");
        this.i = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.context = context;
        this.pairParams = pairParams;
        this.TAG = "PairContext";
        this.executorService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.e6e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PairContext.g(this.i);
            }
        });
        this.deviceSerect = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.f6e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PairContext.e(this.i);
            }
        });
        zwg zwgVar = new zwg();
        zwgVar.A(pairParams.getId());
        zwgVar.C(pairParams.getModel());
        this.deviceInfoReq = zwgVar;
        this.deviceImei = "";
        this.deviceSn = "";
        this.bindKey = "";
        this.sign = "";
        this.deviceSsoid = "";
    }

    public static final String e(PairContext pairContext) {
        return (String) ur5.e(pairContext.pairParams.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.g6e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairContext.f((DeviceModel) obj);
            }
        });
    }

    public static final String f(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        if (applyMode.F7()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(new Random().nextInt(62)));
        }
        String string = sb.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final ExecutorService g(PairContext pairContext) {
        return iw8.b(pairContext.TAG);
    }

    public static final void y(PairContext pairContext, Function1 function1) {
        PairContext pairContext2;
        try {
            pairContext2 = pairContext;
        } catch (Exception e) {
            e = e;
            pairContext2 = pairContext;
        }
        try {
            pairContext2.currTaskJob = BuildersKt__Builders_commonKt.launch$default(pairContext2, null, null, new PairContext$startMainProcess$2$1(function1, null), 3, null);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            gp4.b(pairContext2.TAG, "startMainProcess catch " + exc.getMessage());
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.i.getCoroutineContext();
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getDeviceImei() {
        return this.deviceImei;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final zwg getDeviceInfoReq() {
        return this.deviceInfoReq;
    }

    @NotNull
    public final String k() {
        return (String) this.deviceSerect.getValue();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getDeviceSsoid() {
        return this.deviceSsoid;
    }

    public final ExecutorService m() {
        return (ExecutorService) this.executorService.getValue();
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final PairParams getPairParams() {
        return this.pairParams;
    }

    public final boolean o() {
        if (this.currTaskSuspend != null) {
            return !r0.isCompleted();
        }
        return false;
    }

    public final void p(@NotNull Function0<Unit> block) {
        PairContext pairContext;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            pairContext = this;
        } catch (Exception e) {
            e = e;
            pairContext = this;
        }
        try {
            BuildersKt__Builders_commonKt.launch$default(pairContext, Dispatchers.getMain(), null, new PairContext$launchMain$1(block, null), 2, null);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            gp4.b(pairContext.TAG, "launchMain catch " + exc.getMessage());
        }
    }

    @Nullable
    public final Object q(@NotNull Continuation<? super ResultData> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        t(cancellableContinuationImpl);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void r() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    public final synchronized void s(@NotNull ResultData resultData) {
        try {
            Intrinsics.checkNotNullParameter(resultData, "resultData");
            CancellableContinuation<? super ResultData> cancellableContinuation = this.currTaskSuspend;
            if (cancellableContinuation != null) {
                boolean zIsCompleted = cancellableContinuation.isCompleted();
                gp4.d(this.TAG, "resume currTaskCoroutine isCompleted:" + zIsCompleted + ",resultData:" + resultData);
                if (!zIsCompleted) {
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(resultData));
                }
                this.currTaskSuspend = null;
            } else {
                gp4.b(this.TAG, "resume currTaskCoroutine is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void t(@Nullable CancellableContinuation<? super ResultData> cancellableContinuation) {
        this.currTaskSuspend = cancellableContinuation;
    }

    public final void u(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceImei = str;
    }

    public final void v(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceSn = str;
    }

    public final void w(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceSsoid = str;
    }

    public final void x(@NotNull final Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Job job = this.currTaskJob;
        if (job != null) {
            boolean zIsCompleted = job.isCompleted();
            gp4.a(this.TAG, "startMainProcess job completed is " + zIsCompleted);
            if (!zIsCompleted) {
                JobKt__JobKt.cancel$default(job, "restart Main Process", null, 2, null);
            }
        }
        CancellableContinuation<? super ResultData> cancellableContinuation = this.currTaskSuspend;
        if (cancellableContinuation != null) {
            CancellableContinuation.DefaultImpls.cancel$default(cancellableContinuation, null, 1, null);
        }
        m().submit(new Runnable() { // from class: com.oplus.aiunit.vision.h6e
            @Override // java.lang.Runnable
            public final void run() {
                PairContext.y(this.i, block);
            }
        });
    }
}
