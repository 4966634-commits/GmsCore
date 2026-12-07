package com.heytap.sports.cast.floatwindow;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\t\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy;", "", "<init>", "()V", "", "hasCourseReturnIntent", "Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy$a;", "Target", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FloatWindowFullscreenLaunchPolicy {

    @NotNull
    public static final FloatWindowFullscreenLaunchPolicy a = new FloatWindowFullscreenLaunchPolicy();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy$Target;", "", "<init>", "(Ljava/lang/String;I)V", "COURSE_PAGE", "REALTIME_PAGE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Target {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Target[] $VALUES;
        public static final Target COURSE_PAGE = new Target("COURSE_PAGE", 0);
        public static final Target REALTIME_PAGE = new Target("REALTIME_PAGE", 1);

        private static final /* synthetic */ Target[] $values() {
            return new Target[]{COURSE_PAGE, REALTIME_PAGE};
        }

        static {
            Target[] targetArr$values = $values();
            $VALUES = targetArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(targetArr$values);
        }

        private Target(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Target> getEntries() {
            return $ENTRIES;
        }

        public static Target valueOf(String str) {
            return (Target) Enum.valueOf(Target.class, str);
        }

        public static Target[] values() {
            return (Target[]) $VALUES.clone();
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy$a;", "", "Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy$Target;", TypedValues.AttributesType.S_TARGET, "", "launchRealtimeActivity", "dismissFloat", "<init>", "(Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy$Target;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy$Target;", "()Lcom/heytap/sports/cast/floatwindow/FloatWindowFullscreenLaunchPolicy$Target;", "b", "Z", "getLaunchRealtimeActivity", "()Z", "c", "getDismissFloat", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.floatwindow.FloatWindowFullscreenLaunchPolicy$a, reason: from toString */
    public static final /* data */ class Decision {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Target target;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean launchRealtimeActivity;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean dismissFloat;

        public Decision(@NotNull Target target, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
            this.launchRealtimeActivity = z;
            this.dismissFloat = z2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Target getTarget() {
            return this.target;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Decision)) {
                return false;
            }
            Decision decision = (Decision) other;
            return this.target == decision.target && this.launchRealtimeActivity == decision.launchRealtimeActivity && this.dismissFloat == decision.dismissFloat;
        }

        public int hashCode() {
            return (((this.target.hashCode() * 31) + Boolean.hashCode(this.launchRealtimeActivity)) * 31) + Boolean.hashCode(this.dismissFloat);
        }

        @NotNull
        public String toString() {
            return "Decision(target=" + this.target + ", launchRealtimeActivity=" + this.launchRealtimeActivity + ", dismissFloat=" + this.dismissFloat + ")";
        }
    }

    @NotNull
    public final Decision a(boolean hasCourseReturnIntent) {
        return hasCourseReturnIntent ? new Decision(Target.COURSE_PAGE, false, false) : new Decision(Target.REALTIME_PAGE, true, true);
    }
}
