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

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR)\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/mi0;", "", "", "packageName", "", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/tc7;", "appExtraAppUsage", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getPackageName", "b", "Ljava/util/List;", "()Ljava/util/List;", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class mi0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String packageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pair<ExtraAppUsage, ExtraAppUsage>> appExtraAppUsage;

    public mi0(@NotNull String packageName, @NotNull List<Pair<ExtraAppUsage, ExtraAppUsage>> appExtraAppUsage) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appExtraAppUsage, "appExtraAppUsage");
        this.packageName = packageName;
        this.appExtraAppUsage = appExtraAppUsage;
    }

    @NotNull
    public final List<Pair<ExtraAppUsage, ExtraAppUsage>> a() {
        return this.appExtraAppUsage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof mi0)) {
            return false;
        }
        mi0 mi0Var = (mi0) other;
        return Intrinsics.areEqual(this.packageName, mi0Var.packageName) && Intrinsics.areEqual(this.appExtraAppUsage, mi0Var.appExtraAppUsage);
    }

    public int hashCode() {
        return (this.packageName.hashCode() * 31) + this.appExtraAppUsage.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppOriginDataInfo{packageName='" + ((Object) e4e.f(this.packageName)) + "', appExtraAppUsage=" + this.appExtraAppUsage + AbstractJsonLexerKt.END_OBJ;
    }
}
