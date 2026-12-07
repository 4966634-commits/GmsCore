package com.heytap.health.devicelog.feedback;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicelog.feedback.a;
import com.heytap.health.protocol.file.LogKitProto$LogKitActionReq;
import com.heytap.health.protocol.file.LogKitProto$LogKitStateRsp;
import com.oplus.aiunit.vision.LogGetParam;
import com.oplus.aiunit.vision.LogGetResult;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.t8n;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.xea;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import java.util.Map;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/devicelog/feedback/WaitDevicePackage;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/f1b;", "Lcom/oplus/aiunit/vision/g1b;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/MutableLiveData;", "", "deviceLogGetProgress", "", "c", "(Landroidx/lifecycle/MutableLiveData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogGetInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogGetInterceptors.kt\ncom/heytap/health/devicelog/feedback/WaitDevicePackage\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,437:1\n351#2,11:438\n*S KotlinDebug\n*F\n+ 1 LogGetInterceptors.kt\ncom/heytap/health/devicelog/feedback/WaitDevicePackage\n*L\n63#1:438,11\n*E\n"})
/* loaded from: classes10.dex */
public final class WaitDevicePackage implements xea<LogGetParam, LogGetResult> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function0<Unit> {
        public final /* synthetic */ Handler i;
        public final /* synthetic */ Runnable j;
        public final /* synthetic */ e k;
        public final /* synthetic */ d l;

        public b(Handler handler, Runnable runnable, e eVar, d dVar) {
            this.i = handler;
            this.j = runnable;
            this.k = eVar;
            this.l = dVar;
        }

        public final void a() {
            this.i.removeCallbacks(this.j);
            d26 d26Var = lo4.devicePrimary;
            d26Var.nodeApi.e(this.k);
            d26Var.messageApi.r(28, 1, this.l);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function1<Throwable, Unit> {
        public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> i;

        public c(Ref.ObjectRef<Function0<Unit>> objectRef) {
            this.i = objectRef;
        }

        public final void a(Throwable th) {
            Function0<Unit> function0;
            Function0<Unit> function02 = this.i.element;
            if (function02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cleanup");
                function0 = null;
            } else {
                function0 = function02;
            }
            function0.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/devicelog/feedback/WaitDevicePackage$d", "Lcom/oplus/aiunit/vision/jp4$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements jp4.a {
        public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> i;
        public final /* synthetic */ CancellableContinuation<String> j;
        public final /* synthetic */ MutableLiveData<Float> k;
        public final /* synthetic */ Handler l;
        public final /* synthetic */ Runnable m;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Ref.ObjectRef<Function0<Unit>> objectRef, CancellableContinuation<? super String> cancellableContinuation, MutableLiveData<Float> mutableLiveData, Handler handler, Runnable runnable) {
            this.i = objectRef;
            this.j = cancellableContinuation;
            this.k = mutableLiveData;
            this.l = handler;
            this.m = runnable;
        }

        @Override // com.oplus.aiunit.vision.jp4.a
        public void onMessageReceived(String mac, MessageEvent event) throws InvalidProtocolBufferException {
            Function0<Unit> function0;
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            LogKitProto$LogKitStateRsp from = LogKitProto$LogKitStateRsp.parseFrom(event.getData());
            f2b.o(Feedback.INSTANCE.a(), "notifyDeviceFinishLog onMessageReceived " + from);
            if (from.getAction() != 3) {
                if (from.getAction() == 2) {
                    this.k.postValue(Float.valueOf(from.getProgress() * 0.002f));
                    WaitDevicePackage.d(this.l, this.m);
                    return;
                }
                return;
            }
            Function0<Unit> function02 = this.i.element;
            if (function02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cleanup");
                function0 = null;
            } else {
                function0 = function02;
            }
            function0.invoke();
            if (t8n.b(from.getFileName())) {
                if (this.j.isActive()) {
                    CancellableContinuation<String> cancellableContinuation = this.j;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new RuntimeException("fileName is null when package finished"))));
                    return;
                }
                return;
            }
            if (this.j.isActive()) {
                CancellableContinuation<String> cancellableContinuation2 = this.j;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m4889constructorimpl(from.getFileName()));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/devicelog/feedback/WaitDevicePackage$e", "Lcom/oplus/aiunit/vision/up4$a;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements up4.a {
        public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> i;
        public final /* synthetic */ CancellableContinuation<String> j;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Ref.ObjectRef<Function0<Unit>> objectRef, CancellableContinuation<? super String> cancellableContinuation) {
            this.i = objectRef;
            this.j = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            f2b.o(Feedback.INSTANCE.a(), "notifyDeviceFinishLog onPeerConnected");
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(Node node) {
            Function0<Unit> function0;
            Intrinsics.checkNotNullParameter(node, "node");
            f2b.o(Feedback.INSTANCE.a(), "notifyDeviceFinishLog onPeerDisconnected");
            Function0<Unit> function02 = this.i.element;
            if (function02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cleanup");
                function0 = null;
            } else {
                function0 = function02;
            }
            function0.invoke();
            if (this.j.isActive()) {
                CancellableContinuation<String> cancellableContinuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("Disconnected"))));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Runnable {
        public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> i;
        public final /* synthetic */ CancellableContinuation<String> j;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Ref.ObjectRef<Function0<Unit>> objectRef, CancellableContinuation<? super String> cancellableContinuation) {
            this.i = objectRef;
            this.j = cancellableContinuation;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function0<Unit> function0;
            f2b.v(Feedback.INSTANCE.a(), "notifyDeviceFinishLog stall timeout, no progress within 300000ms");
            Function0<Unit> function02 = this.i.element;
            if (function02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cleanup");
                function0 = null;
            } else {
                function0 = function02;
            }
            function0.invoke();
            if (this.j.isActive()) {
                CancellableContinuation<String> cancellableContinuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("设备打包无进展"))));
            }
        }
    }

    public static final void d(Handler handler, Runnable runnable) {
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 300000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0119 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull xea.a<LogGetParam, LogGetResult> aVar, @NotNull Continuation<? super LogGetResult> continuation) throws Exception {
        WaitDevicePackage$intercept$1 waitDevicePackage$intercept$1;
        LogGetParam logGetParam;
        FeedbackOption fbOption;
        Map<String, String> fileKeys;
        FeedbackOption feedbackOption;
        xea.a<LogGetParam, LogGetResult> aVar2;
        LogGetParam logGetParam2;
        Object objA;
        if (continuation instanceof WaitDevicePackage$intercept$1) {
            waitDevicePackage$intercept$1 = (WaitDevicePackage$intercept$1) continuation;
            int i = waitDevicePackage$intercept$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                waitDevicePackage$intercept$1.label = i - Integer.MIN_VALUE;
            } else {
                waitDevicePackage$intercept$1 = new WaitDevicePackage$intercept$1(this, continuation);
            }
        }
        Object obj = waitDevicePackage$intercept$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = waitDevicePackage$intercept$1.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        feedbackOption = (FeedbackOption) waitDevicePackage$intercept$1.L$2;
                        logGetParam2 = (LogGetParam) waitDevicePackage$intercept$1.L$1;
                        aVar2 = (xea.a) waitDevicePackage$intercept$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            logGetParam = (LogGetParam) aVar.request();
            fbOption = logGetParam.getFbOption();
            List<String> uploadFailFiles = fbOption.getUploadFailFiles();
            if ((uploadFailFiles != null && !uploadFailFiles.isEmpty()) || ((fileKeys = fbOption.getFileKeys()) != null && !fileKeys.isEmpty())) {
                f2b.o(Feedback.INSTANCE.a(), "WaitDevicePackage skip, current is pre commit error now retry");
                waitDevicePackage$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                waitDevicePackage$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
                waitDevicePackage$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                waitDevicePackage$intercept$1.label = 1;
                Object objA2 = aVar.a(logGetParam, waitDevicePackage$intercept$1);
                if (objA2 != coroutine_suspended) {
                    return objA2;
                }
            } else if (fbOption.getCollectLog()) {
                MutableLiveData<a> mutableLiveDataC = logGetParam.c();
                Intrinsics.checkNotNull(mutableLiveDataC);
                mutableLiveDataC.postValue(a.C0344a.a);
                MutableLiveData<Float> mutableLiveDataA = logGetParam.a();
                Intrinsics.checkNotNull(mutableLiveDataA);
                waitDevicePackage$intercept$1.L$0 = aVar;
                waitDevicePackage$intercept$1.L$1 = logGetParam;
                waitDevicePackage$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                waitDevicePackage$intercept$1.label = 2;
                Object objC = c(mutableLiveDataA, waitDevicePackage$intercept$1);
                if (objC != coroutine_suspended) {
                    obj = objC;
                    feedbackOption = fbOption;
                    aVar2 = aVar;
                    logGetParam2 = logGetParam;
                }
            } else {
                waitDevicePackage$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                waitDevicePackage$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
                waitDevicePackage$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                waitDevicePackage$intercept$1.label = 3;
                objA = aVar.a(logGetParam, waitDevicePackage$intercept$1);
                if (objA != coroutine_suspended) {
                    return objA;
                }
            }
            return coroutine_suspended;
            logGetParam2.g().add((String) obj);
            logGetParam = logGetParam2;
            aVar = aVar2;
            fbOption = feedbackOption;
            waitDevicePackage$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            waitDevicePackage$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
            waitDevicePackage$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
            waitDevicePackage$intercept$1.label = 3;
            objA = aVar.a(logGetParam, waitDevicePackage$intercept$1);
            if (objA != coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (Exception e2) {
            throw new Exception("日志打包超时：" + e2.getMessage());
        }
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.heytap.health.devicelog.feedback.WaitDevicePackage$b] */
    public final Object c(MutableLiveData<Float> mutableLiveData, Continuation<? super String> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Handler handler = new Handler(Looper.getMainLooper());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        f fVar = new f(objectRef, cancellableContinuationImpl);
        d dVar = new d(objectRef, cancellableContinuationImpl, mutableLiveData, handler, fVar);
        e eVar = new e(objectRef, cancellableContinuationImpl);
        objectRef.element = new b(handler, fVar, eVar, dVar);
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.e(28, 1, dVar);
        d26Var.nodeApi.h(eVar);
        d26Var.messageApi.b(new MessageEvent(28, 1, LogKitProto$LogKitActionReq.newBuilder().setAction(3).build().toByteArray()));
        d(handler, fVar);
        cancellableContinuationImpl.invokeOnCancellation(new c(objectRef));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
