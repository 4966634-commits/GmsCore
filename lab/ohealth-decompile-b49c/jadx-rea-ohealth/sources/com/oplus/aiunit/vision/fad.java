package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.accessorymanager.AccessoryManager;
import com.heytap.accessory.accessorymanager.ConnectConfig;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.health.protocol.dm.DMProto$NotifyDisconnectRequest;
import com.heytap.health.protocol.dm.DMProto$NotifyDisconnectResponse;
import com.heytap.wearable.oaf.proto.WatchMode$WatchModeInfo;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public class fad {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public byte[] f;
    public byte[] g;
    public byte[] h;
    public final a j;
    public byte[] n;
    public boolean i = false;
    public final Handler k = new Handler(jdc.a());
    public long l = 0;
    public final Map<String, ServiceProfile> o = new HashMap();
    public final int p = 3;
    public int q = 0;
    public final b m = new b();

    public interface a {
        void b(fad fadVar, boolean z, int i);

        void c(fad fadVar, DMProto$NotifyDisconnectResponse dMProto$NotifyDisconnectResponse);

        void f(fad fadVar);

        void h(fad fadVar, int i, int i2);
    }

    public static class b {
        public int b = 0;
        public int c = 0;
        public int d = 0;
        public boolean e = false;
        public final AtomicInteger a = new AtomicInteger(0);

        public void i() {
            this.a.set(0);
            if (!this.e) {
                this.b = 0;
                this.c = 0;
            }
            this.d = 0;
            this.e = false;
        }
    }

    public fad(String str, String str2, int i, int i2, boolean z, a aVar) {
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.a = str;
        this.j = aVar;
    }

    public void d(final u9d u9dVar, final int i, final int i2) {
        this.k.post(new Runnable() { // from class: com.oplus.aiunit.vision.cad
            @Override // java.lang.Runnable
            public final void run() throws IllegalArgumentException {
                this.i.k(u9dVar, i, i2);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0111  */
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k(final u9d u9dVar, int i, int i2) throws IllegalArgumentException {
        long j;
        final ConnectConfig connectConfig = new ConnectConfig(this.b, this.c, this.f, this.g, i);
        connectConfig.setRetryMode(i);
        connectConfig.setUidType(this.d);
        AccessoryManager accessoryManagerF = u9dVar.f();
        try {
            if (!accessoryManagerF.checkKscExist(this.g)) {
                accessoryManagerF.setKsc(this.f, this.g, this.h);
                r6p.d(this.a, "handlePairConnectedSuccess: set ksc success");
            }
        } catch (IOException e) {
            r6p.b(this.a, "connectI: ex " + e);
        }
        r6p.d(this.a, "connect: " + d7b.a(this.b) + " trans=" + this.c + " uuid=" + this.d + " retryMode=" + i);
        r6p.d(this.a, "connect: mLocal=" + d7b.a(im8.a(this.n)) + " mRemote=" + d7b.a(im8.a(this.f)) + " mKscAlias=" + d7b.a(im8.a(this.g)) + " mKsc=" + d7b.a(im8.a(this.h)));
        if (this.m.e) {
            r6p.k(this.a, "connect: already connected reset status");
            this.m.i();
        }
        this.k.removeCallbacksAndMessages(null);
        boolean zA = hx3.a(i2);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.l;
        if (zA) {
            j = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
            if (jElapsedRealtime < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                long j2 = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS - jElapsedRealtime;
                if (j2 <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    j = j2;
                }
            } else {
                j = 0;
            }
        }
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.ead
            @Override // java.lang.Runnable
            public final void run() {
                this.i.l(u9dVar, connectConfig);
            }
        };
        if (j <= 0) {
            runnable.run();
            return;
        }
        f2b.o(this.a, "connectI: delay=" + j);
        this.k.postDelayed(runnable, j);
    }

    public void f(AccessoryManager accessoryManager) {
        try {
            this.k.removeCallbacksAndMessages(null);
            this.l = SystemClock.elapsedRealtime();
            accessoryManager.disconnect(this.b, this.c, this.d);
        } catch (IOException e) {
            r6p.b(this.a, "disconnect: ex " + e);
        }
    }

    public Map<String, ServiceProfile> g() {
        Map<String, ServiceProfile> map;
        synchronized (this.o) {
            map = this.o;
        }
        return map;
    }

    public int h() {
        return this.m.c;
    }

    public int i() {
        return this.c;
    }

    public int j() {
        return this.d;
    }

    public final /* synthetic */ void l(u9d u9dVar, ConnectConfig connectConfig) {
        AccessoryManager accessoryManagerF = u9dVar.f();
        try {
            jad.a.a(this.b, accessoryManagerF);
            accessoryManagerF.connect(connectConfig);
            r6p.d(this.a, "connectI: succ");
        } catch (IOException e) {
            r6p.b(this.a, "connectI: ex " + e);
            p(0);
        }
    }

    public final /* synthetic */ void m(boolean z) {
        if (!z) {
            this.m.c = 2;
            this.j.f(this);
            this.m.e = true;
            u("retry");
            return;
        }
        int i = this.m.c;
        if (i == 0) {
            int i2 = this.q;
            if (i2 >= 3) {
                r6p.k(this.a, "requestWatchModeSync: timeout 10000 " + i);
                p(-135);
                return;
            }
            this.q = i2 + 1;
            r6p.k(this.a, "requestWatchModeSync: fail retry:" + this.q);
            s(true);
        }
    }

    public final void n(String str, b bVar) {
        r6p.d(this.a, "notifyStateChanged: connected=" + bVar.e);
        if (bVar.e) {
            this.j.h(this, this.m.b, this.m.c);
        } else {
            this.j.f(this);
            bVar.e = true;
        }
    }

    public void o(boolean z) {
        r6p.d(this.a, "onConnect: ");
        this.i = true;
        r6p.d(this.a, "onConnect: mNeedRequestRunMode=" + this.e + " wait=" + z);
        if (!this.e) {
            this.j.f(this);
        } else {
            this.q = 0;
            s(z);
        }
    }

    public void p(int i) {
        this.k.removeCallbacksAndMessages(null);
        a aVar = this.j;
        if (aVar != null) {
            aVar.b(this, this.i, i);
        }
        this.i = false;
        this.m.e = false;
        this.m.i();
    }

    public void q(String str, MessageEvent messageEvent) {
        int serviceId = messageEvent.getServiceId();
        int commandId = messageEvent.getCommandId();
        DMProto$NotifyDisconnectResponse from = null;
        if (serviceId != 1 || commandId != 35) {
            if (serviceId == 1 && commandId == 44) {
                byte[] data = messageEvent.getData();
                if (data != null) {
                    try {
                        from = DMProto$NotifyDisconnectResponse.parseFrom(data);
                    } catch (InvalidProtocolBufferException unused) {
                        r6p.k(this.a, "onMessageReceived: disconnectResponse parse pb error");
                    }
                }
                r6p.d(this.a, "onMessageReceived: disconnectResponse=" + from);
                this.j.c(this, from);
                return;
            }
            return;
        }
        this.k.removeCallbacksAndMessages(null);
        try {
            WatchMode$WatchModeInfo from2 = WatchMode$WatchModeInfo.parseFrom(messageEvent.getData());
            int requestSeq = from2.getRequestSeq();
            int replaySeq = from2.getReplaySeq();
            int workMode = from2.getWorkMode();
            b bVar = this.m;
            bVar.b = bVar.c;
            this.m.c = workMode;
            r6p.d(this.a, "onMessageReceived: requestSeq=" + requestSeq + " replaySeq=" + replaySeq + " workMode=" + workMode + " preMode=" + this.m.b);
            if (replaySeq - this.m.d != 1) {
                r6p.b(this.a, "onMessageReceived: replaySeq discontinuous");
            }
            if (requestSeq != 0 && requestSeq == this.m.a.get()) {
                r6p.d(this.a, "onMessageReceived: active request requestSeq=" + requestSeq + " success " + workMode);
            }
            this.m.d = replaySeq;
            n(str, this.m);
            b bVar2 = this.m;
            bVar2.b = bVar2.c;
        } catch (InvalidProtocolBufferException e) {
            r6p.b(this.a, "onMessageReceived: ex " + e);
        }
    }

    public void r() {
    }

    public final void s(final boolean z) {
        this.k.removeCallbacksAndMessages(null);
        u("get");
        this.k.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.dad
            @Override // java.lang.Runnable
            public final void run() {
                this.i.m(z);
            }
        }, 10000L);
    }

    public void t(String str) {
        com.heytap.health.adaptersdk.a.i().s(this.b, new MessageEvent(1, 43, DMProto$NotifyDisconnectRequest.newBuilder().setMsg(str).setTimeoutToConnectable(0).build().toByteArray()), null);
        r6p.d(this.a, "sendDisconnectReq: send disconnect req " + str);
    }

    public final void u(String str) {
        int iIncrementAndGet = this.m.a.incrementAndGet();
        int iB = jad.a.b(this.b);
        r6p.d(this.a, "requestWatchModeSync: " + d7b.a(this.b) + " requestSeq=" + iIncrementAndGet + " reason=" + str + " role=" + iB);
        com.heytap.health.adaptersdk.a.i().s(this.b, new MessageEvent(1, 35, WatchMode$WatchModeInfo.newBuilder().setRequestSeq(iIncrementAndGet).setParingSequence(iB).setPhoneType(1).build().toByteArray()), null);
    }

    public void v(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.n = bArr;
        this.f = bArr2;
        this.g = bArr3;
        this.h = bArr4;
    }

    public void w(List<ServiceProfile> list) {
        if (list == null) {
            r6p.d(this.a, "updateAvailableServices clear");
            synchronized (this.o) {
                this.o.clear();
            }
            return;
        }
        if (list.isEmpty()) {
            r6p.k(this.a, "updateAvailableServices is empty");
        }
        synchronized (this.o) {
            try {
                this.o.clear();
                for (ServiceProfile serviceProfile : list) {
                    if (this.o.put(serviceProfile.getId(), serviceProfile) == null) {
                        r6p.d(this.a, "add urn1:" + serviceProfile.getId());
                    } else {
                        r6p.d(this.a, "add urn2:" + serviceProfile.getId());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
