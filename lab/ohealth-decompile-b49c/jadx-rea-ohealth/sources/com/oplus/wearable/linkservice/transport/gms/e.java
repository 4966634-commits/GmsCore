package com.oplus.wearable.linkservice.transport.gms;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.Wearable;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.mb8;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.pbn;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.v;
import com.oplus.wearable.linkservice.transport.consult.proto.CMD_DIRECTION;
import com.oplus.wearable.linkservice.transport.consult.proto.CtrlCmd;
import com.oplus.wearable.linkservice.transport.consult.proto.GMS_CMD;
import com.oplus.wearable.linkservice.transport.consult.proto.GetMac;
import com.oplus.wearable.linkservice.transport.gms.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class e implements d.b {
    public static final e g = new e();
    public SharedPreferences d;
    public Context e;
    public Set<a> a = new CopyOnWriteArraySet();
    public final Map<String, String> b = new HashMap();
    public final Map<String, String> c = new HashMap();
    public CountDownLatch f = null;

    public interface a {
        void e(String str, String str2, String str3);
    }

    public static /* synthetic */ void a(String str, nkm nkmVar) {
        if (nkmVar.p()) {
            r6p.d("NodeIdConvert", str + " [sendMessage -> onSuccess]");
            return;
        }
        Exception excK = nkmVar.k();
        r6p.k("NodeIdConvert", str + " [sendMessage -> failed] " + (excK == null ? AbstractJsonLexerKt.NULL : excK.getMessage()));
    }

    public static e d() {
        return g;
    }

    public void c(a aVar) {
        this.a.add(aVar);
    }

    public String e(String str) {
        return this.b.get(str);
    }

    public Map<String, String> f(Collection<String> collection, long j, int i) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (String str : collection) {
            String str2 = this.b.get(str);
            if (TextUtils.isEmpty(str2)) {
                arrayList.add(str);
            } else {
                map.put(str, str2);
            }
        }
        if (arrayList.size() > 0) {
            for (Map.Entry<String, String> entry : n(arrayList, j, i).entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    public String g(String str) {
        return this.c.get(str);
    }

    public void h(Context context) {
        this.e = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("node_mac", 0);
        this.d = sharedPreferences;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key.startsWith("node_prefix_") && (value instanceof String)) {
                String strReplace = key.replace("node_prefix_", "");
                String strA = (String) value;
                if (BluetoothAdapter.checkBluetoothAddress(strA)) {
                    this.d.edit().putString(key, v.b(strA)).apply();
                } else {
                    strA = v.a(strA);
                }
                this.b.put(strReplace, strA);
                this.c.put(strA, strReplace);
                r6p.d("NodeIdConvert", "init: nodeId=" + strReplace + " mac=" + d7b.a(strA));
            }
        }
        d.f().b(this);
        mb8.d().e(context);
    }

    public final /* synthetic */ void i(Node node) {
        m(node.getId());
    }

    public void j() {
        d.f().j(this);
        mb8.d().h();
    }

    public void k(String str) {
        r6p.a("NodeIdConvert", "remove: " + d7b.a(str));
        SharedPreferences.Editor editorEdit = this.d.edit();
        for (Map.Entry<String, ?> entry : this.d.getAll().entrySet()) {
            if (entry.getKey().startsWith("node_prefix_") && str.equals(entry.getValue())) {
                editorEdit.remove(entry.getKey());
            }
        }
        editorEdit.apply();
        this.c.remove(str);
        Iterator<Map.Entry<String, String>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().getValue(), str)) {
                it.remove();
            }
        }
    }

    public void l(a aVar) {
        this.a.remove(aVar);
    }

    public void m(String str) {
        q(str, "ctrl", "/heytap/phone/ctrl", CtrlCmd.newBuilder().setCmd(GMS_CMD.GMS_CMD_GET_MAC).setDirection(CMD_DIRECTION.CMD_REQUEST).setParam(ByteString.copyFrom(GetMac.newBuilder().build().toByteArray())).build().toByteArray());
        r6p.d("NodeIdConvert", "requestMac: " + d7b.a(str));
    }

    public final synchronized Map<String, String> n(Collection<String> collection, long j, int i) {
        HashMap map;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(collection);
        r6p.a("NodeIdConvert", "requestMacSync: " + d7b.b(copyOnWriteArrayList));
        map = new HashMap();
        for (int i2 = 0; copyOnWriteArrayList.size() > 0 && i2 < i; i2++) {
            this.f = new CountDownLatch(copyOnWriteArrayList.size());
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                m((String) it.next());
            }
            try {
                this.f.await(j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                r6p.k("NodeIdConvert", "onMessageReceived: await " + e);
            }
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                String str2 = this.b.get(str);
                if (TextUtils.isEmpty(str2)) {
                    r6p.k("NodeIdConvert", "requestMacSync: failed get mac " + i2 + " " + d7b.b(collection));
                } else {
                    map.put(str, str2);
                    copyOnWriteArrayList.remove(str);
                }
            }
            r6p.a("NodeIdConvert", "requestMacSync: retryTime  " + i2 + " remain nodes=" + d7b.b(copyOnWriteArrayList));
        }
        this.f = null;
        return map;
    }

    public final void o(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            r6p.a("NodeIdConvert", "saveNodeIdMac: newMac is empty " + str);
            return;
        }
        String strE = e(str);
        if (TextUtils.equals(str2, strE)) {
            r6p.k("NodeIdConvert", "saveNodeIdMac is same to before " + str);
            p(str, str2);
            return;
        }
        if (TextUtils.isEmpty(strE)) {
            r6p.a("NodeIdConvert", "saveNodeIdMac: preMac is empty set to " + d7b.a(str2) + " " + str);
        } else {
            r6p.k("NodeIdConvert", "saveNodeIdMac: preMac=" + strE + " newMac=" + d7b.a(str2) + " nodeId=" + str);
        }
        String strP = p(str, str2);
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().e(str2, str, strP);
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.gms.d.b
    public void onCapabilityChanged(CapabilityInfo capabilityInfo) {
        if (TextUtils.equals(capabilityInfo.getName(), "heytap/watch/capability")) {
            for (final Node node : capabilityInfo.getNodes()) {
                if (node.isNearby()) {
                    pbn.b(new Runnable() { // from class: com.oplus.aiunit.vision.evc
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.i(node);
                        }
                    });
                }
            }
        }
    }

    @Override // com.oplus.wearable.linkservice.transport.gms.d.b
    public void onMessageReceived(MessageEvent messageEvent) throws IllegalArgumentException {
        String sourceNodeId = messageEvent.getSourceNodeId();
        String path = messageEvent.getPath();
        byte[] data = messageEvent.getData();
        if (!TextUtils.equals(path, "/heytap/watch/ctrl") || data == null) {
            return;
        }
        r6p.i("ctrl", sourceNodeId + " R -->", data);
        try {
            CtrlCmd from = CtrlCmd.parseFrom(data);
            if (from.getCmd() == GMS_CMD.GMS_CMD_GET_MAC && from.getDirection() == CMD_DIRECTION.CMD_RESPONSE) {
                o(sourceNodeId, GetMac.parseFrom(from.getParam()).getMac());
            }
        } catch (InvalidProtocolBufferException e) {
            r6p.k("NodeIdConvert", "onMessageReceived: " + e);
        }
    }

    public final String p(String str, String str2) {
        r6p.a("NodeIdConvert", "saveNodeIdMacPair: " + str + " " + d7b.a(str2));
        Iterator<Map.Entry<String, String>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().getValue(), str2)) {
                it.remove();
            }
        }
        this.b.put(str, str2);
        String strPut = this.c.put(str2, str);
        Map<String, ?> all = this.d.getAll();
        SharedPreferences.Editor editorEdit = this.d.edit();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof String) && (str2.equals(value) || str2.equals(v.a((String) value)))) {
                r6p.a("NodeIdConvert", "saveNodeIdMacPair: remove " + entry.getKey());
                editorEdit.remove(entry.getKey());
            }
        }
        editorEdit.apply();
        editorEdit.putString("node_prefix_" + str, v.b(str2)).apply();
        return strPut;
    }

    public final void q(String str, final String str2, String str3, byte[] bArr) throws IllegalArgumentException {
        r6p.i(str2, str + " W -->", bArr);
        Wearable.getMessageClient(this.e).sendMessage(str, str3, bArr).b(new lfd() { // from class: com.oplus.aiunit.vision.fvc
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                com.oplus.wearable.linkservice.transport.gms.e.a(str2, nkmVar);
            }
        });
    }
}
