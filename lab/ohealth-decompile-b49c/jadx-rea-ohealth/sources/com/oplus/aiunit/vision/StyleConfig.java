package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.track.data.TraceStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJB\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/gsl;", "", "Lcom/oplus/aiunit/vision/y8b;", "mapStyle", "Lcom/heytap/sports/track/data/TraceStyle;", "traceStyle", "Lcom/oplus/aiunit/vision/l25;", "dataStyle", "Lcom/oplus/aiunit/vision/qen;", "timeStyle", "Lcom/oplus/aiunit/vision/ytj;", "soundStyle", "<init>", "(Lcom/oplus/aiunit/vision/y8b;Lcom/heytap/sports/track/data/TraceStyle;Lcom/oplus/aiunit/vision/l25;Lcom/oplus/aiunit/vision/qen;Lcom/oplus/aiunit/vision/ytj;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/y8b;Lcom/heytap/sports/track/data/TraceStyle;Lcom/oplus/aiunit/vision/l25;Lcom/oplus/aiunit/vision/qen;Lcom/oplus/aiunit/vision/ytj;)Lcom/oplus/aiunit/vision/gsl;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/y8b;", "d", "()Lcom/oplus/aiunit/vision/y8b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/y8b;)V", "b", "Lcom/heytap/sports/track/data/TraceStyle;", "g", "()Lcom/heytap/sports/track/data/TraceStyle;", "setTraceStyle", "(Lcom/heytap/sports/track/data/TraceStyle;)V", "c", "Lcom/oplus/aiunit/vision/l25;", "()Lcom/oplus/aiunit/vision/l25;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/l25;)V", "Lcom/oplus/aiunit/vision/qen;", "f", "()Lcom/oplus/aiunit/vision/qen;", "e", "Lcom/oplus/aiunit/vision/ytj;", "()Lcom/oplus/aiunit/vision/ytj;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gsl, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class StyleConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public MapStyle mapStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public TraceStyle traceStyle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public transient DataStyle dataStyle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeStyle timeStyle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SoundStyle soundStyle;

    public StyleConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ StyleConfig b(StyleConfig styleConfig, MapStyle mapStyle, TraceStyle traceStyle, DataStyle dataStyle, TimeStyle timeStyle, SoundStyle soundStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            mapStyle = styleConfig.mapStyle;
        }
        if ((i & 2) != 0) {
            traceStyle = styleConfig.traceStyle;
        }
        if ((i & 4) != 0) {
            dataStyle = styleConfig.dataStyle;
        }
        if ((i & 8) != 0) {
            timeStyle = styleConfig.timeStyle;
        }
        if ((i & 16) != 0) {
            soundStyle = styleConfig.soundStyle;
        }
        SoundStyle soundStyle2 = soundStyle;
        DataStyle dataStyle2 = dataStyle;
        return styleConfig.a(mapStyle, traceStyle, dataStyle2, timeStyle, soundStyle2);
    }

    @NotNull
    public final StyleConfig a(@NotNull MapStyle mapStyle, @NotNull TraceStyle traceStyle, @NotNull DataStyle dataStyle, @NotNull TimeStyle timeStyle, @NotNull SoundStyle soundStyle) {
        Intrinsics.checkNotNullParameter(mapStyle, "mapStyle");
        Intrinsics.checkNotNullParameter(traceStyle, "traceStyle");
        Intrinsics.checkNotNullParameter(dataStyle, "dataStyle");
        Intrinsics.checkNotNullParameter(timeStyle, "timeStyle");
        Intrinsics.checkNotNullParameter(soundStyle, "soundStyle");
        return new StyleConfig(mapStyle, traceStyle, dataStyle, timeStyle, soundStyle);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DataStyle getDataStyle() {
        return this.dataStyle;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final MapStyle getMapStyle() {
        return this.mapStyle;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SoundStyle getSoundStyle() {
        return this.soundStyle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleConfig)) {
            return false;
        }
        StyleConfig styleConfig = (StyleConfig) other;
        return Intrinsics.areEqual(this.mapStyle, styleConfig.mapStyle) && Intrinsics.areEqual(this.traceStyle, styleConfig.traceStyle) && Intrinsics.areEqual(this.dataStyle, styleConfig.dataStyle) && Intrinsics.areEqual(this.timeStyle, styleConfig.timeStyle) && Intrinsics.areEqual(this.soundStyle, styleConfig.soundStyle);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TimeStyle getTimeStyle() {
        return this.timeStyle;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TraceStyle getTraceStyle() {
        return this.traceStyle;
    }

    public final void h(@NotNull DataStyle dataStyle) {
        Intrinsics.checkNotNullParameter(dataStyle, "<set-?>");
        this.dataStyle = dataStyle;
    }

    public int hashCode() {
        return (((((((this.mapStyle.hashCode() * 31) + this.traceStyle.hashCode()) * 31) + this.dataStyle.hashCode()) * 31) + this.timeStyle.hashCode()) * 31) + this.soundStyle.hashCode();
    }

    public final void i(@NotNull MapStyle mapStyle) {
        Intrinsics.checkNotNullParameter(mapStyle, "<set-?>");
        this.mapStyle = mapStyle;
    }

    @NotNull
    public String toString() {
        return "StyleConfig(mapStyle=" + this.mapStyle + ", traceStyle=" + this.traceStyle + ", dataStyle=" + this.dataStyle + ", timeStyle=" + this.timeStyle + ", soundStyle=" + this.soundStyle + ")";
    }

    public StyleConfig(@NotNull MapStyle mapStyle, @NotNull TraceStyle traceStyle, @NotNull DataStyle dataStyle, @NotNull TimeStyle timeStyle, @NotNull SoundStyle soundStyle) {
        Intrinsics.checkNotNullParameter(mapStyle, "mapStyle");
        Intrinsics.checkNotNullParameter(traceStyle, "traceStyle");
        Intrinsics.checkNotNullParameter(dataStyle, "dataStyle");
        Intrinsics.checkNotNullParameter(timeStyle, "timeStyle");
        Intrinsics.checkNotNullParameter(soundStyle, "soundStyle");
        this.mapStyle = mapStyle;
        this.traceStyle = traceStyle;
        this.dataStyle = dataStyle;
        this.timeStyle = timeStyle;
        this.soundStyle = soundStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StyleConfig(MapStyle mapStyle, TraceStyle traceStyle, DataStyle dataStyle, TimeStyle timeStyle, SoundStyle soundStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        DataStyle dataStyle2;
        mapStyle = (i & 1) != 0 ? new MapStyle(0, null, null, false, null, null, 63, null) : mapStyle;
        traceStyle = (i & 2) != 0 ? new TraceStyle(0, null, null, null, null, 0.0f, 0.0f, null, 255, null) : traceStyle;
        List list = null;
        Object[] objArr = 0;
        int i2 = 1;
        if ((i & 4) != 0) {
            dataStyle2 = new DataStyle(list, i2, objArr == true ? 1 : 0);
        } else {
            dataStyle2 = dataStyle;
        }
        this(mapStyle, traceStyle, dataStyle2, (i & 8) != 0 ? new TimeStyle(0, 1, null) : timeStyle, (i & 16) != 0 ? new SoundStyle(false, 1, null) : soundStyle);
    }
}
