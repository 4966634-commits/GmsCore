package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\fR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/xy6;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "b", "", "env", "", "c", "(I)V", "region", "d", "I", "Ljava/lang/String;", "cdpMode", "Feedback_exportRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes9.dex */
public final class xy6 {

    /* renamed from: b, reason: from kotlin metadata */
    public static int env;

    /* renamed from: c, reason: from kotlin metadata */
    public static int region;

    @NotNull
    public static final xy6 a = new xy6();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static String cdpMode = "prod";

    @JvmStatic
    @NotNull
    public static final String a() {
        return h1.b.a.a(env, region);
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        return h1.b.a.b(env, region);
    }

    @JvmStatic
    public static final void c(int env2) {
        env = env2;
    }

    @JvmStatic
    public static final void d(int region2) {
        region = region2;
    }
}
