package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010'\u001a\u0004\b\u001f\u0010\r\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/rbe;", "", "", "startDate", "endDate", "modifiedTime", "Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "periodCloseStatus", "", "dataClient", "<init>", "(JJJLcom/heytap/health/menstrual/data/PeriodCloseStatus;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJJLcom/heytap/health/menstrual/data/PeriodCloseStatus;Ljava/lang/String;)Lcom/oplus/aiunit/vision/rbe;", "", "hashCode", "()I", "J", "g", "()J", CmcdData.STREAM_TYPE_LIVE, "(J)V", "b", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "e", "j", "Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "f", "()Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "k", "(Lcom/heytap/health/menstrual/data/PeriodCloseStatus;)V", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rbe, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class Period {

    /* renamed from: a, reason: from kotlin metadata */
    public long startDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long endDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public long modifiedTime;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public PeriodCloseStatus closeStatus;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public String dataClient;

    public Period(long j, long j2, long j3, @Nullable PeriodCloseStatus periodCloseStatus, @NotNull String dataClient) {
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        this.startDate = j;
        this.endDate = j2;
        this.modifiedTime = j3;
        this.closeStatus = periodCloseStatus;
        this.dataClient = dataClient;
    }

    public static /* synthetic */ Period b(Period period, long j, long j2, long j3, PeriodCloseStatus periodCloseStatus, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = period.startDate;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = period.endDate;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = period.modifiedTime;
        }
        return period.a(j4, j5, j3, (i & 8) != 0 ? period.closeStatus : periodCloseStatus, (i & 16) != 0 ? period.dataClient : str);
    }

    @NotNull
    public final Period a(long startDate, long endDate, long modifiedTime, @Nullable PeriodCloseStatus periodCloseStatus, @NotNull String dataClient) {
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        return new Period(startDate, endDate, modifiedTime, periodCloseStatus, dataClient);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDataClient() {
        return this.dataClient;
    }

    /* renamed from: d, reason: from getter */
    public final long getEndDate() {
        return this.endDate;
    }

    /* renamed from: e, reason: from getter */
    public final long getModifiedTime() {
        return this.modifiedTime;
    }

    public boolean equals(@Nullable Object other) {
        if (other != null && (other instanceof Period)) {
            Period period = (Period) other;
            if (Intrinsics.areEqual(y45.A(period.startDate, null, 1, null), y45.A(this.startDate, null, 1, null)) && Intrinsics.areEqual(y45.A(period.endDate, null, 1, null), y45.A(this.endDate, null, 1, null))) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final PeriodCloseStatus getCloseStatus() {
        return this.closeStatus;
    }

    /* renamed from: g, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    public final void h(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.startDate) * 31) + Long.hashCode(this.endDate)) * 31) + Long.hashCode(this.modifiedTime)) * 31;
        PeriodCloseStatus periodCloseStatus = this.closeStatus;
        return ((iHashCode + (periodCloseStatus == null ? 0 : periodCloseStatus.hashCode())) * 31) + this.dataClient.hashCode();
    }

    public final void i(long j) {
        this.endDate = j;
    }

    public final void j(long j) {
        this.modifiedTime = j;
    }

    public final void k(@Nullable PeriodCloseStatus periodCloseStatus) {
        this.closeStatus = periodCloseStatus;
    }

    public final void l(long j) {
        this.startDate = j;
    }

    @NotNull
    public String toString() {
        String str = "Period([startDate=" + y45.C(this.startDate, null, 1, null) + Consistents.CONTACT_DOS + this.startDate + "],endDate=" + y45.C(this.endDate, null, 1, null) + Consistents.CONTACT_DOS + this.endDate + "],modifiedTime=" + y45.C(this.modifiedTime, null, 1, null) + Consistents.CONTACT_DOS + this.modifiedTime + "],closeStatus=" + this.closeStatus + Consistents.CONTACT_DOS + "dataClient=" + this.dataClient + ")\n";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Period(long j, long j2, long j3, PeriodCloseStatus periodCloseStatus, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2;
        PeriodCloseStatus periodCloseStatus2 = (i & 8) != 0 ? null : periodCloseStatus;
        if ((i & 16) != 0) {
            String strK = xim.k();
            Intrinsics.checkNotNullExpressionValue(strK, "getDataClient(...)");
            str2 = strK;
        } else {
            str2 = str;
        }
        this(j, j2, j3, periodCloseStatus2, str2);
    }
}
