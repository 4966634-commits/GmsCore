package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001B·\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\"R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010.R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010.R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00108\u0006¢\u0006\f\n\u0004\b%\u00101\u001a\u0004\b2\u00103R\u0016\u00104\u001a\u0004\u0018\u00010\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0018R\u0013\u00105\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b$\u0010\u001aR\u0013\u00106\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b(\u0010\u001aR\u0011\u00108\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b)\u00107R\u0013\u00109\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b,\u0010\u001aR\u0013\u0010;\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b:\u0010\u001aR\u0013\u0010<\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010\u001aR\u0013\u0010>\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b&\u0010=R\u0013\u0010?\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b-\u0010=R\u0013\u0010A\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b@\u0010=R\u0013\u0010B\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b+\u0010=R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b/\u00103¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/itm;", "", "", "id", "relatedId", "preview", "bgMaskRaw", "bgShadeMaskRaw", "fgMaskRaw", "videoFgMaskRaw", "borderRaw", "Landroid/graphics/Bitmap;", "bgMaskBitmapRaw", "fgMaskBitmapRaw", "videoFgMaskBitmapRaw", "borderBitmapRaw", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", "guideLinesRaw", "Lcom/oplus/aiunit/vision/mtm;", "subContents", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/util/List;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/mtm;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "b", "n", "c", CmcdData.STREAM_TYPE_LIVE, "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Bitmap;", "j", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "o", "()Ljava/util/List;", "primarySub", "bgMask", "bgShadeMask", "()Z", "bgShadeNotTint", "fgMask", TtmlNode.TAG_P, "videoFgMask", OutlinedTextFieldKt.BorderId, "()Landroid/graphics/Bitmap;", "bgMaskBitmap", "fgMaskBitmap", "q", "videoFgMaskBitmap", "borderBitmap", "guideLines", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.itm, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateFrameItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String relatedId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String preview;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bgMaskRaw;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bgShadeMaskRaw;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fgMaskRaw;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String videoFgMaskRaw;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String borderRaw;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap bgMaskBitmapRaw;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap fgMaskBitmapRaw;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap videoFgMaskBitmapRaw;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap borderBitmapRaw;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateGuideLine> guideLinesRaw;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateFrameSubContent> subContents;

    public TemplateFrameItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    @Nullable
    public final TemplateFrameSubContent a() {
        return (TemplateFrameSubContent) CollectionsKt.firstOrNull((List) this.subContents);
    }

    @Nullable
    public final String b() {
        if (this.subContents.isEmpty()) {
            return this.bgMaskRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getBgMask();
        }
        return null;
    }

    @Nullable
    public final Bitmap c() {
        if (this.subContents.isEmpty()) {
            return this.bgMaskBitmapRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getBgMaskBitmap();
        }
        return null;
    }

    @Nullable
    public final String d() {
        if (this.subContents.isEmpty()) {
            return this.bgShadeMaskRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getBgShadeMask();
        }
        return null;
    }

    public final boolean e() {
        TemplateFrameSubContent templateFrameSubContentM = m();
        return templateFrameSubContentM != null && templateFrameSubContentM.getBgShadeNotTint();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateFrameItem)) {
            return false;
        }
        TemplateFrameItem templateFrameItem = (TemplateFrameItem) other;
        return Intrinsics.areEqual(this.id, templateFrameItem.id) && Intrinsics.areEqual(this.relatedId, templateFrameItem.relatedId) && Intrinsics.areEqual(this.preview, templateFrameItem.preview) && Intrinsics.areEqual(this.bgMaskRaw, templateFrameItem.bgMaskRaw) && Intrinsics.areEqual(this.bgShadeMaskRaw, templateFrameItem.bgShadeMaskRaw) && Intrinsics.areEqual(this.fgMaskRaw, templateFrameItem.fgMaskRaw) && Intrinsics.areEqual(this.videoFgMaskRaw, templateFrameItem.videoFgMaskRaw) && Intrinsics.areEqual(this.borderRaw, templateFrameItem.borderRaw) && Intrinsics.areEqual(this.bgMaskBitmapRaw, templateFrameItem.bgMaskBitmapRaw) && Intrinsics.areEqual(this.fgMaskBitmapRaw, templateFrameItem.fgMaskBitmapRaw) && Intrinsics.areEqual(this.videoFgMaskBitmapRaw, templateFrameItem.videoFgMaskBitmapRaw) && Intrinsics.areEqual(this.borderBitmapRaw, templateFrameItem.borderBitmapRaw) && Intrinsics.areEqual(this.guideLinesRaw, templateFrameItem.guideLinesRaw) && Intrinsics.areEqual(this.subContents, templateFrameItem.subContents);
    }

    @Nullable
    public final String f() {
        if (this.subContents.isEmpty()) {
            return this.borderRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getBorder();
        }
        return null;
    }

    @Nullable
    public final Bitmap g() {
        if (this.subContents.isEmpty()) {
            return this.borderBitmapRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getBorderBitmap();
        }
        return null;
    }

    @Nullable
    public final String h() {
        if (this.subContents.isEmpty()) {
            return this.fgMaskRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getFgMask();
        }
        return null;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.relatedId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preview;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgMaskRaw;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bgShadeMaskRaw;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.fgMaskRaw;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.videoFgMaskRaw;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.borderRaw;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Bitmap bitmap = this.bgMaskBitmapRaw;
        int iHashCode9 = (iHashCode8 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.fgMaskBitmapRaw;
        int iHashCode10 = (iHashCode9 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Bitmap bitmap3 = this.videoFgMaskBitmapRaw;
        int iHashCode11 = (iHashCode10 + (bitmap3 == null ? 0 : bitmap3.hashCode())) * 31;
        Bitmap bitmap4 = this.borderBitmapRaw;
        return ((((iHashCode11 + (bitmap4 != null ? bitmap4.hashCode() : 0)) * 31) + this.guideLinesRaw.hashCode()) * 31) + this.subContents.hashCode();
    }

    @Nullable
    public final Bitmap i() {
        if (this.subContents.isEmpty()) {
            return this.fgMaskBitmapRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getFgMaskBitmap();
        }
        return null;
    }

    @NotNull
    public final List<TemplateGuideLine> j() {
        if (this.subContents.isEmpty()) {
            return this.guideLinesRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        List<TemplateGuideLine> listI = templateFrameSubContentM != null ? templateFrameSubContentM.i() : null;
        return listI == null ? CollectionsKt.emptyList() : listI;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    public final TemplateFrameSubContent m() {
        return a();
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    @NotNull
    public final List<TemplateFrameSubContent> o() {
        return this.subContents;
    }

    @Nullable
    public final String p() {
        if (this.subContents.isEmpty()) {
            return this.videoFgMaskRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getVideoFgMask();
        }
        return null;
    }

    @Nullable
    public final Bitmap q() {
        if (this.subContents.isEmpty()) {
            return this.videoFgMaskBitmapRaw;
        }
        TemplateFrameSubContent templateFrameSubContentM = m();
        if (templateFrameSubContentM != null) {
            return templateFrameSubContentM.getVideoFgMaskBitmap();
        }
        return null;
    }

    @NotNull
    public String toString() {
        return "TemplateFrameItem(id=" + this.id + ", relatedId=" + this.relatedId + ", preview=" + this.preview + ", bgMaskRaw=" + this.bgMaskRaw + ", bgShadeMaskRaw=" + this.bgShadeMaskRaw + ", fgMaskRaw=" + this.fgMaskRaw + ", videoFgMaskRaw=" + this.videoFgMaskRaw + ", borderRaw=" + this.borderRaw + ", bgMaskBitmapRaw=" + this.bgMaskBitmapRaw + ", fgMaskBitmapRaw=" + this.fgMaskBitmapRaw + ", videoFgMaskBitmapRaw=" + this.videoFgMaskBitmapRaw + ", borderBitmapRaw=" + this.borderBitmapRaw + ", guideLinesRaw=" + this.guideLinesRaw + ", subContents=" + this.subContents + ")";
    }

    public TemplateFrameItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable Bitmap bitmap3, @Nullable Bitmap bitmap4, @NotNull List<TemplateGuideLine> guideLinesRaw, @NotNull List<TemplateFrameSubContent> subContents) {
        Intrinsics.checkNotNullParameter(guideLinesRaw, "guideLinesRaw");
        Intrinsics.checkNotNullParameter(subContents, "subContents");
        this.id = str;
        this.relatedId = str2;
        this.preview = str3;
        this.bgMaskRaw = str4;
        this.bgShadeMaskRaw = str5;
        this.fgMaskRaw = str6;
        this.videoFgMaskRaw = str7;
        this.borderRaw = str8;
        this.bgMaskBitmapRaw = bitmap;
        this.fgMaskBitmapRaw = bitmap2;
        this.videoFgMaskBitmapRaw = bitmap3;
        this.borderBitmapRaw = bitmap4;
        this.guideLinesRaw = guideLinesRaw;
        this.subContents = subContents;
    }

    public /* synthetic */ TemplateFrameItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : bitmap, (i & 512) != 0 ? null : bitmap2, (i & 1024) != 0 ? null : bitmap3, (i & 2048) == 0 ? bitmap4 : null, (i & 4096) != 0 ? CollectionsKt.emptyList() : list, (i & 8192) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
