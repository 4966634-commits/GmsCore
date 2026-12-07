package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJB\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/hyd;", "", "Lcom/oplus/aiunit/vision/nzd;", "source", "Landroid/graphics/Matrix;", "transform", "", "alpha", "", "belowBase", "premulOver", "<init>", "(Lcom/oplus/aiunit/vision/nzd;Landroid/graphics/Matrix;FZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nzd;Landroid/graphics/Matrix;FZZ)Lcom/oplus/aiunit/vision/hyd;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/nzd;", "f", "()Lcom/oplus/aiunit/vision/nzd;", "b", "Landroid/graphics/Matrix;", "g", "()Landroid/graphics/Matrix;", "c", UserInfo.SEX_FEMALE, "()F", "d", "Z", "()Z", "e", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.hyd, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class OverlayBlit {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final nzd source;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Matrix transform;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float alpha;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean belowBase;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean premulOver;

    public OverlayBlit(@NotNull nzd source, @NotNull Matrix transform, float f, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.source = source;
        this.transform = transform;
        this.alpha = f;
        this.belowBase = z;
        this.premulOver = z2;
    }

    public static /* synthetic */ OverlayBlit b(OverlayBlit overlayBlit, nzd nzdVar, Matrix matrix, float f, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            nzdVar = overlayBlit.source;
        }
        if ((i & 2) != 0) {
            matrix = overlayBlit.transform;
        }
        if ((i & 4) != 0) {
            f = overlayBlit.alpha;
        }
        if ((i & 8) != 0) {
            z = overlayBlit.belowBase;
        }
        if ((i & 16) != 0) {
            z2 = overlayBlit.premulOver;
        }
        boolean z3 = z2;
        float f2 = f;
        return overlayBlit.a(nzdVar, matrix, f2, z, z3);
    }

    @NotNull
    public final OverlayBlit a(@NotNull nzd source, @NotNull Matrix transform, float alpha, boolean belowBase, boolean premulOver) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new OverlayBlit(source, transform, alpha, belowBase, premulOver);
    }

    /* renamed from: c, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getBelowBase() {
        return this.belowBase;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getPremulOver() {
        return this.premulOver;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayBlit)) {
            return false;
        }
        OverlayBlit overlayBlit = (OverlayBlit) other;
        return Intrinsics.areEqual(this.source, overlayBlit.source) && Intrinsics.areEqual(this.transform, overlayBlit.transform) && Float.compare(this.alpha, overlayBlit.alpha) == 0 && this.belowBase == overlayBlit.belowBase && this.premulOver == overlayBlit.premulOver;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final nzd getSource() {
        return this.source;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Matrix getTransform() {
        return this.transform;
    }

    public int hashCode() {
        return (((((((this.source.hashCode() * 31) + this.transform.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31) + Boolean.hashCode(this.belowBase)) * 31) + Boolean.hashCode(this.premulOver);
    }

    @NotNull
    public String toString() {
        return "OverlayBlit(source=" + this.source + ", transform=" + this.transform + ", alpha=" + this.alpha + ", belowBase=" + this.belowBase + ", premulOver=" + this.premulOver + ")";
    }

    public /* synthetic */ OverlayBlit(nzd nzdVar, Matrix matrix, float f, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(nzdVar, matrix, (i & 4) != 0 ? 1.0f : f, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }
}
