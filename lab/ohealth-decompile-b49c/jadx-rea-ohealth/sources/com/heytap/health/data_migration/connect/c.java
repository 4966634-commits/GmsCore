package com.heytap.health.data_migration.connect;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.data_migration.connect.a;
import com.oplus.aiunit.vision.f2b;
import java.io.IOException;
import java.io.OutputStream;
import java.net.BindException;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/data_migration/connect/c;", "Lcom/heytap/health/data_migration/connect/a;", "Landroid/content/Context;", "context", "Lcom/heytap/health/data_migration/connect/a$b;", "listener", "<init>", "(Landroid/content/Context;Lcom/heytap/health/data_migration/connect/a$b;)V", "", "r", "()V", TtmlNode.TAG_P, "Ljava/net/Socket;", "socket", "", "q", "(Ljava/net/Socket;)Z", "Ljava/net/ServerSocket;", "g", "Ljava/net/ServerSocket;", "mServerSocket", CmcdData.STREAMING_FORMAT_HLS, "Z", "mStart", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class c extends a {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    public static final byte[] j;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public ServerSocket mServerSocket;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean mStart;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/data_migration/connect/c$a;", "", "<init>", "()V", "", Name.LENGTH, "", "b", "(I)[B", "", "TAG", "Ljava/lang/String;", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.data_migration.connect.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final byte[] b(int length) {
            byte[] bArr = new byte[length];
            new SecureRandom().nextBytes(bArr);
            return bArr;
        }

        public Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        j = companion.b(32);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Context context, @NotNull a.b listener) {
        super(context, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public static final void s(c cVar) throws IOException {
        c cVar2;
        byte[] bArr;
        Socket mSocket;
        cVar.mStart = true;
        while (cVar.mStart) {
            try {
                ServerSocket serverSocket = cVar.mServerSocket;
                cVar.m(serverSocket != null ? serverSocket.accept() : null);
                f2b.c("SocketServer", "start() called " + cVar.getMSocket() + " ");
                Socket mSocket2 = cVar.getMSocket();
                Intrinsics.checkNotNull(mSocket2);
                if (cVar.q(mSocket2)) {
                    Socket mSocket3 = cVar.getMSocket();
                    Intrinsics.checkNotNull(mSocket3);
                    OutputStream outputStream = mSocket3.getOutputStream();
                    try {
                        bArr = new byte[1];
                    } catch (Exception e) {
                        e = e;
                        cVar2 = cVar;
                    }
                    try {
                        bArr[0] = 1;
                        outputStream.write(bArr);
                        mSocket = cVar.getMSocket();
                        Intrinsics.checkNotNull(mSocket);
                        cVar2 = cVar;
                    } catch (Exception e2) {
                        cVar2 = cVar;
                        e = e2;
                        f2b.o("SocketServer", "connect() called " + e.getMessage());
                        cVar = cVar2;
                    }
                    try {
                        cVar2.n(new SocketHandler(mSocket, cVar.getContext(), cVar2, false, 8, null));
                        cVar2.getListener().onConnected();
                    } catch (Exception e3) {
                        e = e3;
                        f2b.o("SocketServer", "connect() called " + e.getMessage());
                        cVar = cVar2;
                    }
                } else {
                    cVar2 = cVar;
                    Socket mSocket4 = cVar2.getMSocket();
                    if (mSocket4 != null) {
                        mSocket4.close();
                    }
                }
                cVar2.mStart = false;
            } catch (Exception e4) {
                e = e4;
                cVar2 = cVar;
            }
            cVar = cVar2;
        }
    }

    public final void p() throws IOException {
        f2b.c("SocketServer", "SocketServer close() called");
        try {
            SocketHandler mSocketHandler = getMSocketHandler();
            if (mSocketHandler != null) {
                mSocketHandler.i();
            }
            ServerSocket serverSocket = this.mServerSocket;
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (Exception e) {
            f2b.h("SocketServer", "close " + e.getMessage(), e);
        }
        this.mStart = false;
    }

    public final boolean q(Socket socket) throws IOException {
        try {
            OutputStream outputStream = socket.getOutputStream();
            byte[] bArr = j;
            outputStream.write(bArr);
            byte[] bArr2 = new byte[32];
            socket.getInputStream().read(bArr2);
            boolean zEquals = Arrays.equals(f(bArr), bArr2);
            f2b.c("SocketServer", "isLegal = " + zEquals);
            return zEquals;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void r() {
        f2b.c("SocketServer", "start() called");
        try {
            this.mServerSocket = new ServerSocket(9899);
            new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.esj
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    com.heytap.health.data_migration.connect.c.s(this.i);
                }
            }, "SocketServer").start();
        } catch (BindException e) {
            f2b.h("SocketServer", "start " + e.getMessage(), e);
            getListener().onConnectFailed();
        }
    }
}
