package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.net.DatagramSocket;
import java.net.SocketException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000  2\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/g45;", "", "<init>", "()V", "", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "I", "getDefaultTimeout", "()I", "d", "(I)V", "defaultTimeout", "Ljava/net/DatagramSocket;", "b", "Ljava/net/DatagramSocket;", "_socket_", "", "<set-?>", "Z", "()Z", "setOpen", "(Z)V", "isOpen", "Lcom/oplus/aiunit/vision/h45;", "Lcom/oplus/aiunit/vision/h45;", "get_socketFactory_", "()Lcom/oplus/aiunit/vision/h45;", "set_socketFactory_", "(Lcom/oplus/aiunit/vision/h45;)V", "_socketFactory_", "f", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public abstract class g45 {

    /* renamed from: a, reason: from kotlin metadata */
    public int defaultTimeout;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public DatagramSocket _socket_;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isOpen;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public h45 _socketFactory_ = e;
    public static final h45 e = new tc5();

    public final void a() {
        DatagramSocket datagramSocket = this._socket_;
        if (datagramSocket != null) {
            if (datagramSocket == null) {
                Intrinsics.throwNpe();
            }
            datagramSocket.close();
        }
        this._socket_ = null;
        this.isOpen = false;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsOpen() {
        return this.isOpen;
    }

    public final void c() throws SocketException {
        DatagramSocket datagramSocketA = this._socketFactory_.a();
        this._socket_ = datagramSocketA;
        if (datagramSocketA == null) {
            Intrinsics.throwNpe();
        }
        datagramSocketA.setSoTimeout(this.defaultTimeout);
        this.isOpen = true;
    }

    public final void d(int i) {
        this.defaultTimeout = i;
    }
}
