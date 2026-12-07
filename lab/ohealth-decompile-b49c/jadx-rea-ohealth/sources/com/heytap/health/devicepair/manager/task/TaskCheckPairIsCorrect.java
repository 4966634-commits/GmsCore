package com.heytap.health.devicepair.manager.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.a;
import com.heytap.health.devicepair.manager.task.TaskCheckPairIsCorrect;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jk3;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.o53;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskCheckPairIsCorrect;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/o53;", "callback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/o53;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "u", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/o53;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "o", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskCheckPairIsCorrect extends a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final o53 callback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckPairIsCorrect(@NotNull PairContext pairContext, @NotNull o53 callback) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.TAG = "TaskCheckPairIsCorrect";
    }

    public static final boolean v(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.getDeviceInfo() != null;
    }

    public static final UserDeviceInfo w(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.getDeviceInfo();
    }

    public static final boolean x(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e9();
    }

    public static final Unit y(TaskCheckPairIsCorrect taskCheckPairIsCorrect, ResultData resultData) {
        taskCheckPairIsCorrect.callback.b(resultData);
        return Unit.INSTANCE;
    }

    public static final Unit z(TaskCheckPairIsCorrect taskCheckPairIsCorrect, ResultData resultData) {
        taskCheckPairIsCorrect.callback.a(resultData);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        TaskCheckPairIsCorrect$execute$1 taskCheckPairIsCorrect$execute$1;
        if (continuation instanceof TaskCheckPairIsCorrect$execute$1) {
            taskCheckPairIsCorrect$execute$1 = (TaskCheckPairIsCorrect$execute$1) continuation;
            int i = taskCheckPairIsCorrect$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskCheckPairIsCorrect$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskCheckPairIsCorrect$execute$1 = new TaskCheckPairIsCorrect$execute$1(this, continuation);
            }
        }
        Object objU = taskCheckPairIsCorrect$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskCheckPairIsCorrect$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objU);
            jk3 jk3VarD = ur5.d(getPairContext().getPairParams().getId());
            if (((Boolean) jk3VarD.a(new Function1() { // from class: com.oplus.aiunit.vision.ykm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(TaskCheckPairIsCorrect.v((uv5) obj));
                }
            })).booleanValue()) {
                UserDeviceInfo userDeviceInfo = (UserDeviceInfo) jk3VarD.a(new Function1() { // from class: com.oplus.aiunit.vision.zkm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TaskCheckPairIsCorrect.w((uv5) obj);
                    }
                });
                boolean z = userDeviceInfo != null && userDeviceInfo.isCurrTerminal();
                ((Boolean) jk3VarD.a(new Function1() { // from class: com.oplus.aiunit.vision.alm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(TaskCheckPairIsCorrect.x((uv5) obj));
                    }
                })).getClass();
                if (z && getPairContext().getPairParams().isSecond()) {
                    final ResultData resultDataB = b(104, ResultData.PairFailType.NORMAL, getPairContext().getPairParams().getModel() + " pair process error, 当前手机是主手机,又扫同一个设备的副手机二维码 ");
                    getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.blm
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskCheckPairIsCorrect.y(this.i, resultDataB);
                        }
                    });
                    return resultDataB;
                }
            }
            if (getPairContext().getPairParams().isSecond()) {
                taskCheckPairIsCorrect$execute$1.L$0 = SpillingKt.nullOutSpilledVariable(jk3VarD);
                taskCheckPairIsCorrect$execute$1.label = 1;
                objU = u(taskCheckPairIsCorrect$execute$1);
                if (objU == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ResultData.Companion.d(ResultData.INSTANCE, 0, getPairContext().getPairParams().getModel() + " ", 1, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objU);
        if (!((Boolean) objU).booleanValue()) {
            final ResultData resultDataA = ResultData.INSTANCE.a(106, new ResultData.PairExpandBean(ResultData.PairFailType.NORMAL, "oaf not support bind second"));
            getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.clm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskCheckPairIsCorrect.z(this.i, resultDataA);
                }
            });
            return resultDataA;
        }
        return ResultData.Companion.d(ResultData.INSTANCE, 0, getPairContext().getPairParams().getModel() + " ", 1, null);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    public final Object u(Continuation<? super Boolean> continuation) {
        Object objM4889constructorimpl;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(lo4.managerApi.isSupportDynamicRegisterAgent()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(getTAG(), "checkOafSupportSecond fail " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boxing.boxBoolean(false);
        }
        boolean zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
        gp4.d(getTAG(), "checkOafSupportSecond cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + ",supportDynamicRegisterAgent:" + zBooleanValue);
        return Boxing.boxBoolean(zBooleanValue);
    }
}
