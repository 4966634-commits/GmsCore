package com.coui.component.responsiveui.layoutgrid;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J>\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010 R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010 R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", "", "", "columnCount", "", "", "columnsWidth", "gutter", "margin", "<init>", "(I[[II[I)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "component1", "component2", "()[[I", "component3", "component4", "()[I", "copy", "(I[[II[I)Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getColumnCount", "setColumnCount", "(I)V", "b", "[[I", "getColumnsWidth", "setColumnsWidth", "([[I)V", "c", "getGutter", "setGutter", "d", "[I", "getMargin", "setMargin", "([I)V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutGridSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutGridSystem.kt\ncom/coui/component/responsiveui/layoutgrid/LayoutGrid\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,219:1\n13579#2,2:220\n*S KotlinDebug\n*F\n+ 1 LayoutGridSystem.kt\ncom/coui/component/responsiveui/layoutgrid/LayoutGrid\n*L\n201#1:220,2\n*E\n"})
/* loaded from: classes9.dex */
final /* data */ class LayoutGrid {

    /* renamed from: a, reason: from kotlin metadata */
    public int columnCount;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[][] columnsWidth;

    /* renamed from: c, reason: from kotlin metadata */
    public int gutter;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public int[] margin;

    public LayoutGrid(int i, @NotNull int[][] columnsWidth, int i2, @NotNull int[] margin) {
        Intrinsics.checkNotNullParameter(columnsWidth, "columnsWidth");
        Intrinsics.checkNotNullParameter(margin, "margin");
        this.columnCount = i;
        this.columnsWidth = columnsWidth;
        this.gutter = i2;
        this.margin = margin;
    }

    public static /* synthetic */ LayoutGrid copy$default(LayoutGrid layoutGrid, int i, int[][] iArr, int i2, int[] iArr2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = layoutGrid.columnCount;
        }
        if ((i3 & 2) != 0) {
            iArr = layoutGrid.columnsWidth;
        }
        if ((i3 & 4) != 0) {
            i2 = layoutGrid.gutter;
        }
        if ((i3 & 8) != 0) {
            iArr2 = layoutGrid.margin;
        }
        return layoutGrid.copy(i, iArr, i2, iArr2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getColumnCount() {
        return this.columnCount;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final int[][] getColumnsWidth() {
        return this.columnsWidth;
    }

    /* renamed from: component3, reason: from getter */
    public final int getGutter() {
        return this.gutter;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final int[] getMargin() {
        return this.margin;
    }

    @NotNull
    public final LayoutGrid copy(int columnCount, @NotNull int[][] columnsWidth, int gutter, @NotNull int[] margin) {
        Intrinsics.checkNotNullParameter(columnsWidth, "columnsWidth");
        Intrinsics.checkNotNullParameter(margin, "margin");
        return new LayoutGrid(columnCount, columnsWidth, gutter, margin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(LayoutGrid.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.coui.component.responsiveui.layoutgrid.LayoutGrid");
        LayoutGrid layoutGrid = (LayoutGrid) other;
        return this.columnCount == layoutGrid.columnCount && ArraysKt.contentDeepEquals(this.columnsWidth, layoutGrid.columnsWidth) && this.gutter == layoutGrid.gutter && Arrays.equals(this.margin, layoutGrid.margin);
    }

    public final int getColumnCount() {
        return this.columnCount;
    }

    @NotNull
    public final int[][] getColumnsWidth() {
        return this.columnsWidth;
    }

    public final int getGutter() {
        return this.gutter;
    }

    @NotNull
    public final int[] getMargin() {
        return this.margin;
    }

    public int hashCode() {
        return (((((this.columnCount * 31) + ArraysKt.contentDeepHashCode(this.columnsWidth)) * 31) + this.gutter) * 31) + Arrays.hashCode(this.margin);
    }

    public final void setColumnCount(int i) {
        this.columnCount = i;
    }

    public final void setColumnsWidth(@NotNull int[][] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.columnsWidth = iArr;
    }

    public final void setGutter(int i) {
        this.gutter = i;
    }

    public final void setMargin(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.margin = iArr;
    }

    @NotNull
    public String toString() {
        StringBuffer value = new StringBuffer("[LayoutGrid] columnCount = " + this.columnCount + Consistents.SPLIT_DOS);
        value.append("gutter = " + this.gutter + Consistents.SPLIT_DOS);
        value.append("margins = " + ArraysKt.asList(this.margin) + Consistents.SPLIT_DOS);
        value.append("columnWidth = [");
        for (int[] iArr : this.columnsWidth) {
            value.append(ArraysKt.asList(iArr).toString());
            value.append(Consistents.SPLIT_DOS);
        }
        Intrinsics.checkNotNullExpressionValue(value, "value");
        value.delete(StringsKt.getLastIndex(value) - 1, StringsKt.getLastIndex(value) + 1);
        value.append("]");
        String string = value.toString();
        Intrinsics.checkNotNullExpressionValue(string, "value.toString()");
        return string;
    }
}
