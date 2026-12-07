package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.color.TextColorTab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u0017\u0010\u000e¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/l6n;", "", "", "paintHex", "Lcom/heytap/health/watchface/business/creation/category/template/preview/color/TextColorTab;", "tab", "", "showPicker", "showAuto", "showReversed", "selectedOptionId", "<init>", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/color/TextColorTab;ZZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/color/TextColorTab;", "e", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/color/TextColorTab;", "c", "Z", "getShowPicker", "()Z", "d", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.l6n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TextColorDecision {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String paintHex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextColorTab tab;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showPicker;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showAuto;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showReversed;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String selectedOptionId;

    public TextColorDecision(@Nullable String str, @NotNull TextColorTab tab, boolean z, boolean z2, boolean z3, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.paintHex = str;
        this.tab = tab;
        this.showPicker = z;
        this.showAuto = z2;
        this.showReversed = z3;
        this.selectedOptionId = str2;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getPaintHex() {
        return this.paintHex;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getSelectedOptionId() {
        return this.selectedOptionId;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowAuto() {
        return this.showAuto;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShowReversed() {
        return this.showReversed;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TextColorTab getTab() {
        return this.tab;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextColorDecision)) {
            return false;
        }
        TextColorDecision textColorDecision = (TextColorDecision) other;
        return Intrinsics.areEqual(this.paintHex, textColorDecision.paintHex) && this.tab == textColorDecision.tab && this.showPicker == textColorDecision.showPicker && this.showAuto == textColorDecision.showAuto && this.showReversed == textColorDecision.showReversed && Intrinsics.areEqual(this.selectedOptionId, textColorDecision.selectedOptionId);
    }

    public int hashCode() {
        String str = this.paintHex;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.tab.hashCode()) * 31) + Boolean.hashCode(this.showPicker)) * 31) + Boolean.hashCode(this.showAuto)) * 31) + Boolean.hashCode(this.showReversed)) * 31;
        String str2 = this.selectedOptionId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextColorDecision(paintHex=" + this.paintHex + ", tab=" + this.tab + ", showPicker=" + this.showPicker + ", showAuto=" + this.showAuto + ", showReversed=" + this.showReversed + ", selectedOptionId=" + this.selectedOptionId + ")";
    }
}
