package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.sports.cast.watch.reverse.ReverseStartFailureAction;
import com.heytap.sports.cast.watch.reverse.ReverseStartFailureKind;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/v3h;", "", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureKind;", "kind", "", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureAction;", DBWristTemperatureStat.ACTIONS, "", "blocksWatchStart", "<init>", "(Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureKind;Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureKind;", "b", "()Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureKind;", "Ljava/util/List;", "()Ljava/util/List;", "c", "Z", "getBlocksWatchStart", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.v3h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ReverseStartFailureDecision {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ReverseStartFailureKind kind;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ReverseStartFailureAction> actions;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean blocksWatchStart;

    /* JADX WARN: Multi-variable type inference failed */
    public ReverseStartFailureDecision(@NotNull ReverseStartFailureKind kind, @NotNull List<? extends ReverseStartFailureAction> actions, boolean z) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.kind = kind;
        this.actions = actions;
        this.blocksWatchStart = z;
    }

    @NotNull
    public final List<ReverseStartFailureAction> a() {
        return this.actions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ReverseStartFailureKind getKind() {
        return this.kind;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReverseStartFailureDecision)) {
            return false;
        }
        ReverseStartFailureDecision reverseStartFailureDecision = (ReverseStartFailureDecision) other;
        return this.kind == reverseStartFailureDecision.kind && Intrinsics.areEqual(this.actions, reverseStartFailureDecision.actions) && this.blocksWatchStart == reverseStartFailureDecision.blocksWatchStart;
    }

    public int hashCode() {
        return (((this.kind.hashCode() * 31) + this.actions.hashCode()) * 31) + Boolean.hashCode(this.blocksWatchStart);
    }

    @NotNull
    public String toString() {
        return "ReverseStartFailureDecision(kind=" + this.kind + ", actions=" + this.actions + ", blocksWatchStart=" + this.blocksWatchStart + ")";
    }
}
