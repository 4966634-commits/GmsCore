package com.google.security.cryptauth.lib.securegcm;

/* loaded from: classes4.dex */
enum D2DDiffieHellmanKeyExchangeHandshake$State {
    INITIATOR_START,
    INITIATOR_WAITING_FOR_RESPONDER_HELLO,
    RESPONDER_START,
    RESPONDER_AFTER_INITIATOR_HELLO,
    HANDSHAKE_FINISHED,
    HANDSHAKE_ALREADY_USED
}
