package com.oplus.aiunit.vision;

import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/s78;", "", "", "bgMask", "bgShadeMask", "fgMask", "videoFgMask", OutlinedTextFieldKt.BorderId, "", "Lcom/oplus/aiunit/vision/zum;", "guideLines", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "g", "()Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "d", "f", "e", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.s78, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FrameSubSlot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bgMask;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bgShadeMask;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fgMask;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String videoFgMask;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String border;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateLine> guideLines;

    public FrameSubSlot() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBgMask() {
        return this.bgMask;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getBorder() {
        return this.border;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getFgMask() {
        return this.fgMask;
    }

    @NotNull
    public final List<TemplateLine> e() {
        return this.guideLines;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameSubSlot)) {
            return false;
        }
        FrameSubSlot frameSubSlot = (FrameSubSlot) other;
        return Intrinsics.areEqual(this.bgMask, frameSubSlot.bgMask) && Intrinsics.areEqual(this.bgShadeMask, frameSubSlot.bgShadeMask) && Intrinsics.areEqual(this.fgMask, frameSubSlot.fgMask) && Intrinsics.areEqual(this.videoFgMask, frameSubSlot.videoFgMask) && Intrinsics.areEqual(this.border, frameSubSlot.border) && Intrinsics.areEqual(this.guideLines, frameSubSlot.guideLines);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getVideoFgMask() {
        return this.videoFgMask;
    }

    public final boolean g() {
        return (StringsKt.isBlank(this.bgMask) && StringsKt.isBlank(this.bgShadeMask) && StringsKt.isBlank(this.fgMask) && StringsKt.isBlank(this.videoFgMask) && StringsKt.isBlank(this.border) && this.guideLines.isEmpty()) ? false : true;
    }

    public int hashCode() {
        return (((((((((this.bgMask.hashCode() * 31) + this.bgShadeMask.hashCode()) * 31) + this.fgMask.hashCode()) * 31) + this.videoFgMask.hashCode()) * 31) + this.border.hashCode()) * 31) + this.guideLines.hashCode();
    }

    @NotNull
    public String toString() {
        return "FrameSubSlot(bgMask=" + this.bgMask + ", bgShadeMask=" + this.bgShadeMask + ", fgMask=" + this.fgMask + ", videoFgMask=" + this.videoFgMask + ", border=" + this.border + ", guideLines=" + this.guideLines + ")";
    }

    public FrameSubSlot(@NotNull String bgMask, @NotNull String bgShadeMask, @NotNull String fgMask, @NotNull String videoFgMask, @NotNull String border, @NotNull List<TemplateLine> guideLines) {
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

    public /* synthetic */ FrameSubSlot(String str, String str2, String str3, String str4, String str5, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }
}
