package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0010\u001a\u00020\u0011*\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u001c\u0010\u001b\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J&\u0010\u001d\u001a\u00020\u001e*\u00020\u001f2\u0006\u0010\u0018\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001c\u0010$\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u001c\u0010%\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J \u0010&\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J \u0010*\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010)J \u0010,\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010)J \u0010.\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u0010)R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "aspectRatio", "", "matchHeightConstraintsFirst", "", "(FZ)V", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "getMatchHeightConstraintsFirst", "()Z", "setMatchHeightConstraintsFirst", "(Z)V", "findSize", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/Constraints;", "findSize-ToXhtMw", "(J)J", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "tryMaxHeight", "enforceConstraints", "tryMaxHeight-JN-0ABg", "(JZ)J", "tryMaxWidth", "tryMaxWidth-JN-0ABg", "tryMinHeight", "tryMinHeight-JN-0ABg", "tryMinWidth", "tryMinWidth-JN-0ABg", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
/* loaded from: classes.dex */
final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    private float aspectRatio;
    private boolean matchHeightConstraintsFirst;

    public AspectRatioNode(float f, boolean z) {
        this.aspectRatio = f;
        this.matchHeightConstraintsFirst = z;
    }

    /* renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m480findSizeToXhtMw(long j) {
        if (this.matchHeightConstraintsFirst) {
            long jM482tryMaxHeightJN0ABg$default = m482tryMaxHeightJN0ABg$default(this, j, false, 1, null);
            IntSize.Companion companion = IntSize.INSTANCE;
            if (!IntSize.m4538equalsimpl0(jM482tryMaxHeightJN0ABg$default, companion.m4545getZeroYbymL2g())) {
                return jM482tryMaxHeightJN0ABg$default;
            }
            long jM484tryMaxWidthJN0ABg$default = m484tryMaxWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m4538equalsimpl0(jM484tryMaxWidthJN0ABg$default, companion.m4545getZeroYbymL2g())) {
                return jM484tryMaxWidthJN0ABg$default;
            }
            long jM486tryMinHeightJN0ABg$default = m486tryMinHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m4538equalsimpl0(jM486tryMinHeightJN0ABg$default, companion.m4545getZeroYbymL2g())) {
                return jM486tryMinHeightJN0ABg$default;
            }
            long jM488tryMinWidthJN0ABg$default = m488tryMinWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m4538equalsimpl0(jM488tryMinWidthJN0ABg$default, companion.m4545getZeroYbymL2g())) {
                return jM488tryMinWidthJN0ABg$default;
            }
            long jM481tryMaxHeightJN0ABg = m481tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m4538equalsimpl0(jM481tryMaxHeightJN0ABg, companion.m4545getZeroYbymL2g())) {
                return jM481tryMaxHeightJN0ABg;
            }
            long jM483tryMaxWidthJN0ABg = m483tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m4538equalsimpl0(jM483tryMaxWidthJN0ABg, companion.m4545getZeroYbymL2g())) {
                return jM483tryMaxWidthJN0ABg;
            }
            long jM485tryMinHeightJN0ABg = m485tryMinHeightJN0ABg(j, false);
            if (!IntSize.m4538equalsimpl0(jM485tryMinHeightJN0ABg, companion.m4545getZeroYbymL2g())) {
                return jM485tryMinHeightJN0ABg;
            }
            long jM487tryMinWidthJN0ABg = m487tryMinWidthJN0ABg(j, false);
            if (!IntSize.m4538equalsimpl0(jM487tryMinWidthJN0ABg, companion.m4545getZeroYbymL2g())) {
                return jM487tryMinWidthJN0ABg;
            }
        } else {
            long jM484tryMaxWidthJN0ABg$default2 = m484tryMaxWidthJN0ABg$default(this, j, false, 1, null);
            IntSize.Companion companion2 = IntSize.INSTANCE;
            if (!IntSize.m4538equalsimpl0(jM484tryMaxWidthJN0ABg$default2, companion2.m4545getZeroYbymL2g())) {
                return jM484tryMaxWidthJN0ABg$default2;
            }
            long jM482tryMaxHeightJN0ABg$default2 = m482tryMaxHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m4538equalsimpl0(jM482tryMaxHeightJN0ABg$default2, companion2.m4545getZeroYbymL2g())) {
                return jM482tryMaxHeightJN0ABg$default2;
            }
            long jM488tryMinWidthJN0ABg$default2 = m488tryMinWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m4538equalsimpl0(jM488tryMinWidthJN0ABg$default2, companion2.m4545getZeroYbymL2g())) {
                return jM488tryMinWidthJN0ABg$default2;
            }
            long jM486tryMinHeightJN0ABg$default2 = m486tryMinHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m4538equalsimpl0(jM486tryMinHeightJN0ABg$default2, companion2.m4545getZeroYbymL2g())) {
                return jM486tryMinHeightJN0ABg$default2;
            }
            long jM483tryMaxWidthJN0ABg2 = m483tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m4538equalsimpl0(jM483tryMaxWidthJN0ABg2, companion2.m4545getZeroYbymL2g())) {
                return jM483tryMaxWidthJN0ABg2;
            }
            long jM481tryMaxHeightJN0ABg2 = m481tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m4538equalsimpl0(jM481tryMaxHeightJN0ABg2, companion2.m4545getZeroYbymL2g())) {
                return jM481tryMaxHeightJN0ABg2;
            }
            long jM487tryMinWidthJN0ABg2 = m487tryMinWidthJN0ABg(j, false);
            if (!IntSize.m4538equalsimpl0(jM487tryMinWidthJN0ABg2, companion2.m4545getZeroYbymL2g())) {
                return jM487tryMinWidthJN0ABg2;
            }
            long jM485tryMinHeightJN0ABg2 = m485tryMinHeightJN0ABg(j, false);
            if (!IntSize.m4538equalsimpl0(jM485tryMinHeightJN0ABg2, companion2.m4545getZeroYbymL2g())) {
                return jM485tryMinHeightJN0ABg2;
            }
        }
        return IntSize.INSTANCE.m4545getZeroYbymL2g();
    }

    /* renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m481tryMaxHeightJN0ABg(long j, boolean z) {
        int iRoundToInt;
        int iM4325getMaxHeightimpl = Constraints.m4325getMaxHeightimpl(j);
        if (iM4325getMaxHeightimpl != Integer.MAX_VALUE && (iRoundToInt = MathKt.roundToInt(iM4325getMaxHeightimpl * this.aspectRatio)) > 0) {
            long jIntSize = IntSizeKt.IntSize(iRoundToInt, iM4325getMaxHeightimpl);
            if (!z || ConstraintsKt.m4341isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.INSTANCE.m4545getZeroYbymL2g();
    }

    /* renamed from: tryMaxHeight-JN-0ABg$default, reason: not valid java name */
    public static /* synthetic */ long m482tryMaxHeightJN0ABg$default(AspectRatioNode aspectRatioNode, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m481tryMaxHeightJN0ABg(j, z);
    }

    /* renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m483tryMaxWidthJN0ABg(long j, boolean z) {
        int iRoundToInt;
        int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j);
        if (iM4326getMaxWidthimpl != Integer.MAX_VALUE && (iRoundToInt = MathKt.roundToInt(iM4326getMaxWidthimpl / this.aspectRatio)) > 0) {
            long jIntSize = IntSizeKt.IntSize(iM4326getMaxWidthimpl, iRoundToInt);
            if (!z || ConstraintsKt.m4341isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.INSTANCE.m4545getZeroYbymL2g();
    }

    /* renamed from: tryMaxWidth-JN-0ABg$default, reason: not valid java name */
    public static /* synthetic */ long m484tryMaxWidthJN0ABg$default(AspectRatioNode aspectRatioNode, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m483tryMaxWidthJN0ABg(j, z);
    }

    /* renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m485tryMinHeightJN0ABg(long j, boolean z) {
        int iM4327getMinHeightimpl = Constraints.m4327getMinHeightimpl(j);
        int iRoundToInt = MathKt.roundToInt(iM4327getMinHeightimpl * this.aspectRatio);
        if (iRoundToInt > 0) {
            long jIntSize = IntSizeKt.IntSize(iRoundToInt, iM4327getMinHeightimpl);
            if (!z || ConstraintsKt.m4341isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.INSTANCE.m4545getZeroYbymL2g();
    }

    /* renamed from: tryMinHeight-JN-0ABg$default, reason: not valid java name */
    public static /* synthetic */ long m486tryMinHeightJN0ABg$default(AspectRatioNode aspectRatioNode, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m485tryMinHeightJN0ABg(j, z);
    }

    /* renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m487tryMinWidthJN0ABg(long j, boolean z) {
        int iM4328getMinWidthimpl = Constraints.m4328getMinWidthimpl(j);
        int iRoundToInt = MathKt.roundToInt(iM4328getMinWidthimpl / this.aspectRatio);
        if (iRoundToInt > 0) {
            long jIntSize = IntSizeKt.IntSize(iM4328getMinWidthimpl, iRoundToInt);
            if (!z || ConstraintsKt.m4341isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.INSTANCE.m4545getZeroYbymL2g();
    }

    /* renamed from: tryMinWidth-JN-0ABg$default, reason: not valid java name */
    public static /* synthetic */ long m488tryMinWidthJN0ABg$default(AspectRatioNode aspectRatioNode, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m487tryMinWidthJN0ABg(j, z);
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.matchHeightConstraintsFirst;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? MathKt.roundToInt(i / this.aspectRatio) : intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? MathKt.roundToInt(i * this.aspectRatio) : intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    @NotNull
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo83measure3p2s80s(@NotNull MeasureScope measureScope, @NotNull Measurable measurable, long j) {
        long jM480findSizeToXhtMw = m480findSizeToXhtMw(j);
        if (!IntSize.m4538equalsimpl0(jM480findSizeToXhtMw, IntSize.INSTANCE.m4545getZeroYbymL2g())) {
            j = Constraints.INSTANCE.m4334fixedJhjzzOo(IntSize.m4540getWidthimpl(jM480findSizeToXhtMw), IntSize.m4539getHeightimpl(jM480findSizeToXhtMw));
        }
        final Placeable placeableMo3323measureBRTryo0 = measurable.mo3323measureBRTryo0(j);
        return MeasureScope.layout$default(measureScope, placeableMo3323measureBRTryo0.getWidth(), placeableMo3323measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AspectRatioNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3323measureBRTryo0, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? MathKt.roundToInt(i / this.aspectRatio) : intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? MathKt.roundToInt(i * this.aspectRatio) : intrinsicMeasurable.minIntrinsicWidth(i);
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setMatchHeightConstraintsFirst(boolean z) {
        this.matchHeightConstraintsFirst = z;
    }
}
