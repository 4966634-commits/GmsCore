package com.heytap.health.devicepair.manager.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.a;
import com.heytap.health.devicepair.manager.task.TaskCheckLocaIsBound;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.m53;
import com.oplus.aiunit.vision.ur5;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskCheckLocaIsBound;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/m53;", "callback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/m53;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/m53;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "", "o", "I", "FAIL_CODE_ALREADY_BOUND", TtmlNode.TAG_P, "FAIL_CODE_BOUND_LIMIT_EXCEEDED", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskCheckLocaIsBound extends a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final m53 callback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: o, reason: from kotlin metadata */
    public final int FAIL_CODE_ALREADY_BOUND;

    /* renamed from: p, reason: from kotlin metadata */
    public final int FAIL_CODE_BOUND_LIMIT_EXCEEDED;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckLocaIsBound(@NotNull PairContext pairContext, @NotNull m53 callback) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.TAG = "TaskCheckLocaIsBound";
        this.FAIL_CODE_ALREADY_BOUND = 101;
        this.FAIL_CODE_BOUND_LIMIT_EXCEEDED = 102;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.S5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit s(Ref.ObjectRef objectRef, TaskCheckLocaIsBound taskCheckLocaIsBound) {
        if (((ResultData) objectRef.element).c() == taskCheckLocaIsBound.FAIL_CODE_BOUND_LIMIT_EXCEEDED) {
            taskCheckLocaIsBound.callback.c((ResultData) objectRef.element);
        } else if (((ResultData) objectRef.element).c() == taskCheckLocaIsBound.FAIL_CODE_ALREADY_BOUND) {
            taskCheckLocaIsBound.callback.b((ResultData) objectRef.element);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, com.heytap.health.devicepair.manager.ResultData] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.heytap.health.devicepair.manager.ResultData] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, com.heytap.health.devicepair.manager.ResultData] */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        TaskCheckLocaIsBound$execute$1 taskCheckLocaIsBound$execute$1;
        if (continuation instanceof TaskCheckLocaIsBound$execute$1) {
            taskCheckLocaIsBound$execute$1 = (TaskCheckLocaIsBound$execute$1) continuation;
            int i = taskCheckLocaIsBound$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskCheckLocaIsBound$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskCheckLocaIsBound$execute$1 = new TaskCheckLocaIsBound$execute$1(this, continuation);
            }
        }
        Object obj = taskCheckLocaIsBound$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskCheckLocaIsBound$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) ur5.e(getPairContext().getPairParams().getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.vkm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TaskCheckLocaIsBound.r((DeviceModel) obj2));
                }
            })).booleanValue()) {
                taskCheckLocaIsBound$execute$1.label = 1;
                if (DelayKt.delay(1000L, taskCheckLocaIsBound$execute$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ResultData.Companion.d(ResultData.INSTANCE, 0, "loca no bound", 1, null);
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        Iterator<UserDeviceInfo> it = boundDeviceInfos.iterator();
        while (it.hasNext()) {
            if (UserDeviceInfo.isSameDevice(it.next(), getPairContext().getPairParams().getId())) {
                objectRef.element = b(this.FAIL_CODE_ALREADY_BOUND, ResultData.PairFailType.NORMAL, "loca already bound");
            }
        }
        if (((ResultData) objectRef.element).b() && !boundDeviceInfos.isEmpty()) {
            objectRef.element = b(this.FAIL_CODE_BOUND_LIMIT_EXCEEDED, ResultData.PairFailType.NORMAL, "loca already bound");
        }
        if (!((ResultData) objectRef.element).b()) {
            getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.wkm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskCheckLocaIsBound.s(objectRef, this);
                }
            });
        }
        return objectRef.element;
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }
}
