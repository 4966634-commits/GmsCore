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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;", "", "enabled", "", "rect", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "canvas", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;", "slots", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutSlots;", "<init>", "(ZLcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutSlots;)V", "getEnabled", "()Z", "getRect", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "getCanvas", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;", "getSlots", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutSlots;", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PictureLayoutOption {
    public static final int $stable = 0;

    @SerializedName("canvas")
    @Nullable
    private final PictureLayoutCanvas canvas;

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName("rect")
    @Nullable
    private final TemplateRect rect;

    @SerializedName("slots")
    @NotNull
    private final PictureLayoutSlots slots;

    public PictureLayoutOption() {
        this(false, null, null, null, 15, null);
    }

    public static /* synthetic */ PictureLayoutOption copy$default(PictureLayoutOption pictureLayoutOption, boolean z, TemplateRect templateRect, PictureLayoutCanvas pictureLayoutCanvas, PictureLayoutSlots pictureLayoutSlots, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pictureLayoutOption.enabled;
        }
        if ((i & 2) != 0) {
            templateRect = pictureLayoutOption.rect;
        }
        if ((i & 4) != 0) {
            pictureLayoutCanvas = pictureLayoutOption.canvas;
        }
        if ((i & 8) != 0) {
            pictureLayoutSlots = pictureLayoutOption.slots;
        }
        return pictureLayoutOption.copy(z, templateRect, pictureLayoutCanvas, pictureLayoutSlots);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final TemplateRect getRect() {
        return this.rect;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final PictureLayoutCanvas getCanvas() {
        return this.canvas;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final PictureLayoutSlots getSlots() {
        return this.slots;
    }

    @NotNull
    public final PictureLayoutOption copy(boolean enabled, @Nullable TemplateRect rect, @Nullable PictureLayoutCanvas canvas, @NotNull PictureLayoutSlots slots) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        return new PictureLayoutOption(enabled, rect, canvas, slots);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PictureLayoutOption)) {
            return false;
        }
        PictureLayoutOption pictureLayoutOption = (PictureLayoutOption) other;
        return this.enabled == pictureLayoutOption.enabled && Intrinsics.areEqual(this.rect, pictureLayoutOption.rect) && Intrinsics.areEqual(this.canvas, pictureLayoutOption.canvas) && Intrinsics.areEqual(this.slots, pictureLayoutOption.slots);
    }

    @Nullable
    public final PictureLayoutCanvas getCanvas() {
        return this.canvas;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    public final TemplateRect getRect() {
        return this.rect;
    }

    @NotNull
    public final PictureLayoutSlots getSlots() {
        return this.slots;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        TemplateRect templateRect = this.rect;
        int iHashCode2 = (iHashCode + (templateRect == null ? 0 : templateRect.hashCode())) * 31;
        PictureLayoutCanvas pictureLayoutCanvas = this.canvas;
        return ((iHashCode2 + (pictureLayoutCanvas != null ? pictureLayoutCanvas.hashCode() : 0)) * 31) + this.slots.hashCode();
    }

    @NotNull
    public String toString() {
        return "PictureLayoutOption(enabled=" + this.enabled + ", rect=" + this.rect + ", canvas=" + this.canvas + ", slots=" + this.slots + ")";
    }

    public PictureLayoutOption(boolean z, @Nullable TemplateRect templateRect, @Nullable PictureLayoutCanvas pictureLayoutCanvas, @NotNull PictureLayoutSlots slots) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        this.enabled = z;
        this.rect = templateRect;
        this.canvas = pictureLayoutCanvas;
        this.slots = slots;
    }

    public /* synthetic */ PictureLayoutOption(boolean z, TemplateRect templateRect, PictureLayoutCanvas pictureLayoutCanvas, PictureLayoutSlots pictureLayoutSlots, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : templateRect, (i & 4) == 0 ? pictureLayoutCanvas : null, (i & 8) != 0 ? new PictureLayoutSlots(null, null, null, null, null, null, null, null, 255, null) : pictureLayoutSlots);
    }
}
