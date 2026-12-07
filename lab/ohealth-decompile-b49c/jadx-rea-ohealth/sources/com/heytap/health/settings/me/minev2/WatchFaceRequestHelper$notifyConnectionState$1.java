package com.heytap.health.settings.me.minev2;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.me.minev2.WatchFaceRequestHelper;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jk3;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.minev2.WatchFaceRequestHelper$notifyConnectionState$1", f = "WatchFaceRequestHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WatchFaceRequestHelper$notifyConnectionState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserDeviceInfo $info;
    final /* synthetic */ int $state;
    int label;
    final /* synthetic */ WatchFaceRequestHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchFaceRequestHelper$notifyConnectionState$1(WatchFaceRequestHelper watchFaceRequestHelper, UserDeviceInfo userDeviceInfo, int i, Continuation<? super WatchFaceRequestHelper$notifyConnectionState$1> continuation) {
        super(2, continuation);
        this.this$0 = watchFaceRequestHelper;
        this.$info = userDeviceInfo;
        this.$state = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(UserDeviceInfo userDeviceInfo, uv5 uv5Var) {
        return (!uv5Var.S5() || uv5Var.a9()) ? userDeviceInfo.isConnect() : userDeviceInfo.isConnectByOppo() && userDeviceInfo.isConnectedByWearosBT();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchFaceRequestHelper$notifyConnectionState$1(this.this$0, this.$info, this.$state, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        gp4.d(this.this$0.TAG, "notifyConnectionState mac:" + d7b.a(this.$info.getMac()) + " currActiveMac:" + d7b.a(currActiveMac) + " state:" + this.$state + " wfRequestFlag:" + this.this$0.wfRequestFlag);
        if (UserDeviceInfo.isSameDevice(this.$info, currActiveMac)) {
            jk3 jk3VarB = ur5.b(this.$info);
            final UserDeviceInfo userDeviceInfo = this.$info;
            if (((Boolean) jk3VarB.a(new Function1() { // from class: com.heytap.health.settings.me.minev2.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(WatchFaceRequestHelper$notifyConnectionState$1.invokeSuspend$lambda$0(userDeviceInfo, (uv5) obj2));
                }
            })).booleanValue()) {
                this.this$0.wfRequestFlag = WatchFaceRequestHelper.a.b.a;
            } else if (!Intrinsics.areEqual(this.this$0.wfRequestFlag, WatchFaceRequestHelper.a.c.a)) {
                this.this$0.wfRequestFlag = WatchFaceRequestHelper.a.C0374a.a;
            }
        }
        gp4.d(this.this$0.TAG, "change flag to " + this.this$0.wfRequestFlag);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchFaceRequestHelper$notifyConnectionState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
