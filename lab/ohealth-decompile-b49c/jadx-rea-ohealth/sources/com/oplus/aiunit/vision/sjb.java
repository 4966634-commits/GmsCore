package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\nB%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/sjb;", "", "", "style", "", "colorNum", "", "colors", "<init>", "([BI[I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "b", "(Lcom/oplus/aiunit/vision/alb;)V", "[B", "getStyle", "I", "getColorNum", "()I", "c", "[I", "getColors", "()[I", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuBinColorsBak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuBinColorsBak.kt\ncom/heytap/facekit/packageBin/bin/McuBinColorsBak\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
/* loaded from: classes8.dex */
public final class sjb {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final byte[] style;

    /* renamed from: b, reason: from kotlin metadata */
    public final int colorNum;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final int[] colors;

    public sjb(@NotNull byte[] style, int i, @NotNull int[] colors) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.style = style;
        this.colorNum = i;
        this.colors = colors;
    }

    @NotNull
    public final byte[] a() {
        alb albVar = new alb(null, 1, null);
        b(albVar);
        return albVar.b();
    }

    public final void b(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        int i = 0;
        while (i < 12) {
            byte[] bArr = this.style;
            writer.c((i < 0 || i > ArraysKt.getLastIndex(bArr)) ? (byte) 0 : bArr[i]);
            i++;
        }
        writer.f(this.colorNum);
        int i2 = 0;
        while (i2 < 25) {
            int[] iArr = this.colors;
            writer.f((i2 < 0 || i2 > ArraysKt.getLastIndex(iArr)) ? 0 : iArr[i2]);
            i2++;
        }
    }

    public /* synthetic */ sjb(byte[] bArr, int i, int[] iArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new byte[12] : bArr, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? new int[0] : iArr);
    }
}
