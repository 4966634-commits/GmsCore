package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/deh;", "", "", "alphaPreMultiplied", "enableFlipBitmap", "useHardwareBitmap", "<init>", "(ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "c", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.deh, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class RuntimeShaderOptions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean alphaPreMultiplied;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean enableFlipBitmap;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean useHardwareBitmap;

    public RuntimeShaderOptions() {
        this(false, false, false, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAlphaPreMultiplied() {
        return this.alphaPreMultiplied;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getEnableFlipBitmap() {
        return this.enableFlipBitmap;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getUseHardwareBitmap() {
        return this.useHardwareBitmap;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RuntimeShaderOptions)) {
            return false;
        }
        RuntimeShaderOptions runtimeShaderOptions = (RuntimeShaderOptions) other;
        return this.alphaPreMultiplied == runtimeShaderOptions.alphaPreMultiplied && this.enableFlipBitmap == runtimeShaderOptions.enableFlipBitmap && this.useHardwareBitmap == runtimeShaderOptions.useHardwareBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public int hashCode() {
        boolean z = this.alphaPreMultiplied;
        ?? r02 = z;
        if (z) {
            r02 = 1;
        }
        int i = r02 * 31;
        ?? r2 = this.enableFlipBitmap;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        boolean z2 = this.useHardwareBitmap;
        return i3 + (z2 ? 1 : z2 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "RuntimeShaderOptions(alphaPreMultiplied=" + this.alphaPreMultiplied + ", enableFlipBitmap=" + this.enableFlipBitmap + ", useHardwareBitmap=" + this.useHardwareBitmap + ")";
    }

    public RuntimeShaderOptions(boolean z, boolean z2, boolean z3) {
        this.alphaPreMultiplied = z;
        this.enableFlipBitmap = z2;
        this.useHardwareBitmap = z3;
    }

    public /* synthetic */ RuntimeShaderOptions(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
