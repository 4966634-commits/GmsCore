package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\bJ\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\bJ\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/qz7;", "", "<init>", "()V", "", "message", "", "f", "(Ljava/lang/String;)V", "", "throwable", "d", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "g", "stage", "detail", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;)V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class qz7 {

    @NotNull
    public static final qz7 a = new qz7();

    public static /* synthetic */ void e(qz7 qz7Var, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        qz7Var.d(str, th);
    }

    public final void a(@NotNull String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        c("[courseFw] " + detail);
    }

    public final void b(@NotNull String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        c("[courseFw] " + detail);
    }

    public final void c(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2b.c("SportFloatWindowHelper", message);
    }

    public final void d(@NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (throwable != null) {
            f2b.h("SportFloatWindowHelper", message, throwable);
        } else {
            f2b.g("SportFloatWindowHelper", message);
        }
    }

    public final void f(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2b.o("SportFloatWindowHelper", message);
    }

    public final void g(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2b.c("SportFloatWindowHelper", "[motion] " + message);
    }

    public final void h(@NotNull String stage, @NotNull String detail) {
        String str;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (detail.length() == 0) {
            str = "";
        } else {
            str = " " + detail;
        }
        f2b.c("SportFloatWindowHelper", "[posTrace] " + stage + str);
    }
}
