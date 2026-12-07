package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastDisplayMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/i3k;", "", "Lcom/heytap/sports/cast/manager/SportCastDisplayMode;", "mode", "", "Lcom/oplus/aiunit/vision/f3k;", "effects", "<init>", "(Lcom/heytap/sports/cast/manager/SportCastDisplayMode;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/SportCastDisplayMode;", "b", "()Lcom/heytap/sports/cast/manager/SportCastDisplayMode;", "Ljava/util/List;", "()Ljava/util/List;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.i3k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastSurfaceTransition {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastDisplayMode mode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<f3k> effects;

    /* JADX WARN: Multi-variable type inference failed */
    public SportCastSurfaceTransition(@NotNull SportCastDisplayMode mode, @NotNull List<? extends f3k> effects) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.mode = mode;
        this.effects = effects;
    }

    @NotNull
    public final List<f3k> a() {
        return this.effects;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SportCastDisplayMode getMode() {
        return this.mode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastSurfaceTransition)) {
            return false;
        }
        SportCastSurfaceTransition sportCastSurfaceTransition = (SportCastSurfaceTransition) other;
        return this.mode == sportCastSurfaceTransition.mode && Intrinsics.areEqual(this.effects, sportCastSurfaceTransition.effects);
    }

    public int hashCode() {
        return (this.mode.hashCode() * 31) + this.effects.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportCastSurfaceTransition(mode=" + this.mode + ", effects=" + this.effects + ")";
    }

    public /* synthetic */ SportCastSurfaceTransition(SportCastDisplayMode sportCastDisplayMode, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sportCastDisplayMode, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
