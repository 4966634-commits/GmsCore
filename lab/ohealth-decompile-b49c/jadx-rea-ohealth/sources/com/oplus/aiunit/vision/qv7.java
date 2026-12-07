package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/qv7;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "nodeConnectionType", "", "b", "(Ljava/lang/String;I)V", "cod", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class qv7 {

    @NotNull
    public static final qv7 a = new qv7();

    @SuppressLint({"MissingPermission", "PrivateApi"})
    public final void a(@NotNull String mac, int cod) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(mac, "mac");
        try {
            BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(mac);
            int iHashCode = remoteDevice.getBluetoothClass().hashCode();
            if (iHashCode != cod) {
                Class<?> cls = Class.forName("android.bluetooth.OplusBluetoothDevice");
                cls.getMethod("setBluetoothDeviceCod", Integer.TYPE).invoke(cls.getConstructor(BluetoothDevice.class).newInstance(remoteDevice), Integer.valueOf(cod));
                r6p.d("FixWatchCod", "tryFixWatchIcon setBluetoothDeviceCod success, from " + iHashCode);
            }
        } catch (Exception e) {
            r6p.b("FixWatchCod", "fixCod error: " + e.getMessage());
        }
    }

    public final void b(@NotNull String mac, int nodeConnectionType) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        try {
            int iO = xim.o();
            if (iO < 34) {
                r6p.a("FixWatchCod", "tryFixWatchIcon ignore because system not support ,os is " + iO);
            }
            switch (nodeConnectionType) {
                case 2:
                case 4:
                case 5:
                case 6:
                    a(mac, 7997188);
                    break;
                case 3:
                case 7:
                    a(mac, 7997189);
                    break;
                default:
                    r6p.a("FixWatchCod", "tryFixWatchIcon ignore because device is not support");
                    break;
            }
        } catch (Exception e) {
            r6p.b("FixWatchCod", "tryFixWatchIcon error: " + e.getMessage());
        }
    }
}
