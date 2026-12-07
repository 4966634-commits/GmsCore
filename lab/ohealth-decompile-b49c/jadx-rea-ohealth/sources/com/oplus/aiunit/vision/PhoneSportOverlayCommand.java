package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/ghe;", "", "", "generation", "", "desiredVisible", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ghe, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class PhoneSportOverlayCommand {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long generation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean desiredVisible;

    public PhoneSportOverlayCommand(long j, boolean z) {
        this.generation = j;
        this.desiredVisible = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getDesiredVisible() {
        return this.desiredVisible;
    }

    /* renamed from: b, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneSportOverlayCommand)) {
            return false;
        }
        PhoneSportOverlayCommand phoneSportOverlayCommand = (PhoneSportOverlayCommand) other;
        return this.generation == phoneSportOverlayCommand.generation && this.desiredVisible == phoneSportOverlayCommand.desiredVisible;
    }

    public int hashCode() {
        return (Long.hashCode(this.generation) * 31) + Boolean.hashCode(this.desiredVisible);
    }

    @NotNull
    public String toString() {
        return "PhoneSportOverlayCommand(generation=" + this.generation + ", desiredVisible=" + this.desiredVisible + ")";
    }
}
