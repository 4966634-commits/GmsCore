package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import com.oplus.aiunit.vision.dzd;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/fab;", "", "Landroid/net/Uri;", "playUri", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "<init>", "(Landroid/net/Uri;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "()Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fab, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class MaskedSlotOverlayPlan {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri playUri;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final GlOverlayVideoKind kind;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/fab$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "Lcom/oplus/aiunit/vision/fab;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/dzd$c;)Lcom/oplus/aiunit/vision/fab;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.fab$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MaskedSlotOverlayPlan a(@NotNull dzd.MaskedSlotVideo spec) {
            Uri uri;
            Intrinsics.checkNotNullParameter(spec, "spec");
            boolean z = false;
            boolean z2 = spec.getDofEnabled() && spec.getOutlineEffectEnabled() && spec.getPortraitUri() != null;
            boolean z3 = (!spec.getDofEnabled() || spec.getPortraitUri() == null || z2) ? false : true;
            if (spec.getOutlineEffectEnabled() && spec.getOutlineFusedUri() != null && !z2) {
                z = true;
            }
            if (z2) {
                uri = spec.getPortraitUri();
                if (uri == null) {
                    throw new IllegalStateException("MASKED_SLOT_SPLIT_OUTLINE missing portraitUri");
                }
            } else if (z3) {
                uri = spec.getPortraitUri();
                if (uri == null) {
                    throw new IllegalStateException("MASKED_SLOT_SPLIT missing portraitUri");
                }
            } else if (z) {
                uri = spec.getOutlineFusedUri();
                if (uri == null) {
                    throw new IllegalStateException("MASKED_SLOT_OUTLINE missing outlineFusedUri");
                }
            } else {
                uri = spec.getUri();
            }
            return new MaskedSlotOverlayPlan(uri, z2 ? GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE : z3 ? GlOverlayVideoKind.MASKED_SLOT_SPLIT : z ? GlOverlayVideoKind.MASKED_SLOT_OUTLINE : GlOverlayVideoKind.MASKED_SLOT);
        }

        public Companion() {
        }
    }

    public MaskedSlotOverlayPlan(@NotNull Uri playUri, @NotNull GlOverlayVideoKind kind) {
        Intrinsics.checkNotNullParameter(playUri, "playUri");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.playUri = playUri;
        this.kind = kind;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final GlOverlayVideoKind getKind() {
        return this.kind;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Uri getPlayUri() {
        return this.playUri;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaskedSlotOverlayPlan)) {
            return false;
        }
        MaskedSlotOverlayPlan maskedSlotOverlayPlan = (MaskedSlotOverlayPlan) other;
        return Intrinsics.areEqual(this.playUri, maskedSlotOverlayPlan.playUri) && this.kind == maskedSlotOverlayPlan.kind;
    }

    public int hashCode() {
        return (this.playUri.hashCode() * 31) + this.kind.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaskedSlotOverlayPlan(playUri=" + this.playUri + ", kind=" + this.kind + ")";
    }
}
