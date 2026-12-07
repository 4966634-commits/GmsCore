package io.grpc.internal;

/* loaded from: classes12.dex */
enum KeepAliveManager$State {
    IDLE,
    PING_SCHEDULED,
    PING_DELAYED,
    PING_SENT,
    IDLE_AND_PING_SENT,
    DISCONNECTED
}
