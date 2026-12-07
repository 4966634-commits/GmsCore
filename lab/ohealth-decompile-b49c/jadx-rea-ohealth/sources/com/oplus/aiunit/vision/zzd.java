package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b \u0010\u0012R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010&\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/zzd;", "", "", "startDate", "endDate", "ovulationDay", "predictedTime", "", "type", "", "isDbDate", "", "deviceMac", "<init>", "(JJLjava/lang/Long;Ljava/lang/Long;IZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "e", "()J", "b", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "d", "I", "f", "Z", "g", "()Z", "setDbDate", "(Z)V", "Ljava/lang/String;", "setDeviceMac", "(Ljava/lang/String;)V", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class zzd {

    /* renamed from: a, reason: from kotlin metadata */
    public final long startDate;

    /* renamed from: b, reason: from kotlin metadata */
    public final long endDate;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Long ovulationDay;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final Long predictedTime;

    /* renamed from: e, reason: from kotlin metadata */
    public final int type;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isDbDate;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public String deviceMac;

    public zzd(long j, long j2, @Nullable Long l, @Nullable Long l2, int i, boolean z, @NotNull String deviceMac) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        this.startDate = j;
        this.endDate = j2;
        this.ovulationDay = l;
        this.predictedTime = l2;
        this.type = i;
        this.isDbDate = z;
        this.deviceMac = deviceMac;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    /* renamed from: b, reason: from getter */
    public final long getEndDate() {
        return this.endDate;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Long getOvulationDay() {
        return this.ovulationDay;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Long getPredictedTime() {
        return this.predictedTime;
    }

    /* renamed from: e, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof zzd)) {
            return false;
        }
        zzd zzdVar = (zzd) other;
        return this.startDate == zzdVar.startDate && this.endDate == zzdVar.endDate && Intrinsics.areEqual(this.ovulationDay, zzdVar.ovulationDay) && Intrinsics.areEqual(this.predictedTime, zzdVar.predictedTime) && this.type == zzdVar.type && this.isDbDate == zzdVar.isDbDate && Intrinsics.areEqual(this.deviceMac, zzdVar.deviceMac);
    }

    /* renamed from: f, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsDbDate() {
        return this.isDbDate;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.startDate) * 31) + Long.hashCode(this.endDate)) * 31;
        Long l = this.ovulationDay;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.predictedTime;
        return ((((((iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31) + Integer.hashCode(this.type)) * 31) + Boolean.hashCode(this.isDbDate)) * 31) + this.deviceMac.hashCode();
    }

    @NotNull
    public String toString() {
        Object objA;
        StringBuilder sb = new StringBuilder();
        sb.append("Ovulation(");
        sb.append("startDate=");
        sb.append(y45.A(this.startDate, null, 1, null));
        sb.append(Consistents.CONTACT_DOS);
        sb.append("endDate=");
        sb.append(y45.A(this.endDate, null, 1, null));
        sb.append(Consistents.CONTACT_DOS);
        sb.append("ovulationDay=");
        Long l = this.ovulationDay;
        if (l == null || (objA = y45.A(l.longValue(), null, 1, null)) == null) {
            objA = AbstractJsonLexerKt.NULL;
        }
        sb.append(objA);
        sb.append(Consistents.CONTACT_DOS);
        sb.append("type=");
        sb.append(this.type);
        sb.append(Consistents.CONTACT_DOS);
        sb.append("predictedTime=");
        sb.append(this.predictedTime);
        sb.append("isDbDate=");
        sb.append(this.isDbDate);
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public /* synthetic */ zzd(long j, long j2, Long l, Long l2, int i, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, l, (i2 & 8) != 0 ? null : l2, (i2 & 16) != 0 ? 1 : i, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? "" : str);
    }
}
