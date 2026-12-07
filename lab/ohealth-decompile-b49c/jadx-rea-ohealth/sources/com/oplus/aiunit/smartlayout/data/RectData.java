package com.oplus.aiunit.smartlayout.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class RectData {
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    public RectData() {
        this(0, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ RectData copy$default(RectData rectData, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = rectData.left;
        }
        if ((i5 & 2) != 0) {
            i2 = rectData.top;
        }
        if ((i5 & 4) != 0) {
            i3 = rectData.right;
        }
        if ((i5 & 8) != 0) {
            i4 = rectData.bottom;
        }
        return rectData.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.left;
    }

    public final int component2() {
        return this.top;
    }

    public final int component3() {
        return this.right;
    }

    public final int component4() {
        return this.bottom;
    }

    @NotNull
    public final RectData copy(int i, int i2, int i3, int i4) {
        return new RectData(i, i2, i3, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RectData)) {
            return false;
        }
        RectData rectData = (RectData) obj;
        return this.left == rectData.left && this.top == rectData.top && this.right == rectData.right && this.bottom == rectData.bottom;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }

    public int hashCode() {
        return Integer.hashCode(this.bottom) + ((Integer.hashCode(this.right) + ((Integer.hashCode(this.top) + (Integer.hashCode(this.left) * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "RectData(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
    }

    public RectData(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
    }

    public /* synthetic */ RectData(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }
}
