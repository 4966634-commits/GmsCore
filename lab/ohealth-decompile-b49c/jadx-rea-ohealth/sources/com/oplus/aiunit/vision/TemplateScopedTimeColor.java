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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/c0n;", "", "", "colorHex", "", "colorShade", "finalColorHex", "<init>", "(Ljava/lang/String;FLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", UserInfo.SEX_FEMALE, "()F", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.c0n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateScopedTimeColor {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String colorHex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float colorShade;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String finalColorHex;

    public TemplateScopedTimeColor(@Nullable String str, float f, @Nullable String str2) {
        this.colorHex = str;
        this.colorShade = f;
        this.finalColorHex = str2;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    /* renamed from: b, reason: from getter */
    public final float getColorShade() {
        return this.colorShade;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getFinalColorHex() {
        return this.finalColorHex;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateScopedTimeColor)) {
            return false;
        }
        TemplateScopedTimeColor templateScopedTimeColor = (TemplateScopedTimeColor) other;
        return Intrinsics.areEqual(this.colorHex, templateScopedTimeColor.colorHex) && Float.compare(this.colorShade, templateScopedTimeColor.colorShade) == 0 && Intrinsics.areEqual(this.finalColorHex, templateScopedTimeColor.finalColorHex);
    }

    public int hashCode() {
        String str = this.colorHex;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Float.hashCode(this.colorShade)) * 31;
        String str2 = this.finalColorHex;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateScopedTimeColor(colorHex=" + this.colorHex + ", colorShade=" + this.colorShade + ", finalColorHex=" + this.finalColorHex + ")";
    }
}
