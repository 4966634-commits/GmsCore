package com.coui.component.responsiveui.layoutgrid;

import android.content.Context;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.unit.DpKt;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.heytap.sporthealth.blib.Consistents;
import com.support.responsiveui.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 >2\u00020\u0001:\u0001>B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\tJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J'\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010*R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00103\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/LayoutGridSystem;", "Lcom/coui/component/responsiveui/layoutgrid/ILayoutGrid;", "Landroid/content/Context;", "context", "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "windowSizeClass", "", "windowWidth", "<init>", "(Landroid/content/Context;Lcom/coui/component/responsiveui/window/WindowSizeClass;I)V", "layoutGridWindowWidth", "()I", "columnCount", "", "columnWidth", "()[I", "", "allColumnWidth", "()[[I", "allMargin", "margin", "gutter", "fromColumnIndex", "toColumnIndex", "width", "(II)I", "Lcom/coui/component/responsiveui/layoutgrid/MarginType;", "marginType", "chooseMargin", "(Lcom/coui/component/responsiveui/layoutgrid/MarginType;)Lcom/coui/component/responsiveui/layoutgrid/ILayoutGrid;", "", "rebuild", "", "toString", "()Ljava/lang/String;", "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "windowTotalSizeClass", "Lcom/coui/component/responsiveui/layoutgrid/IColumnsWidthCalculator;", "calculator", "Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;Lcom/coui/component/responsiveui/layoutgrid/IColumnsWidthCalculator;)Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", "[I", "marginPixel", "b", "I", "gutterPixel", "c", "layoutGridWidthPixel", "d", "Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", "layoutGrid", "e", "Lcom/coui/component/responsiveui/layoutgrid/MarginType;", "selectedMargin", "f", "Lcom/coui/component/responsiveui/layoutgrid/IColumnsWidthCalculator;", "columnsWidthCalculator", "", "g", "Z", "layoutGridCalculateWithDp", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutGridSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutGridSystem.kt\ncom/coui/component/responsiveui/layoutgrid/LayoutGridSystem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,219:1\n1#2:220\n13579#3,2:221\n13579#3,2:223\n13579#3,2:225\n*S KotlinDebug\n*F\n+ 1 LayoutGridSystem.kt\ncom/coui/component/responsiveui/layoutgrid/LayoutGridSystem\n*L\n87#1:221,2\n132#1:223,2\n138#1:225,2\n*E\n"})
/* loaded from: classes9.dex */
public final class LayoutGridSystem implements ILayoutGrid {
    public static final boolean h;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final int[] marginPixel;

    /* renamed from: b, reason: from kotlin metadata */
    public int gutterPixel;

    /* renamed from: c, reason: from kotlin metadata */
    public int layoutGridWidthPixel;

    /* renamed from: d, reason: from kotlin metadata */
    public LayoutGrid layoutGrid;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public MarginType selectedMargin;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public IColumnsWidthCalculator columnsWidthCalculator;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean layoutGridCalculateWithDp;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        h = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("LayoutGridSystem", 3);
    }

    public LayoutGridSystem(@NotNull Context context, @NotNull WindowSizeClass windowSizeClass, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        this.marginPixel = new int[MarginType.values().length];
        this.selectedMargin = MarginType.MARGIN_LARGE;
        this.columnsWidthCalculator = new AccumulationCalculator();
        rebuild(context, windowSizeClass, i);
    }

    public final LayoutGrid a(Context context, WindowTotalSizeClass windowTotalSizeClass, IColumnsWidthCalculator calculator) {
        int i = Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.Compact) ? 4 : Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.MediumLandScape) ? true : Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.MediumPortrait) ? true : Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.MediumSquare) ? true : Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.ExpandedLandPortrait) ? true : Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.ExpandedPortrait) ? 8 : 12;
        MarginType[] marginTypeArrValues = MarginType.values();
        int length = marginTypeArrValues.length;
        int[][] iArr = new int[length][];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = new int[i];
        }
        if (this.layoutGridCalculateWithDp) {
            Dp dpPixel2Dp = DpKt.pixel2Dp(this.layoutGridWidthPixel, context);
            int length2 = marginTypeArrValues.length;
            Dp[] dpArr = new Dp[length2];
            for (int i3 = 0; i3 < length2; i3++) {
                dpArr[i3] = DpKt.pixel2Dp(this.marginPixel[i3], context);
            }
            Dp dpPixel2Dp2 = DpKt.pixel2Dp(this.gutterPixel, context);
            Dp[][] dpArr2 = new Dp[length2][];
            for (int i4 = 0; i4 < length2; i4++) {
                dpArr2[i4] = calculator.calculate(dpPixel2Dp, dpArr[i4], dpPixel2Dp2, i);
            }
            for (MarginType marginType : marginTypeArrValues) {
                for (int i5 = 0; i5 < i; i5++) {
                    iArr[marginType.ordinal()][i5] = (int) dpArr2[marginType.ordinal()][i5].toPixel(context);
                }
            }
        } else {
            for (MarginType marginType2 : marginTypeArrValues) {
                iArr[marginType2.ordinal()] = calculator.calculate(this.layoutGridWidthPixel, this.marginPixel[marginType2.ordinal()], this.gutterPixel, i);
            }
        }
        LayoutGrid layoutGrid = new LayoutGrid(i, iArr, this.gutterPixel, this.marginPixel);
        if (h) {
            Log.d("LayoutGridSystem", "[calculateLayoutGrid] widthSizeClass: " + windowTotalSizeClass + ", layoutGridWindowWidth: " + this.layoutGridWidthPixel + Consistents.SPLIT_DOS + layoutGrid);
        }
        return layoutGrid;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    @NotNull
    public int[][] allColumnWidth() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getColumnsWidth();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    @NotNull
    public int[] allMargin() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getMargin();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    @NotNull
    public ILayoutGrid chooseMargin(@NotNull MarginType marginType) {
        Intrinsics.checkNotNullParameter(marginType, "marginType");
        this.selectedMargin = marginType;
        return this;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int columnCount() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getColumnCount();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    @NotNull
    public int[] columnWidth() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getColumnsWidth()[this.selectedMargin.ordinal()];
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int gutter() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getGutter();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    /* renamed from: layoutGridWindowWidth, reason: from getter */
    public int getLayoutGridWidthPixel() {
        return this.layoutGridWidthPixel;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int margin() {
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getMargin()[this.selectedMargin.ordinal()];
    }

    public final void rebuild(@NotNull Context context, @NotNull WindowSizeClass windowSizeClass, int windowWidth) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        for (MarginType marginType : MarginType.values()) {
            int[] iArr = this.marginPixel;
            int iOrdinal = marginType.ordinal();
            WindowTotalSizeClass windowTotalSizeClass = windowSizeClass.getWindowTotalSizeClass();
            iArr[iOrdinal] = Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.Compact) ? context.getResources().getDimensionPixelSize(marginType.getResId()[0]) : Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.Expanded) ? context.getResources().getDimensionPixelSize(marginType.getResId()[2]) : context.getResources().getDimensionPixelSize(marginType.getResId()[1]);
        }
        this.gutterPixel = Intrinsics.areEqual(windowSizeClass.getWindowTotalSizeClass(), WindowTotalSizeClass.Expanded) ? context.getResources().getDimensionPixelSize(R$dimen.layout_grid_gutter_expanded) : context.getResources().getDimensionPixelSize(R$dimen.layout_grid_gutter);
        this.layoutGridWidthPixel = windowWidth;
        this.layoutGrid = a(context, windowSizeClass.getWindowTotalSizeClass(), this.columnsWidthCalculator);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("layout-grid width = ");
        sb.append(this.layoutGridWidthPixel);
        sb.append(", current margin = ");
        sb.append(margin());
        sb.append(", all margin = ");
        sb.append(allMargin());
        sb.append(Consistents.SPLIT_DOS);
        LayoutGrid layoutGrid = this.layoutGrid;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        sb.append(layoutGrid);
        return sb.toString();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int width(int fromColumnIndex, int toColumnIndex) {
        int iCoerceAtMost = RangesKt.coerceAtMost(fromColumnIndex, toColumnIndex);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(fromColumnIndex, toColumnIndex);
        if (iCoerceAtMost < 0) {
            throw new IllegalArgumentException("column index must not be negative");
        }
        LayoutGrid layoutGrid = this.layoutGrid;
        LayoutGrid layoutGrid2 = null;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        if (iCoerceAtLeast >= layoutGrid.getColumnCount()) {
            StringBuilder sb = new StringBuilder();
            sb.append("column index must be less than ");
            LayoutGrid layoutGrid3 = this.layoutGrid;
            if (layoutGrid3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            } else {
                layoutGrid2 = layoutGrid3;
            }
            sb.append(layoutGrid2.getColumnCount());
            throw new IllegalArgumentException(sb.toString());
        }
        int i = iCoerceAtLeast - iCoerceAtMost;
        LayoutGrid layoutGrid4 = this.layoutGrid;
        if (layoutGrid4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid4 = null;
        }
        int gutter = i * layoutGrid4.getGutter();
        if (iCoerceAtMost <= iCoerceAtLeast) {
            while (true) {
                LayoutGrid layoutGrid5 = this.layoutGrid;
                if (layoutGrid5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
                    layoutGrid5 = null;
                }
                gutter += layoutGrid5.getColumnsWidth()[this.selectedMargin.ordinal()][iCoerceAtMost];
                if (iCoerceAtMost == iCoerceAtLeast) {
                    break;
                }
                iCoerceAtMost++;
            }
        }
        return gutter;
    }
}
