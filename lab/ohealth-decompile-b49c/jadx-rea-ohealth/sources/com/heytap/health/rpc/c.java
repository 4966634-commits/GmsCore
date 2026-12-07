package com.heytap.health.rpc;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/rpc/c;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static boolean b;

    @Nullable
    public static volatile b c;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/health/rpc/c$a;", "", "<init>", "()V", "Lcom/heytap/health/rpc/c$b;", "logDelegate", "", "f", "(Lcom/heytap/health/rpc/c$b;)V", "", NotificationCompat.CATEGORY_MESSAGE, "g", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", CmcdData.STREAMING_FORMAT_HLS, "b", "", "caller", "c", "(Ljava/lang/Throwable;)Ljava/lang/String;", "", "isDebug", "Z", "e", "()Z", "setDebug", "(Z)V", "TAG", "Ljava/lang/String;", "delegate", "Lcom/heytap/health/rpc/c$b;", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.rpc.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (e()) {
                b bVar = c.c;
                if (bVar != null) {
                    bVar.d("RpcLog", msg);
                } else {
                    Log.d("RpcLog", msg);
                }
            }
        }

        public final void b(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            b bVar = c.c;
            if (bVar != null) {
                bVar.e("RpcLog", msg);
            } else {
                Log.e("RpcLog", msg);
            }
        }

        @NotNull
        public final String c(@Nullable Throwable caller) {
            String strA;
            b bVar = c.c;
            if (bVar != null && (strA = bVar.a(caller)) != null) {
                return strA;
            }
            String stackTraceString = Log.getStackTraceString(caller);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            return stackTraceString;
        }

        public final void d(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            b bVar = c.c;
            if (bVar != null) {
                bVar.i("RpcLog", msg);
            } else {
                Log.i("RpcLog", msg);
            }
        }

        public final boolean e() {
            return c.b;
        }

        public final void f(@NotNull b logDelegate) {
            Intrinsics.checkNotNullParameter(logDelegate, "logDelegate");
            c.c = logDelegate;
        }

        public final void g(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (e()) {
                b bVar = c.c;
                if (bVar != null) {
                    bVar.v("RpcLog", msg);
                } else {
                    Log.v("RpcLog", msg);
                }
            }
        }

        public final void h(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            b bVar = c.c;
            if (bVar != null) {
                bVar.w("RpcLog", msg);
            } else {
                Log.w("RpcLog", msg);
            }
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007J\u0019\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/heytap/health/rpc/c$b;", "", "", "tag", "message", "", "v", "(Ljava/lang/String;Ljava/lang/String;)V", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "w", "e", "", "caller", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Throwable;)Ljava/lang/String;", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        @NotNull
        String a(@Nullable Throwable caller);

        void d(@NotNull String tag, @NotNull String message);

        void e(@NotNull String tag, @NotNull String message);

        void i(@NotNull String tag, @NotNull String message);

        void v(@NotNull String tag, @NotNull String message);

        void w(@NotNull String tag, @NotNull String message);
    }
}
