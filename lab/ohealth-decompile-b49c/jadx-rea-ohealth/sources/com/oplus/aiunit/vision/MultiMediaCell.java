package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u000e\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/mkc;", "Lcom/oplus/aiunit/vision/hlc;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "e", "Ljava/util/List;", "getFirstFrame", "()Ljava/util/List;", "(Ljava/util/List;)V", "firstFrame", "f", "I", "getMatchID", "matchID", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mkc, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MultiMediaCell extends hlc {

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("firstFrame")
    @NotNull
    private List<String> firstFrame;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @SerializedName("matchID")
    private final int matchID;

    public final void e(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.firstFrame = list;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiMediaCell)) {
            return false;
        }
        MultiMediaCell multiMediaCell = (MultiMediaCell) other;
        return Intrinsics.areEqual(this.firstFrame, multiMediaCell.firstFrame) && this.matchID == multiMediaCell.matchID;
    }

    public int hashCode() {
        return (this.firstFrame.hashCode() * 31) + Integer.hashCode(this.matchID);
    }

    @NotNull
    public String toString() {
        return "MultiMediaCell(firstFrame=" + this.firstFrame + ", matchID=" + this.matchID + ")";
    }
}
