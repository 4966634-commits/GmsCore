package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.realtimeui.RealtimeControlGlyph;
import com.heytap.sports.realtimeui.RealtimeControlLabel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/eof;", "", "Lcom/heytap/sports/realtimeui/RealtimeControlLabel;", "label", "Lcom/heytap/sports/realtimeui/RealtimeControlGlyph;", "glyph", "<init>", "(Lcom/heytap/sports/realtimeui/RealtimeControlLabel;Lcom/heytap/sports/realtimeui/RealtimeControlGlyph;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/realtimeui/RealtimeControlLabel;", "getLabel", "()Lcom/heytap/sports/realtimeui/RealtimeControlLabel;", "b", "Lcom/heytap/sports/realtimeui/RealtimeControlGlyph;", "()Lcom/heytap/sports/realtimeui/RealtimeControlGlyph;", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.eof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeControlPresentation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeControlLabel label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeControlGlyph glyph;

    public RealtimeControlPresentation(@NotNull RealtimeControlLabel label, @NotNull RealtimeControlGlyph glyph) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        this.label = label;
        this.glyph = glyph;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final RealtimeControlGlyph getGlyph() {
        return this.glyph;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeControlPresentation)) {
            return false;
        }
        RealtimeControlPresentation realtimeControlPresentation = (RealtimeControlPresentation) other;
        return this.label == realtimeControlPresentation.label && this.glyph == realtimeControlPresentation.glyph;
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.glyph.hashCode();
    }

    @NotNull
    public String toString() {
        return "RealtimeControlPresentation(label=" + this.label + ", glyph=" + this.glyph + ")";
    }
}
