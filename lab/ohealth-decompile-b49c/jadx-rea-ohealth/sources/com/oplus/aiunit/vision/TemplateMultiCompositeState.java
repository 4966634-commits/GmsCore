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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/ivm;", "", "", "rawBgPath", "bakedBgPath", "fgPath", "", "sourceRevision", "timeBgSignature", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "d", "J", "()J", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ivm, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateMultiCompositeState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String rawBgPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bakedBgPath;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fgPath;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long sourceRevision;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String timeBgSignature;

    public TemplateMultiCompositeState() {
        this(null, null, null, 0L, null, 31, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getBakedBgPath() {
        return this.bakedBgPath;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getFgPath() {
        return this.fgPath;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getRawBgPath() {
        return this.rawBgPath;
    }

    /* renamed from: d, reason: from getter */
    public final long getSourceRevision() {
        return this.sourceRevision;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getTimeBgSignature() {
        return this.timeBgSignature;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateMultiCompositeState)) {
            return false;
        }
        TemplateMultiCompositeState templateMultiCompositeState = (TemplateMultiCompositeState) other;
        return Intrinsics.areEqual(this.rawBgPath, templateMultiCompositeState.rawBgPath) && Intrinsics.areEqual(this.bakedBgPath, templateMultiCompositeState.bakedBgPath) && Intrinsics.areEqual(this.fgPath, templateMultiCompositeState.fgPath) && this.sourceRevision == templateMultiCompositeState.sourceRevision && Intrinsics.areEqual(this.timeBgSignature, templateMultiCompositeState.timeBgSignature);
    }

    public int hashCode() {
        String str = this.rawBgPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bakedBgPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fgPath;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Long.hashCode(this.sourceRevision)) * 31;
        String str4 = this.timeBgSignature;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateMultiCompositeState(rawBgPath=" + this.rawBgPath + ", bakedBgPath=" + this.bakedBgPath + ", fgPath=" + this.fgPath + ", sourceRevision=" + this.sourceRevision + ", timeBgSignature=" + this.timeBgSignature + ")";
    }

    public TemplateMultiCompositeState(@Nullable String str, @Nullable String str2, @Nullable String str3, long j, @Nullable String str4) {
        this.rawBgPath = str;
        this.bakedBgPath = str2;
        this.fgPath = str3;
        this.sourceRevision = j;
        this.timeBgSignature = str4;
    }

    public /* synthetic */ TemplateMultiCompositeState(String str, String str2, String str3, long j, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? null : str4);
    }
}
