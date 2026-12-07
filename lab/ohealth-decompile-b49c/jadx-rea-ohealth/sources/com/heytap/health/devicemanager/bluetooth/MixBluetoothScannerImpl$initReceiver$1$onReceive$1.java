package com.heytap.health.devicemanager.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.qz5;
import com.oplus.aiunit.vision.zw1;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initReceiver$1$onReceive$1", f = "MixBluetoothScannerImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE}, m = "invokeSuspend", n = {"device", "it", Node.ADDRESS, "name", "wrapper", "$i$a$-also-MixBluetoothScannerImpl$initReceiver$1$onReceive$1$1", "deviceType", "supportType"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class MixBluetoothScannerImpl$initReceiver$1$onReceive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Intent $intent;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ MixBluetoothScannerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixBluetoothScannerImpl$initReceiver$1$onReceive$1(Intent intent, MixBluetoothScannerImpl mixBluetoothScannerImpl, Continuation<? super MixBluetoothScannerImpl$initReceiver$1$onReceive$1> continuation) {
        super(2, continuation);
        this.$intent = intent;
        this.this$0 = mixBluetoothScannerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixBluetoothScannerImpl$initReceiver$1$onReceive$1(this.$intent, this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, android.os.Parcelable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                objectRef.element = this.$intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            } catch (Exception e) {
                gp4.b(this.this$0.TAG, "get bt device error " + e);
            }
            T t = objectRef.element;
            BluetoothDevice bluetoothDevice = (BluetoothDevice) t;
            if (bluetoothDevice != null) {
                MixBluetoothScannerImpl mixBluetoothScannerImpl = this.this$0;
                int type = ((BluetoothDevice) t).getType();
                int iC = qz5.a.c((BluetoothDevice) objectRef.element, null, type == 2);
                String address = ((BluetoothDevice) objectRef.element).getAddress();
                String name = ((BluetoothDevice) objectRef.element).getName();
                f2b.c(mixBluetoothScannerImpl.TAG, "BT device=" + name + " mac=" + d7b.a(address) + " deviceType=" + type + " supportType=" + iC);
                if (iC != -1) {
                    zw1 zw1Var = new zw1(address, name);
                    zw1Var.f = iC;
                    ProducerScope producerScope = mixBluetoothScannerImpl.producerScope;
                    if (producerScope != null) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef);
                        this.L$1 = bluetoothDevice;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(bluetoothDevice);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(address);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(name);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(zw1Var);
                        this.I$0 = 0;
                        this.I$1 = type;
                        this.I$2 = iC;
                        this.label = 1;
                        if (producerScope.send(zw1Var, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MixBluetoothScannerImpl$initReceiver$1$onReceive$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
