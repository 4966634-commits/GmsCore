package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/i45;", "", "", "appPackage", "", "day", "hour", DBDataCollection.COUNT, "", "usedMillis", "<init>", "(Ljava/lang/String;IIIJ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getAppPackage", "b", "I", "getDay", "c", "getHour", "d", "getCount", "e", "J", "getUsedMillis", "()J", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class i45 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String appPackage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int day;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int hour;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int count;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long usedMillis;

    public i45(@NotNull String appPackage, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        this.appPackage = appPackage;
        this.day = i;
        this.hour = i2;
        this.count = i3;
        this.usedMillis = j;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof i45)) {
            return false;
        }
        i45 i45Var = (i45) other;
        return Intrinsics.areEqual(this.appPackage, i45Var.appPackage) && this.day == i45Var.day && this.hour == i45Var.hour && this.count == i45Var.count && this.usedMillis == i45Var.usedMillis;
    }

    public int hashCode() {
        return (((((((this.appPackage.hashCode() * 31) + Integer.hashCode(this.day)) * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.usedMillis);
    }

    @NotNull
    public String toString() {
        return "DateAppUsageInfo{appPackage='" + ((Object) e4e.f(this.appPackage)) + "', day=" + this.day + ", hour=" + this.hour + ", count=" + this.count + ", usedMillis=" + this.usedMillis + AbstractJsonLexerKt.END_OBJ;
    }
}
