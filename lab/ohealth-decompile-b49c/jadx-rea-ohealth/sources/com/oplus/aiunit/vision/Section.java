package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0012\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\"\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/gia;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "()I", "f", "(I)V", "marker", "getLength", "e", Name.LENGTH, "c", "g", TypedValues.CycleType.S_WAVE_OFFSET, "", "d", "[B", "()[B", "([B)V", "data", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gia, reason: from toString */
/* loaded from: classes7.dex */
public final class Section {

    /* renamed from: a, reason: from kotlin metadata */
    public int marker;

    /* renamed from: b, reason: from kotlin metadata */
    public int length;

    /* renamed from: c, reason: from kotlin metadata */
    public int offset;

    /* renamed from: d, reason: from kotlin metadata */
    public byte[] data;

    @NotNull
    public final byte[] a() {
        byte[] bArr = this.data;
        if (bArr != null) {
            return bArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("data");
        return null;
    }

    /* renamed from: b, reason: from getter */
    public final int getMarker() {
        return this.marker;
    }

    /* renamed from: c, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    public final void d(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.data = bArr;
    }

    public final void e(int i) {
        this.length = i;
    }

    public final void f(int i) {
        this.marker = i;
    }

    public final void g(int i) {
        this.offset = i;
    }

    @NotNull
    public String toString() {
        return "Section(\" \n            marker=" + b3d.a(this.marker) + ", \n            length=" + this.length + ", \n            offset=" + this.offset + ",\n            )";
    }
}
