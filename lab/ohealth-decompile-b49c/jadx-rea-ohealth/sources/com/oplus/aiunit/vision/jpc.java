package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.common.ntp.TimeStamp;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0013\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/jpc;", "Lcom/oplus/aiunit/vision/g45;", "<init>", "()V", "Ljava/net/InetAddress;", "host", "", "port", "Lcom/oplus/aiunit/vision/wdn;", "f", "(Ljava/net/InetAddress;I)Lcom/oplus/aiunit/vision/wdn;", "e", "(Ljava/net/InetAddress;)Lcom/oplus/aiunit/vision/wdn;", "g", "I", "getVersion", "()I", "setVersion", "(I)V", "version", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class jpc extends g45 {

    /* renamed from: g, reason: from kotlin metadata */
    public int version = 3;

    @NotNull
    public final wdn e(@Nullable InetAddress host) throws IOException {
        return f(host, 123);
    }

    @NotNull
    public final wdn f(@Nullable InetAddress host, int port) throws IOException {
        if (!getIsOpen()) {
            c();
        }
        t2d t2dVar = new t2d();
        t2dVar.c(3);
        t2dVar.setVersion(this.version);
        DatagramPacket datagramPacketD = t2dVar.d();
        if (datagramPacketD != null) {
            datagramPacketD.setAddress(host);
        }
        if (datagramPacketD != null) {
            datagramPacketD.setPort(port);
        }
        t2d t2dVar2 = new t2d();
        DatagramPacket datagramPacketD2 = t2dVar2.d();
        t2dVar.a(TimeStamp.INSTANCE.b());
        DatagramSocket datagramSocket = this._socket_;
        if (datagramSocket == null) {
            Intrinsics.throwNpe();
        }
        datagramSocket.send(datagramPacketD);
        DatagramSocket datagramSocket2 = this._socket_;
        if (datagramSocket2 == null) {
            Intrinsics.throwNpe();
        }
        datagramSocket2.receive(datagramPacketD2);
        return new wdn(t2dVar2, System.currentTimeMillis(), false);
    }
}
