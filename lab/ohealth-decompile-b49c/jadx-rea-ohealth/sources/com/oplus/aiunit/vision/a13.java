package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/a13;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "b", "c", "d", "Lcom/oplus/aiunit/vision/a13$a;", "Lcom/oplus/aiunit/vision/a13$b;", "Lcom/oplus/aiunit/vision/a13$c;", "Lcom/oplus/aiunit/vision/a13$d;", "Lcom/oplus/aiunit/vision/a13$e;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface a13 {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/a13$a;", "Lcom/oplus/aiunit/vision/a13;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "()Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", TypedValues.AttributesType.S_TARGET, "b", "I", "getSportType", "sportType", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.a13$a, reason: from toString */
    public static final /* data */ class Launch implements a13 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CastEndpoint target;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int sportType;

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CastEndpoint getTarget() {
            return this.target;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Launch)) {
                return false;
            }
            Launch launch = (Launch) other;
            return this.target == launch.target && this.sportType == launch.sportType;
        }

        public int hashCode() {
            return (this.target.hashCode() * 31) + Integer.hashCode(this.sportType);
        }

        @NotNull
        public String toString() {
            return "Launch(target=" + this.target + ", sportType=" + this.sportType + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/a13$b;", "Lcom/oplus/aiunit/vision/a13;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements a13 {

        @NotNull
        public static final b a = new b();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/a13$c;", "Lcom/oplus/aiunit/vision/a13;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements a13 {

        @NotNull
        public static final c a = new c();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/a13$d;", "Lcom/oplus/aiunit/vision/a13;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements a13 {

        @NotNull
        public static final d a = new d();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/a13$e;", "Lcom/oplus/aiunit/vision/a13;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "()Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", TypedValues.AttributesType.S_TARGET, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.a13$e, reason: from toString */
    public static final /* data */ class SwitchTarget implements a13 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CastEndpoint target;

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CastEndpoint getTarget() {
            return this.target;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SwitchTarget) && this.target == ((SwitchTarget) other).target;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        @NotNull
        public String toString() {
            return "SwitchTarget(target=" + this.target + ")";
        }
    }
}
