package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.service.IServiceManager;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/r1;", "", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class r1 {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b \u0010!J+\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b%\u0010&J+\u0010'\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/r1$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;)Z", "", "minVersionCode", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;I)Z", "", "detectName", "Landroid/os/Bundle;", "extras", "j", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Z", "c", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)I", "Lcom/oplus/aiunit/vision/jx3;", "callback", "debug", "", "g", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/jx3;Z)V", "n", "(Lcom/oplus/aiunit/vision/jx3;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "Lcom/oplus/aiunit/vision/yo5;", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Ljava/lang/String;)Lcom/oplus/aiunit/vision/yo5;", "Lcom/oplus/aiunit/core/data/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Lcom/oplus/aiunit/core/data/a;", "b", "(Ljava/lang/String;)Landroid/os/Bundle;", "e", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", "TAG", "Ljava/lang/String;", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.r1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bundle f(Companion companion, Context context, String str, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            return companion.e(context, str, bundle);
        }

        public static /* synthetic */ boolean k(Companion companion, Context context, String str, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            return companion.j(context, str, bundle);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final com.oplus.aiunit.core.data.a a(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            return q1.c(context, detectName, extras);
        }

        @JvmStatic
        @Nullable
        public final Bundle b(@NotNull String detectName) {
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            return IServiceManager.INSTANCE.a().c(detectName);
        }

        @JvmStatic
        public final int c(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            return p1.e(context, detectName, extras);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Bundle d(@NotNull Context context, @NotNull String detectName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            return f(this, context, detectName, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Bundle e(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            Bundle bundleB = b(detectName);
            return bundleB == null ? a(context, detectName, extras).getInData() : bundleB;
        }

        @JvmStatic
        @JvmOverloads
        public final void g(@NotNull Context context, @Nullable jx3 callback, boolean debug) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (Trace.isEnabled()) {
                    Trace.beginSection("AIUnit#init");
                }
                o1.g(context, debug);
                ServiceType serviceTypeA = p1.a(context);
                o1.f("AIUnit", "init for service: " + serviceTypeA);
                if (serviceTypeA == ServiceType.NONE) {
                    if (callback != null) {
                        callback.a(ErrorCode.kErrorDeviceNotSupported.value());
                    }
                } else {
                    IServiceManager.INSTANCE.a().a(context, callback, serviceTypeA);
                    if (Trace.isEnabled()) {
                        Trace.endSection();
                    }
                }
            } finally {
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
            }
        }

        @JvmStatic
        @JvmOverloads
        public final boolean h(@NotNull Context context, int minVersionCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            return p1.j(context, minVersionCode);
        }

        @JvmStatic
        public final boolean i() {
            return IServiceManager.INSTANCE.a().isConnected();
        }

        @JvmStatic
        @JvmOverloads
        public final boolean j(@NotNull Context context, @NotNull String detectName, @Nullable Bundle extras) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            return p1.l(context, detectName, extras);
        }

        @JvmStatic
        public final boolean l(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return p1.m(context);
        }

        @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "getDetectData", imports = {}))
        @JvmStatic
        @NotNull
        public final yo5 m(@NotNull Context context, @NotNull String detectName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            return q1.d(context, detectName, null, 4, null).g();
        }

        @JvmStatic
        public final void n(@NotNull jx3 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            IServiceManager.INSTANCE.a().b(callback);
        }

        public Companion() {
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final com.oplus.aiunit.core.data.a a(@NotNull Context context, @NotNull String str, @Nullable Bundle bundle) {
        return INSTANCE.a(context, str, bundle);
    }

    @JvmStatic
    public static final int b(@NotNull Context context, @NotNull String str, @Nullable Bundle bundle) {
        return INSTANCE.c(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Bundle c(@NotNull Context context, @NotNull String str) {
        return INSTANCE.d(context, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Bundle d(@NotNull Context context, @NotNull String str, @Nullable Bundle bundle) {
        return INSTANCE.e(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean e(@NotNull Context context, @NotNull String str, @Nullable Bundle bundle) {
        return INSTANCE.j(context, str, bundle);
    }

    @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "getDetectData", imports = {}))
    @JvmStatic
    @NotNull
    public static final yo5 f(@NotNull Context context, @NotNull String str) {
        return INSTANCE.m(context, str);
    }
}
