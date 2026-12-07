package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;

/* loaded from: classes10.dex */
public class i7a {
    public static final i7a d = new i7a();
    public b b;
    public final IntentFilter a = new IntentFilter();
    public final BroadcastReceiver c = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            if (!yx1.a.l()) {
                r6p.b("InnerRetry", "not BLUETOOTH_SCAN permission!!!");
                return;
            }
            String action = intent.getAction();
            BluetoothDevice bluetoothDevice = null;
            if (TextUtils.equals(action, "android.bluetooth.device.action.ACL_CONNECTED")) {
                try {
                    bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                } catch (Exception unused) {
                }
                if (bluetoothDevice != null) {
                    String address = bluetoothDevice.getAddress();
                    ww1.a.b(address);
                    r6p.d("InnerRetry", "onReceive: acl connect " + d7b.a(address));
                    if (i7a.this.b == null) {
                        r6p.d("InnerRetry", "acl no cb");
                        return;
                    } else {
                        e9d.a.D(address, "acl connected");
                        i7a.this.b.a(address, "acl connected");
                        return;
                    }
                }
                return;
            }
            if (TextUtils.equals(action, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                try {
                    bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                } catch (Exception unused2) {
                }
                if (bluetoothDevice == null || intExtra != 2) {
                    return;
                }
                String address2 = bluetoothDevice.getAddress();
                r6p.d("InnerRetry", "onReceive: hfp connect " + d7b.a(address2));
                if (i7a.this.b == null) {
                    r6p.d("InnerRetry", "hfp no cb");
                    return;
                } else {
                    e9d.a.D(address2, "hfp connected");
                    i7a.this.b.a(address2, "hfp connected");
                    return;
                }
            }
            if (TextUtils.equals(action, "android.intent.action.SCREEN_ON")) {
                if (BluetoothAdapter.getDefaultAdapter().isEnabled()) {
                    i7a.this.b.b("screen on");
                }
            } else if (TextUtils.equals(action, "android.bluetooth.device.action.ACL_DISCONNECTED")) {
                try {
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice2 != null) {
                        String address3 = bluetoothDevice2.getAddress();
                        ww1.a.c(address3);
                        r6p.d("InnerRetry", "onReceive: acl disconnect " + d7b.a(address3));
                    }
                } catch (Exception unused3) {
                }
            }
        }
    }

    public interface b {
        void a(String str, String str2);

        void b(String str);
    }

    public static i7a b() {
        return d;
    }

    public i7a c() {
        r6p.d("InnerRetry", "monitorAclReconnect: ");
        this.a.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        this.a.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        return this;
    }

    public i7a d() {
        r6p.d("InnerRetry", "monitorHfpReconnect: ");
        this.a.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        return this;
    }

    public i7a e() {
        r6p.d("InnerRetry", "monitorScreenOn: ");
        this.a.addAction("android.intent.action.SCREEN_ON");
        return this;
    }

    public void f(Context context, b bVar) {
        this.b = bVar;
        orf.a(context.getApplicationContext(), this.c, this.a, 2);
    }

    public void g(Context context) {
        context.getApplicationContext().unregisterReceiver(this.c);
    }
}
