package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ4\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/l3a;", "", "Lcom/oplus/aiunit/vision/k3a;", "key", "Lcom/oplus/aiunit/vision/n3a;", "size", "Lkotlin/UInt;", TypedValues.CycleType.S_WAVE_OFFSET, "<init>", "(Lcom/oplus/aiunit/vision/k3a;Lcom/oplus/aiunit/vision/n3a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/k3a;Lcom/oplus/aiunit/vision/n3a;I)Lcom/oplus/aiunit/vision/l3a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/k3a;", "c", "()Lcom/oplus/aiunit/vision/k3a;", "b", "Lcom/oplus/aiunit/vision/n3a;", "getSize", "()Lcom/oplus/aiunit/vision/n3a;", "I", "getOffset-pVg5ArA", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.l3a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ImageResourceRecord {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImageResourceKey key;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImageSize size;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int offset;

    public /* synthetic */ ImageResourceRecord(ImageResourceKey imageResourceKey, ImageSize imageSize, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageResourceKey, imageSize, i);
    }

    public static /* synthetic */ ImageResourceRecord b(ImageResourceRecord imageResourceRecord, ImageResourceKey imageResourceKey, ImageSize imageSize, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            imageResourceKey = imageResourceRecord.key;
        }
        if ((i2 & 2) != 0) {
            imageSize = imageResourceRecord.size;
        }
        if ((i2 & 4) != 0) {
            i = imageResourceRecord.offset;
        }
        return imageResourceRecord.a(imageResourceKey, imageSize, i);
    }

    @NotNull
    public final ImageResourceRecord a(@NotNull ImageResourceKey key, @NotNull ImageSize size, int offset) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(size, "size");
        return new ImageResourceRecord(key, size, offset, null);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ImageResourceKey getKey() {
        return this.key;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageResourceRecord)) {
            return false;
        }
        ImageResourceRecord imageResourceRecord = (ImageResourceRecord) other;
        return Intrinsics.areEqual(this.key, imageResourceRecord.key) && Intrinsics.areEqual(this.size, imageResourceRecord.size) && this.offset == imageResourceRecord.offset;
    }

    public int hashCode() {
        return (((this.key.hashCode() * 31) + this.size.hashCode()) * 31) + UInt.m4996hashCodeimpl(this.offset);
    }

    @NotNull
    public String toString() {
        return "ImageResourceRecord(key=" + this.key + ", size=" + this.size + ", offset=" + UInt.m5030toStringimpl(this.offset) + ")";
    }

    public ImageResourceRecord(ImageResourceKey imageResourceKey, ImageSize imageSize, int i) {
        this.key = imageResourceKey;
        this.size = imageSize;
        this.offset = i;
    }
}
