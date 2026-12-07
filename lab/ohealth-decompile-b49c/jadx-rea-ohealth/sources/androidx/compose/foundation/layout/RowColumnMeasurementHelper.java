package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import com.heytap.databaseengine.model.UserInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\u0002\u0010\u0014J2\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010&2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020+H\u0002J(\u00102\u001a\u0002032\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u0002032\u0006\u00102\u001a\u0002032\u0006\u00106\u001a\u000207H\u0002J0\u00108\u001a\u0002092\u0006\u00106\u001a\u0002072\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020+2\u0006\u0010=\u001a\u00020+ø\u0001\u0000¢\u0006\u0004\b>\u0010?J&\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u0002092\u0006\u0010E\u001a\u00020+2\u0006\u0010/\u001a\u000200J\n\u0010\n\u001a\u00020+*\u00020\u0013J\n\u0010F\u001a\u00020+*\u00020\u0013R\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001b\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0018\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnMeasurementHelper;", "", "orientation", "Landroidx/compose/foundation/layout/LayoutOrientation;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "arrangementSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSize", "Landroidx/compose/foundation/layout/SizeMode;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "(Landroidx/compose/foundation/layout/LayoutOrientation;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/SizeMode;Landroidx/compose/foundation/layout/CrossAxisAlignment;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getArrangementSpacing-D9Ej5fM", "()F", UserInfo.SEX_FEMALE, "getCrossAxisAlignment", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCrossAxisSize", "()Landroidx/compose/foundation/layout/SizeMode;", "getHorizontalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getMeasurables", "()Ljava/util/List;", "getOrientation", "()Landroidx/compose/foundation/layout/LayoutOrientation;", "getPlaceables", "()[Landroidx/compose/ui/layout/Placeable;", "[Landroidx/compose/ui/layout/Placeable;", "rowColumnParentData", "Landroidx/compose/foundation/layout/RowColumnParentData;", "[Landroidx/compose/foundation/layout/RowColumnParentData;", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getCrossAxisPosition", "", "placeable", "parentData", "crossAxisLayoutSize", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "beforeCrossAxisAlignmentLine", "mainAxisPositions", "", "mainAxisLayoutSize", "childrenMainAxisSize", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "measureWithoutPlacing", "Landroidx/compose/foundation/layout/RowColumnMeasureHelperResult;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "startIndex", "endIndex", "measureWithoutPlacing-_EkL_-Y", "(Landroidx/compose/ui/layout/MeasureScope;JII)Landroidx/compose/foundation/layout/RowColumnMeasureHelperResult;", "placeHelper", "", "placeableScope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "measureResult", "crossAxisOffset", "mainAxisSize", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRowColumnMeasurementHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnMeasurementHelper.kt\nandroidx/compose/foundation/layout/RowColumnMeasurementHelper\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,343:1\n322#2:344\n322#2:345\n322#2:346\n321#2:347\n324#2:349\n322#2:350\n321#2:351\n324#2:352\n324#2:353\n323#2:354\n1#3:348\n*S KotlinDebug\n*F\n+ 1 RowColumnMeasurementHelper.kt\nandroidx/compose/foundation/layout/RowColumnMeasurementHelper\n*L\n111#1:344\n143#1:345\n144#1:346\n146#1:347\n181#1:349\n191#1:350\n230#1:351\n232#1:352\n235#1:353\n240#1:354\n*E\n"})
/* loaded from: classes.dex */
public final class RowColumnMeasurementHelper {
    public static final int $stable = 8;
    private final float arrangementSpacing;

    @NotNull
    private final CrossAxisAlignment crossAxisAlignment;

    @NotNull
    private final SizeMode crossAxisSize;

    @Nullable
    private final Arrangement.Horizontal horizontalArrangement;

    @NotNull
    private final List<Measurable> measurables;

    @NotNull
    private final LayoutOrientation orientation;

    @NotNull
    private final Placeable[] placeables;

    @NotNull
    private final RowColumnParentData[] rowColumnParentData;

    @Nullable
    private final Arrangement.Vertical verticalArrangement;

    public /* synthetic */ RowColumnMeasurementHelper(LayoutOrientation layoutOrientation, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f, SizeMode sizeMode, CrossAxisAlignment crossAxisAlignment, List list, Placeable[] placeableArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutOrientation, horizontal, vertical, f, sizeMode, crossAxisAlignment, list, placeableArr);
    }

    private final int getCrossAxisPosition(Placeable placeable, RowColumnParentData parentData, int crossAxisLayoutSize, LayoutDirection layoutDirection, int beforeCrossAxisAlignmentLine) {
        CrossAxisAlignment crossAxisAlignment;
        if (parentData == null || (crossAxisAlignment = parentData.getCrossAxisAlignment()) == null) {
            crossAxisAlignment = this.crossAxisAlignment;
        }
        int iCrossAxisSize = crossAxisLayoutSize - crossAxisSize(placeable);
        if (this.orientation == LayoutOrientation.Horizontal) {
            layoutDirection = LayoutDirection.Ltr;
        }
        return crossAxisAlignment.align$foundation_layout_release(iCrossAxisSize, layoutDirection, placeable, beforeCrossAxisAlignmentLine);
    }

    private final int[] mainAxisPositions(int mainAxisLayoutSize, int[] childrenMainAxisSize, int[] mainAxisPositions, MeasureScope measureScope) {
        if (this.orientation == LayoutOrientation.Vertical) {
            Arrangement.Vertical vertical = this.verticalArrangement;
            if (vertical == null) {
                throw new IllegalArgumentException("null verticalArrangement in Column");
            }
            vertical.arrange(measureScope, mainAxisLayoutSize, childrenMainAxisSize, mainAxisPositions);
            return mainAxisPositions;
        }
        Arrangement.Horizontal horizontal = this.horizontalArrangement;
        if (horizontal == null) {
            throw new IllegalArgumentException("null horizontalArrangement in Row");
        }
        horizontal.arrange(measureScope, mainAxisLayoutSize, childrenMainAxisSize, measureScope.getLayoutDirection(), mainAxisPositions);
        return mainAxisPositions;
    }

    public final int crossAxisSize(@NotNull Placeable placeable) {
        return this.orientation == LayoutOrientation.Horizontal ? placeable.getHeight() : placeable.getWidth();
    }

    /* renamed from: getArrangementSpacing-D9Ej5fM, reason: not valid java name and from getter */
    public final float getArrangementSpacing() {
        return this.arrangementSpacing;
    }

    @NotNull
    public final CrossAxisAlignment getCrossAxisAlignment() {
        return this.crossAxisAlignment;
    }

    @NotNull
    public final SizeMode getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Nullable
    public final Arrangement.Horizontal getHorizontalArrangement() {
        return this.horizontalArrangement;
    }

    @NotNull
    public final List<Measurable> getMeasurables() {
        return this.measurables;
    }

    @NotNull
    public final LayoutOrientation getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final Placeable[] getPlaceables() {
        return this.placeables;
    }

    @Nullable
    public final Arrangement.Vertical getVerticalArrangement() {
        return this.verticalArrangement;
    }

    public final int mainAxisSize(@NotNull Placeable placeable) {
        return this.orientation == LayoutOrientation.Horizontal ? placeable.getWidth() : placeable.getHeight();
    }

    @NotNull
    /* renamed from: measureWithoutPlacing-_EkL_-Y, reason: not valid java name */
    public final RowColumnMeasureHelperResult m583measureWithoutPlacing_EkL_Y(@NotNull MeasureScope measureScope, long constraints, int startIndex, int endIndex) {
        int i;
        long j;
        int iCoerceIn;
        float f;
        long j2;
        long j3;
        int iMax;
        int i2;
        int i3;
        int i4;
        RowColumnParentData rowColumnParentData;
        int i5;
        int iMax2;
        long j4;
        long jM523constructorimpl = OrientationIndependentConstraints.m523constructorimpl(constraints, this.orientation);
        long jMo299roundToPx0680j_4 = measureScope.mo299roundToPx0680j_4(this.arrangementSpacing);
        int i6 = endIndex - startIndex;
        int i7 = startIndex;
        int iMin = 0;
        int i8 = 0;
        int i9 = 0;
        float f2 = 0.0f;
        long jMainAxisSize = 0;
        boolean z = false;
        while (true) {
            int iCoerceAtLeast = Integer.MAX_VALUE;
            if (i7 >= endIndex) {
                break;
            }
            Measurable measurable = this.measurables.get(i7);
            RowColumnParentData rowColumnParentData2 = this.rowColumnParentData[i7];
            float weight = RowColumnImplKt.getWeight(rowColumnParentData2);
            if (weight > 0.0f) {
                f2 += weight;
                i9++;
                i3 = i7;
                iMax2 = i8;
            } else {
                int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(jM523constructorimpl);
                Placeable placeableMo3323measureBRTryo0 = this.placeables[i7];
                if (placeableMo3323measureBRTryo0 == null) {
                    if (iM4326getMaxWidthimpl == Integer.MAX_VALUE) {
                        j4 = jM523constructorimpl;
                    } else {
                        j4 = jM523constructorimpl;
                        iCoerceAtLeast = (int) RangesKt.coerceAtLeast(iM4326getMaxWidthimpl - jMainAxisSize, 0L);
                    }
                    i3 = i7;
                    rowColumnParentData = rowColumnParentData2;
                    i5 = i8;
                    jM523constructorimpl = j4;
                    i4 = iM4326getMaxWidthimpl;
                    placeableMo3323measureBRTryo0 = measurable.mo3323measureBRTryo0(OrientationIndependentConstraints.m536toBoxConstraintsOenEA2s(OrientationIndependentConstraints.m525copyyUG9Ft0$default(jM523constructorimpl, 0, iCoerceAtLeast, 0, 0, 8, null), this.orientation));
                } else {
                    i3 = i7;
                    i4 = iM4326getMaxWidthimpl;
                    rowColumnParentData = rowColumnParentData2;
                    i5 = i8;
                }
                iMin = Math.min((int) jMo299roundToPx0680j_4, (int) RangesKt.coerceAtLeast((i4 - jMainAxisSize) - mainAxisSize(placeableMo3323measureBRTryo0), 0L));
                jMainAxisSize += mainAxisSize(placeableMo3323measureBRTryo0) + iMin;
                iMax2 = Math.max(i5, crossAxisSize(placeableMo3323measureBRTryo0));
                z = z || RowColumnImplKt.isRelative(rowColumnParentData);
                this.placeables[i3] = placeableMo3323measureBRTryo0;
            }
            i7 = i3 + 1;
            i8 = iMax2;
        }
        int i10 = i8;
        if (i9 == 0) {
            jMainAxisSize -= iMin;
            j = jM523constructorimpl;
            i = i10;
            iCoerceIn = 0;
        } else {
            long j5 = jMo299roundToPx0680j_4 * (i9 - 1);
            long jCoerceAtLeast = RangesKt.coerceAtLeast((((f2 <= 0.0f || Constraints.m4326getMaxWidthimpl(jM523constructorimpl) == Integer.MAX_VALUE) ? Constraints.m4328getMinWidthimpl(jM523constructorimpl) : Constraints.m4326getMaxWidthimpl(jM523constructorimpl)) - jMainAxisSize) - j5, 0L);
            float f3 = f2 > 0.0f ? jCoerceAtLeast / f2 : 0.0f;
            Iterator<Integer> it = RangesKt.until(startIndex, endIndex).iterator();
            int iRoundToInt = 0;
            while (it.hasNext()) {
                iRoundToInt += MathKt.roundToInt(RowColumnImplKt.getWeight(this.rowColumnParentData[((IntIterator) it).nextInt()]) * f3);
            }
            long j6 = jCoerceAtLeast - iRoundToInt;
            int i11 = startIndex;
            i = i10;
            int iMainAxisSize = 0;
            while (i11 < endIndex) {
                if (this.placeables[i11] == null) {
                    Measurable measurable2 = this.measurables.get(i11);
                    RowColumnParentData rowColumnParentData3 = this.rowColumnParentData[i11];
                    float weight2 = RowColumnImplKt.getWeight(rowColumnParentData3);
                    if (weight2 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    int sign = MathKt.getSign(j6);
                    j2 = j5;
                    float f4 = f3;
                    j6 -= sign;
                    int iMax3 = Math.max(0, MathKt.roundToInt(f4 * weight2) + sign);
                    f = f4;
                    j3 = jM523constructorimpl;
                    Placeable placeableMo3323measureBRTryo02 = measurable2.mo3323measureBRTryo0(OrientationIndependentConstraints.m536toBoxConstraintsOenEA2s(OrientationIndependentConstraints.m521constructorimpl((!RowColumnImplKt.getFill(rowColumnParentData3) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3, iMax3, 0, Constraints.m4325getMaxHeightimpl(jM523constructorimpl)), this.orientation));
                    iMainAxisSize += mainAxisSize(placeableMo3323measureBRTryo02);
                    int iMax4 = Math.max(i, crossAxisSize(placeableMo3323measureBRTryo02));
                    boolean z2 = z || RowColumnImplKt.isRelative(rowColumnParentData3);
                    this.placeables[i11] = placeableMo3323measureBRTryo02;
                    i = iMax4;
                    z = z2;
                } else {
                    f = f3;
                    j2 = j5;
                    j3 = jM523constructorimpl;
                }
                i11++;
                f3 = f;
                j5 = j2;
                jM523constructorimpl = j3;
            }
            j = jM523constructorimpl;
            iCoerceIn = (int) RangesKt.coerceIn(iMainAxisSize + j5, 0L, Constraints.m4326getMaxWidthimpl(j) - jMainAxisSize);
        }
        if (z) {
            int iMax5 = 0;
            iMax = 0;
            for (int i12 = startIndex; i12 < endIndex; i12++) {
                Placeable placeable = this.placeables[i12];
                Intrinsics.checkNotNull(placeable);
                CrossAxisAlignment crossAxisAlignment = RowColumnImplKt.getCrossAxisAlignment(this.rowColumnParentData[i12]);
                Integer numCalculateAlignmentLinePosition$foundation_layout_release = crossAxisAlignment != null ? crossAxisAlignment.calculateAlignmentLinePosition$foundation_layout_release(placeable) : null;
                if (numCalculateAlignmentLinePosition$foundation_layout_release != null) {
                    int iIntValue = numCalculateAlignmentLinePosition$foundation_layout_release.intValue();
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = 0;
                    }
                    iMax5 = Math.max(iMax5, iIntValue);
                    int iCrossAxisSize = crossAxisSize(placeable);
                    int iIntValue2 = numCalculateAlignmentLinePosition$foundation_layout_release.intValue();
                    if (iIntValue2 == Integer.MIN_VALUE) {
                        iIntValue2 = crossAxisSize(placeable);
                    }
                    iMax = Math.max(iMax, iCrossAxisSize - iIntValue2);
                }
            }
            i2 = iMax5;
        } else {
            iMax = 0;
            i2 = 0;
        }
        int iMax6 = Math.max((int) RangesKt.coerceAtLeast(jMainAxisSize + iCoerceIn, 0L), Constraints.m4328getMinWidthimpl(j));
        int iMax7 = (Constraints.m4325getMaxHeightimpl(j) == Integer.MAX_VALUE || this.crossAxisSize != SizeMode.Expand) ? Math.max(i, Math.max(Constraints.m4327getMinHeightimpl(j), iMax + i2)) : Constraints.m4325getMaxHeightimpl(j);
        int[] iArr = new int[i6];
        for (int i13 = 0; i13 < i6; i13++) {
            iArr[i13] = 0;
        }
        int[] iArr2 = new int[i6];
        for (int i14 = 0; i14 < i6; i14++) {
            Placeable placeable2 = this.placeables[i14 + startIndex];
            Intrinsics.checkNotNull(placeable2);
            iArr2[i14] = mainAxisSize(placeable2);
        }
        return new RowColumnMeasureHelperResult(iMax7, iMax6, startIndex, endIndex, i2, mainAxisPositions(iMax6, iArr2, iArr, measureScope));
    }

    public final void placeHelper(@NotNull Placeable.PlacementScope placeableScope, @NotNull RowColumnMeasureHelperResult measureResult, int crossAxisOffset, @NotNull LayoutDirection layoutDirection) {
        Placeable.PlacementScope placementScope;
        int startIndex = measureResult.getStartIndex();
        int endIndex = measureResult.getEndIndex();
        while (startIndex < endIndex) {
            Placeable placeable = this.placeables[startIndex];
            Intrinsics.checkNotNull(placeable);
            int[] mainAxisPositions = measureResult.getMainAxisPositions();
            Object parentData = this.measurables.get(startIndex).getParentData();
            RowColumnParentData rowColumnParentData = parentData instanceof RowColumnParentData ? (RowColumnParentData) parentData : null;
            RowColumnMeasurementHelper rowColumnMeasurementHelper = this;
            LayoutDirection layoutDirection2 = layoutDirection;
            int crossAxisPosition = rowColumnMeasurementHelper.getCrossAxisPosition(placeable, rowColumnParentData, measureResult.getCrossAxisSize(), layoutDirection2, measureResult.getBeforeCrossAxisAlignmentLine()) + crossAxisOffset;
            if (rowColumnMeasurementHelper.orientation == LayoutOrientation.Horizontal) {
                placementScope = placeableScope;
                Placeable.PlacementScope.place$default(placementScope, placeable, mainAxisPositions[startIndex - measureResult.getStartIndex()], crossAxisPosition, 0.0f, 4, null);
            } else {
                placementScope = placeableScope;
                Placeable.PlacementScope.place$default(placementScope, placeable, crossAxisPosition, mainAxisPositions[startIndex - measureResult.getStartIndex()], 0.0f, 4, null);
            }
            startIndex++;
            this = rowColumnMeasurementHelper;
            placeableScope = placementScope;
            layoutDirection = layoutDirection2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private RowColumnMeasurementHelper(LayoutOrientation layoutOrientation, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f, SizeMode sizeMode, CrossAxisAlignment crossAxisAlignment, List<? extends Measurable> list, Placeable[] placeableArr) {
        this.orientation = layoutOrientation;
        this.horizontalArrangement = horizontal;
        this.verticalArrangement = vertical;
        this.arrangementSpacing = f;
        this.crossAxisSize = sizeMode;
        this.crossAxisAlignment = crossAxisAlignment;
        this.measurables = list;
        this.placeables = placeableArr;
        int size = list.size();
        RowColumnParentData[] rowColumnParentDataArr = new RowColumnParentData[size];
        for (int i = 0; i < size; i++) {
            rowColumnParentDataArr[i] = RowColumnImplKt.getRowColumnParentData(this.measurables.get(i));
        }
        this.rowColumnParentData = rowColumnParentDataArr;
    }
}
