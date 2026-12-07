package com.heytap.health.device.ota.update;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.media3.common.C;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.protobuf.ByteString;
import com.heytap.health.device.ota.IOTAUpdateCallback;
import com.heytap.health.device.ota.bean.OTAException;
import com.heytap.health.device.ota.bean.OTAStatus;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTACheckHelper;
import com.heytap.health.device.ota.update.OtaProtocolTimeoutGuard;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.b7d;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.e00;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mrd;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.rbo;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.v6d;
import com.oplus.aiunit.vision.z1f;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.platform.account.webview.constant.Constants;
import heytap.health.device.protocol.ota.OTAProto$ReqUpdFileData;
import heytap.health.device.protocol.ota.OTAProto$ReqUpdFileDataVerify;
import heytap.health.device.protocol.ota.OTAProto$ReqUpdFileVerify;
import heytap.health.device.protocol.ota.OTAProto$ReqUpdFinish;
import heytap.health.device.protocol.ota.OTAProto$ReqUpdInfo;
import heytap.health.device.protocol.ota.OTAProto$ReqUpdNegotiate;
import heytap.health.device.protocol.ota.OTAProto$RspUpdFileDataVerify;
import heytap.health.device.protocol.ota.OTAProto$RspUpdFileVerify;
import heytap.health.device.protocol.ota.OTAProto$RspUpdInfo;
import heytap.health.device.protocol.ota.OTAProto$RspUpdNegotiate;
import heytap.health.device.protocol.ota.OTAProto$UpdFileInfo;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.CRC32;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class a implements Runnable {
    public static long R;
    public static volatile a W;
    public int A;
    public int B;
    public OTAVersion L;
    public IOTAUpdateCallback M;
    public io.reactivex.rxjava3.disposables.a j;
    public OTAVersion k;
    public Iterator<b7d> l;
    public OTAProto$RspUpdInfo m;
    public SparseArray<OTAProto$UpdFileInfo> n;
    public int q;
    public final e00 w;
    public final Set<IOTAUpdateCallback> i = new ArraySet();
    public final SparseIntArray o = new SparseIntArray();
    public final SparseArray<b7d> p = new SparseArray<>();
    public final AtomicInteger r = new AtomicInteger();
    public final AtomicInteger s = new AtomicInteger();
    public final CRC32 t = new CRC32();
    public int u = 0;
    public int v = 0;
    public final OtaProtocolTimeoutGuard x = new OtaProtocolTimeoutGuard();
    public int y = 1;
    public int z = 0;
    public boolean C = true;
    public final AtomicInteger D = new AtomicInteger();
    public final AtomicInteger E = new AtomicInteger();
    public String F = null;
    public String G = null;
    public boolean H = false;
    public boolean I = false;
    public final up4.b Q = new C0337a();

    /* renamed from: com.heytap.health.device.ota.update.a$a, reason: collision with other inner class name */
    public class C0337a implements up4.b {
        public C0337a() {
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(@NotNull Node node, @NotNull mvc mvcVar) {
            f2b.o("OTAUpdateManager", "onNodeStatusChanged: " + mvcVar.getStatus());
            if ((mvcVar == mvc.f.e || mvcVar == mvc.j.e) && !TextUtils.isEmpty(a.this.F) && TextUtils.equals(node.getNodeId(), a.this.G)) {
                a.this.t();
            }
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(@NotNull ArraySet<mvc> arraySet) {
            arraySet.add(mvc.f.e);
            arraySet.add(mvc.j.e);
        }
    }

    public class b implements bed<Long> {
        public final /* synthetic */ int i;
        public final /* synthetic */ b7d j;
        public final /* synthetic */ byte[] k;
        public final /* synthetic */ int l;
        public final /* synthetic */ OTAProto$UpdFileInfo m;

        public b(int i, b7d b7dVar, byte[] bArr, int i2, OTAProto$UpdFileInfo oTAProto$UpdFileInfo) {
            this.i = i;
            this.j = b7dVar;
            this.k = bArr;
            this.l = i2;
            this.m = oTAProto$UpdFileInfo;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NonNull Long l) throws IOException {
            byte[] bArr;
            if (a.this.j == null || a.this.j.isDisposed()) {
                return;
            }
            f2b.c("OTAUpdateManager", "sendFileData.intervalRange: cnt " + l);
            try {
                int i = a.this.o.get(this.i);
                RandomAccessFile randomAccessFile = this.j.d;
                randomAccessFile.seek(i);
                int i2 = randomAccessFile.read(this.k);
                a.this.s.getAndAdd(i2);
                a.this.t.update(this.k, 0, i2);
                if (i2 == this.l) {
                    bArr = this.k;
                } else {
                    bArr = new byte[i2];
                    System.arraycopy(this.k, 0, bArr, 0, i2);
                }
                f2b.c("OTAUpdateManager", "sendFileData: OTA_A5 B fd:" + this.i + ";fileOffset:" + i + ";readCount:" + i2);
                MessageEvent messageEvent = new MessageEvent(27, 5, OTAProto$ReqUpdFileData.newBuilder().setFd(this.i).setFileOffset(i).setFileData(ByteString.copyFrom(bArr)).build().toByteArray());
                messageEvent.setEncryptOption(1);
                lo4.devicePrimary.messageApi.b(messageEvent);
                f2b.c("OTAUpdateManager", "sendFileData: OTA_A5 E fd:" + this.i + ";fileOffset:" + i + ";readCount:" + i2 + a.J());
                a.this.o.put(this.i, i + i2);
            } catch (Exception e) {
                f2b.g("OTAUpdateManager", e.getMessage());
                a.this.u(e.getMessage());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            a.this.j = null;
            a.this.y = 1;
            a.this.z = this.m.getDataVerifyRetryCount();
            a.this.G();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NonNull Throwable th) {
            f2b.g("OTAUpdateManager", th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NonNull io.reactivex.rxjava3.disposables.a aVar) {
            a.this.j = aVar;
        }
    }

    public a() {
        e00 e00Var = new e00(jf8.a(), "OTAUpdateManager", 30000L);
        this.w = e00Var;
        e00Var.j(this);
    }

    public static String J() {
        return ",PastTime:" + (System.currentTimeMillis() - R);
    }

    public static String K(int i) {
        return i == 6 ? "A6 timeout budget exceeded" : i == 8 ? "A8 timeout budget exceeded" : "A1 timeout budget exceeded";
    }

    public static a o() {
        if (W == null) {
            synchronized (a.class) {
                try {
                    if (W == null) {
                        W = new a();
                    }
                } finally {
                }
            }
        }
        return W;
    }

    public void A() {
        int updOffset;
        b7d next;
        int i;
        f2b.o("OTAUpdateManager", "requestUpdateOneOTAFile: OTA_A3 B");
        while (true) {
            updOffset = 0;
            if (!this.l.hasNext()) {
                if (!this.I) {
                    F();
                    return;
                } else {
                    this.I = false;
                    E();
                    return;
                }
            }
            next = this.l.next();
            OTAProto$UpdFileInfo oTAProto$UpdFileInfo = this.n.get(next.a);
            if (oTAProto$UpdFileInfo == null) {
                B();
                throw new OTAException("device un support this fd from cloud," + next.a);
            }
            i = next.a;
            if (oTAProto$UpdFileInfo.getStatus() == 0) {
                if (!TextUtils.equals(oTAProto$UpdFileInfo.getCurVersion(), next.b)) {
                    f2b.o("OTAUpdateManager", "requestUpdateOneOTAFile:[STATUS_OK] diff file version, need full update!");
                    break;
                }
                f2b.o("OTAUpdateManager", "requestUpdateOneOTAFile:[STATUS_OK] same file version, no need update!");
            } else if (oTAProto$UpdFileInfo.getStatus() != 1) {
                f2b.o("OTAUpdateManager", "requestUpdateOneOTAFile:[STATUS_" + oTAProto$UpdFileInfo.getStatus() + "] continue!");
            } else if (TextUtils.equals(oTAProto$UpdFileInfo.getUpdVersion(), next.b)) {
                updOffset = oTAProto$UpdFileInfo.getUpdOffset();
                f2b.o("OTAUpdateManager", "requestUpdateOneOTAFile:[STATUS_UPDATING] same file version, need incremental update!");
            } else {
                f2b.o("OTAUpdateManager", "requestUpdateOneOTAFile:[STATUS_UPDATING] diff file version, need full update!");
            }
        }
        this.o.put(i, updOffset);
        this.p.put(i, next);
        OTAProto$ReqUpdNegotiate oTAProto$ReqUpdNegotiateBuild = OTAProto$ReqUpdNegotiate.newBuilder().setFd(i).setUpdVersion(z1f.a(next.b)).setUpdOffset(updOffset).setUpdTotalSize((int) next.c).build();
        lo4.devicePrimary.messageApi.b(new MessageEvent(27, 3, oTAProto$ReqUpdNegotiateBuild.toByteArray()));
        this.E.set(3);
        if (this.C) {
            l(this.m.getDeviceCmdTimeout(), 1);
        }
        f2b.o("OTAUpdateManager", "requestUpdateOneOTAFile: OTA_A3 E" + J());
        f2b.u("OTAUpdateManager", "requestUpdateOneOTAFile: OTA_A3 resMsg reqUpdNegotiate:" + oTAProto$ReqUpdNegotiateBuild);
    }

    public final void B() {
        f2b.o("OTAUpdateManager", "reset transfer state");
        io.reactivex.rxjava3.disposables.a aVar = this.j;
        if (aVar != null) {
            aVar.dispose();
            this.j = null;
        }
        this.k = null;
        this.l = null;
        this.m = null;
        this.F = null;
        this.w.m();
        this.x.b();
        this.E.set(0);
        this.D.set(0);
        this.i.clear();
        this.u = 0;
        this.v = 0;
        this.t.reset();
        this.s.set(0);
        lo4.devicePrimary.nodeApi.a(this.Q);
    }

    public void C(OTAProto$RspUpdInfo oTAProto$RspUpdInfo) {
        f2b.o("OTAUpdateManager", "responseOTAUpdate: OTA_A2 B " + J());
        this.m = oTAProto$RspUpdInfo;
        if (oTAProto$RspUpdInfo.getDeviceCmdTimeout() == 0) {
            this.C = false;
        }
        this.n = new SparseArray<>();
        for (OTAProto$UpdFileInfo oTAProto$UpdFileInfo : oTAProto$RspUpdInfo.getFileInfosList()) {
            this.n.put(oTAProto$UpdFileInfo.getFd(), oTAProto$UpdFileInfo);
        }
        int statusType = oTAProto$RspUpdInfo.getStatusType();
        if (statusType != 0) {
            f2b.v("OTAUpdateManager", "responseOTAUpdate: OTA_A2 fail: " + statusType);
            if (statusType == 3) {
                r(OTAStatus.create(3, 0.0f));
            } else {
                r(OTAStatus.create(2000, 0.0f));
            }
            B();
            return;
        }
        if (oTAProto$RspUpdInfo.getPermitted() && oTAProto$RspUpdInfo.getProtoVersion() == 0) {
            f2b.o("OTAUpdateManager", "responseOTAUpdate: OTA_A2 E");
            A();
            return;
        }
        String str = "responseOTAUpdate: OTA_A2 fail! permitted:" + oTAProto$RspUpdInfo.getPermitted() + "; protoVersion:" + oTAProto$RspUpdInfo.getProtoVersion();
        f2b.g("OTAUpdateManager", str);
        u(str);
    }

    public void D(OTAProto$RspUpdNegotiate oTAProto$RspUpdNegotiate) {
        f2b.o("OTAUpdateManager", "responseUpdateOneOTAFile: OTA_A4 B " + J());
        if (oTAProto$RspUpdNegotiate.getStatus() == 0) {
            this.A = oTAProto$RspUpdNegotiate.getFileVerifyTimeout();
            this.B = oTAProto$RspUpdNegotiate.getFileVerifyRetryCount();
            int fd = oTAProto$RspUpdNegotiate.getFd();
            I(fd, this.o.get(fd));
        } else if (oTAProto$RspUpdNegotiate.getStatusType() == 0) {
            f2b.o("OTAUpdateManager", "responseUpdateOneOTAFile: update next file");
            A();
        } else if (oTAProto$RspUpdNegotiate.getStatusType() == 5) {
            r(OTAStatus.create(6, 0.0f));
            B();
        } else if (oTAProto$RspUpdNegotiate.getStatusType() == 6) {
            r(OTAStatus.create(7, 0.0f));
            B();
        } else if (oTAProto$RspUpdNegotiate.getStatusType() == 7) {
            r(OTAStatus.create(8, 0.0f));
            B();
        } else {
            u("A4 response fail: " + oTAProto$RspUpdNegotiate.getStatusType());
        }
        f2b.o("OTAUpdateManager", "responseUpdateOneOTAFile: OTA_A4 E");
    }

    public final void E() {
        r(OTAStatus.create(1400, 100.0f));
        B();
        z(this.L, this.M, false);
        this.L = null;
        this.M = null;
    }

    public final void F() {
        f2b.o("OTAUpdateManager", "requestUpdateOneOTAFile: OTA_A10 restart: " + this.I + ", B pkgVersion:" + this.m.getPkgVersion());
        lo4.devicePrimary.messageApi.b(new MessageEvent(27, 10, OTAProto$ReqUpdFinish.newBuilder().setPkgVersion(this.m.getPkgVersion()).build().toByteArray()));
        StringBuilder sb = new StringBuilder();
        sb.append("requestUpdateOneOTAFile: OTA_A10 E");
        sb.append(J());
        f2b.o("OTAUpdateManager", sb.toString());
    }

    public final void G() {
        f2b.o("OTAUpdateManager", "sendFileData: OTA_A6 B fd:" + this.q + ";verifyOffset:" + this.r.get() + ";verifySize:" + this.s.get() + ";verifyCrc32:" + this.t.getValue() + ";verifyCrc32_int:" + ((int) this.t.getValue()));
        MessageEvent messageEvent = new MessageEvent(27, 6, OTAProto$ReqUpdFileDataVerify.newBuilder().setFd(this.q).setVerifyOffset(this.r.get()).setVerifySize(this.s.get()).setVerifyCrc((int) this.t.getValue()).setVerifySeed(this.D.incrementAndGet()).build().toByteArray());
        messageEvent.setEncryptOption(1);
        lo4.devicePrimary.messageApi.b(messageEvent);
        this.E.set(6);
        if (this.C) {
            l(this.n.get(this.q).getDataVerifyTimeout(), (this.z - this.y) + 1);
        }
        f2b.o("OTAUpdateManager", "sendFileData: OTA_A6 E fd:" + this.q + J());
    }

    public final void H() {
        long jA = this.I ? 0L : rbo.a(this.p.get(this.q).d);
        StringBuilder sb = new StringBuilder();
        sb.append("sendFileData: OTA_A8 B fd:");
        sb.append(this.q);
        sb.append(";fileCrc32:");
        sb.append(jA);
        sb.append(";fileCrc32_int:");
        int i = (int) jA;
        sb.append(i);
        f2b.o("OTAUpdateManager", sb.toString());
        MessageEvent messageEvent = new MessageEvent(27, 8, OTAProto$ReqUpdFileVerify.newBuilder().setFd(this.q).setFileCrc(i).setVerifySeed(this.D.incrementAndGet()).build().toByteArray());
        messageEvent.setEncryptOption(1);
        lo4.devicePrimary.messageApi.b(messageEvent);
        this.E.set(8);
        if (this.C) {
            l(this.A, (this.z - this.y) + 1);
        }
        f2b.o("OTAUpdateManager", "sendFileData: OTA_A8 E with restart: " + this.I + ", fd:" + this.q + J());
    }

    @SuppressLint({"CheckResult"})
    public final void I(int i, int i2) {
        this.q = i;
        f2b.o("OTAUpdateManager", "sendFileData: fd:" + i + ";initFileOffset:" + i2);
        b7d b7dVar = this.p.get(i);
        this.o.put(i, i2);
        if (this.o.get(i) >= b7dVar.c) {
            this.y = 1;
            this.z = this.B;
            H();
            return;
        }
        int frameBufferSize = this.m.getFrameBufferSize();
        OTAProto$UpdFileInfo oTAProto$UpdFileInfo = this.n.get(i);
        long jLongValue = Double.valueOf(Math.min(oTAProto$UpdFileInfo.getDataVerifyCnt(), Math.ceil(((b7dVar.c - i2) * 1.0d) / frameBufferSize))).longValue();
        int dataUpdInterval = oTAProto$UpdFileInfo.getDataUpdInterval();
        f2b.o("OTAUpdateManager", "sendFileData: fd:" + i + ";dataVerifyCnt:" + jLongValue);
        this.r.set(i2);
        ocd.c0(1L, jLongValue, 0L, (long) dataUpdInterval, TimeUnit.MILLISECONDS, pz8.a()).subscribe(new b(i, b7dVar, new byte[frameBufferSize], frameBufferSize, oTAProto$UpdFileInfo));
    }

    public void L(OTAProto$RspUpdFileDataVerify oTAProto$RspUpdFileDataVerify) {
        if (oTAProto$RspUpdFileDataVerify.getStatus()) {
            x(oTAProto$RspUpdFileDataVerify);
            return;
        }
        int statusType = oTAProto$RspUpdFileDataVerify.getStatusType();
        if (statusType != 0) {
            String str = "[onReceivePercent]--> fail reason: " + statusType;
            f2b.v("OTAUpdateManager", str);
            u(str);
            return;
        }
        int nextFileOffset = oTAProto$RspUpdFileDataVerify.getNextFileOffset();
        if (nextFileOffset != this.u) {
            this.u = nextFileOffset;
            this.v = 0;
            x(oTAProto$RspUpdFileDataVerify);
            return;
        }
        int i = this.v;
        if (i <= 3) {
            this.v = i + 1;
            x(oTAProto$RspUpdFileDataVerify);
            return;
        }
        String str2 = "[onReceivePercent]--> fail three times, " + oTAProto$RspUpdFileDataVerify;
        f2b.v("OTAUpdateManager", str2);
        u(str2);
    }

    public final void l(long j, int i) {
        this.x.a(SystemClock.elapsedRealtime(), j, i);
        this.w.e(j);
        this.w.l();
    }

    public boolean m(int i) {
        if (this.I) {
            return false;
        }
        if (!this.C) {
            return true;
        }
        f2b.o("OTAUpdateManager", "check timeout, cmd: " + i + ", stage: " + this.E.get());
        if (i != this.E.get() + 1) {
            return false;
        }
        this.w.m();
        this.x.b();
        return true;
    }

    public boolean n(int i, int i2) {
        if (this.I) {
            return false;
        }
        if (!this.C) {
            return true;
        }
        f2b.c("OTAUpdateManager", "check timeout, cmd: " + i + ", stage: " + this.E.get() + ", verifySeed: " + i2 + ", currentVerifySeed: " + this.D.get());
        if (i != this.E.get() + 1 || i2 != this.D.get()) {
            return false;
        }
        this.w.m();
        this.x.b();
        if (this.E.get() == 6) {
            this.r.getAndAdd(this.s.get());
            this.t.reset();
            this.s.set(0);
        }
        return true;
    }

    @SuppressLint({"CheckResult"})
    public final void p() {
        io.reactivex.rxjava3.disposables.a aVar = this.j;
        if (aVar != null && !aVar.isDisposed()) {
            this.j.dispose();
            this.j = null;
        }
        this.w.m();
        ocd.N0(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, TimeUnit.MILLISECONDS).d(new a04() { // from class: com.oplus.aiunit.vision.i8d
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.q((Long) obj);
            }
        });
    }

    public final /* synthetic */ void q(Long l) throws Throwable {
        if (mrd.a(lo4.managerApi.getCurrentConnectId()).B1()) {
            F();
        } else {
            H();
        }
    }

    public final void r(OTAStatus oTAStatus) {
        Iterator<IOTAUpdateCallback> it = this.i.iterator();
        while (it.hasNext()) {
            try {
                it.next().onUpdateProgress(oTAStatus);
            } catch (RemoteException e) {
                f2b.g("OTAUpdateManager", "notifyCallback exception: " + e.getMessage());
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.w.h()) {
            f2b.o("OTAUpdateManager", "ignore timeout, scheduler already stopped");
            return;
        }
        OtaProtocolTimeoutGuard.Decision decisionC = this.x.c(SystemClock.elapsedRealtime());
        if (decisionC == OtaProtocolTimeoutGuard.Decision.IGNORE) {
            f2b.o("OTAUpdateManager", "ignore timeout, guard not armed");
            return;
        }
        if (decisionC != OtaProtocolTimeoutGuard.Decision.ON_TIME) {
            f2b.o("OTAUpdateManager", "timeout budget exceeded, stage: " + this.E.get() + ", decision: " + decisionC + ", retry: " + this.y + ", maxRetryCount: " + this.z);
            this.w.m();
            u(K(this.E.get()));
            return;
        }
        if (this.E.get() == 1 || this.E.get() == 3) {
            this.w.m();
            u("A1 timeout");
            return;
        }
        if (this.E.get() == 6) {
            f2b.o("OTAUpdateManager", "A6 timeout, retry: " + this.y + ", maxRetryCount: " + this.z);
            int i = this.y;
            if (i >= this.z) {
                this.w.m();
                u("A6 timeout");
                return;
            } else {
                this.y = i + 1;
                G();
                return;
            }
        }
        if (this.E.get() == 8) {
            f2b.o("OTAUpdateManager", "A8 timeout, retry: " + this.y + ", maxRetryCount: " + this.z);
            int i2 = this.y;
            if (i2 >= this.z) {
                this.w.m();
                u("A8 timeout");
            } else {
                this.y = i2 + 1;
                H();
            }
        }
    }

    public void s() {
        f2b.o("OTAUpdateManager", "onClear");
        B();
    }

    public void t() {
        f2b.o("OTAUpdateManager", "onDisconnect");
        r(OTAStatus.create(1800, 100.0f));
        B();
    }

    public void u(String str) {
        f2b.o("OTAUpdateManager", "onFail " + str);
        r(OTAStatus.create(2000, 100.0f));
        B();
    }

    public void v(OTAProto$RspUpdFileVerify oTAProto$RspUpdFileVerify) {
        if (!mrd.a(lo4.managerApi.getCurrentConnectId()).B1()) {
            A();
            return;
        }
        if (oTAProto$RspUpdFileVerify.getStatus()) {
            o().A();
            return;
        }
        u("A9 verify fail " + oTAProto$RspUpdFileVerify.getStatusType());
    }

    public void w() {
        f2b.c("OTAUpdateManager", Constants.JsbConstants.METHOD_FINISH);
        if (this.I) {
            this.I = false;
            E();
            return;
        }
        r(OTAStatus.create(1400, 100.0f));
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId) || !mrd.a(currentConnectId).B1()) {
            v6d.b(this.k.firmwareUrl);
        } else {
            OTACheckHelper.c(currentConnectId, this.m.getPkgVersion(), this.k.firmwareUrl);
        }
        B();
    }

    public final void x(OTAProto$RspUpdFileDataVerify oTAProto$RspUpdFileDataVerify) {
        f2b.c("OTAUpdateManager", "onPercent: " + oTAProto$RspUpdFileDataVerify.getPercent());
        r(OTAStatus.create(zzfjm.zzo, (float) oTAProto$RspUpdFileDataVerify.getPercent()));
        I(oTAProto$RspUpdFileDataVerify.getFd(), oTAProto$RspUpdFileDataVerify.getNextFileOffset());
    }

    public boolean y(String str, IOTAUpdateCallback iOTAUpdateCallback) {
        if (iOTAUpdateCallback == null || !TextUtils.equals(str, this.F)) {
            return false;
        }
        f2b.o("OTAUpdateManager", "registerCallback: add callback for ongoing version " + str);
        this.i.add(iOTAUpdateCallback);
        try {
            iOTAUpdateCallback.onUpdateProgress(OTAStatus.create(zzfjm.zzo, 0.0f));
            return true;
        } catch (RemoteException e) {
            f2b.g("OTAUpdateManager", "registerCallback error: " + e.getMessage());
            return true;
        }
    }

    public void z(OTAVersion oTAVersion, IOTAUpdateCallback iOTAUpdateCallback, boolean z) {
        f2b.o("OTAUpdateManager", "requestOTAUpdate: OTA_A1 B isSilence is " + z + ", otaVersion is " + oTAVersion.otaVersion);
        if (TextUtils.equals(oTAVersion.otaVersion, this.F)) {
            if (z || !this.H) {
                f2b.o("OTAUpdateManager", "requestOTAUpdate OTA_A1 with ongoing, return");
                return;
            }
            this.I = true;
            p();
            this.L = oTAVersion;
            this.M = iOTAUpdateCallback;
            try {
                iOTAUpdateCallback.onUpdateProgress(OTAStatus.create(zzfjm.zzo, 0.0f));
                return;
            } catch (RemoteException e) {
                f2b.g("OTAUpdateManager", "requestOTAUpdate error: " + e.getMessage());
                return;
            }
        }
        if (!TextUtils.isEmpty(this.F)) {
            f2b.v("OTAUpdateManager", "requestOTAUpdate OTA_A1 with different version: " + this.F);
            try {
                iOTAUpdateCallback.onUpdateProgress(OTAStatus.create(2000, 100.0f));
                return;
            } catch (RemoteException e2) {
                f2b.g("OTAUpdateManager", "requestOTAUpdate error: " + e2.getMessage());
                return;
            }
        }
        List<b7d> list = oTAVersion.fileList;
        if (list == null || list.isEmpty()) {
            v6d.h(oTAVersion);
        }
        this.H = z;
        this.F = oTAVersion.otaVersion;
        this.G = lo4.managerApi.getCurrentConnectId();
        this.k = oTAVersion;
        this.l = oTAVersion.fileList.iterator();
        this.i.clear();
        this.i.add(iOTAUpdateCallback);
        d26 d26Var = lo4.devicePrimary;
        d26Var.nodeApi.b(this.Q);
        d26Var.messageApi.b(new MessageEvent(27, 1, OTAProto$ReqUpdInfo.newBuilder().setModel(z1f.a(oTAVersion.model)).setHwID(z1f.a(oTAVersion.hwID)).setPkgVersion(z1f.a(oTAVersion.otaVersion)).setCmdTimeout(30000).setIsAuto(z).build().toByteArray()));
        this.E.set(1);
        l(30000L, 1);
        R = System.currentTimeMillis();
        f2b.o("OTAUpdateManager", "requestOTAUpdate: OTA_A1 E " + J());
    }
}
