package com.heytap.health.data_migration.connect;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.health.data_migration.connect.SocketHandler;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.uy6;
import java.io.File;
import java.net.Socket;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0002\u0013\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&R$\u0010-\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/heytap/health/data_migration/connect/a;", "Lcom/heytap/health/data_migration/connect/SocketHandler$b;", "Landroid/content/Context;", "context", "Lcom/heytap/health/data_migration/connect/a$b;", "listener", "<init>", "(Landroid/content/Context;Lcom/heytap/health/data_migration/connect/a$b;)V", "", "text", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)V", "Ljava/io/File;", "file", "k", "(Ljava/io/File;)V", NotificationCompat.CATEGORY_MESSAGE, "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "onDisconnected", "()V", "", "current", Element.ELEMENT_NAME_TOTAL, "c", "(JJ)V", "b", "(JJLjava/io/File;)V", "", "f", "([B)[B", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "Lcom/heytap/health/data_migration/connect/a$b;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/data_migration/connect/a$b;", "Ljava/net/Socket;", "Ljava/net/Socket;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/net/Socket;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/net/Socket;)V", "mSocket", "Lcom/heytap/health/data_migration/connect/SocketHandler;", "Lcom/heytap/health/data_migration/connect/SocketHandler;", "j", "()Lcom/heytap/health/data_migration/connect/SocketHandler;", "n", "(Lcom/heytap/health/data_migration/connect/SocketHandler;)V", "mSocketHandler", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class a implements SocketHandler.b {

    @NotNull
    public static final String f;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b listener;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Socket mSocket;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public SocketHandler mSocketHandler;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/data_migration/connect/a$b;", "Lcom/heytap/health/data_migration/connect/SocketHandler$b;", "", "onConnected", "()V", "onConnectFailed", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b extends SocketHandler.b {
        void onConnectFailed();

        void onConnected();
    }

    static {
        String strA = uy6.a(jf8.a(), tg0.A);
        Intrinsics.checkNotNullExpressionValue(strA, "decrypt(...)");
        f = strA;
    }

    public a(@NotNull Context context, @NotNull b listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.context = context;
        this.listener = listener;
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void a(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.listener.a(file);
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void b(long current, long total, @NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.listener.b(current, total, file);
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void c(long current, long total) {
        this.listener.c(current, total);
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void d(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.listener.d(file);
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void e(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.listener.e(msg);
    }

    @NotNull
    public final byte[] f(@NotNull byte[] msg) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = f;
        f2b.c("SocketBase", "generateVerifyData msg = " + msg + ", TOKEN = " + str);
        Mac mac = Mac.getInstance("HmacSHA256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(msg);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final b getListener() {
        return this.listener;
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final Socket getMSocket() {
        return this.mSocket;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final SocketHandler getMSocketHandler() {
        return this.mSocketHandler;
    }

    public final void k(@Nullable File file) {
        SocketHandler socketHandler;
        if (file == null || (socketHandler = this.mSocketHandler) == null) {
            return;
        }
        socketHandler.t(file);
    }

    public final void l(@Nullable String text) {
        SocketHandler socketHandler;
        if (text == null || (socketHandler = this.mSocketHandler) == null) {
            return;
        }
        socketHandler.v(text);
    }

    public final void m(@Nullable Socket socket) {
        this.mSocket = socket;
    }

    public final void n(@Nullable SocketHandler socketHandler) {
        this.mSocketHandler = socketHandler;
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void onDisconnected() {
        this.listener.onDisconnected();
    }
}
