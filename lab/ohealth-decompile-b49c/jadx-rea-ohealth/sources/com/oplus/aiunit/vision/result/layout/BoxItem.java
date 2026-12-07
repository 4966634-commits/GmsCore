package com.oplus.aiunit.vision.result.layout;

import android.graphics.RectF;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J_\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007HÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/result/layout/BoxItem;", "", "labelId", "", "rect", "Landroid/graphics/RectF;", "area", "", "filterIf", "", "subBoxIds", "", "score", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "width", "(ILandroid/graphics/RectF;DZLjava/util/List;DDD)V", "getArea", "()D", "getFilterIf", "()Z", "getHeight", "getLabelId", "()I", "getRect", "()Landroid/graphics/RectF;", "getScore", "getSubBoxIds", "()Ljava/util/List;", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class BoxItem {
    public final int a;

    @NotNull
    public final RectF b;
    public final double c;
    public final boolean d;

    @NotNull
    public final List<Integer> e;
    public final double f;
    public final double g;
    public final double h;

    public BoxItem(int i, @NotNull RectF rect, double d, boolean z, @NotNull List<Integer> subBoxIds, double d2, double d3, double d4) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(subBoxIds, "subBoxIds");
        this.a = i;
        this.b = rect;
        this.c = d;
        this.d = z;
        this.e = subBoxIds;
        this.f = d2;
        this.g = d3;
        this.h = d4;
    }

    public static /* synthetic */ BoxItem copy$default(BoxItem boxItem, int i, RectF rectF, double d, boolean z, List list, double d2, double d3, double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = boxItem.a;
        }
        if ((i2 & 2) != 0) {
            rectF = boxItem.b;
        }
        if ((i2 & 4) != 0) {
            d = boxItem.c;
        }
        if ((i2 & 8) != 0) {
            z = boxItem.d;
        }
        if ((i2 & 16) != 0) {
            list = boxItem.e;
        }
        if ((i2 & 32) != 0) {
            d2 = boxItem.f;
        }
        if ((i2 & 64) != 0) {
            d3 = boxItem.g;
        }
        if ((i2 & 128) != 0) {
            d4 = boxItem.h;
        }
        double d5 = d4;
        double d6 = d3;
        double d7 = d;
        return boxItem.copy(i, rectF, d7, z, list, d2, d6, d5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getA() {
        return this.a;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final RectF getB() {
        return this.b;
    }

    /* renamed from: component3, reason: from getter */
    public final double getC() {
        return this.c;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    @NotNull
    public final List<Integer> component5() {
        return this.e;
    }

    /* renamed from: component6, reason: from getter */
    public final double getF() {
        return this.f;
    }

    /* renamed from: component7, reason: from getter */
    public final double getG() {
        return this.g;
    }

    /* renamed from: component8, reason: from getter */
    public final double getH() {
        return this.h;
    }

    @NotNull
    public final BoxItem copy(int labelId, @NotNull RectF rect, double area, boolean filterIf, @NotNull List<Integer> subBoxIds, double score, double height, double width) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(subBoxIds, "subBoxIds");
        return new BoxItem(labelId, rect, area, filterIf, subBoxIds, score, height, width);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxItem)) {
            return false;
        }
        BoxItem boxItem = (BoxItem) other;
        return this.a == boxItem.a && Intrinsics.areEqual(this.b, boxItem.b) && Double.compare(this.c, boxItem.c) == 0 && this.d == boxItem.d && Intrinsics.areEqual(this.e, boxItem.e) && Double.compare(this.f, boxItem.f) == 0 && Double.compare(this.g, boxItem.g) == 0 && Double.compare(this.h, boxItem.h) == 0;
    }

    public final double getArea() {
        return this.c;
    }

    public final boolean getFilterIf() {
        return this.d;
    }

    public final double getHeight() {
        return this.g;
    }

    public final int getLabelId() {
        return this.a;
    }

    @NotNull
    public final RectF getRect() {
        return this.b;
    }

    public final double getScore() {
        return this.f;
    }

    @NotNull
    public final List<Integer> getSubBoxIds() {
        return this.e;
    }

    public final double getWidth() {
        return this.h;
    }

    public int hashCode() {
        return Double.hashCode(this.h) + ((Double.hashCode(this.g) + ((Double.hashCode(this.f) + ((this.e.hashCode() + ((Boolean.hashCode(this.d) + ((Double.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "BoxItem(labelId=" + this.a + ", rect=" + this.b + ", area=" + this.c + ", filterIf=" + this.d + ", subBoxIds=" + this.e + ", score=" + this.f + ", height=" + this.g + ", width=" + this.h + ')';
    }
}
