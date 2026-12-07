package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothSocket;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzfva {
    private final BluetoothSocket zza;
    private final zzbmh zzb;
    private final zzfsd zzc;
    private final SendChannel zzd;
    private final SendChannel zze;
    private final zzfwe zzf;
    private final String[] zzg;
    private zzfvs zzh;

    public zzfva(BluetoothSocket btSocket, zzbmh ioDispatcher, zzfsd networkConnectionManager, SendChannel bluetoothEventChannel, SendChannel bluetoothDisconnectChannel, zzfwe stats) {
        Intrinsics.checkNotNullParameter(btSocket, "btSocket");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(networkConnectionManager, "networkConnectionManager");
        Intrinsics.checkNotNullParameter(bluetoothEventChannel, "bluetoothEventChannel");
        Intrinsics.checkNotNullParameter(bluetoothDisconnectChannel, "bluetoothDisconnectChannel");
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.zza = btSocket;
        this.zzb = ioDispatcher;
        this.zzc = networkConnectionManager;
        this.zzd = bluetoothEventChannel;
        this.zze = bluetoothDisconnectChannel;
        this.zzf = stats;
        String strZza = zzfwj.zza();
        String address = btSocket.getRemoteDevice().getAddress();
        StringBuilder sb = new StringBuilder(String.valueOf(address).length() + 9);
        sb.append("[BTConn:");
        sb.append(address);
        sb.append("]");
        this.zzg = zzbni.zza(strZza, sb.toString());
    }

    public static /* synthetic */ String zzh(byte b, int i, String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + b);
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public final void zza(CoroutineScope scope) throws IOException {
        Intrinsics.checkNotNullParameter(scope, "scope");
        String[] strArr = this.zzg;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Bluetooth node connected", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        BluetoothSocket bluetoothSocket = this.zza;
        String nodeId = bluetoothSocket.getRemoteDevice().getAddress();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getAddress(...)");
        InputStream inputStream = bluetoothSocket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        OutputStream outputStream = bluetoothSocket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        SendChannel bluetoothEventChannel = this.zzd;
        SendChannel bluetoothDisconnectChannel = this.zze;
        zzfsd networkConnectionManager = this.zzc;
        zzfwe stats = this.zzf;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        Intrinsics.checkNotNullParameter(bluetoothEventChannel, "bluetoothEventChannel");
        Intrinsics.checkNotNullParameter(bluetoothDisconnectChannel, "bluetoothDisconnectChannel");
        Intrinsics.checkNotNullParameter(networkConnectionManager, "networkConnectionManager");
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.zzh = new zzfvs(nodeId, inputStream, outputStream, bluetoothEventChannel, bluetoothDisconnectChannel, networkConnectionManager, 50, stats);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new zzfuz(this, new zzfuv(CoroutineExceptionHandler.INSTANCE, this), null), 3, null);
    }
}
