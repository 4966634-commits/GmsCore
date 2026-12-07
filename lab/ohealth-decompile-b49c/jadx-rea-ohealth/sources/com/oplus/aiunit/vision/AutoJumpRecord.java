package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJB\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u0011¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ew0;", "", "", "id", "", TtmlNode.START, TtmlNode.END, "", "sportMode", "status", "<init>", "(Ljava/lang/String;JJII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;JJII)Lcom/oplus/aiunit/vision/ew0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "J", "f", "()J", "c", "I", "e", "g", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ew0, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class AutoJumpRecord {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("id")
    @NotNull
    private final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName(TtmlNode.START)
    private final long start;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName(TtmlNode.END)
    private final long end;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("sportMode")
    private final int sportMode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("status")
    private final int status;

    public AutoJumpRecord(@NotNull String id, long j, long j2, int i, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.start = j;
        this.end = j2;
        this.sportMode = i;
        this.status = i2;
    }

    public static /* synthetic */ AutoJumpRecord b(AutoJumpRecord autoJumpRecord, String str, long j, long j2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = autoJumpRecord.id;
        }
        if ((i3 & 2) != 0) {
            j = autoJumpRecord.start;
        }
        if ((i3 & 4) != 0) {
            j2 = autoJumpRecord.end;
        }
        if ((i3 & 8) != 0) {
            i = autoJumpRecord.sportMode;
        }
        if ((i3 & 16) != 0) {
            i2 = autoJumpRecord.status;
        }
        long j3 = j2;
        return autoJumpRecord.a(str, j, j3, i, i2);
    }

    @NotNull
    public final AutoJumpRecord a(@NotNull String id, long start, long end, int sportMode, int status) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new AutoJumpRecord(id, start, end, sportMode, status);
    }

    /* renamed from: c, reason: from getter */
    public final long getEnd() {
        return this.end;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: e, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoJumpRecord)) {
            return false;
        }
        AutoJumpRecord autoJumpRecord = (AutoJumpRecord) other;
        return Intrinsics.areEqual(this.id, autoJumpRecord.id) && this.start == autoJumpRecord.start && this.end == autoJumpRecord.end && this.sportMode == autoJumpRecord.sportMode && this.status == autoJumpRecord.status;
    }

    /* renamed from: f, reason: from getter */
    public final long getStart() {
        return this.start;
    }

    /* renamed from: g, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + Long.hashCode(this.start)) * 31) + Long.hashCode(this.end)) * 31) + Integer.hashCode(this.sportMode)) * 31) + Integer.hashCode(this.status);
    }

    @NotNull
    public String toString() {
        return "AutoJumpRecord(id=" + this.id + ", start=" + this.start + ", end=" + this.end + ", sportMode=" + this.sportMode + ", status=" + this.status + ")";
    }
}
