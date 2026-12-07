package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\r¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/k2n;", "", "", "timeStyleId", "fontId", "fontWeightId", "colorHex", "", "colorShade", "finalColorHex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getTimeStyleId", "b", "getFontId", "c", "getFontWeightId", "d", "getColorHex", "e", UserInfo.SEX_FEMALE, "getColorShade", "()F", "f", "getFinalColorHex", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.k2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateTimeStateSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String timeStyleId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontWeightId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String colorHex;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float colorShade;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String finalColorHex;

    public TemplateTimeStateSnapshot(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, float f, @Nullable String str5) {
        this.timeStyleId = str;
        this.fontId = str2;
        this.fontWeightId = str3;
        this.colorHex = str4;
        this.colorShade = f;
        this.finalColorHex = str5;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTimeStateSnapshot)) {
            return false;
        }
        TemplateTimeStateSnapshot templateTimeStateSnapshot = (TemplateTimeStateSnapshot) other;
        return Intrinsics.areEqual(this.timeStyleId, templateTimeStateSnapshot.timeStyleId) && Intrinsics.areEqual(this.fontId, templateTimeStateSnapshot.fontId) && Intrinsics.areEqual(this.fontWeightId, templateTimeStateSnapshot.fontWeightId) && Intrinsics.areEqual(this.colorHex, templateTimeStateSnapshot.colorHex) && Float.compare(this.colorShade, templateTimeStateSnapshot.colorShade) == 0 && Intrinsics.areEqual(this.finalColorHex, templateTimeStateSnapshot.finalColorHex);
    }

    public int hashCode() {
        String str = this.timeStyleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fontId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fontWeightId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.colorHex;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Float.hashCode(this.colorShade)) * 31;
        String str5 = this.finalColorHex;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateTimeStateSnapshot(timeStyleId=" + this.timeStyleId + ", fontId=" + this.fontId + ", fontWeightId=" + this.fontWeightId + ", colorHex=" + this.colorHex + ", colorShade=" + this.colorShade + ", finalColorHex=" + this.finalColorHex + ")";
    }
}
