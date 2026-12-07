package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b%\u0010+R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b,\u0010!R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\b)\u0010!R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b2\u00104R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b5\u0010!R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\b6\u0010!R\u0017\u0010:\u001a\u0002078\u0006¢\u0006\f\n\u0004\b\u001a\u00108\u001a\u0004\b0\u00109¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/jyd;", "", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/oplus/aiunit/vision/q3e;", "assignment", "", "Lcom/oplus/aiunit/vision/wjm;", "taggedLayers", "", "outWidth", "outHeight", "Landroid/graphics/Bitmap;", "shadeBackground", "previewHostWidth", "previewHostHeight", "<init>", "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/oplus/aiunit/vision/q3e;Ljava/util/List;IILandroid/graphics/Bitmap;II)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;)Ljava/util/List;", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;)Z", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()F", "j", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/api/ExportFrameTrack;", "g", "()Lcom/heytap/health/video/api/ExportFrameTrack;", "b", "Lcom/oplus/aiunit/vision/q3e;", "()Lcom/oplus/aiunit/vision/q3e;", "c", "Ljava/util/List;", "f", "()Ljava/util/List;", "d", "I", "e", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "getPreviewHostWidth", "getPreviewHostHeight", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "overlayTrack", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlayBlitExpandContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayBlitExpandContext.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayBlitExpandContext\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n774#2:47\n865#2,2:48\n1056#2:50\n1#3:51\n*S KotlinDebug\n*F\n+ 1 OverlayBlitExpandContext.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayBlitExpandContext\n*L\n30#1:47\n30#1:48,2\n31#1:50\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.jyd, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OverlayBlitExpandContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExportFrameTrack track;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PackLayerAssignment assignment;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TaggedOverlayExportLayer> taggedLayers;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int outWidth;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int outHeight;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap shadeBackground;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int previewHostWidth;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int previewHostHeight;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final DepthOverlayExportTrack overlayTrack;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jyd$a */
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportFrameTrack.values().length];
            try {
                iArr[ExportFrameTrack.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportFrameTrack.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OverlayBlitExpandContext.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayBlitExpandContext\n*L\n1#1,328:1\n31#2:329\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.jyd$b */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((TaggedOverlayExportLayer) t).getLayer().getLayerZ()), Integer.valueOf(((TaggedOverlayExportLayer) t2).getLayer().getLayerZ()));
        }
    }

    public OverlayBlitExpandContext(@NotNull ExportFrameTrack track, @NotNull PackLayerAssignment assignment, @NotNull List<TaggedOverlayExportLayer> taggedLayers, int i, int i2, @Nullable Bitmap bitmap, int i3, int i4) {
        DepthOverlayExportTrack depthOverlayExportTrack;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        Intrinsics.checkNotNullParameter(taggedLayers, "taggedLayers");
        this.track = track;
        this.assignment = assignment;
        this.taggedLayers = taggedLayers;
        this.outWidth = i;
        this.outHeight = i2;
        this.shadeBackground = bitmap;
        this.previewHostWidth = i3;
        this.previewHostHeight = i4;
        int i5 = a.$EnumSwitchMapping$0[track.ordinal()];
        if (i5 == 1) {
            depthOverlayExportTrack = DepthOverlayExportTrack.BACKGROUND;
        } else {
            if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            depthOverlayExportTrack = DepthOverlayExportTrack.FOREGROUND;
        }
        this.overlayTrack = depthOverlayExportTrack;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PackLayerAssignment getAssignment() {
        return this.assignment;
    }

    /* renamed from: b, reason: from getter */
    public final int getOutHeight() {
        return this.outHeight;
    }

    /* renamed from: c, reason: from getter */
    public final int getOutWidth() {
        return this.outWidth;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DepthOverlayExportTrack getOverlayTrack() {
        return this.overlayTrack;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Bitmap getShadeBackground() {
        return this.shadeBackground;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayBlitExpandContext)) {
            return false;
        }
        OverlayBlitExpandContext overlayBlitExpandContext = (OverlayBlitExpandContext) other;
        return this.track == overlayBlitExpandContext.track && Intrinsics.areEqual(this.assignment, overlayBlitExpandContext.assignment) && Intrinsics.areEqual(this.taggedLayers, overlayBlitExpandContext.taggedLayers) && this.outWidth == overlayBlitExpandContext.outWidth && this.outHeight == overlayBlitExpandContext.outHeight && Intrinsics.areEqual(this.shadeBackground, overlayBlitExpandContext.shadeBackground) && this.previewHostWidth == overlayBlitExpandContext.previewHostWidth && this.previewHostHeight == overlayBlitExpandContext.previewHostHeight;
    }

    @NotNull
    public final List<TaggedOverlayExportLayer> f() {
        return this.taggedLayers;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ExportFrameTrack getTrack() {
        return this.track;
    }

    public final boolean h(@NotNull PackLayerComponentId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return r3e.a.c(this.assignment, id) == this.overlayTrack;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.track.hashCode() * 31) + this.assignment.hashCode()) * 31) + this.taggedLayers.hashCode()) * 31) + Integer.hashCode(this.outWidth)) * 31) + Integer.hashCode(this.outHeight)) * 31;
        Bitmap bitmap = this.shadeBackground;
        return ((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Integer.hashCode(this.previewHostWidth)) * 31) + Integer.hashCode(this.previewHostHeight);
    }

    public final float i() {
        Integer numValueOf = Integer.valueOf(this.previewHostWidth);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return 1.0f;
        }
        return this.outWidth / numValueOf.intValue();
    }

    public final float j() {
        Integer numValueOf = Integer.valueOf(this.previewHostHeight);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return 1.0f;
        }
        return this.outHeight / numValueOf.intValue();
    }

    @NotNull
    public final List<TaggedOverlayExportLayer> k(@NotNull PackLayerComponentId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<TaggedOverlayExportLayer> list = this.taggedLayers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TaggedOverlayExportLayer taggedOverlayExportLayer = (TaggedOverlayExportLayer) obj;
            if (taggedOverlayExportLayer.getComponentId() == id && taggedOverlayExportLayer.getLayer().getExportTrack() == this.overlayTrack) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new b());
    }

    @NotNull
    public String toString() {
        return "OverlayBlitExpandContext(track=" + this.track + ", assignment=" + this.assignment + ", taggedLayers=" + this.taggedLayers + ", outWidth=" + this.outWidth + ", outHeight=" + this.outHeight + ", shadeBackground=" + this.shadeBackground + ", previewHostWidth=" + this.previewHostWidth + ", previewHostHeight=" + this.previewHostHeight + ")";
    }
}
