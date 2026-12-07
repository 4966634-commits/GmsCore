package com.heytap.health.devicepair.ui.wearospair;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.health.account.IAccount;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.manager.DeviceIdManager;
import com.heytap.health.service.SetupService;
import com.heytap.health.watchpair.oversea.ui.DeviceCountryNotSupportActivity;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.xkd;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.ui.wearospair.PairGuideActivity$onCreate$1$granted$1", f = "PairGuideActivity.kt", i = {0, 0, 0, 0, 0, 0}, l = {129}, m = "invokeSuspend", n = {"fastPairBundle", ServiceNodeBundleKeys.DEVICE_NAME, "currentBrand", "skipPair", "transfer", "isOnePlusDevice"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "Z$2"})
/* loaded from: classes10.dex */
public final class PairGuideActivity$onCreate$1$granted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    final /* synthetic */ PairGuideActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairGuideActivity$onCreate$1$granted$1(PairGuideActivity pairGuideActivity, Continuation<? super PairGuideActivity$onCreate$1$granted$1> continuation) {
        super(2, continuation);
        this.this$0 = pairGuideActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PairGuideActivity$onCreate$1$granted$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        String str;
        boolean zB;
        boolean z;
        String address;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Bundle bundleC = oea.c(this.this$0.getIntent(), "device_wearos_fast_pair");
            name = "";
            if (bundleC != null) {
                Parcelable parcelable = bundleC.getParcelable("android.bluetooth.device.extra.DEVICE");
                Intrinsics.checkNotNull(parcelable);
                BluetoothDevice bluetoothDevice = (BluetoothDevice) parcelable;
                f2b.o(this.this$0.TAG, "startSetup(extras: Bundle): " + d7b.a(bluetoothDevice.getAddress()) + " " + bluetoothDevice.getName());
                String name2 = bluetoothDevice.getName();
                if (name2 == null || name2.length() == 0 || (address = bluetoothDevice.getAddress()) == null || address.length() == 0) {
                    this.this$0.finish();
                    return Unit.INSTANCE;
                }
                this.this$0.k = bluetoothDevice.getAddress();
                PairGuideActivity pairGuideActivity = this.this$0;
                String str2 = (String) ur5.a(bluetoothDevice.getName()).a(new Function1() { // from class: com.heytap.health.devicepair.ui.wearospair.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ((DeviceModel) obj2).getModel();
                    }
                });
                pairGuideActivity.l = str2 != null ? str2 : "";
                name = bluetoothDevice.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            } else {
                PairGuideActivity pairGuideActivity2 = this.this$0;
                pairGuideActivity2.k = oea.h(pairGuideActivity2.getIntent(), "device_address");
                PairGuideActivity pairGuideActivity3 = this.this$0;
                pairGuideActivity3.l = oea.h(pairGuideActivity3.getIntent(), "device_model");
                String strH = oea.h(this.this$0.getIntent(), "device_pair_devicename");
                if (strH != null) {
                    name = strH;
                }
            }
            str = name;
            zB = oea.b(this.this$0.getIntent(), "device_skip_pair", false);
            boolean zB2 = oea.b(this.this$0.getIntent(), "device_pair_transfer", false);
            IAccount.HealthBrand healthBrandX = bm.a().x();
            Intrinsics.checkNotNullExpressionValue(healthBrandX, "currentBrand(...)");
            boolean zBooleanValue = ((Boolean) ur5.e(this.this$0.l).a(new Function1() { // from class: com.heytap.health.devicepair.ui.wearospair.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(((DeviceModel) obj2).j4());
                }
            })).booleanValue();
            if (((Boolean) ur5.e(this.this$0.l).a(new Function1() { // from class: com.heytap.health.devicepair.ui.wearospair.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(((DeviceModel) obj2).e8());
                }
            })).booleanValue() && ((healthBrandX == IAccount.HealthBrand.ONEPLUS && !zBooleanValue) || (healthBrandX == IAccount.HealthBrand.OPPO && zBooleanValue))) {
                this.this$0.Sa(healthBrandX);
            } else if (((Boolean) ur5.e(this.this$0.l).a(new Function1() { // from class: com.heytap.health.devicepair.ui.wearospair.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(((DeviceModel) obj2).T6());
                }
            })).booleanValue()) {
                PairGuideActivity pairGuideActivity4 = this.this$0;
                String mDeviceMac = pairGuideActivity4.k;
                Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
                String mDeviceModel = this.this$0.l;
                Intrinsics.checkNotNullExpressionValue(mDeviceModel, "mDeviceModel");
                this.L$0 = SpillingKt.nullOutSpilledVariable(bundleC);
                this.L$1 = str;
                this.L$2 = SpillingKt.nullOutSpilledVariable(healthBrandX);
                this.Z$0 = zB;
                this.Z$1 = zB2;
                this.Z$2 = zBooleanValue;
                this.label = 1;
                obj = pairGuideActivity4.Ua(mDeviceMac, mDeviceModel, zB2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zB2;
            } else {
                this.this$0.startActivity(new Intent(this.this$0, (Class<?>) DeviceCountryNotSupportActivity.class));
                this.this$0.finish();
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z = this.Z$1;
        zB = this.Z$0;
        str = (String) this.L$1;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            DeviceIdManager deviceIdManager = DeviceIdManager.a;
            String mDeviceModel2 = this.this$0.l;
            Intrinsics.checkNotNullExpressionValue(mDeviceModel2, "mDeviceModel");
            deviceIdManager.c(mDeviceModel2);
            PairGuideActivity pairGuideActivity5 = this.this$0;
            g5d.i(pairGuideActivity5, pairGuideActivity5.l);
            PairGuideActivity pairGuideActivity6 = this.this$0;
            g5d.h(pairGuideActivity6, pairGuideActivity6.k);
            g5d.l(true);
            this.this$0.startService(new Intent(this.this$0, (Class<?>) SetupService.class));
            xkd.S(this.this$0, zB, str, z);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PairGuideActivity$onCreate$1$granted$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
