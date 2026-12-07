package com.heytap.health.devicemanager.util;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.UnpairResult;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.yx1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.util.WearOsHelper$clearAllWearosDevicesSync$2$1$tasks$1$1", f = "WearOsHelper.kt", i = {0, 1}, l = {192, 200}, m = "invokeSuspend", n = {"watchMac", "watchMac"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
public final class WearOsHelper$clearAllWearosDevicesSync$2$1$tasks$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Watch $watch;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WearOsHelper$clearAllWearosDevicesSync$2$1$tasks$1$1(Watch watch, Continuation<? super WearOsHelper$clearAllWearosDevicesSync$2$1$tasks$1$1> continuation) {
        super(2, continuation);
        this.$watch = watch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WearOsHelper$clearAllWearosDevicesSync$2$1$tasks$1$1(this.$watch, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0116 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0016, B:29:0x00f0, B:31:0x0116, B:32:0x011b, B:14:0x002a, B:24:0x0099, B:25:0x00b9, B:17:0x0031, B:19:0x0067, B:21:0x006d), top: B:37:0x000c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String strOrNull;
        String str;
        UnpairResult unpairResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            gp4.b("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(this.$watch.getMacAddress().orNull()) + "] error: " + e.getMessage());
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            strOrNull = this.$watch.getMacAddress().orNull();
            gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(strOrNull) + "] start processing in parallel");
            ConnectionState currentValue = this.$watch.isConnected().getCurrentValue();
            if (currentValue == null || !currentValue.getZza()) {
                gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(strOrNull) + "] unpairing...");
                SingleValueStream<UnpairResult> singleValueStreamUnpairWatch = CompanionSdk.INSTANCE.getApiProvider().getWatchApi().unpairWatch(this.$watch);
                this.L$0 = strOrNull;
                this.label = 2;
                obj = singleValueStreamUnpairWatch.await(this);
                if (obj != coroutine_suspended) {
                    str = strOrNull;
                    unpairResult = (UnpairResult) obj;
                    gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(str) + "] unpair result:" + unpairResult);
                    if (!unpairResult.getWasBluetoothBondRemoved()) {
                    }
                    gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(str) + "] completed");
                    return Unit.INSTANCE;
                }
            } else {
                gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(strOrNull) + "] disabling connection...");
                SingleValueStream<SuccessOrFailure> singleValueStreamDisableConnection = this.$watch.disableConnection();
                this.L$0 = strOrNull;
                this.label = 1;
                obj = singleValueStreamDisableConnection.await(this);
                if (obj == coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            unpairResult = (UnpairResult) obj;
            gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(str) + "] unpair result:" + unpairResult);
            if (!unpairResult.getWasBluetoothBondRemoved()) {
                yx1.a.m(str);
            }
            gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(str) + "] completed");
            return Unit.INSTANCE;
        }
        strOrNull = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(strOrNull) + "] disableConnection result:" + ((SuccessOrFailure) obj));
        gp4.d("WearOsHelper", "clearAllWearosDevicesSync [" + d7b.a(strOrNull) + "] unpairing...");
        SingleValueStream<UnpairResult> singleValueStreamUnpairWatch2 = CompanionSdk.INSTANCE.getApiProvider().getWatchApi().unpairWatch(this.$watch);
        this.L$0 = strOrNull;
        this.label = 2;
        obj = singleValueStreamUnpairWatch2.await(this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WearOsHelper$clearAllWearosDevicesSync$2$1$tasks$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
