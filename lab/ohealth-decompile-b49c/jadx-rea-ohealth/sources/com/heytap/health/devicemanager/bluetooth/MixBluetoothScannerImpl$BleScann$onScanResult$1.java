package com.heytap.health.devicemanager.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o1e;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$BleScann$onScanResult$1", f = "MixBluetoothScannerImpl.kt", i = {0, 0, 0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA2_VALUE}, m = "invokeSuspend", n = {"device", "name", Node.ADDRESS, "wrapper", "supportType"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
/* loaded from: classes10.dex */
public final class MixBluetoothScannerImpl$BleScann$onScanResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScanResult $result;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MixBluetoothScannerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixBluetoothScannerImpl$BleScann$onScanResult$1(ScanResult scanResult, MixBluetoothScannerImpl mixBluetoothScannerImpl, Continuation<? super MixBluetoothScannerImpl$BleScann$onScanResult$1> continuation) {
        super(2, continuation);
        this.$result = scanResult;
        this.this$0 = mixBluetoothScannerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixBluetoothScannerImpl$BleScann$onScanResult$1(this.$result, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BluetoothDevice device = this.$result.getDevice();
            qz5 qz5Var = qz5.a;
            Intrinsics.checkNotNull(device);
            ScanRecord scanRecord = this.$result.getScanRecord();
            int iC = qz5Var.c(device, scanRecord != null ? scanRecord.getBytes() : null, true);
            String name = device.getName();
            String address = device.getAddress();
            String str = this.this$0.TAG;
            String strA = d7b.a(address);
            ScanRecord scanRecord2 = this.$result.getScanRecord();
            f2b.c(str, "BLE device=" + name + " mac=" + strA + " supportType=" + iC + " scanRecord:" + o1e.b(scanRecord2 != null ? scanRecord2.getBytes() : null));
            if (iC != -1) {
                zw1 zw1Var = new zw1(address, name, this.$result.getRssi(), this.$result.getScanRecord());
                zw1Var.f = iC;
                ProducerScope producerScope = this.this$0.producerScope;
                if (producerScope != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(device);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(name);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(address);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(zw1Var);
                    this.I$0 = iC;
                    this.label = 1;
                    if (producerScope.send(zw1Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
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
        return ((MixBluetoothScannerImpl$BleScann$onScanResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
