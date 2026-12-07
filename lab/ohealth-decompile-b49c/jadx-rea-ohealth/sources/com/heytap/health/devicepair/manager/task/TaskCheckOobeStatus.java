package com.heytap.health.devicepair.manager.task;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.a;
import com.heytap.health.devicepair.manager.task.TaskCheckOobeStatus;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.n53;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskCheckOobeStatus;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/n53;", "callback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/n53;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/n53;", "getCallback", "()Lcom/oplus/aiunit/vision/n53;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskCheckOobeStatus extends a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final n53 callback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckOobeStatus(@NotNull PairContext pairContext, @NotNull n53 callback) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.TAG = "TaskCheckOobeStatus";
    }

    public static final Unit q(TaskCheckOobeStatus taskCheckOobeStatus, OobeStatusBean oobeStatusBean) {
        taskCheckOobeStatus.callback.b(oobeStatusBean.isOobeFinish());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        TaskCheckOobeStatus$execute$1 taskCheckOobeStatus$execute$1;
        if (continuation instanceof TaskCheckOobeStatus$execute$1) {
            taskCheckOobeStatus$execute$1 = (TaskCheckOobeStatus$execute$1) continuation;
            int i = taskCheckOobeStatus$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskCheckOobeStatus$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskCheckOobeStatus$execute$1 = new TaskCheckOobeStatus$execute$1(this, continuation);
            }
        }
        Object obj = taskCheckOobeStatus$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskCheckOobeStatus$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            taskCheckOobeStatus$execute$1.label = 1;
            if (DelayKt.delay(10000L, taskCheckOobeStatus$execute$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LiveData<OobeStatusBean> liveDataC = lo4.devicePrimary.nodeApi.c();
        if (liveDataC.isInitialized()) {
            final OobeStatusBean value = liveDataC.getValue();
            gp4.d(getTAG(), "oobe status:" + value);
            if (value != null && TextUtils.equals(value.getMac(), getPairContext().getPairParams().getId())) {
                getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.xkm
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCheckOobeStatus.q(this.i, value);
                    }
                });
            }
        }
        return ResultData.Companion.d(ResultData.INSTANCE, 0, "TaskCheckOobeStatus execute done", 1, null);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }
}
