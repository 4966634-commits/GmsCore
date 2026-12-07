package com.heytap.sports.cast.realtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.SportEndCalibrationSelection;
import com.oplus.aiunit.vision.SportEndCalibrationSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/realtime/a;", "", "e", "g", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "d", "f", "Lcom/heytap/sports/cast/realtime/a$a;", "Lcom/heytap/sports/cast/realtime/a$b;", "Lcom/heytap/sports/cast/realtime/a$c;", "Lcom/heytap/sports/cast/realtime/a$d;", "Lcom/heytap/sports/cast/realtime/a$e;", "Lcom/heytap/sports/cast/realtime/a$f;", "Lcom/heytap/sports/cast/realtime/a$g;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface a {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/a$a;", "Lcom/heytap/sports/cast/realtime/a;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.realtime.a$a, reason: collision with other inner class name */
    public static final class C0482a implements a {

        @NotNull
        public static final C0482a a = new C0482a();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/a$b;", "Lcom/heytap/sports/cast/realtime/a;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements a {

        @NotNull
        public static final b a = new b();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/realtime/a$c;", "Lcom/heytap/sports/cast/realtime/a;", "", "delayMs", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.realtime.a$c, reason: from toString */
    public static final /* data */ class ScheduleAutoEnd implements a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long delayMs;

        public ScheduleAutoEnd(long j) {
            this.delayMs = j;
        }

        /* renamed from: a, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScheduleAutoEnd) && this.delayMs == ((ScheduleAutoEnd) other).delayMs;
        }

        public int hashCode() {
            return Long.hashCode(this.delayMs);
        }

        @NotNull
        public String toString() {
            return "ScheduleAutoEnd(delayMs=" + this.delayMs + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/realtime/a$d;", "Lcom/heytap/sports/cast/realtime/a;", "Lcom/oplus/aiunit/vision/s8k;", "selection", "<init>", "(Lcom/oplus/aiunit/vision/s8k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/s8k;", "()Lcom/oplus/aiunit/vision/s8k;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.realtime.a$d, reason: from toString */
    public static final /* data */ class SendEndWithCalibration implements a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final SportEndCalibrationSelection selection;

        public SendEndWithCalibration(@Nullable SportEndCalibrationSelection sportEndCalibrationSelection) {
            this.selection = sportEndCalibrationSelection;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final SportEndCalibrationSelection getSelection() {
            return this.selection;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendEndWithCalibration) && Intrinsics.areEqual(this.selection, ((SendEndWithCalibration) other).selection);
        }

        public int hashCode() {
            SportEndCalibrationSelection sportEndCalibrationSelection = this.selection;
            if (sportEndCalibrationSelection == null) {
                return 0;
            }
            return sportEndCalibrationSelection.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendEndWithCalibration(selection=" + this.selection + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/a$e;", "Lcom/heytap/sports/cast/realtime/a;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements a {

        @NotNull
        public static final e a = new e();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/a$f;", "Lcom/heytap/sports/cast/realtime/a;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements a {

        @NotNull
        public static final f a = new f();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/realtime/a$g;", "Lcom/heytap/sports/cast/realtime/a;", "Lcom/oplus/aiunit/vision/t8k;", "spec", "<init>", "(Lcom/oplus/aiunit/vision/t8k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/t8k;", "()Lcom/oplus/aiunit/vision/t8k;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.realtime.a$g, reason: from toString */
    public static final /* data */ class ShowCalibrationDialog implements a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportEndCalibrationSpec spec;

        public ShowCalibrationDialog(@NotNull SportEndCalibrationSpec spec) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            this.spec = spec;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SportEndCalibrationSpec getSpec() {
            return this.spec;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowCalibrationDialog) && Intrinsics.areEqual(this.spec, ((ShowCalibrationDialog) other).spec);
        }

        public int hashCode() {
            return this.spec.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowCalibrationDialog(spec=" + this.spec + ")";
        }
    }
}
