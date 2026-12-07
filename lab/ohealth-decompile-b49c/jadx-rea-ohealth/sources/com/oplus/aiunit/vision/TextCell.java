package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.motion.widget.Key;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u001a\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0004\"\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0004R \u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u001d\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\u0007R\u001a\u0010)\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0012\u001a\u0004\b(\u0010\u0007R\u001a\u0010,\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u0012\u001a\u0004\b+\u0010\u0007R\u001a\u0010/\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u0012\u001a\u0004\b.\u0010\u0007R\u001a\u00101\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u000e\u001a\u0004\b\r\u0010\u0004¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/i6n;", "Lcom/oplus/aiunit/vision/df1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "getAlign", "align", "e", "I", "getBaseLine", "baseLine", "f", "getColor", "(Ljava/lang/String;)V", "color", "g", "getFont", FontOption.TYPE_FONT, "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/List;", "getGroup", "()Ljava/util/List;", "group", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getH", "j", "getLetterspace", "letterspace", "k", "getRotation", Key.ROTATION, CmcdData.STREAM_TYPE_LIVE, "getTextSize", "textSize", CmcdData.OBJECT_TYPE_MANIFEST, "getW", "w", "n", "attribute", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.i6n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TextCell extends df1 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("align")
    @NotNull
    private final String align;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("baseLine")
    private final int baseLine;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @SerializedName("color")
    @NotNull
    private String color;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @SerializedName(FontOption.TYPE_FONT)
    @NotNull
    private final String font;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @SerializedName("group")
    @NotNull
    private final List<Object> group;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @SerializedName(CmcdData.STREAMING_FORMAT_HLS)
    private final int h;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @SerializedName("letterspace")
    private final int letterspace;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @SerializedName(Key.ROTATION)
    private final int rotation;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @SerializedName("textSize")
    private final int textSize;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @SerializedName("w")
    private final int w;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @SerializedName("attribute")
    @NotNull
    private final String attribute;

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    public final void e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.color = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextCell)) {
            return false;
        }
        TextCell textCell = (TextCell) other;
        return Intrinsics.areEqual(this.align, textCell.align) && this.baseLine == textCell.baseLine && Intrinsics.areEqual(this.color, textCell.color) && Intrinsics.areEqual(this.font, textCell.font) && Intrinsics.areEqual(this.group, textCell.group) && this.h == textCell.h && this.letterspace == textCell.letterspace && this.rotation == textCell.rotation && this.textSize == textCell.textSize && this.w == textCell.w && Intrinsics.areEqual(this.attribute, textCell.attribute);
    }

    public int hashCode() {
        return (((((((((((((((((((this.align.hashCode() * 31) + Integer.hashCode(this.baseLine)) * 31) + this.color.hashCode()) * 31) + this.font.hashCode()) * 31) + this.group.hashCode()) * 31) + Integer.hashCode(this.h)) * 31) + Integer.hashCode(this.letterspace)) * 31) + Integer.hashCode(this.rotation)) * 31) + Integer.hashCode(this.textSize)) * 31) + Integer.hashCode(this.w)) * 31) + this.attribute.hashCode();
    }

    @NotNull
    public String toString() {
        return "TextCell(align=" + this.align + ", baseLine=" + this.baseLine + ", color=" + this.color + ", font=" + this.font + ", group=" + this.group + ", h=" + this.h + ", letterspace=" + this.letterspace + ", rotation=" + this.rotation + ", textSize=" + this.textSize + ", w=" + this.w + ", attribute=" + this.attribute + ")";
    }
}
