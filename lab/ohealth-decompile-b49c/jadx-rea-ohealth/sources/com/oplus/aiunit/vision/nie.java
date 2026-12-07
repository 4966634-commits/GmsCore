package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.annotation.NonNull;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.telecom.PhoneTelecomUtils;
import com.heytap.health.telecom.proto.TelecomProto;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.x1f;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes11.dex */
public class nie implements wp4.b {
    public static volatile nie o;
    public final Context i;
    public volatile Node j;
    public String k;
    public long l;
    public final IntentFilter m = new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
    public final BroadcastReceiver n = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String nodeId;
            if (intent == null || !"android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(intent.getAction())) {
                return;
            }
            int iE = oea.e(intent, "android.bluetooth.profile.extra.STATE", 0);
            BluetoothDevice bluetoothDevice = (BluetoothDevice) oea.f(intent, "android.bluetooth.device.extra.DEVICE");
            f2b.c("TelHealth.PhoneTelecomManager", "mBFReceiver.onReceive() called with: state = [" + iE + "], device = [" + bluetoothDevice + "]");
            synchronized (nie.this) {
                try {
                    nodeId = nie.this.j != null ? nie.this.j.getNodeId() : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iE == 2) {
                if (nodeId == null || bluetoothDevice == null) {
                    f2b.g("TelHealth.PhoneTelecomManager", "mBFReceiver.onReceive: STATE_CONNECTED failed!!");
                    return;
                } else {
                    if (nodeId.equals(bluetoothDevice.getAddress())) {
                        PhoneTelecomUtils.k(nie.this.i, true, nodeId);
                        return;
                    }
                    return;
                }
            }
            if (iE == 0) {
                if (nodeId == null || bluetoothDevice == null) {
                    f2b.g("TelHealth.PhoneTelecomManager", "mBFReceiver.onReceive: STATE_DISCONNECTED failed!!");
                } else if (nodeId.equals(bluetoothDevice.getAddress())) {
                    PhoneTelecomUtils.k(nie.this.i, false, nodeId);
                }
            }
        }
    }

    public nie(Context context) {
        this.i = context.getApplicationContext();
    }

    public static void c(Context context, String str, int i) {
        PhoneTelecomUtils.d(context, str, i);
    }

    public static nie d(Context context) {
        if (o == null) {
            synchronized (nie.class) {
                try {
                    if (o == null) {
                        o = new nie(context);
                    }
                } finally {
                }
            }
        }
        return o;
    }

    public void e(Node node) {
        synchronized (this) {
            this.j = node;
        }
        int profileConnectionState = BluetoothAdapter.getDefaultAdapter().getProfileConnectionState(1);
        if (!tmm.a(lo4.managerApi.getCurrentConnectId()).S2() || profileConnectionState == 2) {
            PhoneTelecomUtils.k(this.i, true, node.getNodeId());
        }
        orf.a(this.i, this.n, this.m, 2);
    }

    public void f(String str, MessageEvent messageEvent) {
        f2b.o("TelHealth.PhoneTelecomManager", "onMessageReceived() called with: messageEvent = [" + messageEvent + "]");
        int commandId = messageEvent.getCommandId();
        if (commandId == 2) {
            try {
                TelecomProto.WatchCallChange from = TelecomProto.WatchCallChange.parseFrom(messageEvent.getData());
                if (yya.b(this.i, from)) {
                    return;
                }
                PhoneTelecomUtils.n(this.i, from);
                return;
            } catch (InvalidProtocolBufferException e) {
                f2b.g("TelHealth.PhoneTelecomManager", "onMessageReceived() " + e.getMessage());
                return;
            }
        }
        if (commandId != 3) {
            if (commandId != 6) {
                return;
            }
            PhoneTelecomUtils.e(this.i, true);
            PhoneTelecomUtils.h(this.i);
            return;
        }
        try {
            TelecomProto.PlacePhoneCall from2 = TelecomProto.PlacePhoneCall.parseFrom(messageEvent.getData());
            c(this.i, from2.getCallRemoteNumber(), from2.getCallSlotSubId());
        } catch (InvalidProtocolBufferException e2) {
            f2b.g("TelHealth.PhoneTelecomManager", "onMessageReceived() " + e2.getMessage());
        }
    }

    public void g(Node node) {
        PhoneTelecomUtils.k(this.i, false, node.getNodeId());
        try {
            this.i.unregisterReceiver(this.n);
            f2b.o("TelHealth.PhoneTelecomManager", "onDisconnect.unregisterReceiver:");
        } catch (Exception e) {
            f2b.o("TelHealth.PhoneTelecomManager", "onDisconnect: unregisterReceiver:" + e.getMessage());
        }
        synchronized (this) {
            this.j = null;
        }
    }

    @Override // com.oplus.aiunit.vision.wp4.b
    @NonNull
    public tq5 getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
        arraySet.add(mvc.f.e);
        arraySet.add(mvc.a.e);
        return tq5.a.c;
    }

    public void h(int i, String str, int i2, int i3, boolean z) {
        i(i, str, i2, i3, false, z, "");
    }

    public void i(int i, String str, int i2, int i3, boolean z, boolean z2, String str2) {
        ip4 ip4Var = lo4.managerApi;
        if (!tmm.a(ip4Var.getCurrentConnectId()).k1()) {
            f2b.g("TelHealth.PhoneTelecomManager", "sendPhoneCallChange not support");
            return;
        }
        String str3 = i + str + i2 + i3 + z + z2 + str2;
        if (System.currentTimeMillis() - this.l < 500 && TextUtils.equals(str3, this.k)) {
            f2b.o("TelHealth.PhoneTelecomManager", "sendPhoneCallChange() duplicate message");
            return;
        }
        this.k = str3;
        final TelecomProto.PhoneCallChange.Builder builderNewBuilder = TelecomProto.PhoneCallChange.newBuilder();
        builderNewBuilder.setChangeStatus(i);
        x1f.a(new x1f.a() { // from class: com.oplus.aiunit.vision.lie
            @Override // com.oplus.aiunit.vision.x1f.a
            public final void accept(Object obj) {
                builderNewBuilder.setCallRemoteNumber((String) obj);
            }
        }, str);
        builderNewBuilder.setCallSlotSubId(i2);
        builderNewBuilder.setDisconnectCause(i3);
        builderNewBuilder.setMute(z2);
        builderNewBuilder.setIsContactCall(z);
        x1f.a(new x1f.a() { // from class: com.oplus.aiunit.vision.mie
            @Override // com.oplus.aiunit.vision.x1f.a
            public final void accept(Object obj) {
                builderNewBuilder.setDisplayName((String) obj);
            }
        }, str2);
        builderNewBuilder.setCanSmsReject(mxl.e());
        if (ip4Var.m() == tq5.c.b.d) {
            builderNewBuilder.setPrimary(true);
        }
        lo4.deviceMultiple.messageApi.j(ip4Var.m(), new MessageEvent(6, 1, builderNewBuilder.build().toByteArray()));
        this.l = System.currentTimeMillis();
    }

    public void j(TelecomProto.PhoneSimStateChangeList phoneSimStateChangeList) {
        ip4 ip4Var = lo4.managerApi;
        if (!tmm.a(ip4Var.getCurrentConnectId()).k1()) {
            f2b.g("TelHealth.PhoneTelecomManager", "sendPhoneSimStateChange not support");
        } else {
            lo4.deviceMultiple.messageApi.j(ip4Var.m(), new MessageEvent(6, 6, phoneSimStateChangeList.toByteArray()));
        }
    }

    @Override // com.oplus.aiunit.vision.wp4.b
    public void onNodeStatusChanged(@NonNull tq5.c cVar, @NonNull Node node, @NonNull mvc mvcVar) {
        if (cVar == lo4.managerApi.m()) {
            if (mvcVar == mvc.f.e) {
                g(node);
            } else if (mvcVar == mvc.a.e) {
                e(node);
            }
        }
    }
}
