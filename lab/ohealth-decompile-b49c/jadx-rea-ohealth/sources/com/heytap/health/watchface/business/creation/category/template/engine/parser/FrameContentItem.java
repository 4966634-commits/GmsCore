package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.TemplateLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0014J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u008c\u0001\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0014J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b-\u0010\u0014R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b0\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b1\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b2\u0010\u0014R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b3\u0010\u0014R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b4\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b5\u0010\u0014R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b6\u0010\u0018¨\u00067"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameContentItem;", "", "", "id", "relatedId", "preview", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameSubContentItem;", "subContents", "mask", "bgMask", "bgShadeMask", "fgMask", "videoFgMask", OutlinedTextFieldKt.BorderId, "Lcom/oplus/aiunit/vision/zum;", "guideLines", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameContentItem;", "toString", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getRelatedId", "getPreview", "Ljava/util/List;", "getSubContents", "getMask", "getBgMask", "getBgShadeMask", "getFgMask", "getVideoFgMask", "getBorder", "getGuideLines", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FrameContentItem {
    public static final int $stable = 8;

    @SerializedName("bgMask")
    @NotNull
    private final String bgMask;

    @SerializedName("bgShadeMask")
    @NotNull
    private final String bgShadeMask;

    @SerializedName(OutlinedTextFieldKt.BorderId)
    @NotNull
    private final String border;

    @SerializedName("fgMask")
    @NotNull
    private final String fgMask;

    @SerializedName("guideLines")
    @NotNull
    private final List<TemplateLine> guideLines;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("mask")
    @NotNull
    private final String mask;

    @SerializedName("preview")
    @NotNull
    private final String preview;

    @SerializedName("relatedId")
    @Nullable
    private final String relatedId;

    @SerializedName("subContents")
    @NotNull
    private final List<FrameSubContentItem> subContents;

    @SerializedName("videoFgMask")
    @NotNull
    private final String videoFgMask;

    public FrameContentItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ FrameContentItem copy$default(FrameContentItem frameContentItem, String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, String str8, String str9, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = frameContentItem.id;
        }
        if ((i & 2) != 0) {
            str2 = frameContentItem.relatedId;
        }
        if ((i & 4) != 0) {
            str3 = frameContentItem.preview;
        }
        if ((i & 8) != 0) {
            list = frameContentItem.subContents;
        }
        if ((i & 16) != 0) {
            str4 = frameContentItem.mask;
        }
        if ((i & 32) != 0) {
            str5 = frameContentItem.bgMask;
        }
        if ((i & 64) != 0) {
            str6 = frameContentItem.bgShadeMask;
        }
        if ((i & 128) != 0) {
            str7 = frameContentItem.fgMask;
        }
        if ((i & 256) != 0) {
            str8 = frameContentItem.videoFgMask;
        }
        if ((i & 512) != 0) {
            str9 = frameContentItem.border;
        }
        if ((i & 1024) != 0) {
            list2 = frameContentItem.guideLines;
        }
        String str10 = str9;
        List list3 = list2;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        String str15 = str4;
        String str16 = str3;
        return frameContentItem.copy(str, str2, str16, list, str15, str13, str14, str11, str12, str10, list3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getBorder() {
        return this.border;
    }

    @NotNull
    public final List<TemplateLine> component11() {
        return this.guideLines;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    @NotNull
    public final List<FrameSubContentItem> component4() {
        return this.subContents;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getMask() {
        return this.mask;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getBgMask() {
        return this.bgMask;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getFgMask() {
        return this.fgMask;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getVideoFgMask() {
        return this.videoFgMask;
    }

    @NotNull
    public final FrameContentItem copy(@NotNull String id, @Nullable String relatedId, @NotNull String preview, @NotNull List<FrameSubContentItem> subContents, @NotNull String mask, @NotNull String bgMask, @NotNull String bgShadeMask, @NotNull String fgMask, @NotNull String videoFgMask, @NotNull String border, @NotNull List<TemplateLine> guideLines) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(subContents, "subContents");
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(bgMask, "bgMask");
        Intrinsics.checkNotNullParameter(bgShadeMask, "bgShadeMask");
        Intrinsics.checkNotNullParameter(fgMask, "fgMask");
        Intrinsics.checkNotNullParameter(videoFgMask, "videoFgMask");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        return new FrameContentItem(id, relatedId, preview, subContents, mask, bgMask, bgShadeMask, fgMask, videoFgMask, border, guideLines);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameContentItem)) {
            return false;
        }
        FrameContentItem frameContentItem = (FrameContentItem) other;
        return Intrinsics.areEqual(this.id, frameContentItem.id) && Intrinsics.areEqual(this.relatedId, frameContentItem.relatedId) && Intrinsics.areEqual(this.preview, frameContentItem.preview) && Intrinsics.areEqual(this.subContents, frameContentItem.subContents) && Intrinsics.areEqual(this.mask, frameContentItem.mask) && Intrinsics.areEqual(this.bgMask, frameContentItem.bgMask) && Intrinsics.areEqual(this.bgShadeMask, frameContentItem.bgShadeMask) && Intrinsics.areEqual(this.fgMask, frameContentItem.fgMask) && Intrinsics.areEqual(this.videoFgMask, frameContentItem.videoFgMask) && Intrinsics.areEqual(this.border, frameContentItem.border) && Intrinsics.areEqual(this.guideLines, frameContentItem.guideLines);
    }

    @NotNull
    public final String getBgMask() {
        return this.bgMask;
    }

    @NotNull
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    @NotNull
    public final String getBorder() {
        return this.border;
    }

    @NotNull
    public final String getFgMask() {
        return this.fgMask;
    }

    @NotNull
    public final List<TemplateLine> getGuideLines() {
        return this.guideLines;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getMask() {
        return this.mask;
    }

    @NotNull
    public final String getPreview() {
        return this.preview;
    }

    @Nullable
    public final String getRelatedId() {
        return this.relatedId;
    }

    @NotNull
    public final List<FrameSubContentItem> getSubContents() {
        return this.subContents;
    }

    @NotNull
    public final String getVideoFgMask() {
        return this.videoFgMask;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.relatedId;
        return ((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.preview.hashCode()) * 31) + this.subContents.hashCode()) * 31) + this.mask.hashCode()) * 31) + this.bgMask.hashCode()) * 31) + this.bgShadeMask.hashCode()) * 31) + this.fgMask.hashCode()) * 31) + this.videoFgMask.hashCode()) * 31) + this.border.hashCode()) * 31) + this.guideLines.hashCode();
    }

    @NotNull
    public String toString() {
        return "FrameContentItem(id=" + this.id + ", relatedId=" + this.relatedId + ", preview=" + this.preview + ", subContents=" + this.subContents + ", mask=" + this.mask + ", bgMask=" + this.bgMask + ", bgShadeMask=" + this.bgShadeMask + ", fgMask=" + this.fgMask + ", videoFgMask=" + this.videoFgMask + ", border=" + this.border + ", guideLines=" + this.guideLines + ")";
    }

    public FrameContentItem(@NotNull String id, @Nullable String str, @NotNull String preview, @NotNull List<FrameSubContentItem> subContents, @NotNull String mask, @NotNull String bgMask, @NotNull String bgShadeMask, @NotNull String fgMask, @NotNull String videoFgMask, @NotNull String border, @NotNull List<TemplateLine> guideLines) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(subContents, "subContents");
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(bgMask, "bgMask");
        Intrinsics.checkNotNullParameter(bgShadeMask, "bgShadeMask");
        Intrinsics.checkNotNullParameter(fgMask, "fgMask");
        Intrinsics.checkNotNullParameter(videoFgMask, "videoFgMask");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        this.id = id;
        this.relatedId = str;
        this.preview = preview;
        this.subContents = subContents;
        this.mask = mask;
        this.bgMask = bgMask;
        this.bgShadeMask = bgShadeMask;
        this.fgMask = fgMask;
        this.videoFgMask = videoFgMask;
        this.border = border;
        this.guideLines = guideLines;
    }

    public /* synthetic */ FrameContentItem(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, String str8, String str9, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8, (i & 512) != 0 ? "" : str9, (i & 1024) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
