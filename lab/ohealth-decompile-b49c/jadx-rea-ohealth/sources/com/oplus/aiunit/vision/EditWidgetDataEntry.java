package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/ts6;", "", "", "providerId", "", "name", "widget", "uuidDomestic", "uuidAbroad", "", "clickEn", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Ljava/lang/String;", "getName", "c", "getWidget", "d", "getUuidDomestic", "e", "getUuidAbroad", "f", "Z", "getClickEn", "()Z", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ts6, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EditWidgetDataEntry {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int providerId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String widget;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uuidDomestic;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uuidAbroad;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean clickEn;

    public EditWidgetDataEntry(int i, @NotNull String name, @NotNull String widget, @NotNull String uuidDomestic, @NotNull String uuidAbroad, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(uuidDomestic, "uuidDomestic");
        Intrinsics.checkNotNullParameter(uuidAbroad, "uuidAbroad");
        this.providerId = i;
        this.name = name;
        this.widget = widget;
        this.uuidDomestic = uuidDomestic;
        this.uuidAbroad = uuidAbroad;
        this.clickEn = z;
    }

    /* renamed from: a, reason: from getter */
    public final int getProviderId() {
        return this.providerId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditWidgetDataEntry)) {
            return false;
        }
        EditWidgetDataEntry editWidgetDataEntry = (EditWidgetDataEntry) other;
        return this.providerId == editWidgetDataEntry.providerId && Intrinsics.areEqual(this.name, editWidgetDataEntry.name) && Intrinsics.areEqual(this.widget, editWidgetDataEntry.widget) && Intrinsics.areEqual(this.uuidDomestic, editWidgetDataEntry.uuidDomestic) && Intrinsics.areEqual(this.uuidAbroad, editWidgetDataEntry.uuidAbroad) && this.clickEn == editWidgetDataEntry.clickEn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.providerId) * 31) + this.name.hashCode()) * 31) + this.widget.hashCode()) * 31) + this.uuidDomestic.hashCode()) * 31) + this.uuidAbroad.hashCode()) * 31;
        boolean z = this.clickEn;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    @NotNull
    public String toString() {
        return "EditWidgetDataEntry(providerId=" + this.providerId + ", name=" + this.name + ", widget=" + this.widget + ", uuidDomestic=" + this.uuidDomestic + ", uuidAbroad=" + this.uuidAbroad + ", clickEn=" + this.clickEn + ")";
    }
}
