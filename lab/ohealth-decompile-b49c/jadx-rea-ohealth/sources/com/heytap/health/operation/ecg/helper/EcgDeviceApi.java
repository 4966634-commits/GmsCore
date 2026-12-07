package com.heytap.health.operation.ecg.helper;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProtoV2$HideApp;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.t84;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/operation/ecg/helper/EcgDeviceApi;", "", "<init>", "()V", "", "f", "e", "d", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "c", "()Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgDeviceApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgDeviceApi.kt\ncom/heytap/health/operation/ecg/helper/EcgDeviceApi\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,122:1\n46#2,4:123\n*S KotlinDebug\n*F\n+ 1 EcgDeviceApi.kt\ncom/heytap/health/operation/ecg/helper/EcgDeviceApi\n*L\n36#1:123,4\n*E\n"})
/* loaded from: classes10.dex */
public final class EcgDeviceApi {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new d(CoroutineExceptionHandler.INSTANCE, this);

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/operation/ecg/helper/EcgDeviceApi$b", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.o("EcgDeviceApi", "sendAppShow success");
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("EcgDeviceApi", "sendAppShow onError");
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/operation/ecg/helper/EcgDeviceApi$c", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.o("EcgDeviceApi", "send60sShow success");
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("EcgDeviceApi", "send60sShow onError");
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 EcgDeviceApi.kt\ncom/heytap/health/operation/ecg/helper/EcgDeviceApi\n*L\n1#1,48:1\n37#2,3:49\n*E\n"})
    public static final class d extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ EcgDeviceApi i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(CoroutineExceptionHandler.Companion companion, EcgDeviceApi ecgDeviceApi) {
            super(companion);
            this.i = ecgDeviceApi;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("EcgDeviceApi", "EcgDeviceApi sendMsg error:" + exception.getMessage());
            this.i.d();
        }
    }

    public final MessageEvent b() {
        return new MessageEvent(5, 215, FitnessProtoV2$HideApp.newBuilder().setAppType(2).setShow(true).build().toByteArray());
    }

    public final MessageEvent c() {
        EcgRegionController ecgRegionController = new EcgRegionController();
        t84.Companion companion = t84.INSTANCE;
        boolean z = ecgRegionController.h(companion.a()) || ecgRegionController.i(companion.a());
        f2b.o("EcgDeviceApi", "buildMessageEvent needShow:" + z);
        return new MessageEvent(5, 215, FitnessProtoV2$HideApp.newBuilder().setAppType(1).setShow(z).build().toByteArray());
    }

    public final void d() {
        f2b.o("EcgDeviceApi", "sendAppShow");
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        d26 d26Var = lo4.devicePrimary;
        nn4.m(d26Var.callApi, currActiveMac, c(), new b(), null, 0L, 0, 56, null);
        nn4.m(d26Var.callApi, currActiveMac, b(), new c(), null, 0L, 0, 56, null);
    }

    public final void e() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), this.exceptionHandler, null, new EcgDeviceApi$sendEcgHrThreshold$1(null), 2, null);
    }

    public final void f() {
        f2b.o("EcgDeviceApi", "sendWatchAppShow");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), this.exceptionHandler, null, new EcgDeviceApi$sendWatchAppShow$1(this, null), 2, null);
    }
}
