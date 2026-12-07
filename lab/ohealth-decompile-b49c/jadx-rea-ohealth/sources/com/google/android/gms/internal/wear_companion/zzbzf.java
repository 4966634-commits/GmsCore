package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbzf implements zzbyy {
    public static final zzbze zza = new zzbze(null);
    private static final String zzc;
    private final BluetoothAdapter zzb;

    static {
        String strZzb = zzbne.zzb("BtBondHelperImpl");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzbzf(BluetoothAdapter bluetoothAdapter) {
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        this.zzb = bluetoothAdapter;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbyy
    public final boolean zza(zzbgz device) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(device, "device");
        try {
            Method method = BluetoothDevice.class.getMethod("createBond", Integer.TYPE);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            Object objInvoke = method.invoke(device.zzd(), 1);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            String str = zzc;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Error calling BluetoothDevice.createBond(int) method, falling back to createBond()", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
            return device.zza();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbyy
    public final boolean zzb(zzbgz device) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(device, "device");
        try {
            Method method = BluetoothDevice.class.getMethod("cancelBondProcess", null);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            Object objInvoke = method.invoke(device.zzd(), null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            String str = zzc;
            if (!Log.isLoggable(str, 5)) {
                return false;
            }
            Iterator<String> it = StringsKt.chunked("Error calling BluetoothDevice.cancelBondProcess method", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), e);
            }
            return false;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbyy
    public final boolean zzc(String btAddress) {
        Intrinsics.checkNotNullParameter(btAddress, "btAddress");
        if (TextUtils.isEmpty(btAddress)) {
            throw new IllegalStateException("Check failed.");
        }
        BluetoothDevice remoteDevice = this.zzb.getRemoteDevice(btAddress);
        return remoteDevice != null && remoteDevice.getBondState() == 11;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbyy
    public final boolean zzd(String btAddress) {
        Intrinsics.checkNotNullParameter(btAddress, "btAddress");
        if (TextUtils.isEmpty(btAddress)) {
            throw new IllegalStateException("Check failed.");
        }
        BluetoothDevice remoteDevice = this.zzb.getRemoteDevice(btAddress);
        return remoteDevice != null && remoteDevice.getBondState() == 12;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbyy
    public final boolean zze(zzbgz device) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(device, "device");
        try {
            Method method = BluetoothDevice.class.getMethod("removeBond", null);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            Object objInvoke = method.invoke(device.zzd(), null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            String str = zzc;
            if (!Log.isLoggable(str, 5)) {
                return false;
            }
            Iterator<String> it = StringsKt.chunked("Error calling BluetoothDevice.removeBond method", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), e);
            }
            return false;
        }
    }
}
