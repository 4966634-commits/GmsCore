package com.heytap.health.data_migration.connect;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.health.data_migration.connect.SocketHandler;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o6b;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.nio.charset.Charset;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u00020\u0001:\u0002 \"B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0019\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010=R\u0016\u0010?\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010)¨\u0006A"}, d2 = {"Lcom/heytap/health/data_migration/connect/SocketHandler;", "", "Ljava/net/Socket;", "socket", "Landroid/content/Context;", "context", "Lcom/heytap/health/data_migration/connect/SocketHandler$b;", "listener", "", "needHeartbeat", "<init>", "(Ljava/net/Socket;Landroid/content/Context;Lcom/heytap/health/data_migration/connect/SocketHandler$b;Z)V", "", NotificationCompat.CATEGORY_MESSAGE, "", "v", "(Ljava/lang/String;)V", "Ljava/io/File;", "file", "t", "(Ljava/io/File;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "o", "q", TtmlNode.TAG_P, "Ljava/io/Closeable;", "closeable", "j", "(Ljava/io/Closeable;)V", CmcdData.STREAMING_FORMAT_SS, "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/net/Socket;", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "c", "Lcom/heytap/health/data_migration/connect/SocketHandler$b;", "d", "Z", "Ljava/io/DataInputStream;", "e", "Ljava/io/DataInputStream;", "mDataInputStream", "Ljava/io/DataOutputStream;", "f", "Ljava/io/DataOutputStream;", "mDataOutputStream", "Landroid/os/HandlerThread;", "g", "Landroid/os/HandlerThread;", "mHandlerThread", "Landroid/os/Handler;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlin/Lazy;", CmcdData.STREAM_TYPE_LIVE, "()Landroid/os/Handler;", "mHandler", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "mHeartbeatBagRunnable", "mStop", "k", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSocketHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocketHandler.kt\ncom/heytap/health/data_migration/connect/SocketHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,325:1\n1#2:326\n*E\n"})
/* loaded from: classes10.dex */
public final class SocketHandler {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Socket socket;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final b listener;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean needHeartbeat;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public DataInputStream mDataInputStream;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public DataOutputStream mDataOutputStream;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final HandlerThread mHandlerThread;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy mHandler;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Runnable mHeartbeatBagRunnable;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean mStop;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/heytap/health/data_migration/connect/SocketHandler$b;", "", "", NotificationCompat.CATEGORY_MESSAGE, "", "e", "(Ljava/lang/String;)V", "Ljava/io/File;", "file", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)V", "d", "onDisconnected", "()V", "", "current", Element.ELEMENT_NAME_TOTAL, "c", "(JJ)V", "b", "(JJLjava/io/File;)V", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull File file);

        void b(long current, long total, @NotNull File file);

        void c(long current, long total);

        void d(@NotNull File file);

        void e(@NotNull String msg);

        void onDisconnected();
    }

    public SocketHandler(@NotNull Socket socket, @NotNull Context context, @NotNull b listener, boolean z) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.socket = socket;
        this.context = context;
        this.listener = listener;
        this.needHeartbeat = z;
        this.mDataInputStream = new DataInputStream(socket.getInputStream());
        this.mDataOutputStream = new DataOutputStream(socket.getOutputStream());
        this.mHandlerThread = new HandlerThread("SocketHandler");
        this.mHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xrj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SocketHandler.m(this.i);
            }
        });
        this.mHeartbeatBagRunnable = new Runnable() { // from class: com.oplus.aiunit.vision.yrj
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                SocketHandler.n(this.i);
            }
        };
        f2b.c("SocketHandler", "init() called");
        new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.zrj
            @Override // java.lang.Runnable
            public final void run() {
                SocketHandler.g(this.i);
            }
        }, "SocketHandler").start();
    }

    public static final void g(SocketHandler socketHandler) {
        try {
            socketHandler.o();
        } catch (Exception e) {
            f2b.h("SocketHandler", "init read error : message = " + e.getMessage(), e);
            socketHandler.listener.onDisconnected();
        }
    }

    public static final void k(SocketHandler socketHandler) throws IOException {
        f2b.o("SocketHandler", "close handler post");
        socketHandler.j(socketHandler.mDataInputStream);
        socketHandler.j(socketHandler.mDataOutputStream);
        socketHandler.j(socketHandler.socket);
        socketHandler.l().removeCallbacksAndMessages(null);
        socketHandler.mHandlerThread.quit();
    }

    public static final Handler m(SocketHandler socketHandler) {
        socketHandler.mHandlerThread.start();
        return new Handler(socketHandler.mHandlerThread.getLooper());
    }

    public static final void n(SocketHandler socketHandler) throws IOException {
        f2b.c("SocketHandler", "mHeartbeatBagRunnable");
        try {
            socketHandler.mDataOutputStream.writeInt(0);
            socketHandler.s();
        } catch (Exception e) {
            socketHandler.listener.onDisconnected();
            f2b.h("SocketHandler", "mHeartbeatBagRunnable " + e.getMessage(), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
    
        com.oplus.aiunit.vision.f2b.o("SocketHandler", "writeFile stop");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(SocketHandler socketHandler, File file) throws Throwable {
        String strC;
        long length;
        FileInputStream fileInputStream;
        File file2;
        socketHandler.r();
        FileInputStream fileInputStream2 = null;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                strC = o6b.c(file);
                length = file.length();
                file2 = file;
                fileInputStream = new FileInputStream(file2);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            byte[] bArr = new byte[65536];
            socketHandler.mDataOutputStream.writeInt(2);
            socketHandler.mDataOutputStream.writeInt(file2.getName().length());
            socketHandler.mDataOutputStream.writeBytes(file2.getName());
            socketHandler.mDataOutputStream.writeLong(length);
            if (strC.length() == 32) {
                socketHandler.mDataOutputStream.writeInt(1);
                socketHandler.mDataOutputStream.writeBytes(strC);
            } else {
                socketHandler.mDataOutputStream.writeInt(0);
            }
            long j = 0;
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                if (socketHandler.mStop) {
                    break;
                }
                socketHandler.mDataOutputStream.write(bArr, 0, i);
                socketHandler.mDataOutputStream.flush();
                long j2 = j + i;
                if (j2 == length) {
                    f2b.c("SocketHandler", "writeFile completed");
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new SocketHandler$writeFile$1$2(socketHandler, j2, length, file2, null), 3, null);
                file2 = file;
                j = j2;
            }
            socketHandler.j(fileInputStream);
            fileInputStream2 = j;
        } catch (Exception e2) {
            e = e2;
            fileInputStream3 = fileInputStream;
            f2b.h("SocketHandler", "writeFile: " + e.getMessage(), e);
            socketHandler.listener.onDisconnected();
            socketHandler.j(fileInputStream3);
            fileInputStream2 = fileInputStream3;
            socketHandler.s();
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            socketHandler.j(fileInputStream2);
            throw th;
        }
        socketHandler.s();
    }

    public static final void w(SocketHandler socketHandler, String str) throws IOException {
        socketHandler.r();
        try {
            socketHandler.mDataOutputStream.writeInt(1);
            socketHandler.mDataOutputStream.writeInt(str.length());
            socketHandler.mDataOutputStream.writeBytes(str);
        } catch (Exception e) {
            f2b.h("SocketHandler", "writeText: " + e.getMessage(), e);
            socketHandler.listener.onDisconnected();
        }
        socketHandler.s();
    }

    public final void i() {
        f2b.o("SocketHandler", "close stop " + this.mStop);
        this.mStop = true;
        l().post(new Runnable() { // from class: com.oplus.aiunit.vision.wrj
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                SocketHandler.k(this.i);
            }
        });
    }

    public final void j(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public final Handler l() {
        return (Handler) this.mHandler.getValue();
    }

    public final void o() throws IOException {
        while (!this.mStop) {
            int i = this.mDataInputStream.readInt();
            f2b.c("SocketHandler", "receive type = " + i);
            if (i == 0) {
                f2b.c("SocketHandler", "Heartbeat bag");
            } else if (i == 1) {
                q();
            } else if (i == 2) {
                p();
            }
        }
        s();
    }

    public final void p() throws IOException {
        String str;
        int i;
        String path = this.context.getCacheDir().getPath();
        String str2 = File.separator;
        String str3 = path + str2 + "dataMigration";
        File file = new File(str3);
        if (!file.exists()) {
            f2b.c("SocketHandler", "readFile mk " + file.mkdirs());
        }
        byte[] bArr = new byte[this.mDataInputStream.readInt()];
        this.mDataInputStream.readFully(bArr);
        Charset charset = Charsets.UTF_8;
        String str4 = new String(bArr, charset);
        long j = this.mDataInputStream.readLong();
        boolean z = this.mDataInputStream.readInt() == 1;
        if (z) {
            byte[] bArr2 = new byte[32];
            this.mDataInputStream.readFully(bArr2);
            str = new String(bArr2, charset);
        } else {
            str = "";
        }
        String str5 = str;
        f2b.c("SocketHandler", "readFile hasMd5 = " + z + ", md5 = " + str5);
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(str2);
        sb.append(str4);
        File file2 = new File(sb.toString());
        if (file2.exists()) {
            f2b.c("SocketHandler", "readFile() called delete " + file2.delete());
        }
        f2b.c("SocketHandler", "readFile file is " + file2.getPath() + ", fileLength = " + j);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
        byte[] bArr3 = new byte[65536];
        long j2 = 0;
        while (j2 < j && (i = this.mDataInputStream.read(bArr3)) != -1) {
            bufferedOutputStream.write(bArr3, 0, i);
            j2 += i;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new SocketHandler$readFile$1(this, j2, j, null), 3, null);
        }
        this.listener.c(j, j);
        bufferedOutputStream.close();
        f2b.c("SocketHandler", "readFile completed out = " + file2.getAbsolutePath());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new SocketHandler$readFile$2(z, this, file2, str5, null), 3, null);
    }

    public final void q() throws IOException {
        byte[] bArr = new byte[this.mDataInputStream.readInt()];
        this.mDataInputStream.readFully(bArr);
        String str = new String(bArr, Charsets.UTF_8);
        f2b.c("SocketHandler", "readText：text = " + str);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new SocketHandler$readText$1(str, this, null), 3, null);
    }

    public final void r() {
        if (this.needHeartbeat) {
            l().removeCallbacks(this.mHeartbeatBagRunnable);
        }
    }

    public final void s() {
        if (this.needHeartbeat) {
            r();
            l().postDelayed(this.mHeartbeatBagRunnable, 5000L);
        }
    }

    public final void t(@NotNull final File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        f2b.c("SocketHandler", "writeFile() called with: file = " + file.getName() + ", length = " + file.length());
        l().post(new Runnable() { // from class: com.oplus.aiunit.vision.bsj
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                SocketHandler.u(this.i, file);
            }
        });
    }

    public final void v(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        f2b.c("SocketHandler", "writeText() called with: msg = " + msg);
        l().post(new Runnable() { // from class: com.oplus.aiunit.vision.asj
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                SocketHandler.w(this.i, msg);
            }
        });
    }

    public /* synthetic */ SocketHandler(Socket socket, Context context, b bVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(socket, context, bVar, (i & 8) != 0 ? false : z);
    }
}
