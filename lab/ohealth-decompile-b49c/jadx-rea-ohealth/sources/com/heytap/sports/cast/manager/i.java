package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/manager/i;", "", "b", "d", "e", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/i$a;", "Lcom/heytap/sports/cast/manager/i$b;", "Lcom/heytap/sports/cast/manager/i$c;", "Lcom/heytap/sports/cast/manager/i$d;", "Lcom/heytap/sports/cast/manager/i$e;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface i {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/i$a;", "Lcom/heytap/sports/cast/manager/i;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements i {

        @NotNull
        public static final a a = new a();
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/i$b;", "Lcom/heytap/sports/cast/manager/i;", "Lcom/oplus/aiunit/vision/o3p;", "data", "<init>", "(Lcom/oplus/aiunit/vision/o3p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/o3p;", "()Lcom/oplus/aiunit/vision/o3p;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.i$b, reason: from toString */
    public static final /* data */ class DispatchDisconnectedData implements i {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final WatchSportDisplayData data;

        public DispatchDisconnectedData(@NotNull WatchSportDisplayData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final WatchSportDisplayData getData() {
            return this.data;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DispatchDisconnectedData) && Intrinsics.areEqual(this.data, ((DispatchDisconnectedData) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "DispatchDisconnectedData(data=" + this.data + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/i$c;", "Lcom/heytap/sports/cast/manager/i;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements i {

        @NotNull
        public static final c a = new c();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/i$d;", "Lcom/heytap/sports/cast/manager/i;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements i {

        @NotNull
        public static final d a = new d();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/i$e;", "Lcom/heytap/sports/cast/manager/i;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements i {

        @NotNull
        public static final e a = new e();
    }
}
