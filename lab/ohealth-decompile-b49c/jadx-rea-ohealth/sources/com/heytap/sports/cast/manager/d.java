package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.watch.routing.CastControlAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/manager/d;", "", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/heytap/sports/cast/manager/d$a;", "Lcom/heytap/sports/cast/manager/d$b;", "Lcom/heytap/sports/cast/manager/d$c;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface d {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/cast/manager/d$a;", "Lcom/heytap/sports/cast/manager/d;", "", "isPaused", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.d$a, reason: from toString */
    public static final /* data */ class AlreadyApplied implements d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isPaused;

        public AlreadyApplied(boolean z) {
            this.isPaused = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsPaused() {
            return this.isPaused;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AlreadyApplied) && this.isPaused == ((AlreadyApplied) other).isPaused;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPaused);
        }

        @NotNull
        public String toString() {
            return "AlreadyApplied(isPaused=" + this.isPaused + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/d$b;", "Lcom/heytap/sports/cast/manager/d;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements d {

        @NotNull
        public static final b a = new b();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/d$c;", "Lcom/heytap/sports/cast/manager/d;", "Lcom/heytap/sports/cast/watch/routing/CastControlAction;", Constants.EXTRA_INTENT_ACTION, "<init>", "(Lcom/heytap/sports/cast/watch/routing/CastControlAction;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/routing/CastControlAction;", "()Lcom/heytap/sports/cast/watch/routing/CastControlAction;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.d$c, reason: from toString */
    public static final /* data */ class Send implements d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CastControlAction action;

        public Send(@NotNull CastControlAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CastControlAction getAction() {
            return this.action;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Send) && this.action == ((Send) other).action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "Send(action=" + this.action + ")";
        }
    }
}
