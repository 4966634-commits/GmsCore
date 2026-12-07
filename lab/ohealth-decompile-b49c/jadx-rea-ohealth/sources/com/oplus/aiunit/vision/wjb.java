package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\nB/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/wjb;", "", "", "crc32", "language", "num", "", "payload", "<init>", "(III[B)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "b", "(Lcom/oplus/aiunit/vision/alb;)V", "I", "getCrc32", "()I", "getLanguage", "c", "getNum", "d", "[B", "getPayload", "e", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class wjb {

    /* renamed from: a, reason: from kotlin metadata */
    public final int crc32;

    /* renamed from: b, reason: from kotlin metadata */
    public final int language;

    /* renamed from: c, reason: from kotlin metadata */
    public final int num;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final byte[] payload;

    public wjb(int i, int i2, int i3, @NotNull byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.crc32 = i;
        this.language = i2;
        this.num = i3;
        this.payload = payload;
    }

    @NotNull
    public final byte[] a() {
        alb albVar = new alb(null, 1, null);
        b(albVar);
        return albVar.b();
    }

    public final void b(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.f(this.crc32);
        writer.f(this.language);
        writer.f(this.num);
        writer.f(0);
        writer.f(0);
        writer.f(0);
        writer.d(this.payload);
    }
}
