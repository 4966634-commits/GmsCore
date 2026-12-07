package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0004R\u001a\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/o6a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getMColor", "mColor", "", "Lcom/oplus/aiunit/vision/gl3;", "b", "Ljava/util/List;", "()Ljava/util/List;", "mComplicationConfigs", "c", "getMEditBackground", "mEditBackground", "d", "getMPreviewResName", "mPreviewResName", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.o6a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class InfoStyles {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("mColor")
    @NotNull
    private final String mColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("mComplicationConfigs")
    @NotNull
    private final List<ComplicationConfigs> mComplicationConfigs;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("mEditBackground")
    @NotNull
    private final String mEditBackground;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("mPreviewResName")
    @NotNull
    private final String mPreviewResName;

    @NotNull
    public final List<ComplicationConfigs> a() {
        return this.mComplicationConfigs;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoStyles)) {
            return false;
        }
        InfoStyles infoStyles = (InfoStyles) other;
        return Intrinsics.areEqual(this.mColor, infoStyles.mColor) && Intrinsics.areEqual(this.mComplicationConfigs, infoStyles.mComplicationConfigs) && Intrinsics.areEqual(this.mEditBackground, infoStyles.mEditBackground) && Intrinsics.areEqual(this.mPreviewResName, infoStyles.mPreviewResName);
    }

    public int hashCode() {
        return (((((this.mColor.hashCode() * 31) + this.mComplicationConfigs.hashCode()) * 31) + this.mEditBackground.hashCode()) * 31) + this.mPreviewResName.hashCode();
    }

    @NotNull
    public String toString() {
        return "InfoStyles(mColor=" + this.mColor + ", mComplicationConfigs=" + this.mComplicationConfigs + ", mEditBackground=" + this.mEditBackground + ", mPreviewResName=" + this.mPreviewResName + ")";
    }
}
