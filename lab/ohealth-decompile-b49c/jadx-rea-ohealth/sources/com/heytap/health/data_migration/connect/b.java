package com.heytap.health.data_migration.connect;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.data_migration.connect.a;
import com.oplus.aiunit.vision.f2b;
import java.io.IOException;
import java.net.Socket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/data_migration/connect/b;", "Lcom/heytap/health/data_migration/connect/a;", "Landroid/content/Context;", "context", "Lcom/heytap/health/data_migration/connect/a$b;", "listener", "<init>", "(Landroid/content/Context;Lcom/heytap/health/data_migration/connect/a$b;)V", "", IpInfo.COLUMN_IP, "", "r", "(Ljava/lang/String;)V", "q", "()V", "Ljava/net/Socket;", "socket", "", TtmlNode.TAG_P, "(Ljava/net/Socket;)Z", "g", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class b extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, @NotNull a.b listener) {
        super(context, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public static final void s(b bVar, String str) throws IOException {
        Socket mSocket;
        try {
            bVar.m(new Socket(str, 9899));
            mSocket = bVar.getMSocket();
            Intrinsics.checkNotNull(mSocket);
        } catch (Exception e) {
            e = e;
        }
        try {
            if (!bVar.p(mSocket)) {
                Socket mSocket2 = bVar.getMSocket();
                Intrinsics.checkNotNull(mSocket2);
                mSocket2.close();
            } else {
                Socket mSocket3 = bVar.getMSocket();
                Intrinsics.checkNotNull(mSocket3);
                bVar.n(new SocketHandler(mSocket3, bVar.getContext(), bVar, false, 8, null));
                bVar.getListener().onConnected();
            }
        } catch (Exception e2) {
            e = e2;
            f2b.o("SocketClient", "connect() called " + f2b.e(e.getMessage()));
            bVar.getListener().onConnectFailed();
        }
    }

    public final boolean p(Socket socket) throws IOException {
        byte[] bArr = new byte[32];
        socket.getInputStream().read(bArr);
        socket.getOutputStream().write(f(bArr));
        byte[] bArr2 = new byte[1];
        socket.getInputStream().read(bArr2);
        boolean z = bArr2[0] == 1;
        f2b.c("SocketClient", "auth authResult = " + z);
        return z;
    }

    public final void q() {
        f2b.c("SocketClient", "close() called " + getMSocketHandler());
        try {
            SocketHandler mSocketHandler = getMSocketHandler();
            if (mSocketHandler != null) {
                mSocketHandler.i();
            }
        } catch (Exception unused) {
        }
    }

    public final void r(@NotNull final String ip) {
        Intrinsics.checkNotNullParameter(ip, "ip");
        f2b.c("SocketClient", "connect() called with: ip = " + ip);
        new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.vrj
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                com.heytap.health.data_migration.connect.b.s(this.i, ip);
            }
        }, "SocketClient").start();
    }
}
