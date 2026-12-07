package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/gs;", "", "", "pkgName", "activityName", "", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/fs;", "eventPairList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getPkgName", "b", "getActivityName", "c", "Ljava/util/List;", "()Ljava/util/List;", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class gs {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String pkgName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pair<fs, fs>> eventPairList;

    public gs(@NotNull String pkgName, @NotNull String activityName, @NotNull List<Pair<fs, fs>> eventPairList) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(eventPairList, "eventPairList");
        this.pkgName = pkgName;
        this.activityName = activityName;
        this.eventPairList = eventPairList;
    }

    @NotNull
    public final List<Pair<fs, fs>> a() {
        return this.eventPairList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof gs)) {
            return false;
        }
        gs gsVar = (gs) other;
        return Intrinsics.areEqual(this.pkgName, gsVar.pkgName) && Intrinsics.areEqual(this.activityName, gsVar.activityName) && Intrinsics.areEqual(this.eventPairList, gsVar.eventPairList);
    }

    public int hashCode() {
        return (((this.pkgName.hashCode() * 31) + this.activityName.hashCode()) * 31) + this.eventPairList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityEventPairInfo{ pkgName='" + ((Object) e4e.f(this.pkgName)) + "', activityName='" + ((Object) e4e.f(this.activityName)) + "', eventPairList=" + this.eventPairList + AbstractJsonLexerKt.END_OBJ;
    }
}
