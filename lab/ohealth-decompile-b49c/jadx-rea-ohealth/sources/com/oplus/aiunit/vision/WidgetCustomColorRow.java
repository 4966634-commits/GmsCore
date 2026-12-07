package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001b\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ipp;", "", "", "tint", "bg", "data", "", "endValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "label", "value", "", "e", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "b", "c", "I", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ipp, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class WidgetCustomColorRow {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tint;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bg;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String data;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int endValue;

    public WidgetCustomColorRow(@NotNull String tint, @NotNull String bg, @NotNull String data, int i) {
        Intrinsics.checkNotNullParameter(tint, "tint");
        Intrinsics.checkNotNullParameter(bg, "bg");
        Intrinsics.checkNotNullParameter(data, "data");
        this.tint = tint;
        this.bg = bg;
        this.data = data;
        this.endValue = i;
        e("tint", tint);
        e("bg", bg);
        e("data", data);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBg() {
        return this.bg;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* renamed from: c, reason: from getter */
    public final int getEndValue() {
        return this.endValue;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTint() {
        return this.tint;
    }

    public final void e(String label, String value) {
        if (x7a.a(value)) {
            return;
        }
        throw new IllegalArgumentException("WidgetCustomColorRow." + label + " 非法（需可选 # + 6/8 位 hex）: " + value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetCustomColorRow)) {
            return false;
        }
        WidgetCustomColorRow widgetCustomColorRow = (WidgetCustomColorRow) other;
        return Intrinsics.areEqual(this.tint, widgetCustomColorRow.tint) && Intrinsics.areEqual(this.bg, widgetCustomColorRow.bg) && Intrinsics.areEqual(this.data, widgetCustomColorRow.data) && this.endValue == widgetCustomColorRow.endValue;
    }

    public int hashCode() {
        return (((((this.tint.hashCode() * 31) + this.bg.hashCode()) * 31) + this.data.hashCode()) * 31) + Integer.hashCode(this.endValue);
    }

    @NotNull
    public String toString() {
        return "WidgetCustomColorRow(tint=" + this.tint + ", bg=" + this.bg + ", data=" + this.data + ", endValue=" + this.endValue + ")";
    }
}
