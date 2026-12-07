package com.heytap.sports.recommend.ui;

import androidx.annotation.Keep;
import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/heytap/sports/recommend/ui/SelectItemDetail;", "", "index", "", "contentResId", "selected", "", "orderIndex", "<init>", "(IIZI)V", "getIndex", "()I", "getContentResId", "getSelected", "()Z", "setSelected", "(Z)V", "getOrderIndex", "setOrderIndex", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class SelectItemDetail {
    public static final int $stable = 8;
    private final int contentResId;
    private final int index;
    private int orderIndex;
    private boolean selected;

    public SelectItemDetail(int i, @StringRes int i2, boolean z, int i3) {
        this.index = i;
        this.contentResId = i2;
        this.selected = z;
        this.orderIndex = i3;
    }

    public static /* synthetic */ SelectItemDetail copy$default(SelectItemDetail selectItemDetail, int i, int i2, boolean z, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = selectItemDetail.index;
        }
        if ((i4 & 2) != 0) {
            i2 = selectItemDetail.contentResId;
        }
        if ((i4 & 4) != 0) {
            z = selectItemDetail.selected;
        }
        if ((i4 & 8) != 0) {
            i3 = selectItemDetail.orderIndex;
        }
        return selectItemDetail.copy(i, i2, z, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* renamed from: component2, reason: from getter */
    public final int getContentResId() {
        return this.contentResId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* renamed from: component4, reason: from getter */
    public final int getOrderIndex() {
        return this.orderIndex;
    }

    @NotNull
    public final SelectItemDetail copy(int index, @StringRes int contentResId, boolean selected, int orderIndex) {
        return new SelectItemDetail(index, contentResId, selected, orderIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectItemDetail)) {
            return false;
        }
        SelectItemDetail selectItemDetail = (SelectItemDetail) other;
        return this.index == selectItemDetail.index && this.contentResId == selectItemDetail.contentResId && this.selected == selectItemDetail.selected && this.orderIndex == selectItemDetail.orderIndex;
    }

    public final int getContentResId() {
        return this.contentResId;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getOrderIndex() {
        return this.orderIndex;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.index) * 31) + Integer.hashCode(this.contentResId)) * 31) + Boolean.hashCode(this.selected)) * 31) + Integer.hashCode(this.orderIndex);
    }

    public final void setOrderIndex(int i) {
        this.orderIndex = i;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    @NotNull
    public String toString() {
        return "SelectItemDetail(index=" + this.index + ", contentResId=" + this.contentResId + ", selected=" + this.selected + ", orderIndex=" + this.orderIndex + ")";
    }

    public /* synthetic */ SelectItemDetail(int i, int i2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, i2, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? 0 : i3);
    }
}
