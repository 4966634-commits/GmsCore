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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JR\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000eR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameSubContentItem;", "", "", "bgMask", "bgShadeMask", "fgMask", "videoFgMask", OutlinedTextFieldKt.BorderId, "", "Lcom/oplus/aiunit/vision/zum;", "guideLines", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameSubContentItem;", "toString", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBgMask", "getBgShadeMask", "getFgMask", "getVideoFgMask", "getBorder", "Ljava/util/List;", "getGuideLines", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FrameSubContentItem {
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

    @SerializedName("videoFgMask")
    @NotNull
    private final String videoFgMask;

    public FrameSubContentItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ FrameSubContentItem copy$default(FrameSubContentItem frameSubContentItem, String str, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = frameSubContentItem.bgMask;
        }
        if ((i & 2) != 0) {
            str2 = frameSubContentItem.bgShadeMask;
        }
        if ((i & 4) != 0) {
            str3 = frameSubContentItem.fgMask;
        }
        if ((i & 8) != 0) {
            str4 = frameSubContentItem.videoFgMask;
        }
        if ((i & 16) != 0) {
            str5 = frameSubContentItem.border;
        }
        if ((i & 32) != 0) {
            list = frameSubContentItem.guideLines;
        }
        String str6 = str5;
        List list2 = list;
        return frameSubContentItem.copy(str, str2, str3, str4, str6, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBgMask() {
        return this.bgMask;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getFgMask() {
        return this.fgMask;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getVideoFgMask() {
        return this.videoFgMask;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getBorder() {
        return this.border;
    }

    @NotNull
    public final List<TemplateLine> component6() {
        return this.guideLines;
    }

    @NotNull
    public final FrameSubContentItem copy(@NotNull String bgMask, @NotNull String bgShadeMask, @NotNull String fgMask, @NotNull String videoFgMask, @NotNull String border, @NotNull List<TemplateLine> guideLines) {
        Intrinsics.checkNotNullParameter(bgMask, "bgMask");
        Intrinsics.checkNotNullParameter(bgShadeMask, "bgShadeMask");
        Intrinsics.checkNotNullParameter(fgMask, "fgMask");
        Intrinsics.checkNotNullParameter(videoFgMask, "videoFgMask");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        return new FrameSubContentItem(bgMask, bgShadeMask, fgMask, videoFgMask, border, guideLines);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameSubContentItem)) {
            return false;
        }
        FrameSubContentItem frameSubContentItem = (FrameSubContentItem) other;
        return Intrinsics.areEqual(this.bgMask, frameSubContentItem.bgMask) && Intrinsics.areEqual(this.bgShadeMask, frameSubContentItem.bgShadeMask) && Intrinsics.areEqual(this.fgMask, frameSubContentItem.fgMask) && Intrinsics.areEqual(this.videoFgMask, frameSubContentItem.videoFgMask) && Intrinsics.areEqual(this.border, frameSubContentItem.border) && Intrinsics.areEqual(this.guideLines, frameSubContentItem.guideLines);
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
    public final String getVideoFgMask() {
        return this.videoFgMask;
    }

    public int hashCode() {
        return (((((((((this.bgMask.hashCode() * 31) + this.bgShadeMask.hashCode()) * 31) + this.fgMask.hashCode()) * 31) + this.videoFgMask.hashCode()) * 31) + this.border.hashCode()) * 31) + this.guideLines.hashCode();
    }

    @NotNull
    public String toString() {
        return "FrameSubContentItem(bgMask=" + this.bgMask + ", bgShadeMask=" + this.bgShadeMask + ", fgMask=" + this.fgMask + ", videoFgMask=" + this.videoFgMask + ", border=" + this.border + ", guideLines=" + this.guideLines + ")";
    }

    public FrameSubContentItem(@NotNull String bgMask, @NotNull String bgShadeMask, @NotNull String fgMask, @NotNull String videoFgMask, @NotNull String border, @NotNull List<TemplateLine> guideLines) {
        Intrinsics.checkNotNullParameter(bgMask, "bgMask");
        Intrinsics.checkNotNullParameter(bgShadeMask, "bgShadeMask");
        Intrinsics.checkNotNullParameter(fgMask, "fgMask");
        Intrinsics.checkNotNullParameter(videoFgMask, "videoFgMask");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(guideLines, "guideLines");
        this.bgMask = bgMask;
        this.bgShadeMask = bgShadeMask;
        this.fgMask = fgMask;
        this.videoFgMask = videoFgMask;
        this.border = border;
        this.guideLines = guideLines;
    }

    public /* synthetic */ FrameSubContentItem(String str, String str2, String str3, String str4, String str5, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }
}
