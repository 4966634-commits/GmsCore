package com.lifesense.plugin.ble.a;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.oplus.aiunit.vision.j9q;
import com.oplus.aiunit.vision.lbq;
import com.oplus.aiunit.vision.m5q;
import com.oplus.aiunit.vision.t8q;
import com.oplus.aiunit.vision.x5q;
import kotlinx.coroutines.DebugKt;

/* loaded from: classes7.dex */
public class h extends BroadcastReceiver {
    public static t8q c;
    public t8q a;
    public Handler b;

    public h(t8q t8qVar) {
        if (t8qVar != null) {
            this.a = t8qVar;
        }
    }

    public static void d(t8q t8qVar) {
        c = t8qVar;
    }

    public void a(Context context, Intent intent) {
        String str;
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        LSConnectState lSConnectState = LSConnectState.Unknown;
        if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(intent.getAction())) {
            str = "device is disconnected now,mac=" + bluetoothDevice.getAddress();
            lSConnectState = LSConnectState.Disconnect;
        } else if ("android.bluetooth.device.action.ACL_CONNECTED".equals(intent.getAction())) {
            str = "connected success,mac=" + bluetoothDevice.getAddress();
            lSConnectState = LSConnectState.ConnectSuccess;
        } else if ("android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED".equals(intent.getAction())) {
            str = "device is disconnect request now,mac=" + bluetoothDevice.getAddress();
            lSConnectState = LSConnectState.RequestDisconnect;
        } else if ("android.bluetooth.device.action.CLASS_CHANGED".equals(intent.getAction())) {
            bluetoothDevice.getAddress();
            return;
        } else {
            if ("android.bluetooth.device.action.NAME_CHANGED".equals(intent.getAction())) {
                bluetoothDevice.getAddress();
                return;
            }
            str = "";
        }
        String str2 = str;
        if (LSConnectState.RequestDisconnect == lSConnectState || LSConnectState.Disconnect == lSConnectState || LSConnectState.ConnectSuccess == lSConnectState) {
            m5q.c(this, str2, 2);
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Broadcast_Message, true, str2, null);
        }
        t8q t8qVar = this.a;
        if (t8qVar != null) {
            t8qVar.a(bluetoothDevice, lSConnectState);
        }
    }

    public final void b(Context context, String str) {
        String str2;
        if ("android.intent.action.SCREEN_ON".equalsIgnoreCase(str)) {
            str2 = "Screen On";
        } else if (!"android.intent.action.SCREEN_OFF".equalsIgnoreCase(str)) {
            return;
        } else {
            str2 = "Screen Off";
        }
        m5q.c(this, str2, 2);
        x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Broadcast_Message, true, str2, null);
    }

    public void e(Context context, Intent intent) {
        StringBuilder sb;
        String str;
        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
        String string = "bluetooth state change broadcast >> " + intExtra + zzfjs.zzaO;
        if (intExtra == 0) {
            sb = new StringBuilder();
            sb.append(string);
            str = "disconnected";
        } else if (intExtra == 1) {
            sb = new StringBuilder();
            sb.append(string);
            str = "connecting";
        } else if (intExtra == 2) {
            sb = new StringBuilder();
            sb.append(string);
            str = "connected";
        } else if (intExtra != 3) {
            switch (intExtra) {
                case 10:
                    sb = new StringBuilder();
                    sb.append(string);
                    str = DebugKt.DEBUG_PROPERTY_VALUE_OFF;
                    break;
                case 11:
                    sb = new StringBuilder();
                    sb.append(string);
                    str = "turning on";
                    break;
                case 12:
                    sb = new StringBuilder();
                    sb.append(string);
                    str = DebugKt.DEBUG_PROPERTY_VALUE_ON;
                    break;
                case 13:
                    sb = new StringBuilder();
                    sb.append(string);
                    str = "turning off";
                    break;
            }
        } else {
            sb = new StringBuilder();
            sb.append(string);
            str = "disconnecting";
        }
        sb.append(str);
        string = sb.toString();
        String str2 = string;
        Log.e("LS-BLE", str2);
        x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Broadcast_Message, true, str2, null);
        t8q t8qVar = this.a;
        if (t8qVar != null) {
            t8qVar.a(intExtra);
        }
        t8q t8qVar2 = c;
        if (t8qVar2 != null) {
            t8qVar2.a(intExtra);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (this.b == null) {
            this.b = lbq.s().Z();
        }
        if (context == null || intent == null || this.b == null || (action = intent.getAction()) == null || action.length() == 0) {
            return;
        }
        try {
            this.b.post(new j9q(this, action, context, intent));
        } catch (Exception unused) {
        }
    }
}
