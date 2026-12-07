package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.RetryPolicy;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.oplus.aiunit.vision.jq9;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.transport.consult.proto.ConsultProto;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: classes12.dex */
public class d93 implements jq9 {
    public final ModuleInfo a;
    public jq9.a c;
    public ysn d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public byte[] h;
    public byte[] i;
    public byte[] j;
    public byte[] k;
    public int m;
    public long n;
    public long o;
    public boolean p;
    public RSAPrivateKey q;
    public RSAPublicKey r;
    public byte[] s;
    public byte[] t;
    public Handler b = new Handler(Looper.getMainLooper());
    public int l = 0;
    public Runnable u = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (d93.this) {
                try {
                    if (d93.this.m != 1 || d93.this.l >= 3) {
                        r6p.b("ClientConsultHelper", "run: consult timeout : " + d93.this.m);
                        d93.this.w(7);
                        return;
                    }
                    r6p.a("ClientConsultHelper", "transport consult timeout retry: " + d93.this.l);
                    d93 d93Var = d93.this;
                    d93Var.l = d93Var.l + 1;
                    d93.this.M();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class b implements wo2<Void> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.wo2
        public void a(Throwable th, int i) {
            d93.this.d.e(new jx6(d93.this.p, d93.this.s, d93.this.t, "AES256"));
            zsn.e().k(d93.this.a, d93.this.d);
            d93 d93Var = d93.this;
            d93Var.x(d93Var.d);
        }

        @Override // com.oplus.aiunit.vision.wo2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            d93.this.d.e(new jx6(d93.this.p, d93.this.s, d93.this.t, "AES256"));
            zsn.e().k(d93.this.a, d93.this.d);
            d93 d93Var = d93.this;
            d93Var.x(d93Var.d);
        }
    }

    public d93(ModuleInfo moduleInfo) {
        this.a = moduleInfo;
    }

    public final void A(byte[] bArr) {
        r6p.a("ClientConsultHelper", "processIdentityConsult: ");
        R();
        try {
            this.o = ConsultProto.IdentityConsult.parseFrom(Arrays.copyOfRange(bArr, 2, bArr.length)).getRandomNumber();
            r6p.a("ClientConsultHelper", "processIdentityConsult: " + this.o);
            byte[] bArrF = yuh.g().f(this.n, this.o, "AES128");
            if (bArrF == null) {
                r6p.a("ClientConsultHelper", "processIdentityConsult: key empty");
                w(9);
            } else {
                this.i = bArrF;
                H();
            }
        } catch (InvalidProtocolBufferException e) {
            r6p.b("ClientConsultHelper", "processIdentityConsult: " + e);
            w(4);
        }
    }

    public final void B(byte[] bArr) {
        R();
        try {
            int state = ConsultProto.KeyConsult.parseFrom(Arrays.copyOfRange(bArr, 2, bArr.length)).getState();
            r6p.a("ClientConsultHelper", "processKeyConsult: state " + state);
            if (state == 1) {
                if (this.e) {
                    yuh.g().j(this.a.getNodeId(), this.h);
                }
                x(this.d);
            } else if (state != 5) {
                w(state);
            } else {
                r6p.a("ClientConsultHelper", "processKeyConsult: state == ConsultCallback.ERROR_KEY_NOT_EXIST");
                J(true);
            }
        } catch (InvalidProtocolBufferException e) {
            r6p.b("ClientConsultHelper", "receiveData: e " + e.getMessage());
            w(4);
        }
    }

    public final void C(byte[] bArr) {
        boolean zEquals;
        R();
        try {
            r6p.a("ClientConsultHelper", "processShakeHand: mNeedBond " + this.e);
            ConsultProto.ShakeHand from = ConsultProto.ShakeHand.parseFrom(Arrays.copyOfRange(bArr, 2, bArr.length));
            byte[] bArrU = u(from.getDataList());
            byte[] bArrU2 = u(from.getEncryptDataList());
            r6p.a("ClientConsultHelper", "processShakeHand: source " + Arrays.toString(bArrU) + ", encrypt " + Arrays.toString(bArrU2));
            if (bArrU2 == null || this.k == null) {
                zEquals = false;
            } else {
                zEquals = Arrays.equals(this.k, l9o.a(yuh.g().c(bArrU2, this.h, null, "AES128")));
            }
            if (!zEquals) {
                r6p.a("ClientConsultHelper", "processShakeHand: key not match");
                if (this.a.isMainModule()) {
                    J(true);
                    return;
                } else {
                    w(8);
                    return;
                }
            }
            if (this.e) {
                yuh.g().j(this.a.getNodeId(), this.h);
            }
            if (!this.a.isMainModule()) {
                this.d.e(new jx6(true, yuh.g().i(this.a.getNodeId()), "AES128"));
                zsn.e().k(this.a, this.d);
            }
            r6p.a("ClientConsultHelper", "processShakeHand: " + this.p);
            if (this.p) {
                K();
            } else {
                x(this.d);
            }
        } catch (InvalidProtocolBufferException e) {
            r6p.b("ClientConsultHelper", "sendMessage: " + e);
        }
    }

    public final void D(byte[] bArr) {
        r6p.a("ClientConsultHelper", "processTransportConsult: ");
        synchronized (this) {
            try {
                if (this.g) {
                    r6p.a("ClientConsultHelper", "processTransportConsult: already process ");
                    return;
                }
                this.g = true;
                R();
                try {
                    ConsultProto.TransportConsult from = ConsultProto.TransportConsult.parseFrom(Arrays.copyOfRange(bArr, 2, bArr.length));
                    int protocolVersion = from.getProtocolVersion();
                    r6p.d("ClientConsultHelper", "processTransportConsult: protocolVersion " + protocolVersion + ",frame " + from.getMaxFrameSize() + ",mtu " + from.getMaxTransimissionUnit() + ", interval " + from.getInterval() + ",getSupportProtocol " + from.getSupportProtocol());
                    ysn ysnVarV = v(protocolVersion);
                    this.d = ysnVarV;
                    ysnVarV.g(from.getMaxFrameSize());
                    this.d.h(from.getMaxTransimissionUnit());
                    this.d.f(from.getInterval());
                    this.p = (from.getSupportProtocol() & 3) > 0;
                    r6p.d("ClientConsultHelper", "processTransportConsult: mSupportEncrypt " + this.p);
                    zsn.e().k(this.a, this.d);
                    if (from.getProtocolVersion() >= 3) {
                        N();
                    }
                    if (from.getProtocolVersion() == 2) {
                        P();
                    } else if (from.getProtocolVersion() == 1) {
                        O();
                    }
                } catch (InvalidProtocolBufferException e) {
                    r6p.b("ClientConsultHelper", "receiveData: e " + e.getMessage());
                    w(4);
                }
            } finally {
            }
        }
    }

    public final void E() {
        r6p.d("ClientConsultHelper", "sendAESConsultResponse: ");
        G(1, 37, ConsultProto.AESConsult.newBuilder().setState(1).build().toByteArray(), new b());
    }

    public final void F(int i, int i2, byte[] bArr) {
        G(i, i2, bArr, null);
    }

    public final void G(int i, int i2, byte[] bArr, wo2<Void> wo2Var) {
        int length = bArr != null ? bArr.length : 0;
        r6p.d("ClientConsultHelper", "sendCommand: sid=" + i + " cid=" + i2 + " len=" + length);
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (i & 255);
        bArr2[1] = (byte) (i2 & 255);
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        kz0 kz0Var = new kz0(bArr2);
        kz0Var.h(false);
        kz0Var.g(wo2Var);
        zr5.k().sendMessage(this.a, kz0Var);
    }

    public final void H() {
        r6p.a("ClientConsultHelper", "sendIdentityCheckRequest: ");
        ConsultProto.IdentityCheck.Builder builderNewBuilder = ConsultProto.IdentityCheck.newBuilder();
        byte[] bArrT = t();
        this.j = bArrT;
        builderNewBuilder.setData(ByteString.copyFrom(bArrT));
        if (this.i == null) {
            r6p.a("ClientConsultHelper", "sendIdentityCheckRequest: key empty");
            w(9);
            return;
        }
        byte[] bArrD = yuh.g().d(this.j, this.i, "AES128");
        if (bArrD == null) {
            r6p.a("ClientConsultHelper", "sendIdentityCheckRequest: encrypt error");
            w(10);
            return;
        }
        builderNewBuilder.setEncryptData(ByteString.copyFrom(bArrD));
        byte[] byteArray = builderNewBuilder.build().toByteArray();
        r6p.a("ClientConsultHelper", "sendIdentityCheckRequest: length " + byteArray.length + ",data = " + Arrays.toString(byteArray));
        F(1, 25, byteArray);
        Q(25, RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
    }

    public final void I() {
        r6p.a("ClientConsultHelper", "sendIdentityConsultRequest: ");
        ConsultProto.IdentityConsult.Builder builderNewBuilder = ConsultProto.IdentityConsult.newBuilder();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.n = jCurrentTimeMillis;
        builderNewBuilder.setRandomNumber(jCurrentTimeMillis);
        byte[] byteArray = builderNewBuilder.build().toByteArray();
        r6p.a("ClientConsultHelper", "sendIdentityConsultRequest: length " + byteArray.length + ",data = " + Arrays.toString(byteArray));
        F(1, 24, byteArray);
        Q(24, RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
    }

    public final void J(boolean z) {
        r6p.a("ClientConsultHelper", "sendKeyConsultRequest: needSendKey " + z + " ,mNeedBond " + this.e);
        ConsultProto.KeyConsult.Builder builderNewBuilder = ConsultProto.KeyConsult.newBuilder();
        if (z) {
            if (this.h == null) {
                this.h = yuh.g().i(this.a.getNodeId());
            }
            byte[] bArr = this.h;
            if (bArr == null) {
                r6p.k("ClientConsultHelper", "sendKeyConsultRequest: key == null");
                w(5);
                return;
            }
            builderNewBuilder.setKey(ByteString.copyFrom(bArr)).setIsConsultKey(true);
        } else {
            if (!r()) {
                r6p.k("ClientConsultHelper", "sendKeyConsultRequest: key == null");
                w(5);
                return;
            }
            builderNewBuilder.setIsConsultKey(false);
        }
        ConsultProto.KeyConsult keyConsultBuild = builderNewBuilder.build();
        Q(22, RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
        F(1, 22, keyConsultBuild.toByteArray());
    }

    public final void K() {
        r6p.d("ClientConsultHelper", "sendRSAConsultRequest: ");
        s();
        byte[] byteArray = this.r.getModulus().toByteArray();
        byte[] byteArray2 = this.r.getPublicExponent().toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr = new byte[256];
            System.arraycopy(byteArray, 1, bArr, 0, 256);
            byteArray = bArr;
        }
        F(1, 36, ConsultProto.RSAConsult.newBuilder().setRsaBits(2048).setRsaKeyModulus(ByteString.copyFrom(byteArray)).setRsaKeyExponent(ByteString.copyFrom(byteArray2)).build().toByteArray());
        Q(36, RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
    }

    public final void L() {
        r6p.a("ClientConsultHelper", "sendShakeHandRequest: ");
        if (this.h == null) {
            this.h = yuh.g().i(this.a.getNodeId());
        }
        if (this.h == null) {
            r6p.b("ClientConsultHelper", "sendShakeHandRequest: key not exist");
            w(5);
            return;
        }
        this.k = t();
        byte[] bArrE = yuh.g().e(this.k, this.h, null, "AES128");
        ConsultProto.ShakeHand.Builder builderNewBuilder = ConsultProto.ShakeHand.newBuilder();
        if (this.k != null) {
            int i = 0;
            while (true) {
                byte[] bArr = this.k;
                if (i >= bArr.length) {
                    break;
                }
                builderNewBuilder.addData(bArr[i] & 255);
                i++;
            }
        }
        if (bArrE != null) {
            for (byte b2 : bArrE) {
                builderNewBuilder.addEncryptData(b2 & 255);
            }
        }
        ConsultProto.ShakeHand shakeHandBuild = builderNewBuilder.build();
        Q(21, RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
        byte[] byteArray = shakeHandBuild.toByteArray();
        r6p.a("ClientConsultHelper", "sendShakeHandRequest: length " + byteArray.length + ",data = " + Arrays.toString(byteArray));
        F(1, 21, byteArray);
    }

    public final void M() {
        ysn ysnVarV = v(5);
        ConsultProto.TransportConsult transportConsultBuild = ConsultProto.TransportConsult.newBuilder().setMaxFrameSize(ysnVarV.c()).setMaxTransimissionUnit(ysnVarV.d()).setInterval(ysnVarV.b()).setProtocolVersion(5).setSupportProtocol(3).build();
        Q(1, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        r6p.d("ClientConsultHelper", "startConsult: local protocol version 5");
        F(1, 1, transportConsultBuild.toByteArray());
    }

    public final void N() {
        int connectionType = this.a.getConnectionType();
        if (xs3.b(connectionType) && !xs3.d(connectionType)) {
            I();
        } else if (!this.a.isMainModule()) {
            P();
        } else if (xs3.c(connectionType)) {
            I();
        }
    }

    public final void O() {
        if (!this.a.isMainModule()) {
            if (r()) {
                x(this.d);
                return;
            } else {
                w(5);
                return;
            }
        }
        if (xs3.a(this.a.getConnectionType())) {
            J(this.e);
        } else if (yuh.g().i(this.a.getNodeId()) == null) {
            w(5);
        } else {
            x(this.d);
        }
    }

    public final void P() {
        int connectionType = this.a.getConnectionType();
        r6p.a("ClientConsultHelper", "startKeyConsultWithShake: connectionType = " + connectionType + " , mNeedBond " + this.e);
        if (!this.a.isMainModule()) {
            L();
            return;
        }
        if (xs3.a(connectionType)) {
            if (this.e) {
                J(this.e);
                return;
            } else {
                L();
                return;
            }
        }
        if (yuh.g().i(this.a.getNodeId()) == null) {
            w(5);
        } else {
            x(this.d);
        }
    }

    public final void Q(int i, long j) {
        R();
        synchronized (this) {
            this.m = i;
        }
        this.b.postDelayed(this.u, j);
    }

    public final void R() {
        this.b.removeCallbacks(this.u);
    }

    @Override // com.oplus.aiunit.vision.jq9
    public void a(byte[] bArr) {
        r6p.a("ClientConsultHelper", "receiveData: ");
        int i = bArr[0] & 255;
        byte b2 = bArr[1];
        r6p.a("ClientConsultHelper", "receiveData: serviceId " + i + ",commandId " + (b2 & 255));
        if (i != 1) {
            return;
        }
        int i2 = b2 & 127;
        if (i2 == 1) {
            D(bArr);
            return;
        }
        if (i2 == 37) {
            y(bArr);
            return;
        }
        if (i2 == 21) {
            C(bArr);
            return;
        }
        if (i2 == 22) {
            B(bArr);
        } else if (i2 == 24) {
            A(bArr);
        } else {
            if (i2 != 25) {
                return;
            }
            z(bArr);
        }
    }

    @Override // com.oplus.aiunit.vision.jq9
    public void b() {
        R();
        synchronized (this) {
            this.l = 0;
            this.f = false;
            this.c = null;
            this.g = false;
        }
    }

    @Override // com.oplus.aiunit.vision.jq9
    public void c(boolean z) {
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.jq9
    public void d(byte[] bArr) {
        if (e() && Arrays.equals(bArr, this.h)) {
            r6p.b("ClientConsultHelper", "setKey: consulting and setKey twice not equal");
        }
        this.h = bArr;
    }

    @Override // com.oplus.aiunit.vision.jq9
    public boolean e() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.jq9
    public void f(jq9.a aVar) {
        r6p.a("ClientConsultHelper", "run: send req " + this.f);
        synchronized (this) {
            try {
                this.c = aVar;
                if (this.f) {
                    return;
                }
                this.f = true;
                this.g = false;
                M();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean r() {
        return yuh.g().i(this.a.getNodeId()) != null;
    }

    public final synchronized void s() {
        if (this.r == null || this.q == null) {
            try {
                Map<String, RSAKey> mapC = dh0.a.c(2048);
                this.q = (RSAPrivateKey) mapC.get("privateKey");
                this.r = (RSAPublicKey) mapC.get("publicKey");
            } catch (Exception e) {
                r6p.c("ClientConsultHelper", "generateRSAKey: error ", e);
            }
        }
    }

    public final byte[] t() {
        byte[] bArr = new byte[4];
        new Random().nextBytes(bArr);
        r6p.a("ClientConsultHelper", "generateRandomData: data = " + Arrays.toString(bArr));
        return bArr;
    }

    public final byte[] u(List<Integer> list) {
        if (list == null) {
            return null;
        }
        byte[] bArr = new byte[list.size()];
        for (int i = 0; i < list.size(); i++) {
            bArr[i] = (byte) list.get(i).intValue();
        }
        return bArr;
    }

    public final ysn v(int i) {
        return zsn.e().f(this.a, i);
    }

    public final void w(int i) {
        jq9.a aVar = this.c;
        if (aVar != null) {
            aVar.a(i);
            this.c = null;
        }
        b();
    }

    public final void x(ysn ysnVar) {
        if (this.e) {
            yuh.g().j(this.a.getNodeId(), this.h);
        }
        jq9.a aVar = this.c;
        if (aVar != null) {
            aVar.b(this.a, ysnVar);
            this.c = null;
        }
        b();
    }

    public final void y(byte[] bArr) {
        r6p.d("ClientConsultHelper", "processAESConsultRequest");
        R();
        try {
            ConsultProto.AESConsult from = ConsultProto.AESConsult.parseFrom(Arrays.copyOfRange(bArr, 2, bArr.length));
            ByteString aESKeyEncrypted = from.getAESKeyEncrypted();
            if (this.q == null) {
                r6p.k("ClientConsultHelper", "processAESConsultRequest: not init RSA");
                w(12);
                return;
            }
            if (aESKeyEncrypted != null) {
                byte[] byteArray = aESKeyEncrypted.toByteArray();
                this.t = from.getAESIv().toByteArray();
                StringBuilder sb = new StringBuilder();
                sb.append("processAESConsultRequest: aesKeyEncrypted ");
                sb.append(byteArray == null);
                r6p.a("ClientConsultHelper", sb.toString());
                this.s = dh0.a.b(byteArray, this.q.getEncoded());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("processAESConsultRequest: length ");
                byte[] bArr2 = this.s;
                sb2.append(bArr2 == null ? null : Integer.valueOf(bArr2.length));
                r6p.a("ClientConsultHelper", sb2.toString());
                if (this.s == null) {
                    r6p.k("ClientConsultHelper", "processAESConsultRequest: AES key == null");
                    w(13);
                    return;
                }
                byte[] byteArray2 = from.getEncryptData().toByteArray();
                byte[] byteArray3 = from.getData().toByteArray();
                byte[] bArrC = yuh.g().c(byteArray2, this.s, this.t, "AES256");
                r6p.a("ClientConsultHelper", "processAESConsultRequest: source " + im8.a(byteArray3));
                r6p.a("ClientConsultHelper", "processAESConsultRequest: decrypt " + im8.a(bArrC));
                if (Arrays.equals(byteArray3, bArrC)) {
                    E();
                } else {
                    r6p.b("ClientConsultHelper", "processAESConsult: AES key check error ");
                    w(4);
                }
            }
        } catch (InvalidProtocolBufferException e) {
            r6p.b("ClientConsultHelper", "processAESConsult: e " + e.getMessage());
            w(4);
        }
    }

    public final void z(byte[] bArr) {
        R();
        try {
            r6p.a("ClientConsultHelper", "processIdentityCheck");
            ConsultProto.IdentityCheck from = ConsultProto.IdentityCheck.parseFrom(Arrays.copyOfRange(bArr, 2, bArr.length));
            byte[] byteArray = null;
            byte[] byteArray2 = from.getData() == null ? null : from.getData().toByteArray();
            if (from.getEncryptData() != null) {
                byteArray = from.getEncryptData().toByteArray();
            }
            r6p.a("ClientConsultHelper", "processIdentityCheck: source " + Arrays.toString(byteArray2) + ", encrypt " + Arrays.toString(byteArray));
            if (this.i == null) {
                r6p.a("ClientConsultHelper", "processIdentityCheck: key empty");
                w(9);
                return;
            }
            if (!((byteArray == null || this.j == null) ? false : Arrays.equals(this.j, l9o.a(yuh.g().b(byteArray, this.i, "AES128"))))) {
                r6p.a("ClientConsultHelper", "IdentityCheck: failed");
                w(11);
                return;
            }
            int connectionType = this.a.getConnectionType();
            boolean zA = xs3.a(connectionType);
            r6p.d("ClientConsultHelper", "processIdentityCheck: connectionType " + zA + " connectionType=" + connectionType);
            if (zA) {
                P();
            } else if (this.p) {
                K();
            } else {
                x(this.d);
            }
        } catch (InvalidProtocolBufferException e) {
            r6p.b("ClientConsultHelper", "IdentityCheck: " + e);
            w(4);
        }
    }
}
