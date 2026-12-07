package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.track.data.TraceStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/isl;", "", "", "Lcom/oplus/aiunit/vision/y8b;", "mapStyles", "Lcom/heytap/sports/track/data/TraceStyle;", "traceStyles", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.isl, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class StyleData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<MapStyle> mapStyles;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TraceStyle> traceStyles;

    /* JADX WARN: Multi-variable type inference failed */
    public StyleData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final List<MapStyle> a() {
        return this.mapStyles;
    }

    @NotNull
    public final List<TraceStyle> b() {
        return this.traceStyles;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleData)) {
            return false;
        }
        StyleData styleData = (StyleData) other;
        return Intrinsics.areEqual(this.mapStyles, styleData.mapStyles) && Intrinsics.areEqual(this.traceStyles, styleData.traceStyles);
    }

    public int hashCode() {
        return (this.mapStyles.hashCode() * 31) + this.traceStyles.hashCode();
    }

    @NotNull
    public String toString() {
        return "StyleData(mapStyles=" + this.mapStyles + ", traceStyles=" + this.traceStyles + ")";
    }

    public StyleData(@NotNull List<MapStyle> mapStyles, @NotNull List<TraceStyle> traceStyles) {
        Intrinsics.checkNotNullParameter(mapStyles, "mapStyles");
        Intrinsics.checkNotNullParameter(traceStyles, "traceStyles");
        this.mapStyles = mapStyles;
        this.traceStyles = traceStyles;
    }

    public /* synthetic */ StyleData(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
