package com.google.security.cryptauth.lib.securegcm;

import androidx.annotation.Nullable;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.security.cryptauth.lib.securegcm.UkeyProto;
import com.google.security.cryptauth.lib.securemessage.CryptoOps;
import com.google.security.cryptauth.lib.securemessage.PublicKeyProtoUtil;
import com.google.security.cryptauth.lib.securemessage.SecureMessageProto;
import com.oplus.aiunit.vision.lm4;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class Ukey2Handshake {
    public final HashMap<HandshakeCipher, byte[]> a = new HashMap<>();
    public final HandshakeCipher b;
    public final HandshakeRole c;
    public final KeyPair d;
    public InternalState e;
    public PublicKey f;
    public byte[] g;
    public SecretKey h;
    public byte[] i;
    public byte[] j;
    public byte[] k;

    public static class AlertException extends Exception {
        private final UkeyProto.Ukey2Alert mAlertMessageToSend;

        public AlertException(String str, UkeyProto.Ukey2Alert ukey2Alert) {
            super(str);
            this.mAlertMessageToSend = ukey2Alert;
        }

        public byte[] getAlertMessageToSend() {
            return this.mAlertMessageToSend.toByteArray();
        }
    }

    public enum HandshakeCipher {
        P256_SHA512(UkeyProto.Ukey2HandshakeCipher.P256_SHA512);

        private final UkeyProto.Ukey2HandshakeCipher mValue;

        HandshakeCipher(UkeyProto.Ukey2HandshakeCipher ukey2HandshakeCipher) {
            if (ukey2HandshakeCipher != UkeyProto.Ukey2HandshakeCipher.P256_SHA512) {
                throw new IllegalArgumentException("Unknown cipher value: ".concat(String.valueOf(ukey2HandshakeCipher)));
            }
            this.mValue = ukey2HandshakeCipher;
        }

        public final UkeyProto.Ukey2HandshakeCipher getValue() {
            return this.mValue;
        }
    }

    public enum HandshakeRole {
        CLIENT,
        SERVER
    }

    public enum InternalState {
        CLIENT_START,
        CLIENT_WAITING_FOR_SERVER_INIT,
        CLIENT_AFTER_SERVER_INIT,
        SERVER_START,
        SERVER_AFTER_CLIENT_INIT,
        SERVER_WAITING_FOR_CLIENT_FINISHED,
        HANDSHAKE_VERIFICATION_NEEDED,
        HANDSHAKE_VERIFICATION_IN_PROGRESS,
        HANDSHAKE_FINISHED,
        HANDSHAKE_ALREADY_USED,
        HANDSHAKE_ERROR
    }

    public enum State {
        IN_PROGRESS,
        VERIFICATION_NEEDED,
        VERIFICATION_IN_PROGRESS,
        FINISHED,
        ALREADY_USED,
        ERROR
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[UkeyProto.Ukey2Alert.AlertType.values().length];
            d = iArr;
            try {
                iArr[UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.INCORRECT_MESSAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_DATA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.BAD_VERSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.BAD_RANDOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.BAD_HANDSHAKE_CIPHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.BAD_NEXT_PROTOCOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.BAD_PUBLIC_KEY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                d[UkeyProto.Ukey2Alert.AlertType.INTERNAL_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[UkeyProto.Ukey2Message.Type.values().length];
            c = iArr2;
            try {
                iArr2[UkeyProto.Ukey2Message.Type.ALERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                c[UkeyProto.Ukey2Message.Type.CLIENT_INIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                c[UkeyProto.Ukey2Message.Type.SERVER_INIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                c[UkeyProto.Ukey2Message.Type.CLIENT_FINISH.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr3 = new int[HandshakeCipher.values().length];
            b = iArr3;
            try {
                iArr3[HandshakeCipher.P256_SHA512.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr4 = new int[InternalState.values().length];
            a = iArr4;
            try {
                iArr4[InternalState.CLIENT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[InternalState.SERVER_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[InternalState.SERVER_AFTER_CLIENT_INIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[InternalState.CLIENT_AFTER_SERVER_INIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[InternalState.CLIENT_WAITING_FOR_SERVER_INIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[InternalState.SERVER_WAITING_FOR_CLIENT_FINISHED.ordinal()] = 6;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[InternalState.HANDSHAKE_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[InternalState.HANDSHAKE_VERIFICATION_NEEDED.ordinal()] = 8;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[InternalState.HANDSHAKE_VERIFICATION_IN_PROGRESS.ordinal()] = 9;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[InternalState.HANDSHAKE_FINISHED.ordinal()] = 10;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[InternalState.HANDSHAKE_ALREADY_USED.ordinal()] = 11;
            } catch (NoSuchFieldError unused26) {
            }
        }
    }

    public Ukey2Handshake(InternalState internalState, HandshakeCipher handshakeCipher) throws HandshakeException {
        if (handshakeCipher == null) {
            y("Invalid handshake cipher");
        }
        this.b = handshakeCipher;
        int i = a.a[internalState.ordinal()];
        if (i == 1) {
            this.c = HandshakeRole.CLIENT;
        } else if (i != 2) {
            z("Invalid handshake state");
            this.c = null;
        } else {
            this.c = HandshakeRole.SERVER;
        }
        this.e = internalState;
        this.d = c(handshakeCipher);
    }

    public static Ukey2Handshake a(HandshakeCipher handshakeCipher) throws HandshakeException {
        return new Ukey2Handshake(InternalState.CLIENT_START, handshakeCipher);
    }

    public static Ukey2Handshake b(HandshakeCipher handshakeCipher) throws HandshakeException {
        return new Ukey2Handshake(InternalState.SERVER_START, handshakeCipher);
    }

    public static byte[] f() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.google.security.cryptauth.lib.securegcm.a A() throws HandshakeException, IOException {
        byte[] bytes;
        SecretKeySpec secretKeySpec;
        SecretKey secretKeyA;
        HandshakeRole handshakeRole;
        HandshakeRole handshakeRole2;
        int i = a.a[this.e.ordinal()];
        SecretKey secretKeyA2 = null;
        if (i == 7) {
            z("Cannot make context; handshake had error");
            return null;
        }
        if (i == 8) {
            z("Handshake not verified, cannot create context");
            return null;
        }
        if (i != 10) {
            if (i == 11) {
                z("Cannot reuse handshake context; is has already been used");
                return null;
            }
            z("Handshake is not complete; cannot create connection context");
        }
        if (this.h == null) {
            z("Unexpected state error: derived key is null");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.j);
            byteArrayOutputStream.write(this.k);
        } catch (IOException e) {
            u(e);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            bytes = "UKEY2 v1 next".getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            u(e2);
            bytes = null;
        }
        try {
            secretKeySpec = new SecretKeySpec(CryptoOps.a(this.h, bytes, byteArray), "AES");
        } catch (InvalidKeyException | NoSuchAlgorithmException e3) {
            u(e3);
            secretKeySpec = null;
        }
        try {
            secretKeyA = b.a(secretKeySpec, "client");
            try {
                secretKeyA2 = b.a(secretKeySpec, "server");
            } catch (InvalidKeyException | NoSuchAlgorithmException e4) {
                e = e4;
                u(e);
                this.e = InternalState.HANDSHAKE_ALREADY_USED;
                handshakeRole = this.c;
                handshakeRole2 = HandshakeRole.CLIENT;
                if (handshakeRole != handshakeRole2) {
                }
                if (handshakeRole == handshakeRole2) {
                }
                return new lm4(secretKey, secretKeyA, 0, 0);
            }
        } catch (InvalidKeyException | NoSuchAlgorithmException e5) {
            e = e5;
            secretKeyA = null;
        }
        this.e = InternalState.HANDSHAKE_ALREADY_USED;
        handshakeRole = this.c;
        handshakeRole2 = HandshakeRole.CLIENT;
        SecretKey secretKey = handshakeRole != handshakeRole2 ? secretKeyA : secretKeyA2;
        if (handshakeRole == handshakeRole2) {
            secretKeyA = secretKeyA2;
        }
        return new lm4(secretKey, secretKeyA, 0, 0);
    }

    public final void B(byte[] bArr) throws HandshakeException {
        byte[] bArrS;
        if (a.b[this.b.ordinal()] != 1) {
            z("Unexpected handshakeCipher");
            bArrS = null;
        } else {
            bArrS = s(bArr);
        }
        if (MessageDigest.isEqual(bArrS, this.i)) {
            return;
        }
        v("Commitment does not match");
    }

    public void C() {
        if (this.e != InternalState.HANDSHAKE_VERIFICATION_IN_PROGRESS) {
            z("Unexpected state: " + this.e);
        }
        this.e = InternalState.HANDSHAKE_FINISHED;
    }

    public final KeyPair c(HandshakeCipher handshakeCipher) throws HandshakeException {
        if (a.b[handshakeCipher.ordinal()] == 1) {
            return PublicKeyProtoUtil.h();
        }
        v("unknown cipher: ".concat(String.valueOf(handshakeCipher)));
        return null;
    }

    public final UkeyProto.Ukey2ClientFinished d(KeyPair keyPair) {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[16];
        this.g = bArr;
        secureRandom.nextBytes(bArr);
        byte[] byteArray = PublicKeyProtoUtil.d(keyPair.getPublic()).toByteArray();
        UkeyProto.Ukey2ClientFinished.Builder builderNewBuilder = UkeyProto.Ukey2ClientFinished.newBuilder();
        builderNewBuilder.setPublicKey(ByteString.copyFrom(byteArray));
        builderNewBuilder.setIvSpec(ByteString.copyFrom(this.g));
        this.a.put(HandshakeCipher.P256_SHA512, m(UkeyProto.Ukey2Message.Type.CLIENT_FINISH, builderNewBuilder.build().toByteArray()));
        return builderNewBuilder.build();
    }

    public final UkeyProto.Ukey2ClientInit.CipherCommitment e() throws HandshakeException {
        HashMap<HandshakeCipher, byte[]> map = this.a;
        HandshakeCipher handshakeCipher = HandshakeCipher.P256_SHA512;
        if (!map.containsKey(handshakeCipher)) {
            d(this.d);
        }
        UkeyProto.Ukey2ClientInit.CipherCommitment.Builder builderNewBuilder = UkeyProto.Ukey2ClientInit.CipherCommitment.newBuilder();
        builderNewBuilder.setHandshakeCipher(UkeyProto.Ukey2HandshakeCipher.P256_SHA512);
        builderNewBuilder.setCommitment(ByteString.copyFrom(s(this.a.get(handshakeCipher))));
        return builderNewBuilder.build();
    }

    public byte[] g() {
        return this.g;
    }

    public byte[] h() throws HandshakeException {
        int i = a.a[this.e.ordinal()];
        if (i == 1) {
            byte[] bArrM = m(UkeyProto.Ukey2Message.Type.CLIENT_INIT, k());
            this.j = bArrM;
            this.e = InternalState.CLIENT_WAITING_FOR_SERVER_INIT;
            return bArrM;
        }
        if (i == 3) {
            byte[] bArrM2 = m(UkeyProto.Ukey2Message.Type.SERVER_INIT, l());
            this.k = bArrM2;
            this.e = InternalState.SERVER_WAITING_FOR_CLIENT_FINISHED;
            return bArrM2;
        }
        if (i != 4) {
            z("Cannot get next message in state: " + this.e);
            return null;
        }
        if (!this.a.containsKey(this.b)) {
            z("Client state is CLIENT_AFTER_SERVER_INIT, and cipher is " + this.b + ", but no corresponding raw client finished message has been generated");
        }
        this.e = InternalState.HANDSHAKE_VERIFICATION_NEEDED;
        return this.a.get(this.b);
    }

    public byte[] i(int i) throws HandshakeException, IOException {
        byte[] bytes;
        if (i <= 0 || i > 32) {
            y("Minimum length is 1 byte, max is 32 bytes");
        }
        if (this.e != InternalState.HANDSHAKE_VERIFICATION_NEEDED) {
            z("Unexpected state: " + this.e);
        }
        try {
            this.h = c.a(this.d.getPrivate(), this.f);
        } catch (InvalidKeyException e) {
            u(e);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.j);
            byteArrayOutputStream.write(this.k);
        } catch (IOException e2) {
            u(e2);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byte[] bArrA = null;
        try {
            bytes = "UKEY2 v1 auth".getBytes("UTF-8");
        } catch (UnsupportedEncodingException e3) {
            u(e3);
            bytes = null;
        }
        try {
            bArrA = CryptoOps.a(this.h, bytes, byteArray);
        } catch (InvalidKeyException | NoSuchAlgorithmException e4) {
            u(e4);
        }
        this.e = InternalState.HANDSHAKE_VERIFICATION_IN_PROGRESS;
        return Arrays.copyOf(bArrA, i);
    }

    public final UkeyProto.Ukey2Alert j(UkeyProto.Ukey2Alert.AlertType alertType, @Nullable String str) throws HandshakeException {
        switch (a.d[alertType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                v("Unknown alert type: ".concat(String.valueOf(alertType)));
                break;
        }
        UkeyProto.Ukey2Alert.Builder builderNewBuilder = UkeyProto.Ukey2Alert.newBuilder();
        builderNewBuilder.setType(alertType);
        if (str != null) {
            builderNewBuilder.setErrorMessage(str);
        }
        return builderNewBuilder.build();
    }

    public final byte[] k() throws HandshakeException {
        UkeyProto.Ukey2ClientInit.Builder builderNewBuilder = UkeyProto.Ukey2ClientInit.newBuilder();
        builderNewBuilder.setVersion(1);
        builderNewBuilder.setRandom(ByteString.copyFrom(f()));
        builderNewBuilder.setNextProtocol("AES_256_CBC-HMAC_SHA256");
        builderNewBuilder.addCipherCommitments(e());
        return builderNewBuilder.build().toByteArray();
    }

    public final byte[] l() {
        UkeyProto.Ukey2ServerInit.Builder builderNewBuilder = UkeyProto.Ukey2ServerInit.newBuilder();
        builderNewBuilder.setVersion(1);
        builderNewBuilder.setRandom(ByteString.copyFrom(f()));
        builderNewBuilder.setHandshakeCipher(this.b.getValue());
        builderNewBuilder.setPublicKey(PublicKeyProtoUtil.d(this.d.getPublic()).toByteString());
        return builderNewBuilder.build().toByteArray();
    }

    public final byte[] m(UkeyProto.Ukey2Message.Type type, byte[] bArr) {
        UkeyProto.Ukey2Message.Builder builderNewBuilder = UkeyProto.Ukey2Message.newBuilder();
        int i = a.c[type.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            y("Invalid message type: ".concat(String.valueOf(type)));
        }
        builderNewBuilder.setMessageType(type);
        if (type != UkeyProto.Ukey2Message.Type.ALERT) {
            if (bArr == null || bArr.length == 0) {
                y("Cannot send empty message data for non-alert messages");
            }
            builderNewBuilder.setMessageData(ByteString.copyFrom(bArr));
        }
        return builderNewBuilder.build().toByteArray();
    }

    public void n(byte[] bArr) throws HandshakeException, AlertException {
        int i = a.a[this.e.ordinal()];
        if (i == 2) {
            o(bArr);
            this.e = InternalState.SERVER_AFTER_CLIENT_INIT;
            return;
        }
        if (i == 5) {
            p(bArr);
            this.e = InternalState.CLIENT_AFTER_SERVER_INIT;
        } else if (i == 6) {
            q(bArr);
            this.e = InternalState.HANDSHAKE_VERIFICATION_NEEDED;
        } else {
            z("Cannot parse message in state " + this.e);
        }
    }

    public final void o(byte[] bArr) throws HandshakeException, AlertException {
        UkeyProto.Ukey2Message from;
        UkeyProto.Ukey2ClientInit from2 = null;
        try {
            from = UkeyProto.Ukey2Message.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE, "Can't parse message 1 " + e.getMessage());
            from = null;
        }
        if (!from.hasMessageType() || from.getMessageType() != UkeyProto.Ukey2Message.Type.CLIENT_INIT) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_TYPE, "Expected, but did not find ClientInit message type");
        }
        if (!from.hasMessageData()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_DATA, "Expected message data, but didn't find it");
        }
        try {
            from2 = UkeyProto.Ukey2ClientInit.parseFrom(from.getMessageData());
        } catch (InvalidProtocolBufferException unused) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_DATA, "Can't parse message data into ClientInit");
        }
        if (!from2.hasVersion()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_VERSION, "ClientInit missing version");
        }
        if (from2.getVersion() != 1) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_VERSION, "ClientInit version mismatch");
        }
        if (!from2.hasRandom()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_RANDOM, "ClientInit missing random");
        }
        if (from2.getRandom().toByteArray().length != 32) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_RANDOM, "ClientInit has incorrect nonce length");
        }
        List<UkeyProto.Ukey2ClientInit.CipherCommitment> cipherCommitmentsList = from2.getCipherCommitmentsList();
        if (cipherCommitmentsList.isEmpty()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_HANDSHAKE_CIPHER, "ClientInit is missing cipher commitments");
        }
        for (UkeyProto.Ukey2ClientInit.CipherCommitment cipherCommitment : cipherCommitmentsList) {
            if (!cipherCommitment.hasHandshakeCipher() || !cipherCommitment.hasCommitment()) {
                t(UkeyProto.Ukey2Alert.AlertType.BAD_HANDSHAKE_CIPHER, "ClientInit has improperly formatted cipher commitment");
            }
            if (cipherCommitment.getHandshakeCipher() == this.b.getValue()) {
                this.i = cipherCommitment.getCommitment().toByteArray();
            }
        }
        if (this.i == null) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_HANDSHAKE_CIPHER, "No acceptable commitments found");
        }
        if (!from2.hasNextProtocol() || !"AES_256_CBC-HMAC_SHA256".equals(from2.getNextProtocol())) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_NEXT_PROTOCOL, "Incorrect next protocol");
        }
        this.j = bArr;
    }

    public final void p(byte[] bArr) throws HandshakeException, AlertException {
        UkeyProto.Ukey2Message from;
        UkeyProto.Ukey2ServerInit from2;
        HandshakeCipher handshakeCipher = null;
        try {
            from = UkeyProto.Ukey2Message.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE, "Can't parse message 2 " + e.getMessage());
            from = null;
        }
        if (!from.hasMessageType()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_TYPE, "Expected, but did not find message type");
        }
        if (from.getMessageType() == UkeyProto.Ukey2Message.Type.ALERT) {
            this.e = InternalState.HANDSHAKE_ERROR;
            x(from);
        }
        if (from.getMessageType() != UkeyProto.Ukey2Message.Type.SERVER_INIT) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_TYPE, "Expected, but did not find SERVER_INIT message type");
        }
        if (!from.hasMessageData()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_DATA, "Expected message data, but didn't find it");
        }
        try {
            from2 = UkeyProto.Ukey2ServerInit.parseFrom(from.getMessageData());
        } catch (InvalidProtocolBufferException unused) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_MESSAGE_DATA, "Can't parse message data into ServerInit");
            from2 = null;
        }
        if (!from2.hasVersion()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_VERSION, "ServerInit missing version");
        }
        if (from2.getVersion() != 1) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_VERSION, "ServerInit version mismatch");
        }
        if (!from2.hasRandom()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_RANDOM, "ServerInit missing random");
        }
        if (from2.getRandom().toByteArray().length != 32) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_RANDOM, "ServerInit has incorrect nonce length");
        }
        if (!from2.hasHandshakeCipher()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_HANDSHAKE_CIPHER, "No handshake cipher found");
        }
        HandshakeCipher[] handshakeCipherArrValues = HandshakeCipher.values();
        int length = handshakeCipherArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            HandshakeCipher handshakeCipher2 = handshakeCipherArrValues[i];
            if (handshakeCipher2.getValue() == from2.getHandshakeCipher()) {
                handshakeCipher = handshakeCipher2;
                break;
            }
            i++;
        }
        if (handshakeCipher == null || handshakeCipher != this.b) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_HANDSHAKE_CIPHER, "No acceptable handshake cipher found");
        }
        if (!from2.hasPublicKey()) {
            t(UkeyProto.Ukey2Alert.AlertType.BAD_PUBLIC_KEY, "No public key found in ServerInit");
        }
        this.f = r(from2.getPublicKey().toByteArray());
        this.k = bArr;
    }

    public final void q(byte[] bArr) throws HandshakeException {
        UkeyProto.Ukey2Message from;
        UkeyProto.Ukey2ClientFinished from2 = null;
        try {
            from = UkeyProto.Ukey2Message.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            w("Can't parse message 3", e);
            from = null;
        }
        if (!from.hasMessageType()) {
            throw new HandshakeException("Expected, but did not find message type");
        }
        if (from.getMessageType() == UkeyProto.Ukey2Message.Type.ALERT) {
            x(from);
        }
        if (from.getMessageType() != UkeyProto.Ukey2Message.Type.CLIENT_FINISH) {
            v("Expected, but did not find CLIENT_FINISH message type");
        }
        B(bArr);
        if (!from.hasMessageData()) {
            v("Expected message data, but didn't find it");
        }
        try {
            from2 = UkeyProto.Ukey2ClientFinished.parseFrom(from.getMessageData());
        } catch (InvalidProtocolBufferException e2) {
            u(e2);
        }
        if (!from2.hasPublicKey()) {
            v("No public key found in ClientFinished");
        }
        try {
            this.f = r(from2.getPublicKey().toByteArray());
            this.g = from2.getIvSpec().toByteArray();
        } catch (AlertException e3) {
            u(e3);
        }
    }

    public final PublicKey r(byte[] bArr) throws HandshakeException, AlertException {
        try {
            return PublicKeyProtoUtil.m(SecureMessageProto.GenericPublicKey.parseFrom(bArr));
        } catch (InvalidProtocolBufferException | InvalidKeySpecException e) {
            this.t(UkeyProto.Ukey2Alert.AlertType.BAD_PUBLIC_KEY, "Cannot parse public key: " + e.getMessage());
            return null;
        }
    }

    public final byte[] s(byte[] bArr) throws HandshakeException {
        try {
            return MessageDigest.getInstance(MessageDigestAlgorithms.SHA_512).digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            this.w("No security provider initialized yet?", e);
            return null;
        }
    }

    public final void t(UkeyProto.Ukey2Alert.AlertType alertType, String str) throws HandshakeException, AlertException {
        this.e = InternalState.HANDSHAKE_ERROR;
        throw new AlertException(str, j(alertType, str));
    }

    public final void u(Exception exc) throws HandshakeException {
        this.e = InternalState.HANDSHAKE_ERROR;
        throw new HandshakeException(exc);
    }

    public final void v(String str) throws HandshakeException {
        this.e = InternalState.HANDSHAKE_ERROR;
        throw new HandshakeException(str);
    }

    public final void w(String str, Exception exc) throws HandshakeException {
        this.e = InternalState.HANDSHAKE_ERROR;
        throw new HandshakeException(str, exc);
    }

    public final void x(UkeyProto.Ukey2Message ukey2Message) throws HandshakeException {
        UkeyProto.Ukey2Alert from;
        if (ukey2Message.hasMessageData()) {
            try {
                from = UkeyProto.Ukey2Alert.parseFrom(ukey2Message.getMessageData());
            } catch (InvalidProtocolBufferException e) {
                w("Cannot parse alert message", e);
                from = null;
            }
            if (from.hasType() && from.hasErrorMessage()) {
                v("Received Alert message. Type: " + from.getType() + " Error Message: " + from.getErrorMessage());
            } else if (from.hasType()) {
                v("Received Alert message. Type: " + from.getType());
            }
        }
        v("Received empty Alert Message");
    }

    public final void y(String str) {
        this.e = InternalState.HANDSHAKE_ERROR;
        throw new IllegalArgumentException(str);
    }

    public final void z(String str) {
        this.e = InternalState.HANDSHAKE_ERROR;
        throw new IllegalStateException(str);
    }
}
