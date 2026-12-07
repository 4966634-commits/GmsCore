package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0013\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/h6a;", "", "", "mime", "semantic", "", TypedValues.CycleType.S_WAVE_OFFSET, "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getMime", "d", "(Ljava/lang/String;)V", "b", "f", "c", "J", "()J", "e", "(J)V", "g", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.h6a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class Image {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public String mime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public String semantic;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public long offset;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public long size;

    public Image() {
        this(null, null, 0L, 0L, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getOffset() {
        return this.offset;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getSemantic() {
        return this.semantic;
    }

    /* renamed from: c, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public final void d(@Nullable String str) {
        this.mime = str;
    }

    public final void e(long j) {
        this.offset = j;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Image)) {
            return false;
        }
        Image image = (Image) other;
        return Intrinsics.areEqual(this.mime, image.mime) && Intrinsics.areEqual(this.semantic, image.semantic) && this.offset == image.offset && this.size == image.size;
    }

    public final void f(@Nullable String str) {
        this.semantic = str;
    }

    public final void g(long j) {
        this.size = j;
    }

    public int hashCode() {
        String str = this.mime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.semantic;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.offset)) * 31) + Long.hashCode(this.size);
    }

    @NotNull
    public String toString() {
        return "Image(\n            mime=" + ((Object) this.mime) + ", semantic=" + ((Object) this.semantic) + ", offset=" + this.offset + ", size=" + this.size + "\n            )";
    }

    public Image(@Nullable String str, @Nullable String str2, long j, long j2) {
        this.mime = str;
        this.semantic = str2;
        this.offset = j;
        this.size = j2;
    }

    public /* synthetic */ Image(String str, String str2, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? 0L : j2);
    }
}
