package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Wearable;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.oplus.wearable.linkservice.transport.consult.proto.CMD_DIRECTION;
import com.oplus.wearable.linkservice.transport.consult.proto.CtrlCmd;
import com.oplus.wearable.linkservice.transport.consult.proto.GMS_CMD;
import com.oplus.wearable.linkservice.transport.consult.proto.Ping;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class mb8 {
    public static mb8 g = new mb8();
    public Context a;
    public Wearable.WearableOptions b;
    public ExecutorService c;
    public Looper d;
    public CountDownLatch e = null;
    public Map<String, a> f = new ConcurrentHashMap();

    public static class a {
        public Ping a;
        public int b = 0;
        public long c = 0;
        public String d = "time out";

        public String toString() {
            return "PingInfo: send " + this.b + " bytes, delayed=" + this.c + ", errorMsg=" + this.d;
        }
    }

    public static /* synthetic */ void a(String str, nkm nkmVar) {
        if (nkmVar.p()) {
            r6p.d("GMSThreadTransport", str + " [sendMessage -> onSuccess]");
            return;
        }
        Exception excK = nkmVar.k();
        r6p.k("GMSThreadTransport", str + " [sendMessage -> failed] " + (excK == null ? AbstractJsonLexerKt.NULL : excK.getMessage()));
    }

    public static mb8 d() {
        return g;
    }

    public synchronized void e(Context context) {
        if (this.a != null) {
            return;
        }
        this.a = context.getApplicationContext();
        this.c = iw8.e("GMSThreadTransport");
        HandlerThread handlerThread = new HandlerThread("dump");
        handlerThread.start();
        this.d = handlerThread.getLooper();
        Wearable.WearableOptions wearableOptionsBuild = new Wearable.WearableOptions.Builder().setLooper(this.d).build();
        this.b = wearableOptionsBuild;
        Wearable.getMessageClient(this.a, wearableOptionsBuild).addListener(new jb8(this));
    }

    public final /* synthetic */ String f(String str, byte[] bArr) throws Exception {
        return i(str, "ctrl", "/heytap/phone/ctrl", bArr);
    }

    public final void g(MessageEvent messageEvent) throws IllegalArgumentException {
        r6p.a("GMSThreadTransport", "onMessageReceived: messageEvent = " + messageEvent);
        if (!TextUtils.equals(messageEvent.getPath(), "/heytap/watch/ctrl")) {
            com.oplus.wearable.linkservice.transport.gms.d.f().h(messageEvent);
            return;
        }
        final String sourceNodeId = messageEvent.getSourceNodeId();
        byte[] data = messageEvent.getData();
        if (data != null) {
            r6p.i("ctrl ", sourceNodeId + " R --> ", data);
            try {
                CtrlCmd from = CtrlCmd.parseFrom(data);
                GMS_CMD cmd = from.getCmd();
                GMS_CMD gms_cmd = GMS_CMD.GMS_CMD_PING;
                if (cmd == gms_cmd && from.getDirection() == CMD_DIRECTION.CMD_REQUEST) {
                    r6p.d("GMSThreadTransport", "onMessageReceived: response for ping: " + sourceNodeId);
                    final byte[] byteArray = CtrlCmd.newBuilder().setCmd(gms_cmd).setDirection(CMD_DIRECTION.CMD_RESPONSE).setParam(ByteString.copyFrom(Ping.parseFrom(from.getParam()).toBuilder().setResponseTime(System.currentTimeMillis()).build().toByteArray())).build().toByteArray();
                    pbn.a(new Callable() { // from class: com.oplus.aiunit.vision.kb8
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return this.i.f(sourceNodeId, byteArray);
                        }
                    });
                    return;
                }
                if (from.getCmd() == gms_cmd && from.getDirection() == CMD_DIRECTION.CMD_RESPONSE) {
                    a aVar = this.f.get(sourceNodeId);
                    if (aVar == null) {
                        r6p.k("GMSThreadTransport", "onMessageReceived: pingInfo is null for " + sourceNodeId);
                        return;
                    }
                    if (!Arrays.equals(Ping.parseFrom(from.getParam()).getPayload().toByteArray(), aVar.a.getPayload().toByteArray())) {
                        aVar.d = "payload error";
                        return;
                    }
                    aVar.c = System.currentTimeMillis() - aVar.a.getSendTime();
                    aVar.d = "success";
                    CountDownLatch countDownLatch = this.e;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                r6p.b("GMSThreadTransport", "onMessageReceived: " + e);
            }
        }
    }

    public synchronized void h() {
        if (this.a == null) {
            return;
        }
        this.c.shutdown();
        this.d.quitSafely();
        Wearable.getMessageClient(this.a, this.b).removeListener(new jb8(this));
        this.a = null;
    }

    public final String i(String str, final String str2, String str3, byte[] bArr) throws IllegalArgumentException {
        r6p.i(str2, " nodeId: " + str + " W --> ", bArr);
        nkm<Integer> nkmVarSendMessage = Wearable.getMessageClient(this.a, this.b).sendMessage(str, str3, bArr);
        try {
            mmm.a(nkmVarSendMessage);
            nkmVarSendMessage.c(this.c, new lfd() { // from class: com.oplus.aiunit.vision.lb8
                @Override // com.oplus.aiunit.vision.lfd
                public final void onComplete(nkm nkmVar) {
                    mb8.a(str2, nkmVar);
                }
            });
            return "success";
        } catch (Exception e) {
            r6p.k("GMSThreadTransport", "sendToGmsApi: " + e);
            return e.getMessage();
        }
    }
}
