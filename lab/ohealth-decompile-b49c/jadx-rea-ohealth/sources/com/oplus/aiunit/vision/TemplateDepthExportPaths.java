package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/fpm;", "", "", "fgPath", "bgPath", "portraitVideoPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "getPortraitVideoPath", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fpm, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateDepthExportPaths {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fgPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bgPath;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String portraitVideoPath;

    public TemplateDepthExportPaths() {
        this(null, null, null, 7, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getBgPath() {
        return this.bgPath;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getFgPath() {
        return this.fgPath;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateDepthExportPaths)) {
            return false;
        }
        TemplateDepthExportPaths templateDepthExportPaths = (TemplateDepthExportPaths) other;
        return Intrinsics.areEqual(this.fgPath, templateDepthExportPaths.fgPath) && Intrinsics.areEqual(this.bgPath, templateDepthExportPaths.bgPath) && Intrinsics.areEqual(this.portraitVideoPath, templateDepthExportPaths.portraitVideoPath);
    }

    public int hashCode() {
        String str = this.fgPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.portraitVideoPath;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateDepthExportPaths(fgPath=" + this.fgPath + ", bgPath=" + this.bgPath + ", portraitVideoPath=" + this.portraitVideoPath + ")";
    }

    public TemplateDepthExportPaths(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.fgPath = str;
        this.bgPath = str2;
        this.portraitVideoPath = str3;
    }

    public /* synthetic */ TemplateDepthExportPaths(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
