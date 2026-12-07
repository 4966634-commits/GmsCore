package com.heytap.accessory.connectivity.core.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pGroup;
import android.os.Handler;
import android.os.Message;
import android.util.ArrayMap;
import com.heytap.accessory.base.AccessoryManager;
import com.heytap.accessory.connectivity.constant.ConnectConstant;
import com.heytap.accessory.logging.SensitiveLogUtils;
import com.heytap.accessory.misc.utils.PlatformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class b {
    public static final String d = "b";
    public static volatile b e;
    public final Handler a;
    public final Map<String, c> b;
    public C0273b c;

    /* renamed from: com.heytap.accessory.connectivity.core.util.b$b, reason: collision with other inner class name */
    public class C0273b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            c cVar = (c) b.this.b.get(action);
            if (cVar != null) {
                cVar.a(intent);
                return;
            }
            com.heytap.accessory.base.logging.a.e(b.d, "unknown event received in BtEventReceiver: " + action);
        }

        public C0273b() {
        }
    }

    public interface c {
        void a(Intent intent);
    }

    public b(Handler handler) {
        ArrayMap arrayMap = new ArrayMap();
        this.b = arrayMap;
        this.a = handler;
        arrayMap.put("android.net.wifi.p2p.CONNECTION_STATE_CHANGE", new c() { // from class: com.oplus.aiunit.vision.v3q
            @Override // com.heytap.accessory.connectivity.core.util.b.c
            public final void a(Intent intent) {
                this.a.a(intent);
            }
        });
    }

    public void b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
        this.c = new C0273b();
        if (PlatformUtils.getContext() == null) {
            com.heytap.accessory.base.logging.a.b(d, "Application context is null");
        } else {
            PlatformUtils.getContext().registerReceiver(this.c, intentFilter);
            com.heytap.accessory.base.logging.a.c(d, "registerWifiStateEvents");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Intent intent) {
        String str = d;
        com.heytap.accessory.base.logging.a.d(str, "receive broadcast:android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
        try {
            WifiP2pGroup wifiP2pGroup = (WifiP2pGroup) intent.getParcelableExtra("p2pGroupInfo");
            if (wifiP2pGroup == null) {
                com.heytap.accessory.base.logging.a.e(str, "wifiP2pGroup is NULL ");
                return;
            }
            if (!wifiP2pGroup.isGroupOwner()) {
                com.heytap.accessory.base.logging.a.e(str, "wifiP2pGroup is GC");
                return;
            }
            Collection<WifiP2pDevice> clientList = wifiP2pGroup.getClientList();
            for (com.heytap.accessory.base.bean.b bVar : AccessoryManager.h().b(1)) {
                String strN = bVar.n();
                if (ConnectConstant.DEFAULT_WIFI_LOCAL_ADDRESS.equals(strN)) {
                    com.heytap.accessory.base.logging.a.a(d, "connected p2p mac is a default value, ignore...");
                } else {
                    Iterator<WifiP2pDevice> it = clientList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            WifiP2pDevice next = it.next();
                            com.heytap.accessory.base.logging.a.a(d, "WifiP2pDevice clientList:  " + SensitiveLogUtils.toHiddenIfNeed(next.deviceAddress));
                            if (next.deviceAddress.equals(strN)) {
                                break;
                            }
                        } else {
                            Message messageObtainMessage = this.a.obtainMessage();
                            messageObtainMessage.what = 109;
                            messageObtainMessage.arg1 = 1;
                            messageObtainMessage.arg2 = 1;
                            messageObtainMessage.obj = Long.valueOf(bVar.l());
                            this.a.sendMessage(messageObtainMessage);
                            break;
                        }
                    }
                }
            }
            for (WifiP2pDevice wifiP2pDevice : clientList) {
                com.heytap.accessory.base.logging.a.a(d, "client address:" + SensitiveLogUtils.toHiddenIfNeed(wifiP2pDevice.deviceAddress) + " client name:" + wifiP2pDevice.deviceName + " client status:" + wifiP2pDevice.status + "  primaryDeviceType:" + wifiP2pDevice.primaryDeviceType);
            }
        } catch (Exception unused) {
            com.heytap.accessory.base.logging.a.e(d, "WifiStateReceiver error");
        }
    }

    public static b a(Handler handler) {
        if (e == null) {
            synchronized (b.class) {
                try {
                    if (e == null) {
                        e = new b(handler);
                    }
                } finally {
                }
            }
        }
        return e;
    }
}
