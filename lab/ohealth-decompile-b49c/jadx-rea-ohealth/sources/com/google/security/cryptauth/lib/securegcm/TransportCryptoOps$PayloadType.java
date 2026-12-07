package com.google.security.cryptauth.lib.securegcm;

import com.google.security.cryptauth.lib.securegcm.SecureGcmProto;

/* loaded from: classes4.dex */
public enum TransportCryptoOps$PayloadType {
    ENROLLMENT(SecureGcmProto.Type.ENROLLMENT),
    TICKLE(SecureGcmProto.Type.TICKLE),
    TX_REQUEST(SecureGcmProto.Type.TX_REQUEST),
    TX_REPLY(SecureGcmProto.Type.TX_REPLY),
    TX_SYNC_REQUEST(SecureGcmProto.Type.TX_SYNC_REQUEST),
    TX_SYNC_RESPONSE(SecureGcmProto.Type.TX_SYNC_RESPONSE),
    TX_PING(SecureGcmProto.Type.TX_PING),
    DEVICE_INFO_UPDATE(SecureGcmProto.Type.DEVICE_INFO_UPDATE),
    TX_CANCEL_REQUEST(SecureGcmProto.Type.TX_CANCEL_REQUEST),
    LOGIN_NOTIFICATION(SecureGcmProto.Type.LOGIN_NOTIFICATION),
    PROXIMITYAUTH_PAIRING(SecureGcmProto.Type.PROXIMITYAUTH_PAIRING),
    GCMV1_IDENTITY_ASSERTION(SecureGcmProto.Type.GCMV1_IDENTITY_ASSERTION),
    DEVICE_TO_DEVICE_RESPONDER_HELLO_PAYLOAD(SecureGcmProto.Type.DEVICE_TO_DEVICE_RESPONDER_HELLO_PAYLOAD),
    DEVICE_TO_DEVICE_MESSAGE(SecureGcmProto.Type.DEVICE_TO_DEVICE_MESSAGE),
    DEVICE_PROXIMITY_CALLBACK(SecureGcmProto.Type.DEVICE_PROXIMITY_CALLBACK),
    UNLOCK_KEY_SIGNED_CHALLENGE(SecureGcmProto.Type.UNLOCK_KEY_SIGNED_CHALLENGE);

    private final SecureGcmProto.Type mType;

    TransportCryptoOps$PayloadType(SecureGcmProto.Type type) {
        this.mType = type;
    }

    public final SecureGcmProto.Type getType() {
        return this.mType;
    }

    public static TransportCryptoOps$PayloadType valueOf(SecureGcmProto.Type type) {
        return valueOf(type.getNumber());
    }

    public static TransportCryptoOps$PayloadType valueOf(int i) {
        for (TransportCryptoOps$PayloadType transportCryptoOps$PayloadType : values()) {
            if (transportCryptoOps$PayloadType.getType().getNumber() == i) {
                return transportCryptoOps$PayloadType;
            }
        }
        throw new IllegalArgumentException("Unsupported payload type: ".concat(String.valueOf(i)));
    }
}
