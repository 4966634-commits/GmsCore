package com.heytap.health.devicepair.manager.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.task.TaskCheckSupportVersion;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.i53;
import com.oplus.aiunit.vision.q53;
import com.oplus.aiunit.vision.tp5;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskCheckSupportVersion;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/q53;", "checkSupportCallback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/q53;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/q53;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "", "o", "I", "MSG_NEED_UPDATE", TtmlNode.TAG_P, "NOT_NETWORK", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskCheckSupportVersion extends com.heytap.health.devicepair.manager.a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final q53 checkSupportCallback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: o, reason: from kotlin metadata */
    public final int MSG_NEED_UPDATE;

    /* renamed from: p, reason: from kotlin metadata */
    public final int NOT_NETWORK;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/devicepair/manager/task/TaskCheckSupportVersion$a", "Lcom/oplus/aiunit/vision/i53;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements i53 {
        public final /* synthetic */ Continuation<ResultData> a;
        public final /* synthetic */ TaskCheckSupportVersion b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super ResultData> continuation, TaskCheckSupportVersion taskCheckSupportVersion) {
            this.a = continuation;
            this.b = taskCheckSupportVersion;
        }

        @Override // com.oplus.aiunit.vision.i53
        public void a() {
            Continuation<ResultData> continuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(ResultData.Companion.d(ResultData.INSTANCE, 0, "support,next", 1, null)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckSupportVersion(@NotNull PairContext pairContext, @NotNull q53 checkSupportCallback) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        Intrinsics.checkNotNullParameter(checkSupportCallback, "checkSupportCallback");
        this.checkSupportCallback = checkSupportCallback;
        this.TAG = "TaskCheckSupportVersion";
        this.MSG_NEED_UPDATE = FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE;
        this.NOT_NETWORK = 100;
    }

    public static final Unit t(TaskCheckSupportVersion taskCheckSupportVersion, ResultData resultData) {
        taskCheckSupportVersion.checkSupportCallback.c(resultData);
        return Unit.INSTANCE;
    }

    public static final Unit u(TaskCheckSupportVersion taskCheckSupportVersion, ResultData resultData) {
        taskCheckSupportVersion.checkSupportCallback.d(resultData);
        return Unit.INSTANCE;
    }

    public static final Unit v(TaskCheckSupportVersion taskCheckSupportVersion, ResultData resultData) {
        taskCheckSupportVersion.checkSupportCallback.b(resultData);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) throws Throwable {
        TaskCheckSupportVersion$execute$1 taskCheckSupportVersion$execute$1;
        if (continuation instanceof TaskCheckSupportVersion$execute$1) {
            taskCheckSupportVersion$execute$1 = (TaskCheckSupportVersion$execute$1) continuation;
            int i = taskCheckSupportVersion$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskCheckSupportVersion$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskCheckSupportVersion$execute$1 = new TaskCheckSupportVersion$execute$1(this, continuation);
            }
        }
        Object objS = taskCheckSupportVersion$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskCheckSupportVersion$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objS);
            gp4.a(getTAG(), "executor->start check support version");
            taskCheckSupportVersion$execute$1.label = 1;
            objS = s(taskCheckSupportVersion$execute$1);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objS);
        }
        final ResultData resultData = (ResultData) objS;
        if (resultData.b()) {
            getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.hlm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskCheckSupportVersion.t(this.i, resultData);
                }
            });
        } else if (resultData.c() == this.MSG_NEED_UPDATE) {
            getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.ilm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskCheckSupportVersion.u(this.i, resultData);
                }
            });
        } else if (resultData.c() == this.NOT_NETWORK) {
            getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.jlm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskCheckSupportVersion.v(this.i, resultData);
                }
            });
        }
        return o(resultData);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    public final Object s(Continuation<? super ResultData> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        tp5.a().f(getPairContext().getContext(), getPairContext().getPairParams().getId(), new a(safeContinuation, this));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
