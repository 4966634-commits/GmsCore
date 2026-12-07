package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/t9i;", "", "", "showPause", "showResume", "showReshare", "showGoShare", "<init>", "(ZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "e", "d", "hasAny", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.t9i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ShareActionFlags {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showPause;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showResume;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showReshare;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showGoShare;

    public ShareActionFlags(boolean z, boolean z2, boolean z3, boolean z4) {
        this.showPause = z;
        this.showResume = z2;
        this.showReshare = z3;
        this.showGoShare = z4;
    }

    public final boolean a() {
        return this.showPause || this.showResume || this.showReshare || this.showGoShare;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getShowGoShare() {
        return this.showGoShare;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowPause() {
        return this.showPause;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShowReshare() {
        return this.showReshare;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowResume() {
        return this.showResume;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareActionFlags)) {
            return false;
        }
        ShareActionFlags shareActionFlags = (ShareActionFlags) other;
        return this.showPause == shareActionFlags.showPause && this.showResume == shareActionFlags.showResume && this.showReshare == shareActionFlags.showReshare && this.showGoShare == shareActionFlags.showGoShare;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.showPause) * 31) + Boolean.hashCode(this.showResume)) * 31) + Boolean.hashCode(this.showReshare)) * 31) + Boolean.hashCode(this.showGoShare);
    }

    @NotNull
    public String toString() {
        return "ShareActionFlags(showPause=" + this.showPause + ", showResume=" + this.showResume + ", showReshare=" + this.showReshare + ", showGoShare=" + this.showGoShare + ")";
    }
}
