package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/pjb;", "", "", "unicode", "size", TypedValues.CycleType.S_WAVE_OFFSET, "<init>", "(III)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getUnicode", "b", "getSize", "c", "getOffset", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.pjb, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class McuBinBitmapFontOffset {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int unicode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int size;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int offset;

    public McuBinBitmapFontOffset(int i, int i2, int i3) {
        this.unicode = i;
        this.size = i2;
        this.offset = i3;
    }

    public final void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.h(this.unicode);
        writer.h(this.size);
        writer.f(this.offset);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McuBinBitmapFontOffset)) {
            return false;
        }
        McuBinBitmapFontOffset mcuBinBitmapFontOffset = (McuBinBitmapFontOffset) other;
        return this.unicode == mcuBinBitmapFontOffset.unicode && this.size == mcuBinBitmapFontOffset.size && this.offset == mcuBinBitmapFontOffset.offset;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.unicode) * 31) + Integer.hashCode(this.size)) * 31) + Integer.hashCode(this.offset);
    }

    @NotNull
    public String toString() {
        return "McuBinBitmapFontOffset(unicode=" + this.unicode + ", size=" + this.size + ", offset=" + this.offset + ")";
    }
}
