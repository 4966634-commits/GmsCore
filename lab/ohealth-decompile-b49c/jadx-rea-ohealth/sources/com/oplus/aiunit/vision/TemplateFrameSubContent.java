package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b#\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b$\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b\u001e\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b)\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b&\u0010(R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b*\u0010-¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/mtm;", "", "", "bgMask", "bgShadeMask", "", "bgShadeNotTint", "fgMask", "videoFgMask", OutlinedTextFieldKt.BorderId, "Landroid/graphics/Bitmap;", "bgMaskBitmap", "fgMaskBitmap", "videoFgMaskBitmap", "borderBitmap", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", "guideLines", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "Z", "d", "()Z", "g", "e", "j", "f", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mtm, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateFrameSubContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bgMask;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bgShadeMask;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean bgShadeNotTint;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fgMask;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String videoFgMask;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String border;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap bgMaskBitmap;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap fgMaskBitmap;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap videoFgMaskBitmap;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap borderBitmap;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateGuideLine> guideLines;

    public TemplateFrameSubContent() {
        this(null, null, false, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getBgMask() {
        return this.bgMask;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Bitmap getBgMaskBitmap() {
        return this.bgMaskBitmap;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getBgShadeNotTint() {
        return this.bgShadeNotTint;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getBorder() {
        return this.border;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateFrameSubContent)) {
            return false;
        }
        TemplateFrameSubContent templateFrameSubContent = (TemplateFrameSubContent) other;
        return Intrinsics.areEqual(this.bgMask, templateFrameSubContent.bgMask) && Intrinsics.areEqual(this.bgShadeMask, templateFrameSubContent.bgShadeMask) && this.bgShadeNotTint == templateFrameSubContent.bgShadeNotTint && Intrinsics.areEqual(this.fgMask, templateFrameSubContent.fgMask) && Intrinsics.areEqual(this.videoFgMask, templateFrameSubContent.videoFgMask) && Intrinsics.areEqual(this.border, templateFrameSubContent.border) && Intrinsics.areEqual(this.bgMaskBitmap, templateFrameSubContent.bgMaskBitmap) && Intrinsics.areEqual(this.fgMaskBitmap, templateFrameSubContent.fgMaskBitmap) && Intrinsics.areEqual(this.videoFgMaskBitmap, templateFrameSubContent.videoFgMaskBitmap) && Intrinsics.areEqual(this.borderBitmap, templateFrameSubContent.borderBitmap) && Intrinsics.areEqual(this.guideLines, templateFrameSubContent.guideLines);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final Bitmap getBorderBitmap() {
        return this.borderBitmap;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getFgMask() {
        return this.fgMask;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final Bitmap getFgMaskBitmap() {
        return this.fgMaskBitmap;
    }

    public int hashCode() {
        String str = this.bgMask;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgShadeMask;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.bgShadeNotTint)) * 31;
        String str3 = this.fgMask;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.videoFgMask;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.border;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Bitmap bitmap = this.bgMaskBitmap;
        int iHashCode6 = (iHashCode5 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.fgMaskBitmap;
        int iHashCode7 = (iHashCode6 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Bitmap bitmap3 = this.videoFgMaskBitmap;
        int iHashCode8 = (iHashCode7 + (bitmap3 == null ? 0 : bitmap3.hashCode())) * 31;
        Bitmap bitmap4 = this.borderBitmap;
        return ((iHashCode8 + (bitmap4 != null ? bitmap4.hashCode() : 0)) * 31) + this.guideLines.hashCode();
    }

    @NotNull
    public final List<TemplateGuideLine> i() {
        return this.guideLines;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final String getVideoFgMask() {
        return this.videoFgMask;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final Bitmap getVideoFgMaskBitmap() {
        return this.videoFgMaskBitmap;
    }

    @NotNull
    public String toString() {
        return "TemplateFrameSubContent(bgMask=" + this.bgMask + ", bgShadeMask=" + this.bgShadeMask + ", bgShadeNotTint=" + this.bgShadeNotTint + ", fgMask=" + this.fgMask + ", videoFgMask=" + this.videoFgMask + ", border=" + this.border + ", bgMaskBitmap=" + this.bgMaskBitmap + ", fgMaskBitmap=" + this.fgMaskBitmap + ", videoFgMaskBitmap=" + this.videoFgMaskBitmap + ", borderBitmap=" + this.borderBitmap + ", guideLines=" + this.guideLines + ")";
    }

    public TemplateFrameSubContent(@Nullable String str, @Nullable String str2, boolean z, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable Bitmap bitmap3, @Nullable Bitmap bitmap4, @NotNull List<TemplateGuideLine> guideLines) {
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        this.bgMask = str;
        this.bgShadeMask = str2;
        this.bgShadeNotTint = z;
        this.fgMask = str3;
        this.videoFgMask = str4;
        this.border = str5;
        this.bgMaskBitmap = bitmap;
        this.fgMaskBitmap = bitmap2;
        this.videoFgMaskBitmap = bitmap3;
        this.borderBitmap = bitmap4;
        this.guideLines = guideLines;
    }

    public /* synthetic */ TemplateFrameSubContent(String str, String str2, boolean z, String str3, String str4, String str5, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : bitmap, (i & 128) != 0 ? null : bitmap2, (i & 256) != 0 ? null : bitmap3, (i & 512) != 0 ? null : bitmap4, (i & 1024) != 0 ? CollectionsKt.emptyList() : list);
    }
}
