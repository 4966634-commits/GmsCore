package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastEndState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/q0k;", "", "Lcom/heytap/sports/cast/manager/SportCastEndState;", "endState", "<init>", "(Lcom/heytap/sports/cast/manager/SportCastEndState;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/manager/SportCastEndState;)Lcom/oplus/aiunit/vision/q0k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/sports/cast/manager/SportCastEndState;", "b", "()Lcom/heytap/sports/cast/manager/SportCastEndState;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.q0k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastEndLifecycleState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastEndState endState;

    /* JADX WARN: Multi-variable type inference failed */
    public SportCastEndLifecycleState() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final SportCastEndLifecycleState a(@NotNull SportCastEndState endState) {
        Intrinsics.checkNotNullParameter(endState, "endState");
        return new SportCastEndLifecycleState(endState);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SportCastEndState getEndState() {
        return this.endState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SportCastEndLifecycleState) && this.endState == ((SportCastEndLifecycleState) other).endState;
    }

    public int hashCode() {
        return this.endState.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportCastEndLifecycleState(endState=" + this.endState + ")";
    }

    public SportCastEndLifecycleState(@NotNull SportCastEndState endState) {
        Intrinsics.checkNotNullParameter(endState, "endState");
        this.endState = endState;
    }

    public /* synthetic */ SportCastEndLifecycleState(SportCastEndState sportCastEndState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SportCastEndState.NONE : sportCastEndState);
    }
}
