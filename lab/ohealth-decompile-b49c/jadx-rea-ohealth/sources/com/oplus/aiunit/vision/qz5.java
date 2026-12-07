package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/qz5;", "", "<init>", "()V", "Landroid/bluetooth/BluetoothDevice;", "device", "", "scanRecord", "", "isBle", "", "c", "(Landroid/bluetooth/BluetoothDevice;[BZ)I", "", "b", "Ljava/lang/String;", "TAG", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class qz5 {

    @NotNull
    public static final qz5 a = new qz5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "DeviceManagerUtils";

    public static final int d(boolean z, DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.v7(z);
    }

    @SuppressLint({"MissingPermission"})
    public final int c(@NotNull BluetoothDevice device, @Nullable byte[] scanRecord, final boolean isBle) {
        Intrinsics.checkNotNullParameter(device, "device");
        return ((Number) ur5.a(device.getName()).a(new Function1() { // from class: com.oplus.aiunit.vision.nz5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(qz5.d(isBle, (DeviceModel) obj));
            }
        })).intValue();
    }
}
