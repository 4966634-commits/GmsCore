package com.heytap.health.devicepair.manager.task;

import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.helper.PairConnectHelper;
import com.heytap.health.devicepair.manager.task.TaskConnectDevice;
import com.op.proto.BindDeviceResponse;
import com.oplus.aiunit.vision.at3;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.j22;
import com.oplus.aiunit.vision.kk3;
import com.oplus.aiunit.vision.kp9;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.p1f;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.zph;
import com.oplus.aiunit.vision.zw1;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0012J\u0019\u0010 \u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010\u0012J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020&8\u0016X\u0096D¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00105\u001a\u0002008\u0006X\u0086D¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00108\u001a\u0002008\u0006X\u0086D¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R\u001a\u0010;\u001a\u0002008\u0006X\u0086D¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u00104R$\u0010C\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR*\u0010K\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082D¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020L8\u0002X\u0082D¢\u0006\u0006\n\u0004\bP\u0010NR\u0014\u0010S\u001a\u00020L8\u0002X\u0082D¢\u0006\u0006\n\u0004\bR\u0010NR\u0014\u0010U\u001a\u0002008\u0002X\u0082D¢\u0006\u0006\n\u0004\bT\u00102R\u0014\u0010W\u001a\u0002008\u0002X\u0082D¢\u0006\u0006\n\u0004\bV\u00102R\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006^²\u0006\f\u0010]\u001a\u00020\\8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskConnectDevice;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/oplus/aiunit/vision/zph;", "Ljava/lang/Runnable;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/at3;", "connectDeviceCallback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/at3;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/heytap/health/devicepair/manager/ResultData;", "R", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ExifInterface.LONGITUDE_WEST, "", "X", "()V", ExifInterface.LONGITUDE_EAST, "resultData", "S", "(Lcom/heytap/health/devicepair/manager/ResultData;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Q", "(Lcom/oplus/wearable/linkservice/sdk/Node;)Lcom/heytap/health/devicepair/manager/ResultData;", "P", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "k", "Lcom/oplus/aiunit/vision/zw1;", "bluetoothDevice", "f", "(Lcom/oplus/aiunit/vision/zw1;)V", "g", "run", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/at3;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper;", "o", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper;", "pairConnectHelper", "", TtmlNode.TAG_P, "I", "getCODE_SCAN_FIND_THE_DEVICE", "()I", "CODE_SCAN_FIND_THE_DEVICE", "q", "getCODE_SCAN_NOT_FIND_DEVICE", "CODE_SCAN_NOT_FIND_DEVICE", "r", "getCODE_SCAN_NORMAL", "CODE_SCAN_NORMAL", "Lcom/oplus/aiunit/vision/kp9;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/kp9;", "getBluetoothScanner", "()Lcom/oplus/aiunit/vision/kp9;", "U", "(Lcom/oplus/aiunit/vision/kp9;)V", "bluetoothScanner", "Lkotlinx/coroutines/CancellableContinuation;", "t", "Lkotlinx/coroutines/CancellableContinuation;", "getScanContinuation", "()Lkotlinx/coroutines/CancellableContinuation;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lkotlinx/coroutines/CancellableContinuation;)V", "scanContinuation", "", "u", "J", "SCAN_INTERVAL", "v", "SCAN_INTERVAL_W3", "w", "SCAN_INTERVAL_BAND", "x", "NOT_BLUETOOTH", "y", "WATCH_BLUETOOTH_OFF", "Landroid/os/Handler;", "z", "Landroid/os/Handler;", "handler", "Lcom/oplus/aiunit/vision/kk3;", "compatModel", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTaskConnectDevice.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskConnectDevice.kt\ncom/heytap/health/devicepair/manager/task/TaskConnectDevice\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,300:1\n351#2,11:301\n*S KotlinDebug\n*F\n+ 1 TaskConnectDevice.kt\ncom/heytap/health/devicepair/manager/task/TaskConnectDevice\n*L\n199#1:301,11\n*E\n"})
/* loaded from: classes10.dex */
public final class TaskConnectDevice extends com.heytap.health.devicepair.manager.a implements zph, Runnable {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final at3 connectDeviceCallback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final PairConnectHelper pairConnectHelper;

    /* renamed from: p, reason: from kotlin metadata */
    public final int CODE_SCAN_FIND_THE_DEVICE;

    /* renamed from: q, reason: from kotlin metadata */
    public final int CODE_SCAN_NOT_FIND_DEVICE;

    /* renamed from: r, reason: from kotlin metadata */
    public final int CODE_SCAN_NORMAL;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public kp9 bluetoothScanner;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public CancellableContinuation<? super ResultData> scanContinuation;

    /* renamed from: u, reason: from kotlin metadata */
    public final long SCAN_INTERVAL;

    /* renamed from: v, reason: from kotlin metadata */
    public final long SCAN_INTERVAL_W3;

    /* renamed from: w, reason: from kotlin metadata */
    public final long SCAN_INTERVAL_BAND;

    /* renamed from: x, reason: from kotlin metadata */
    public final int NOT_BLUETOOTH;

    /* renamed from: y, reason: from kotlin metadata */
    public final int WATCH_BLUETOOTH_OFF;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<DeviceModel, Long> {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return Long.valueOf(applyMode.getWatch3() ? TaskConnectDevice.this.SCAN_INTERVAL_W3 : applyMode.F7() ? TaskConnectDevice.this.SCAN_INTERVAL_BAND : TaskConnectDevice.this.SCAN_INTERVAL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskConnectDevice(@NotNull PairContext pairContext, @NotNull at3 connectDeviceCallback) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        Intrinsics.checkNotNullParameter(connectDeviceCallback, "connectDeviceCallback");
        this.connectDeviceCallback = connectDeviceCallback;
        this.TAG = "TaskConnectDevice";
        this.pairConnectHelper = new PairConnectHelper(pairContext);
        this.CODE_SCAN_FIND_THE_DEVICE = 100;
        this.CODE_SCAN_NOT_FIND_DEVICE = 101;
        this.CODE_SCAN_NORMAL = 103;
        this.SCAN_INTERVAL = 4500L;
        this.SCAN_INTERVAL_W3 = DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT;
        this.SCAN_INTERVAL_BAND = 15000L;
        this.NOT_BLUETOOTH = 11205;
        this.WATCH_BLUETOOTH_OFF = 11206;
        this.handler = new Handler(Looper.getMainLooper());
    }

    public static final kk3 F(TaskConnectDevice taskConnectDevice) {
        return ur5.e(taskConnectDevice.getPairContext().getPairParams().getModel());
    }

    public static final kk3 G(Lazy<kk3> lazy) {
        return lazy.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit H(TaskConnectDevice taskConnectDevice, Ref.ObjectRef objectRef) {
        taskConnectDevice.connectDeviceCallback.d((ResultData) objectRef.element);
        return Unit.INSTANCE;
    }

    public static final Unit I(TaskConnectDevice taskConnectDevice, ResultData resultData) {
        taskConnectDevice.connectDeviceCallback.c(resultData);
        return Unit.INSTANCE;
    }

    public static final boolean K(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    public static final boolean L(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    public static final boolean M(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.P7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit N(TaskConnectDevice taskConnectDevice, Ref.ObjectRef objectRef) {
        taskConnectDevice.connectDeviceCallback.b((ResultData) objectRef.element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit O(TaskConnectDevice taskConnectDevice, Ref.ObjectRef objectRef) {
        taskConnectDevice.connectDeviceCallback.a((ResultData) objectRef.element);
        return Unit.INSTANCE;
    }

    private final void X() {
        gp4.d(getTAG(), "stopScan");
        kp9 kp9Var = this.bluetoothScanner;
        if (kp9Var != null) {
            kp9Var.b();
            kp9Var.a(this);
            kp9Var.destroy();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(Continuation<? super ResultData> continuation) {
        TaskConnectDevice$connect$1 taskConnectDevice$connect$1;
        if (continuation instanceof TaskConnectDevice$connect$1) {
            taskConnectDevice$connect$1 = (TaskConnectDevice$connect$1) continuation;
            int i = taskConnectDevice$connect$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskConnectDevice$connect$1.label = i - Integer.MIN_VALUE;
            } else {
                taskConnectDevice$connect$1 = new TaskConnectDevice$connect$1(this, continuation);
            }
        }
        Object objJ = taskConnectDevice$connect$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskConnectDevice$connect$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ);
            String str = "oobe pair by " + getPairContext().getPairParams().getModel();
            PairConnectHelper pairConnectHelper = this.pairConnectHelper;
            taskConnectDevice$connect$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            taskConnectDevice$connect$1.label = 1;
            objJ = pairConnectHelper.j(str, taskConnectDevice$connect$1);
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
        gp4.d(getTAG(), "connect result," + bVar);
        this.pairConnectHelper.i();
        Node node = bVar.getNode();
        return bVar.getIsConnect() ? P(node) : Q(node);
    }

    public final ResultData P(Node node) {
        return ResultData.Companion.d(ResultData.INSTANCE, 0, "connect device success", 1, null);
    }

    public final ResultData Q(Node node) {
        String str;
        int i;
        String errorMsg = node.getErrorMsg();
        if (yx1.a.o()) {
            str = errorMsg;
            i = 0;
        } else {
            i = this.NOT_BLUETOOTH;
            str = "msg:phone bt off";
        }
        ResultData.PairFailType pairFailType = ResultData.PairFailType.BT_CONNECT_FAIL;
        Intrinsics.checkNotNull(str);
        return b(i, pairFailType, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(Continuation<? super ResultData> continuation) {
        TaskConnectDevice$requestBind$1 taskConnectDevice$requestBind$1;
        Object objM4889constructorimpl;
        if (continuation instanceof TaskConnectDevice$requestBind$1) {
            taskConnectDevice$requestBind$1 = (TaskConnectDevice$requestBind$1) continuation;
            int i = taskConnectDevice$requestBind$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskConnectDevice$requestBind$1.label = i - Integer.MIN_VALUE;
            } else {
                taskConnectDevice$requestBind$1 = new TaskConnectDevice$requestBind$1(this, continuation);
            }
        }
        TaskConnectDevice$requestBind$1 taskConnectDevice$requestBind$12 = taskConnectDevice$requestBind$1;
        Object objE = taskConnectDevice$requestBind$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskConnectDevice$requestBind$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objE);
                if (getPairContext().getPairParams().getId() == null) {
                    return com.heytap.health.devicepair.manager.a.c(this, 0, ResultData.PairFailType.OTHER, "bindBand mac is null", 1, null);
                }
                Result.Companion companion = Result.INSTANCE;
                String id = getPairContext().getPairParams().getId();
                MessageEvent messageEventN0 = d5c.n0();
                Intrinsics.checkNotNullExpressionValue(messageEventN0, "requestDeviceBind(...)");
                TaskConnectDevice$requestBind$rsp$1$1 taskConnectDevice$requestBind$rsp$1$1 = TaskConnectDevice$requestBind$rsp$1$1.INSTANCE;
                taskConnectDevice$requestBind$12.I$0 = 0;
                taskConnectDevice$requestBind$12.label = 1;
                objE = DeviceUtilsKt.e(id, messageEventN0, taskConnectDevice$requestBind$rsp$1$1, null, 30000L, 0, taskConnectDevice$requestBind$12, 40, null);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
            }
            objM4889constructorimpl = Result.m4889constructorimpl((BindDeviceResponse.bind_rsp_t) objE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            return com.heytap.health.devicepair.manager.a.c(this, 0, ResultData.PairFailType.PB, "requestBind pb error," + thM4892exceptionOrNullimpl.getMessage(), 1, null);
        }
        BindDeviceResponse.bind_rsp_t bind_rsp_tVar = (BindDeviceResponse.bind_rsp_t) objM4889constructorimpl;
        if (bind_rsp_tVar.getBindResult() == 0) {
            return ResultData.Companion.d(ResultData.INSTANCE, 0, "device 1.26 allow bind", 1, null);
        }
        return com.heytap.health.devicepair.manager.a.c(this, 0, ResultData.PairFailType.PB, "device 1.26 result not 0," + bind_rsp_tVar.getBindResult(), 1, null);
    }

    public final void S(ResultData resultData) {
        l(this.scanContinuation, resultData);
    }

    public final ResultData T() {
        return mz0.h().q(p1f.e()) ? ResultData.Companion.d(ResultData.INSTANCE, 0, "SendPairStart success", 1, null) : com.heytap.health.devicepair.manager.a.c(this, 0, ResultData.PairFailType.OTHER, "SendPairStart error", 1, null);
    }

    public final void U(@Nullable kp9 kp9Var) {
        this.bluetoothScanner = kp9Var;
    }

    public final void V(@Nullable CancellableContinuation<? super ResultData> cancellableContinuation) {
        this.scanContinuation = cancellableContinuation;
    }

    public final Object W(Continuation<? super ResultData> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        V(cancellableContinuationImpl);
        MixBluetoothScannerImpl mixBluetoothScannerImpl = new MixBluetoothScannerImpl(getPairContext().getContext());
        mixBluetoothScannerImpl.f(this);
        mixBluetoothScannerImpl.t();
        U(mixBluetoothScannerImpl);
        this.handler.removeCallbacksAndMessages(null);
        this.handler.postDelayed(this, ((Number) ur5.e(getPairContext().getPairParams().getModel()).a(new a())).longValue());
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x026a A[PHI: r4 r6 r8
  0x026a: PHI (r4v13 int) = (r4v11 int), (r4v11 int), (r4v16 int) binds: [B:57:0x023b, B:59:0x0250, B:64:0x0267] A[DONT_GENERATE, DONT_INLINE]
  0x026a: PHI (r6v12 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r6v10 kotlin.jvm.internal.Ref$ObjectRef)
  (r6v10 kotlin.jvm.internal.Ref$ObjectRef)
  (r6v14 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:57:0x023b, B:59:0x0250, B:64:0x0267] A[DONT_GENERATE, DONT_INLINE]
  0x026a: PHI (r8v15 kotlin.Lazy) = (r8v12 kotlin.Lazy), (r8v12 kotlin.Lazy), (r8v16 kotlin.Lazy) binds: [B:57:0x023b, B:59:0x0250, B:64:0x0267] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v63, types: [T, com.heytap.health.devicepair.manager.ResultData] */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, com.heytap.health.devicepair.manager.ResultData] */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        TaskConnectDevice$execute$1 taskConnectDevice$execute$1;
        Lazy lazy;
        Ref.ObjectRef objectRef;
        int i;
        Lazy lazy2;
        Ref.ObjectRef objectRef2;
        T t;
        ResultData resultData;
        Lazy lazy3;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Object obj;
        int i2;
        Lazy lazy4;
        final Ref.ObjectRef objectRef5;
        int iC;
        T tD;
        Ref.ObjectRef objectRef6;
        Ref.ObjectRef objectRef7;
        Lazy lazy5;
        Ref.ObjectRef objectRef8;
        T t2;
        Ref.ObjectRef objectRef9;
        T t3;
        if (continuation instanceof TaskConnectDevice$execute$1) {
            taskConnectDevice$execute$1 = (TaskConnectDevice$execute$1) continuation;
            int i3 = taskConnectDevice$execute$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                taskConnectDevice$execute$1.label = i3 - Integer.MIN_VALUE;
            } else {
                taskConnectDevice$execute$1 = new TaskConnectDevice$execute$1(this, continuation);
            }
        }
        Object obj2 = taskConnectDevice$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = taskConnectDevice$execute$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj2);
            gp4.a(getTAG(), "executor->connect device");
            lazy = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.olm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskConnectDevice.F(this.i);
                }
            });
            objectRef = new Ref.ObjectRef();
            i = this.CODE_SCAN_NORMAL;
            yx1 yx1Var = yx1.a;
            if (yx1Var.o()) {
                ResultData.Companion companion = ResultData.INSTANCE;
                final ResultData resultDataD = ResultData.Companion.d(companion, 0, "start connect", 1, null);
                resultDataD.k(j22.a(getPairContext().getPairParams().getId()));
                getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.plm
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskConnectDevice.I(this.i, resultDataD);
                    }
                });
                if (!yx1Var.p(getPairContext().getPairParams().getId())) {
                    taskConnectDevice$execute$1.L$0 = lazy;
                    taskConnectDevice$execute$1.L$1 = objectRef;
                    taskConnectDevice$execute$1.L$2 = SpillingKt.nullOutSpilledVariable(resultDataD);
                    taskConnectDevice$execute$1.L$3 = objectRef;
                    taskConnectDevice$execute$1.I$0 = i;
                    taskConnectDevice$execute$1.label = 2;
                    Object objW = W(taskConnectDevice$execute$1);
                    if (objW != coroutine_suspended) {
                        lazy2 = lazy;
                        objectRef2 = objectRef;
                        t = objW;
                        resultData = resultDataD;
                        objectRef.element = t;
                        iC = ((ResultData) objectRef2.element).c();
                        gp4.d(getTAG(), "scan code:" + iC);
                        if (!((ResultData) objectRef2.element).b()) {
                        }
                    }
                } else if (((Boolean) G(lazy).a(new Function1() { // from class: com.oplus.aiunit.vision.qlm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return Boolean.valueOf(TaskConnectDevice.K((DeviceModel) obj3));
                    }
                })).booleanValue() && lo4.managerApi.isConnected(getPairContext().getPairParams().getId())) {
                    objectRef4 = objectRef;
                    tD = ResultData.Companion.d(companion, 0, "band is connect,continue", 1, null);
                    objectRef.element = tD;
                    objectRef5 = objectRef4;
                    iC = i;
                    lazy4 = lazy;
                    if (((ResultData) objectRef5.element).b()) {
                    }
                    if (((ResultData) objectRef5.element).b()) {
                    }
                } else {
                    taskConnectDevice$execute$1.L$0 = lazy;
                    taskConnectDevice$execute$1.L$1 = objectRef;
                    taskConnectDevice$execute$1.L$2 = SpillingKt.nullOutSpilledVariable(resultDataD);
                    taskConnectDevice$execute$1.L$3 = objectRef;
                    taskConnectDevice$execute$1.I$0 = i;
                    taskConnectDevice$execute$1.label = 1;
                    Object objE = E(taskConnectDevice$execute$1);
                    if (objE != coroutine_suspended) {
                        lazy3 = lazy;
                        objectRef3 = objectRef;
                        objectRef4 = objectRef3;
                        obj = objE;
                        i2 = i;
                        ResultData resultData2 = (ResultData) obj;
                        i = i2;
                        objectRef = objectRef3;
                        lazy = lazy3;
                        tD = resultData2;
                        objectRef.element = tD;
                        objectRef5 = objectRef4;
                        iC = i;
                        lazy4 = lazy;
                        if (((ResultData) objectRef5.element).b()) {
                        }
                        if (((ResultData) objectRef5.element).b()) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            objectRef.element = b(this.NOT_BLUETOOTH, ResultData.PairFailType.BT_CONNECT_FAIL, "connect device,phone bt off");
            lazy4 = lazy;
            objectRef5 = objectRef;
            iC = i;
            if (((ResultData) objectRef5.element).b()) {
            }
            if (((ResultData) objectRef5.element).b()) {
            }
        } else if (i4 == 1) {
            i2 = taskConnectDevice$execute$1.I$0;
            objectRef3 = (Ref.ObjectRef) taskConnectDevice$execute$1.L$3;
            objectRef4 = (Ref.ObjectRef) taskConnectDevice$execute$1.L$1;
            lazy3 = (Lazy) taskConnectDevice$execute$1.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = obj2;
            ResultData resultData22 = (ResultData) obj;
            i = i2;
            objectRef = objectRef3;
            lazy = lazy3;
            tD = resultData22;
            objectRef.element = tD;
            objectRef5 = objectRef4;
            iC = i;
            lazy4 = lazy;
            if (((ResultData) objectRef5.element).b()) {
            }
            if (((ResultData) objectRef5.element).b()) {
            }
        } else if (i4 == 2) {
            objectRef = (Ref.ObjectRef) taskConnectDevice$execute$1.L$3;
            resultData = (ResultData) taskConnectDevice$execute$1.L$2;
            objectRef2 = (Ref.ObjectRef) taskConnectDevice$execute$1.L$1;
            lazy2 = (Lazy) taskConnectDevice$execute$1.L$0;
            ResultKt.throwOnFailure(obj2);
            t = obj2;
            objectRef.element = t;
            iC = ((ResultData) objectRef2.element).c();
            gp4.d(getTAG(), "scan code:" + iC);
            if (!((ResultData) objectRef2.element).b()) {
                X();
                taskConnectDevice$execute$1.L$0 = lazy2;
                taskConnectDevice$execute$1.L$1 = objectRef2;
                taskConnectDevice$execute$1.L$2 = SpillingKt.nullOutSpilledVariable(resultData);
                taskConnectDevice$execute$1.L$3 = objectRef2;
                taskConnectDevice$execute$1.I$0 = iC;
                taskConnectDevice$execute$1.label = 3;
                Object objE2 = E(taskConnectDevice$execute$1);
                if (objE2 != coroutine_suspended) {
                    objectRef6 = objectRef2;
                    objectRef7 = objectRef6;
                    lazy5 = lazy2;
                    t2 = objE2;
                    objectRef6.element = t2;
                    objectRef5 = objectRef7;
                    lazy4 = lazy5;
                    if (((ResultData) objectRef5.element).b()) {
                    }
                    if (((ResultData) objectRef5.element).b()) {
                        if (((ResultData) objectRef5.element).b()) {
                        }
                        if (!((ResultData) objectRef5.element).b()) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            objectRef5 = objectRef2;
            lazy4 = lazy2;
            if (((ResultData) objectRef5.element).b()) {
            }
            if (((ResultData) objectRef5.element).b()) {
            }
        } else {
            if (i4 == 3) {
                iC = taskConnectDevice$execute$1.I$0;
                objectRef6 = (Ref.ObjectRef) taskConnectDevice$execute$1.L$3;
                objectRef7 = (Ref.ObjectRef) taskConnectDevice$execute$1.L$1;
                lazy5 = (Lazy) taskConnectDevice$execute$1.L$0;
                ResultKt.throwOnFailure(obj2);
                t2 = obj2;
                objectRef6.element = t2;
                objectRef5 = objectRef7;
                lazy4 = lazy5;
                if (((ResultData) objectRef5.element).b()) {
                    ip4 ip4Var = lo4.managerApi;
                    UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(getPairContext().getPairParams().getId());
                    if (boundDeviceInfoByMac != null) {
                        boundDeviceInfoByMac.setSecondary(getPairContext().getPairParams().isSecond() ? 1 : 0);
                        ip4Var.v(boundDeviceInfoByMac, "update secondary value");
                    } else {
                        gp4.b(getTAG(), "update secondary value fail,not find " + d7b.a(getPairContext().getPairParams().getId()));
                    }
                }
                if (((ResultData) objectRef5.element).b() && ((Boolean) G(lazy4).a(new Function1() { // from class: com.oplus.aiunit.vision.rlm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return Boolean.valueOf(TaskConnectDevice.L((DeviceModel) obj3));
                    }
                })).booleanValue()) {
                    taskConnectDevice$execute$1.L$0 = lazy4;
                    taskConnectDevice$execute$1.L$1 = objectRef5;
                    taskConnectDevice$execute$1.L$2 = objectRef5;
                    taskConnectDevice$execute$1.L$3 = null;
                    taskConnectDevice$execute$1.I$0 = iC;
                    taskConnectDevice$execute$1.label = 4;
                    Object objR = R(taskConnectDevice$execute$1);
                    if (objR != coroutine_suspended) {
                        objectRef8 = objectRef5;
                        t3 = objR;
                        objectRef5.element = t3;
                        objectRef5 = objectRef8;
                        if (((ResultData) objectRef5.element).b()) {
                        }
                        if (!((ResultData) objectRef5.element).b()) {
                        }
                    }
                } else {
                    if (((ResultData) objectRef5.element).b()) {
                    }
                    if (!((ResultData) objectRef5.element).b()) {
                    }
                }
                return coroutine_suspended;
            }
            if (i4 == 4) {
                iC = taskConnectDevice$execute$1.I$0;
                objectRef5 = (Ref.ObjectRef) taskConnectDevice$execute$1.L$2;
                objectRef8 = (Ref.ObjectRef) taskConnectDevice$execute$1.L$1;
                lazy4 = (Lazy) taskConnectDevice$execute$1.L$0;
                ResultKt.throwOnFailure(obj2);
                t3 = obj2;
                objectRef5.element = t3;
                objectRef5 = objectRef8;
                if (((ResultData) objectRef5.element).b()) {
                    objectRef5.element = T();
                }
                if (!((ResultData) objectRef5.element).b()) {
                    if (((Boolean) G(lazy4).a(new Function1() { // from class: com.oplus.aiunit.vision.slm
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return Boolean.valueOf(TaskConnectDevice.M((DeviceModel) obj3));
                        }
                    })).booleanValue()) {
                        taskConnectDevice$execute$1.L$0 = SpillingKt.nullOutSpilledVariable(lazy4);
                        taskConnectDevice$execute$1.L$1 = objectRef5;
                        taskConnectDevice$execute$1.L$2 = null;
                        taskConnectDevice$execute$1.L$3 = null;
                        taskConnectDevice$execute$1.I$0 = iC;
                        taskConnectDevice$execute$1.label = 5;
                        if (DelayKt.delay(1000L, taskConnectDevice$execute$1) != coroutine_suspended) {
                            objectRef9 = objectRef5;
                            objectRef5 = objectRef9;
                        }
                        return coroutine_suspended;
                    }
                    getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.tlm
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskConnectDevice.N(this.i, objectRef5);
                        }
                    });
                } else if (((ResultData) objectRef5.element).c() == this.NOT_BLUETOOTH) {
                    ResultData.PairExpandBean pairExpandBean = ((ResultData) objectRef5.element).getPairExpandBean();
                    pairExpandBean.setMsg(pairExpandBean.getMsg() + "bluetooth is off");
                    getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.ulm
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskConnectDevice.O(this.i, objectRef5);
                        }
                    });
                } else if (((ResultData) objectRef5.element).c() == this.WATCH_BLUETOOTH_OFF) {
                    if (iC == this.CODE_SCAN_NOT_FIND_DEVICE) {
                        ResultData.PairExpandBean pairExpandBean2 = ((ResultData) objectRef5.element).getPairExpandBean();
                        pairExpandBean2.setMsg(pairExpandBean2.getMsg() + ",watch bluetooth off");
                        gp4.d(getTAG(), "connect error:" + objectRef5.element);
                        getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.vlm
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TaskConnectDevice.H(this.i, objectRef5);
                            }
                        });
                    } else {
                        ((ResultData) objectRef5.element).a(0);
                    }
                }
            } else {
                if (i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef9 = (Ref.ObjectRef) taskConnectDevice$execute$1.L$1;
                ResultKt.throwOnFailure(obj2);
                objectRef5 = objectRef9;
                getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.tlm
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskConnectDevice.N(this.i, objectRef5);
                    }
                });
            }
        }
        return objectRef5.element;
    }

    @Override // com.oplus.aiunit.vision.zph
    public void f(@Nullable zw1 bluetoothDevice) {
        if (bluetoothDevice != null) {
            String strA = bluetoothDevice.a();
            gp4.a(getTAG(), "scanAddress= " + strA + ",mDeviceAddress=" + getPairContext().getPairParams().getId());
            if (getPairContext().getPairParams().getId() == null || !Intrinsics.areEqual(getPairContext().getPairParams().getId(), strA)) {
                return;
            }
            X();
            this.handler.removeCallbacksAndMessages(null);
            S(ResultData.INSTANCE.c(this.CODE_SCAN_FIND_THE_DEVICE, "scan to device"));
        }
    }

    @Override // com.oplus.aiunit.vision.zph
    public void g() {
        gp4.a(getTAG(), "onScanFinished ");
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.heytap.health.devicepair.manager.a
    public void k() {
        super.k();
        this.bluetoothScanner = null;
        X();
        CancellableContinuation<? super ResultData> cancellableContinuation = this.scanContinuation;
        if (cancellableContinuation != null) {
            CancellableContinuation.DefaultImpls.cancel$default(cancellableContinuation, null, 1, null);
        }
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // java.lang.Runnable
    public void run() {
        S(ResultData.INSTANCE.c(this.CODE_SCAN_NOT_FIND_DEVICE, "scan timeout"));
    }
}
