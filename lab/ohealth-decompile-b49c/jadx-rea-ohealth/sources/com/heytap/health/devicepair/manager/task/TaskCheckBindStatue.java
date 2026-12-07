package com.heytap.health.devicepair.manager.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.a;
import com.heytap.health.devicepair.manager.task.TaskCheckBindStatue;
import com.heytap.health.watchpair.CloudAccoutDeviceProcessor;
import com.oplus.aiunit.vision.g53;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.mr5;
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

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskCheckBindStatue;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/g53;", "checkBindStatueCallback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/g53;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/g53;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "", "o", "I", "ERROR_CODE_BIND_OTHER", TtmlNode.TAG_P, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskCheckBindStatue extends a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final g53 checkBindStatueCallback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: o, reason: from kotlin metadata */
    public final int ERROR_CODE_BIND_OTHER;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/devicepair/manager/task/TaskCheckBindStatue$b", "Lcom/oplus/aiunit/vision/mr5;", "", "object", "", "c", "(Ljava/lang/Object;)V", "", "e", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends mr5<Object> {
        public final /* synthetic */ Continuation<ResultData> a;
        public final /* synthetic */ TaskCheckBindStatue b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Continuation<? super ResultData> continuation, TaskCheckBindStatue taskCheckBindStatue) {
            this.a = continuation;
            this.b = taskCheckBindStatue;
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            super.b(e, errMsg);
            Continuation<ResultData> continuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(a.c(this.b, 0, ResultData.PairFailType.CLOUND, "checkDeviceBindStatus clound onFailure,errMsg " + errMsg, 1, null)));
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object object) {
            super.c(object);
            Continuation<ResultData> continuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(ResultData.Companion.d(ResultData.INSTANCE, 0, "checkDeviceBindStatus not bind,next", 1, null)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckBindStatue(@NotNull PairContext pairContext, @NotNull g53 checkBindStatueCallback) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        Intrinsics.checkNotNullParameter(checkBindStatueCallback, "checkBindStatueCallback");
        this.checkBindStatueCallback = checkBindStatueCallback;
        this.TAG = "TaskCheckBindStatue";
        this.ERROR_CODE_BIND_OTHER = 22200;
    }

    public static final Unit r(TaskCheckBindStatue taskCheckBindStatue, ResultData resultData) {
        taskCheckBindStatue.checkBindStatueCallback.b(resultData);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) throws Throwable {
        TaskCheckBindStatue$execute$1 taskCheckBindStatue$execute$1;
        if (continuation instanceof TaskCheckBindStatue$execute$1) {
            taskCheckBindStatue$execute$1 = (TaskCheckBindStatue$execute$1) continuation;
            int i = taskCheckBindStatue$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskCheckBindStatue$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskCheckBindStatue$execute$1 = new TaskCheckBindStatue$execute$1(this, continuation);
            }
        }
        Object objQ = taskCheckBindStatue$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskCheckBindStatue$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objQ);
            gp4.a(getTAG(), "executor->start check bind statue");
            taskCheckBindStatue$execute$1.label = 1;
            objQ = q(taskCheckBindStatue$execute$1);
            if (objQ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQ);
        }
        final ResultData resultData = (ResultData) objQ;
        if (!resultData.b() && resultData.c() == 141) {
            resultData.h(true);
            getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.ukm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskCheckBindStatue.r(this.i, resultData);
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

    public final Object q(Continuation<? super ResultData> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        CloudAccoutDeviceProcessor.a(getPairContext().getPairParams().getId(), getPairContext().getPairParams().getModel(), new b(safeContinuation, this));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
