package com.heytap.health.devicepair.manager;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicepair.manager.ResultData;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R$\u0010*\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010-\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\u0014\u00100\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/heytap/health/devicepair/manager/a;", "", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "Lkotlinx/coroutines/CancellableContinuation;", "Lcom/heytap/health/devicepair/manager/ResultData;", "continuation", "resultData", "", CmcdData.STREAM_TYPE_LIVE, "(Lkotlinx/coroutines/CancellableContinuation;Lcom/heytap/health/devicepair/manager/ResultData;)V", "o", "(Lcom/heytap/health/devicepair/manager/ResultData;)Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "()V", "", "j", "()Z", "", "code", "Lcom/heytap/health/devicepair/manager/ResultData$PairFailType;", "reasontype", "", NotificationCompat.CATEGORY_MESSAGE, "b", "(ILcom/heytap/health/devicepair/manager/ResultData$PairFailType;Ljava/lang/String;)Lcom/heytap/health/devicepair/manager/ResultData;", "Lcom/heytap/health/devicepair/manager/PairContext;", "d", "()Lcom/heytap/health/devicepair/manager/PairContext;", "Lcom/heytap/health/devicepair/manager/ResultData;", "taskResultData", "Lcom/heytap/health/devicepair/manager/a;", "e", "()Lcom/heytap/health/devicepair/manager/a;", "n", "(Lcom/heytap/health/devicepair/manager/a;)V", "preTask", "getNextTask", CmcdData.OBJECT_TYPE_MANIFEST, "nextTask", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbsPairTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsPairTask.kt\ncom/heytap/health/devicepair/manager/AbsPairTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final PairContext pairContext;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public ResultData taskResultData;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public a preTask;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public a nextTask;

    public a(@NotNull PairContext pairContext) {
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.pairContext = pairContext;
    }

    public static /* synthetic */ ResultData c(a aVar, int i, ResultData.PairFailType pairFailType, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFailResult");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return aVar.b(i, pairFailType, str);
    }

    @Nullable
    public abstract Object a(@NotNull Continuation<? super ResultData> continuation);

    @NotNull
    public final ResultData b(int code, @NotNull ResultData.PairFailType reasontype, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(reasontype, "reasontype");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return ResultData.INSTANCE.a(code, new ResultData.PairExpandBean(reasontype, msg));
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PairContext getPairContext() {
        return this.pairContext;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final a getPreTask() {
        return this.preTask;
    }

    @NotNull
    public abstract String h();

    @Nullable
    /* renamed from: i, reason: from getter */
    public final ResultData getTaskResultData() {
        return this.taskResultData;
    }

    public boolean j() {
        return false;
    }

    public void k() {
        this.taskResultData = null;
    }

    public final void l(@Nullable CancellableContinuation<? super ResultData> continuation, @NotNull ResultData resultData) {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        if (continuation == null) {
            gp4.b(h(), resultData.getPairExpandBean() + ",coroutine is null");
            return;
        }
        if (continuation.isActive()) {
            continuation.resumeWith(Result.m4889constructorimpl(resultData));
            return;
        }
        gp4.b(h(), resultData.getPairExpandBean() + ",coroutine is not Active");
    }

    public final void m(@Nullable a aVar) {
        this.nextTask = aVar;
    }

    public final void n(@Nullable a aVar) {
        this.preTask = aVar;
    }

    @NotNull
    public final ResultData o(@NotNull ResultData resultData) {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        this.taskResultData = resultData;
        return resultData;
    }
}
