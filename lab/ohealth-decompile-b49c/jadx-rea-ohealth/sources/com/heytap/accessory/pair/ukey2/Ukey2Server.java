package com.heytap.accessory.pair.ukey2;

import com.google.security.cryptauth.lib.securegcm.HandshakeException;
import com.google.security.cryptauth.lib.securegcm.Ukey2Handshake;
import com.google.security.cryptauth.lib.securegcm.a;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class Ukey2Server {
    private static volatile Ukey2Server sUkey2Server;
    private byte[] mHandshakeMessage;
    private Ukey2Handshake mServer;
    private Ukey2ServerCallback mUkey2ServerCallback;

    public interface Ukey2ServerCallback {
        void afterServerInit(byte[] bArr);

        void onAuthStrAndKeyGet(byte[] bArr, byte[] bArr2, byte[] bArr3);
    }

    private Ukey2Server() {
    }

    public static Ukey2Server getInstance() {
        if (sUkey2Server == null) {
            synchronized (Ukey2Server.class) {
                try {
                    if (sUkey2Server == null) {
                        sUkey2Server = new Ukey2Server();
                    }
                } finally {
                }
            }
        }
        return sUkey2Server;
    }

    public void onClientFinish(byte[] bArr) {
        try {
            this.mServer.n(bArr);
            if (this.mUkey2ServerCallback != null) {
                byte[] bArrI = this.mServer.i(2);
                this.mServer.C();
                a aVarA = this.mServer.A();
                byte[] bArrG = this.mServer.g();
                byte[] encoded = aVarA.a().getEncoded();
                this.mUkey2ServerCallback.onAuthStrAndKeyGet(Arrays.copyOfRange(encoded, 0, encoded.length / 2), bArrG, bArrI);
            }
        } catch (HandshakeException | Ukey2Handshake.AlertException unused) {
        }
    }

    public void onClientInit(byte[] bArr) {
        try {
            Ukey2Handshake ukey2HandshakeB = Ukey2Handshake.b(Ukey2Handshake.HandshakeCipher.P256_SHA512);
            this.mServer = ukey2HandshakeB;
            ukey2HandshakeB.n(bArr);
            byte[] bArrH = this.mServer.h();
            this.mHandshakeMessage = bArrH;
            Ukey2ServerCallback ukey2ServerCallback = this.mUkey2ServerCallback;
            if (ukey2ServerCallback != null) {
                ukey2ServerCallback.afterServerInit(bArrH);
            }
        } catch (HandshakeException | Ukey2Handshake.AlertException unused) {
        }
    }

    public void setUkey2ServerCallback(Ukey2ServerCallback ukey2ServerCallback) {
        this.mUkey2ServerCallback = ukey2ServerCallback;
    }
}
