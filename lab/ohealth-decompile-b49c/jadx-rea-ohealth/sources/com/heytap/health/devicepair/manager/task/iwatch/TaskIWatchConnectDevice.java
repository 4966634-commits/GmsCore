package com.heytap.health.devicepair.manager.task.iwatch;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.a;
import com.heytap.health.devicepair.manager.helper.PairConnectHelper;
import com.heytap.health.devicepair.manager.task.iwatch.TaskIWatchConnectDevice;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.py9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/iwatch/TaskIWatchConnectDevice;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/py9;", "iWatchConnectDeviceCallback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/py9;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/py9;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskIWatchConnectDevice extends a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final py9 iWatchConnectDeviceCallback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskIWatchConnectDevice(@NotNull PairContext pairContext, @NotNull py9 iWatchConnectDeviceCallback) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        Intrinsics.checkNotNullParameter(iWatchConnectDeviceCallback, "iWatchConnectDeviceCallback");
        this.iWatchConnectDeviceCallback = iWatchConnectDeviceCallback;
        this.TAG = "TaskIWatchConnectDevice";
    }

    public static final Unit q(TaskIWatchConnectDevice taskIWatchConnectDevice) {
        taskIWatchConnectDevice.iWatchConnectDeviceCallback.b(ResultData.Companion.d(ResultData.INSTANCE, 0, null, 3, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        TaskIWatchConnectDevice$execute$1 taskIWatchConnectDevice$execute$1;
        if (continuation instanceof TaskIWatchConnectDevice$execute$1) {
            taskIWatchConnectDevice$execute$1 = (TaskIWatchConnectDevice$execute$1) continuation;
            int i = taskIWatchConnectDevice$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskIWatchConnectDevice$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskIWatchConnectDevice$execute$1 = new TaskIWatchConnectDevice$execute$1(this, continuation);
            }
        }
        Object objJ = taskIWatchConnectDevice$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskIWatchConnectDevice$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ);
            PairConnectHelper pairConnectHelper = new PairConnectHelper(getPairContext());
            getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.bmm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskIWatchConnectDevice.q(this.i);
                }
            });
            taskIWatchConnectDevice$execute$1.L$0 = SpillingKt.nullOutSpilledVariable(pairConnectHelper);
            taskIWatchConnectDevice$execute$1.label = 1;
            objJ = pairConnectHelper.j("iwatch", taskIWatchConnectDevice$execute$1);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        PairConnectHelper.b bVar = (PairConnectHelper.b) objJ;
        gp4.d(getTAG(), "pair result:" + bVar);
        if (bVar.getIsConnect()) {
            return ResultData.Companion.d(ResultData.INSTANCE, 0, "connect success", 1, null);
        }
        return ResultData.Companion.b(ResultData.INSTANCE, 0, new ResultData.PairExpandBean(ResultData.PairFailType.BT_CONNECT_FAIL, bVar.getNode().getErrorCode() + " connect fail"), 1, null);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }
}
