package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutSlots;", "", "hourTens", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "hourOnes", "colon1", "minuteTens", "minuteOnes", "colon2", "secondTens", "secondOnes", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;)V", "getHourTens", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "getHourOnes", "getColon1", "getMinuteTens", "getMinuteOnes", "getColon2", "getSecondTens", "getSecondOnes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PictureLayoutSlots {
    public static final int $stable = 0;

    @SerializedName(alternate = {"colon"}, value = "colon1")
    @Nullable
    private final TemplateRect colon1;

    @SerializedName("colon2")
    @Nullable
    private final TemplateRect colon2;

    @SerializedName("hourOnes")
    @Nullable
    private final TemplateRect hourOnes;

    @SerializedName("hourTens")
    @Nullable
    private final TemplateRect hourTens;

    @SerializedName("minuteOnes")
    @Nullable
    private final TemplateRect minuteOnes;

    @SerializedName("minuteTens")
    @Nullable
    private final TemplateRect minuteTens;

    @SerializedName("secondOnes")
    @Nullable
    private final TemplateRect secondOnes;

    @SerializedName("secondTens")
    @Nullable
    private final TemplateRect secondTens;

    public PictureLayoutSlots() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ PictureLayoutSlots copy$default(PictureLayoutSlots pictureLayoutSlots, TemplateRect templateRect, TemplateRect templateRect2, TemplateRect templateRect3, TemplateRect templateRect4, TemplateRect templateRect5, TemplateRect templateRect6, TemplateRect templateRect7, TemplateRect templateRect8, int i, Object obj) {
        if ((i & 1) != 0) {
            templateRect = pictureLayoutSlots.hourTens;
        }
        if ((i & 2) != 0) {
            templateRect2 = pictureLayoutSlots.hourOnes;
        }
        if ((i & 4) != 0) {
            templateRect3 = pictureLayoutSlots.colon1;
        }
        if ((i & 8) != 0) {
            templateRect4 = pictureLayoutSlots.minuteTens;
        }
        if ((i & 16) != 0) {
            templateRect5 = pictureLayoutSlots.minuteOnes;
        }
        if ((i & 32) != 0) {
            templateRect6 = pictureLayoutSlots.colon2;
        }
        if ((i & 64) != 0) {
            templateRect7 = pictureLayoutSlots.secondTens;
        }
        if ((i & 128) != 0) {
            templateRect8 = pictureLayoutSlots.secondOnes;
        }
        TemplateRect templateRect9 = templateRect7;
        TemplateRect templateRect10 = templateRect8;
        TemplateRect templateRect11 = templateRect5;
        TemplateRect templateRect12 = templateRect6;
        return pictureLayoutSlots.copy(templateRect, templateRect2, templateRect3, templateRect4, templateRect11, templateRect12, templateRect9, templateRect10);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final TemplateRect getHourTens() {
        return this.hourTens;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final TemplateRect getHourOnes() {
        return this.hourOnes;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final TemplateRect getColon1() {
        return this.colon1;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final TemplateRect getMinuteTens() {
        return this.minuteTens;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final TemplateRect getMinuteOnes() {
        return this.minuteOnes;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final TemplateRect getColon2() {
        return this.colon2;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final TemplateRect getSecondTens() {
        return this.secondTens;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final TemplateRect getSecondOnes() {
        return this.secondOnes;
    }

    @NotNull
    public final PictureLayoutSlots copy(@Nullable TemplateRect hourTens, @Nullable TemplateRect hourOnes, @Nullable TemplateRect colon1, @Nullable TemplateRect minuteTens, @Nullable TemplateRect minuteOnes, @Nullable TemplateRect colon2, @Nullable TemplateRect secondTens, @Nullable TemplateRect secondOnes) {
        return new PictureLayoutSlots(hourTens, hourOnes, colon1, minuteTens, minuteOnes, colon2, secondTens, secondOnes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PictureLayoutSlots)) {
            return false;
        }
        PictureLayoutSlots pictureLayoutSlots = (PictureLayoutSlots) other;
        return Intrinsics.areEqual(this.hourTens, pictureLayoutSlots.hourTens) && Intrinsics.areEqual(this.hourOnes, pictureLayoutSlots.hourOnes) && Intrinsics.areEqual(this.colon1, pictureLayoutSlots.colon1) && Intrinsics.areEqual(this.minuteTens, pictureLayoutSlots.minuteTens) && Intrinsics.areEqual(this.minuteOnes, pictureLayoutSlots.minuteOnes) && Intrinsics.areEqual(this.colon2, pictureLayoutSlots.colon2) && Intrinsics.areEqual(this.secondTens, pictureLayoutSlots.secondTens) && Intrinsics.areEqual(this.secondOnes, pictureLayoutSlots.secondOnes);
    }

    @Nullable
    public final TemplateRect getColon1() {
        return this.colon1;
    }

    @Nullable
    public final TemplateRect getColon2() {
        return this.colon2;
    }

    @Nullable
    public final TemplateRect getHourOnes() {
        return this.hourOnes;
    }

    @Nullable
    public final TemplateRect getHourTens() {
        return this.hourTens;
    }

    @Nullable
    public final TemplateRect getMinuteOnes() {
        return this.minuteOnes;
    }

    @Nullable
    public final TemplateRect getMinuteTens() {
        return this.minuteTens;
    }

    @Nullable
    public final TemplateRect getSecondOnes() {
        return this.secondOnes;
    }

    @Nullable
    public final TemplateRect getSecondTens() {
        return this.secondTens;
    }

    public int hashCode() {
        TemplateRect templateRect = this.hourTens;
        int iHashCode = (templateRect == null ? 0 : templateRect.hashCode()) * 31;
        TemplateRect templateRect2 = this.hourOnes;
        int iHashCode2 = (iHashCode + (templateRect2 == null ? 0 : templateRect2.hashCode())) * 31;
        TemplateRect templateRect3 = this.colon1;
        int iHashCode3 = (iHashCode2 + (templateRect3 == null ? 0 : templateRect3.hashCode())) * 31;
        TemplateRect templateRect4 = this.minuteTens;
        int iHashCode4 = (iHashCode3 + (templateRect4 == null ? 0 : templateRect4.hashCode())) * 31;
        TemplateRect templateRect5 = this.minuteOnes;
        int iHashCode5 = (iHashCode4 + (templateRect5 == null ? 0 : templateRect5.hashCode())) * 31;
        TemplateRect templateRect6 = this.colon2;
        int iHashCode6 = (iHashCode5 + (templateRect6 == null ? 0 : templateRect6.hashCode())) * 31;
        TemplateRect templateRect7 = this.secondTens;
        int iHashCode7 = (iHashCode6 + (templateRect7 == null ? 0 : templateRect7.hashCode())) * 31;
        TemplateRect templateRect8 = this.secondOnes;
        return iHashCode7 + (templateRect8 != null ? templateRect8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PictureLayoutSlots(hourTens=" + this.hourTens + ", hourOnes=" + this.hourOnes + ", colon1=" + this.colon1 + ", minuteTens=" + this.minuteTens + ", minuteOnes=" + this.minuteOnes + ", colon2=" + this.colon2 + ", secondTens=" + this.secondTens + ", secondOnes=" + this.secondOnes + ")";
    }

    public PictureLayoutSlots(@Nullable TemplateRect templateRect, @Nullable TemplateRect templateRect2, @Nullable TemplateRect templateRect3, @Nullable TemplateRect templateRect4, @Nullable TemplateRect templateRect5, @Nullable TemplateRect templateRect6, @Nullable TemplateRect templateRect7, @Nullable TemplateRect templateRect8) {
        this.hourTens = templateRect;
        this.hourOnes = templateRect2;
        this.colon1 = templateRect3;
        this.minuteTens = templateRect4;
        this.minuteOnes = templateRect5;
        this.colon2 = templateRect6;
        this.secondTens = templateRect7;
        this.secondOnes = templateRect8;
    }

    public /* synthetic */ PictureLayoutSlots(TemplateRect templateRect, TemplateRect templateRect2, TemplateRect templateRect3, TemplateRect templateRect4, TemplateRect templateRect5, TemplateRect templateRect6, TemplateRect templateRect7, TemplateRect templateRect8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : templateRect, (i & 2) != 0 ? null : templateRect2, (i & 4) != 0 ? null : templateRect3, (i & 8) != 0 ? null : templateRect4, (i & 16) != 0 ? null : templateRect5, (i & 32) != 0 ? null : templateRect6, (i & 64) != 0 ? null : templateRect7, (i & 128) != 0 ? null : templateRect8);
    }
}
