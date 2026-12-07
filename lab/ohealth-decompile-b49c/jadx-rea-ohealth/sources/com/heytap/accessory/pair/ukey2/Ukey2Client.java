package com.heytap.accessory.pair.ukey2;

import com.google.security.cryptauth.lib.securegcm.HandshakeException;
import com.google.security.cryptauth.lib.securegcm.Ukey2Handshake;
import com.heytap.accessory.pair.logging.PairLog;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class Ukey2Client {
    private static final String TAG = "Ukey2Client";
    private static volatile Ukey2Client sUkey2Client;
    private Ukey2Handshake mClient;
    private byte[] mHandshakeMessage;
    private Ukey2ClientCallback mUkey2ClientCallback;

    public interface Ukey2ClientCallback {
        void onClientFinished(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);
    }

    private Ukey2Client() {
    }

    public static Ukey2Client getInstance() {
        if (sUkey2Client == null) {
            synchronized (Ukey2Client.class) {
                try {
                    if (sUkey2Client == null) {
                        sUkey2Client = new Ukey2Client();
                    }
                } finally {
                }
            }
        }
        return sUkey2Client;
    }

    public void afterServerInit(byte[] bArr) {
        try {
            this.mClient.n(bArr);
            this.mHandshakeMessage = this.mClient.h();
            if (this.mUkey2ClientCallback != null) {
                byte[] bArrI = this.mClient.i(2);
                this.mClient.C();
                byte[] encoded = this.mClient.A().b().getEncoded();
                this.mUkey2ClientCallback.onClientFinished(this.mHandshakeMessage, Arrays.copyOfRange(encoded, 0, encoded.length / 2), this.mClient.g(), bArrI);
            }
        } catch (HandshakeException | Ukey2Handshake.AlertException unused) {
        }
    }

    public byte[] prepareClientInit() {
        try {
            Ukey2Handshake ukey2HandshakeA = Ukey2Handshake.a(Ukey2Handshake.HandshakeCipher.P256_SHA512);
            this.mClient = ukey2HandshakeA;
            byte[] bArrH = ukey2HandshakeA.h();
            this.mHandshakeMessage = bArrH;
            return bArrH;
        } catch (Exception e) {
            PairLog.e("Ukey2KeyBased error: " + e.getMessage());
            return null;
        }
    }

    public void setUkey2ClientCallback(Ukey2ClientCallback ukey2ClientCallback) {
        this.mUkey2ClientCallback = ukey2ClientCallback;
    }
}
