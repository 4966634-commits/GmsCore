package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001c\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u0019\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/uof;", "", "", "key", "label", "formattedValue", DBIndicatorStat.UNIT, "", "labelColorArgb", "iconResourceId", "captionAbove", "captionColorArgb", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "e", "b", "f", "c", "d", "getUnit", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", CmcdData.STREAMING_FORMAT_HLS, "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeContracts.kt\ncom/heytap/sports/realtimeui/RealtimeMetricUi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.uof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeMetricUi {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String key;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String formattedValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String unit;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer labelColorArgb;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer iconResourceId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String captionAbove;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer captionColorArgb;

    public RealtimeMetricUi(@NotNull String key, @NotNull String label, @NotNull String formattedValue, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @Nullable Integer num3) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(formattedValue, "formattedValue");
        this.key = key;
        this.label = label;
        this.formattedValue = formattedValue;
        this.unit = str;
        this.labelColorArgb = num;
        this.iconResourceId = num2;
        this.captionAbove = str2;
        this.captionColorArgb = num3;
        if (StringsKt.isBlank(key)) {
            throw new IllegalArgumentException("key must not be blank");
        }
        if (StringsKt.isBlank(label)) {
            throw new IllegalArgumentException("label must not be blank");
        }
        if (StringsKt.isBlank(formattedValue)) {
            throw new IllegalArgumentException("formattedValue must not be blank");
        }
        if (str != null && StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("unit must be null or non-blank");
        }
        if (str2 != null && StringsKt.isBlank(str2)) {
            throw new IllegalArgumentException("captionAbove must be null or non-blank");
        }
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getCaptionAbove() {
        return this.captionAbove;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getCaptionColorArgb() {
        return this.captionColorArgb;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFormattedValue() {
        return this.formattedValue;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Integer getIconResourceId() {
        return this.iconResourceId;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeMetricUi)) {
            return false;
        }
        RealtimeMetricUi realtimeMetricUi = (RealtimeMetricUi) other;
        return Intrinsics.areEqual(this.key, realtimeMetricUi.key) && Intrinsics.areEqual(this.label, realtimeMetricUi.label) && Intrinsics.areEqual(this.formattedValue, realtimeMetricUi.formattedValue) && Intrinsics.areEqual(this.unit, realtimeMetricUi.unit) && Intrinsics.areEqual(this.labelColorArgb, realtimeMetricUi.labelColorArgb) && Intrinsics.areEqual(this.iconResourceId, realtimeMetricUi.iconResourceId) && Intrinsics.areEqual(this.captionAbove, realtimeMetricUi.captionAbove) && Intrinsics.areEqual(this.captionColorArgb, realtimeMetricUi.captionColorArgb);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Integer getLabelColorArgb() {
        return this.labelColorArgb;
    }

    public int hashCode() {
        int iHashCode = ((((this.key.hashCode() * 31) + this.label.hashCode()) * 31) + this.formattedValue.hashCode()) * 31;
        String str = this.unit;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.labelColorArgb;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.iconResourceId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.captionAbove;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.captionColorArgb;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RealtimeMetricUi(key=" + this.key + ", label=" + this.label + ", formattedValue=" + this.formattedValue + ", unit=" + this.unit + ", labelColorArgb=" + this.labelColorArgb + ", iconResourceId=" + this.iconResourceId + ", captionAbove=" + this.captionAbove + ", captionColorArgb=" + this.captionColorArgb + ")";
    }

    public /* synthetic */ RealtimeMetricUi(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : num3);
    }
}
