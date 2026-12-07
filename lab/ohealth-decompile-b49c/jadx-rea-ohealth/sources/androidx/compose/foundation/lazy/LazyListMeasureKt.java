package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008c\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\\\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002\u001a4\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0002\u001a\u0095\u0002\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00100\u001a\u0002012\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u00102\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u00010!2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072/\u00108\u001a+\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0:¢\u0006\u0002\b=\u0012\u0004\u0012\u00020>09H\u0000ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, d2 = {"calculateItemsOffsets", "", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "items", "", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "isVertical", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "createItemsAfterList", "visibleItems", "measuredItemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "itemsCount", "beyondBoundsItemCount", "pinnedItems", "consumedScroll", "", "isLookingAhead", "lastPostLookaheadLayoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "createItemsBeforeList", "currentFirstItemIndex", "measureLazyList", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "scrollToBeConsumed", "constraints", "Landroidx/compose/ui/unit/Constraints;", "headerIndexes", "itemAnimator", "Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "hasLookaheadPassOccurred", "postLookaheadLayoutInfo", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", TtmlNode.TAG_LAYOUT, "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyList-5IMabDg", "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IIIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/LazyListItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/LazyListLayoutInfo;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,606:1\n1#2:607\n33#3,6:608\n33#3,6:614\n235#3,3:620\n33#3,4:623\n238#3,2:627\n38#3:629\n240#3:630\n116#3,2:631\n33#3,6:633\n118#3:639\n116#3,2:640\n33#3,6:642\n118#3:648\n116#3,2:649\n33#3,6:651\n118#3:657\n33#3,6:658\n51#3,6:664\n33#3,6:670\n33#3,6:676\n33#3,6:682\n*S KotlinDebug\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n*L\n288#1:608,6\n305#1:614,6\n376#1:620,3\n376#1:623,4\n376#1:627,2\n376#1:629\n376#1:630\n434#1:631,2\n434#1:633,6\n434#1:639\n451#1:640,2\n451#1:642,6\n451#1:648\n453#1:649,2\n453#1:651,6\n453#1:657\n474#1:658,6\n501#1:664,6\n585#1:670,6\n592#1:676,6\n598#1:682,6\n*E\n"})
/* loaded from: classes.dex */
public final class LazyListMeasureKt {
    private static final List<LazyListMeasuredItem> calculateItemsOffsets(List<LazyListMeasuredItem> list, List<LazyListMeasuredItem> list2, List<LazyListMeasuredItem> list3, int i, int i2, int i3, int i4, int i5, boolean z, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density) {
        int i6 = z ? i2 : i;
        boolean z3 = i3 < Math.min(i6, i4);
        if (z3 && i5 != 0) {
            throw new IllegalStateException("non-zero itemsScrollOffset");
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z3) {
            int size = list2.size();
            int sizeWithSpacings = i5;
            for (int i7 = 0; i7 < size; i7++) {
                LazyListMeasuredItem lazyListMeasuredItem = list2.get(i7);
                sizeWithSpacings -= lazyListMeasuredItem.getSizeWithSpacings();
                lazyListMeasuredItem.position(sizeWithSpacings, i, i2);
                arrayList.add(lazyListMeasuredItem);
            }
            int size2 = list.size();
            int sizeWithSpacings2 = i5;
            for (int i8 = 0; i8 < size2; i8++) {
                LazyListMeasuredItem lazyListMeasuredItem2 = list.get(i8);
                lazyListMeasuredItem2.position(sizeWithSpacings2, i, i2);
                arrayList.add(lazyListMeasuredItem2);
                sizeWithSpacings2 += lazyListMeasuredItem2.getSizeWithSpacings();
            }
            int size3 = list3.size();
            for (int i9 = 0; i9 < size3; i9++) {
                LazyListMeasuredItem lazyListMeasuredItem3 = list3.get(i9);
                lazyListMeasuredItem3.position(sizeWithSpacings2, i, i2);
                arrayList.add(lazyListMeasuredItem3);
                sizeWithSpacings2 += lazyListMeasuredItem3.getSizeWithSpacings();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no extra items");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i10 = 0; i10 < size4; i10++) {
                iArr[i10] = list.get(calculateItemsOffsets$reverseAware(i10, z2, size4)).getSize();
            }
            int[] iArr2 = new int[size4];
            for (int i11 = 0; i11 < size4; i11++) {
                iArr2[i11] = 0;
            }
            if (z) {
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                vertical.arrange(density, i6, iArr, iArr2);
            } else {
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                }
                horizontal.arrange(density, i6, iArr, LayoutDirection.Ltr, iArr2);
            }
            IntProgression indices = ArraysKt.getIndices(iArr2);
            if (z2) {
                indices = RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int size5 = iArr2[first];
                    LazyListMeasuredItem lazyListMeasuredItem4 = list.get(calculateItemsOffsets$reverseAware(first, z2, size4));
                    if (z2) {
                        size5 = (i6 - size5) - lazyListMeasuredItem4.getSize();
                    }
                    lazyListMeasuredItem4.position(size5, i, i2);
                    arrayList.add(lazyListMeasuredItem4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    private static final int calculateItemsOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    private static final List<LazyListMeasuredItem> createItemsAfterList(List<LazyListMeasuredItem> list, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i, int i2, List<Integer> list2, float f, boolean z, LazyListLayoutInfo lazyListLayoutInfo) {
        LazyListItemInfo lazyListItemInfo;
        LazyListMeasuredItem lazyListMeasuredItem;
        LazyListMeasuredItem lazyListMeasuredItem2;
        int sizeWithSpacings;
        LazyListMeasuredItem lazyListMeasuredItem3;
        int index;
        int iMin;
        LazyListMeasuredItem lazyListMeasuredItem4;
        LazyListMeasuredItem lazyListMeasuredItem5;
        int i3 = i - 1;
        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.last((List) list)).getIndex() + i2, i3);
        int index2 = ((LazyListMeasuredItem) CollectionsKt.last((List) list)).getIndex() + 1;
        ArrayList arrayList = null;
        if (index2 <= iMin2) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(index2));
                if (index2 == iMin2) {
                    break;
                }
                index2++;
            }
        }
        if (z && lazyListLayoutInfo != null && !lazyListLayoutInfo.getVisibleItemsInfo().isEmpty()) {
            List<LazyListItemInfo> visibleItemsInfo = lazyListLayoutInfo.getVisibleItemsInfo();
            int size = visibleItemsInfo.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    lazyListItemInfo = null;
                    break;
                }
                if (visibleItemsInfo.get(size).getIndex() > iMin2 && (size == 0 || visibleItemsInfo.get(size - 1).getIndex() <= iMin2)) {
                    break;
                }
            }
            lazyListItemInfo = visibleItemsInfo.get(size);
            LazyListItemInfo lazyListItemInfo2 = (LazyListItemInfo) CollectionsKt.last((List) lazyListLayoutInfo.getVisibleItemsInfo());
            if (lazyListItemInfo != null && (index = lazyListItemInfo.getIndex()) <= (iMin = Math.min(lazyListItemInfo2.getIndex(), i3))) {
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                lazyListMeasuredItem5 = null;
                                break;
                            }
                            lazyListMeasuredItem5 = arrayList.get(i4);
                            if (lazyListMeasuredItem5.getIndex() == index) {
                                break;
                            }
                            i4++;
                        }
                        lazyListMeasuredItem4 = lazyListMeasuredItem5;
                    } else {
                        lazyListMeasuredItem4 = null;
                    }
                    if (lazyListMeasuredItem4 == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(index));
                    }
                    if (index == iMin) {
                        break;
                    }
                    index++;
                }
            }
            float viewportEndOffset = ((lazyListLayoutInfo.getViewportEndOffset() - lazyListItemInfo2.getOffset()) - lazyListItemInfo2.getSize()) - f;
            if (viewportEndOffset > 0.0f) {
                int index3 = lazyListItemInfo2.getIndex() + 1;
                int i5 = 0;
                while (index3 < i && i5 < viewportEndOffset) {
                    if (index3 <= iMin2) {
                        int size3 = list.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size3) {
                                lazyListMeasuredItem3 = null;
                                break;
                            }
                            lazyListMeasuredItem3 = list.get(i6);
                            if (lazyListMeasuredItem3.getIndex() == index3) {
                                break;
                            }
                            i6++;
                        }
                        lazyListMeasuredItem = lazyListMeasuredItem3;
                    } else if (arrayList != null) {
                        int size4 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size4) {
                                lazyListMeasuredItem2 = null;
                                break;
                            }
                            lazyListMeasuredItem2 = arrayList.get(i7);
                            if (lazyListMeasuredItem2.getIndex() == index3) {
                                break;
                            }
                            i7++;
                        }
                        lazyListMeasuredItem = lazyListMeasuredItem2;
                    } else {
                        lazyListMeasuredItem = null;
                    }
                    if (lazyListMeasuredItem != null) {
                        index3++;
                        sizeWithSpacings = lazyListMeasuredItem.getSizeWithSpacings();
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(index3));
                        index3++;
                        sizeWithSpacings = ((LazyListMeasuredItem) CollectionsKt.last((List) arrayList)).getSizeWithSpacings();
                    }
                    i5 += sizeWithSpacings;
                }
            }
        }
        if (arrayList != null && ((LazyListMeasuredItem) CollectionsKt.last((List) arrayList)).getIndex() > iMin2) {
            iMin2 = ((LazyListMeasuredItem) CollectionsKt.last((List) arrayList)).getIndex();
        }
        int size5 = list2.size();
        for (int i8 = 0; i8 < size5; i8++) {
            int iIntValue = list2.get(i8).intValue();
            if (iIntValue > iMin2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(iIntValue));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<LazyListMeasuredItem> createItemsBeforeList(int i, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i2, List<Integer> list) {
        int iMax = Math.max(0, i - i2);
        int i3 = i - 1;
        ArrayList arrayList = null;
        if (iMax <= i3) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(i3));
                if (i3 == iMax) {
                    break;
                }
                i3--;
            }
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i4 = size - 1;
                int iIntValue = list.get(size).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(iIntValue));
                }
                if (i4 < 0) {
                    break;
                }
                size = i4;
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01eb, code lost:
    
        r21 = r2;
     */
    @NotNull
    /* renamed from: measureLazyList-5IMabDg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final LazyListMeasureResult m663measureLazyList5IMabDg(int i, @NotNull LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, @NotNull List<Integer> list, @Nullable Arrangement.Vertical vertical, @Nullable Arrangement.Horizontal horizontal, boolean z2, @NotNull Density density, @NotNull LazyListItemAnimator lazyListItemAnimator, int i8, @NotNull List<Integer> list2, boolean z3, final boolean z4, @Nullable LazyListLayoutInfo lazyListLayoutInfo, @NotNull CoroutineScope coroutineScope, @NotNull final MutableState<Unit> mutableState, @NotNull Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> function3) {
        int i9;
        boolean z5;
        int i10;
        int i11;
        int i12;
        int sizeWithSpacings;
        float f2;
        int i13;
        int i14;
        final LazyListMeasuredItem lazyListMeasuredItemFindOrComposeLazyListHeader;
        List<LazyListMeasuredItem> list3;
        int i15;
        int sizeWithSpacings2;
        int i16 = i3;
        if (i16 < 0) {
            throw new IllegalArgumentException("invalid beforeContentPadding");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid afterContentPadding");
        }
        if (i <= 0) {
            int iM4328getMinWidthimpl = Constraints.m4328getMinWidthimpl(j);
            int iM4327getMinHeightimpl = Constraints.m4327getMinHeightimpl(j);
            lazyListItemAnimator.onMeasured(0, iM4328getMinWidthimpl, iM4327getMinHeightimpl, new ArrayList(), lazyListMeasuredItemProvider, z, z4, z3, coroutineScope);
            return new LazyListMeasureResult(null, 0, false, 0.0f, function3.invoke(Integer.valueOf(iM4328getMinWidthimpl), Integer.valueOf(iM4327getMinHeightimpl), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }
            }), 0.0f, false, CollectionsKt.emptyList(), -i16, i2 + i4, 0, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
        }
        int i17 = 0;
        int i18 = i6;
        if (i18 >= i) {
            i18 = i - 1;
            i9 = 0;
        } else {
            i9 = i7;
        }
        int iRoundToInt = MathKt.roundToInt(f);
        int i19 = i9 - iRoundToInt;
        if (i18 == 0 && i19 < 0) {
            iRoundToInt += i19;
            i19 = 0;
        }
        int i20 = i18;
        ArrayDeque arrayDeque = new ArrayDeque();
        int i21 = -i16;
        int i22 = (i5 < 0 ? i5 : 0) + i21;
        int sizeWithSpacings3 = i19 + i22;
        int iMax = 0;
        while (sizeWithSpacings3 < 0 && i20 > 0) {
            i20--;
            LazyListMeasuredItem andMeasure = lazyListMeasuredItemProvider.getAndMeasure(i20);
            arrayDeque.add(i17, andMeasure);
            iMax = Math.max(iMax, andMeasure.getCrossAxisSize());
            sizeWithSpacings3 += andMeasure.getSizeWithSpacings();
            i17 = 0;
        }
        if (sizeWithSpacings3 < i22) {
            iRoundToInt += sizeWithSpacings3;
            sizeWithSpacings3 = i22;
        }
        int i23 = sizeWithSpacings3 - i22;
        int i24 = i2 + i4;
        int i25 = i20;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i24, 0);
        int i26 = i25;
        int i27 = iMax;
        int sizeWithSpacings4 = -i23;
        int i28 = 0;
        boolean z6 = false;
        while (true) {
            z5 = true;
            if (i28 >= arrayDeque.size()) {
                break;
            }
            if (sizeWithSpacings4 >= iCoerceAtLeast) {
                arrayDeque.remove(i28);
                z6 = true;
            } else {
                i26++;
                sizeWithSpacings4 += ((LazyListMeasuredItem) arrayDeque.get(i28)).getSizeWithSpacings();
                i28++;
            }
        }
        int i29 = i25;
        int i30 = i23;
        int i31 = i26;
        int iMax2 = i27;
        while (i31 < i && (sizeWithSpacings4 < iCoerceAtLeast || sizeWithSpacings4 <= 0 || arrayDeque.isEmpty())) {
            int i32 = iCoerceAtLeast;
            LazyListMeasuredItem andMeasure2 = lazyListMeasuredItemProvider.getAndMeasure(i31);
            int sizeWithSpacings5 = sizeWithSpacings4 + andMeasure2.getSizeWithSpacings();
            if (sizeWithSpacings5 <= i22) {
                i15 = sizeWithSpacings5;
                if (i31 != i - 1) {
                    sizeWithSpacings2 = i30 - andMeasure2.getSizeWithSpacings();
                    i29 = i31 + 1;
                    z6 = true;
                }
                i31++;
                i30 = sizeWithSpacings2;
                iCoerceAtLeast = i32;
                sizeWithSpacings4 = i15;
            } else {
                i15 = sizeWithSpacings5;
            }
            int iMax3 = Math.max(iMax2, andMeasure2.getCrossAxisSize());
            arrayDeque.add(andMeasure2);
            sizeWithSpacings2 = i30;
            iMax2 = iMax3;
            i31++;
            i30 = sizeWithSpacings2;
            iCoerceAtLeast = i32;
            sizeWithSpacings4 = i15;
        }
        if (sizeWithSpacings4 < i2) {
            int i33 = i2 - sizeWithSpacings4;
            int i34 = sizeWithSpacings4 + i33;
            int i35 = i29;
            sizeWithSpacings = i30 - i33;
            i12 = i35;
            while (sizeWithSpacings < i16 && i12 > 0) {
                i12--;
                int i36 = i34;
                LazyListMeasuredItem andMeasure3 = lazyListMeasuredItemProvider.getAndMeasure(i12);
                arrayDeque.add(0, andMeasure3);
                iMax2 = Math.max(iMax2, andMeasure3.getCrossAxisSize());
                sizeWithSpacings += andMeasure3.getSizeWithSpacings();
                i16 = i3;
                i34 = i36;
            }
            int i37 = i34;
            i11 = i33 + iRoundToInt;
            if (sizeWithSpacings < 0) {
                i11 += sizeWithSpacings;
                i10 = i37 + sizeWithSpacings;
                sizeWithSpacings = 0;
            } else {
                i10 = i37;
            }
        } else {
            i10 = sizeWithSpacings4;
            i11 = iRoundToInt;
            i12 = i29;
            sizeWithSpacings = i30;
        }
        int i38 = iMax2;
        float f3 = (MathKt.getSign(MathKt.roundToInt(f)) != MathKt.getSign(i11) || Math.abs(MathKt.roundToInt(f)) < Math.abs(i11)) ? f : i11;
        float f4 = f - f3;
        float f5 = 0.0f;
        if (z4 && i11 > iRoundToInt && f4 <= 0.0f) {
            f5 = (i11 - iRoundToInt) + f4;
        }
        if (sizeWithSpacings < 0) {
            throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
        }
        int i39 = -sizeWithSpacings;
        LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) arrayDeque.first();
        if (i3 > 0 || i5 < 0) {
            int size = arrayDeque.size();
            f2 = f3;
            int i40 = sizeWithSpacings;
            int i41 = 0;
            while (true) {
                if (i41 >= size) {
                    i13 = i40;
                    i14 = i39;
                    break;
                }
                i14 = i39;
                int sizeWithSpacings6 = ((LazyListMeasuredItem) arrayDeque.get(i41)).getSizeWithSpacings();
                if (i40 == 0 || sizeWithSpacings6 > i40) {
                    break;
                }
                i13 = i40;
                if (i41 == CollectionsKt.getLastIndex(arrayDeque)) {
                    break;
                }
                i40 = i13 - sizeWithSpacings6;
                i41++;
                lazyListMeasuredItem = (LazyListMeasuredItem) arrayDeque.get(i41);
                i39 = i14;
            }
        } else {
            f2 = f3;
            i14 = i39;
            i13 = sizeWithSpacings;
        }
        List<LazyListMeasuredItem> listCreateItemsBeforeList = createItemsBeforeList(i12, lazyListMeasuredItemProvider, i8, list2);
        int size2 = listCreateItemsBeforeList.size();
        int iMax4 = i38;
        for (int i42 = 0; i42 < size2; i42++) {
            iMax4 = Math.max(iMax4, listCreateItemsBeforeList.get(i42).getCrossAxisSize());
        }
        int i43 = i10;
        float f6 = f2;
        int i44 = i14;
        LazyListMeasuredItem lazyListMeasuredItem2 = lazyListMeasuredItem;
        int iMax5 = iMax4;
        List<LazyListMeasuredItem> listCreateItemsAfterList = createItemsAfterList(arrayDeque, lazyListMeasuredItemProvider, i, i8, list2, f6, z4, lazyListLayoutInfo);
        int size3 = listCreateItemsAfterList.size();
        for (int i45 = 0; i45 < size3; i45++) {
            iMax5 = Math.max(iMax5, listCreateItemsAfterList.get(i45).getCrossAxisSize());
        }
        boolean z7 = Intrinsics.areEqual(lazyListMeasuredItem2, arrayDeque.first()) && listCreateItemsBeforeList.isEmpty() && listCreateItemsAfterList.isEmpty();
        int iM4340constrainWidthK40F9xA = ConstraintsKt.m4340constrainWidthK40F9xA(j, z ? iMax5 : i43);
        if (z) {
            iMax5 = i43;
        }
        int iM4339constrainHeightK40F9xA = ConstraintsKt.m4339constrainHeightK40F9xA(j, iMax5);
        final List<LazyListMeasuredItem> listCalculateItemsOffsets = calculateItemsOffsets(arrayDeque, listCreateItemsBeforeList, listCreateItemsAfterList, iM4340constrainWidthK40F9xA, iM4339constrainHeightK40F9xA, i43, i2, i44, z, vertical, horizontal, z2, density);
        int i46 = iM4340constrainWidthK40F9xA;
        int i47 = iM4339constrainHeightK40F9xA;
        lazyListItemAnimator.onMeasured((int) f6, i46, i47, listCalculateItemsOffsets, lazyListMeasuredItemProvider, z, z4, z3, coroutineScope);
        if (list.isEmpty()) {
            lazyListMeasuredItemFindOrComposeLazyListHeader = null;
        } else {
            lazyListMeasuredItemFindOrComposeLazyListHeader = LazyListHeadersKt.findOrComposeLazyListHeader(listCalculateItemsOffsets, lazyListMeasuredItemProvider, list, i3, i46, i47);
            i46 = i46;
            i47 = i47;
        }
        if (i31 >= i && i43 <= i2) {
            z5 = false;
        }
        MeasureResult measureResultInvoke = function3.invoke(Integer.valueOf(i46), Integer.valueOf(i47), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                List<LazyListMeasuredItem> list4 = listCalculateItemsOffsets;
                LazyListMeasuredItem lazyListMeasuredItem3 = lazyListMeasuredItemFindOrComposeLazyListHeader;
                boolean z8 = z4;
                int size4 = list4.size();
                for (int i48 = 0; i48 < size4; i48++) {
                    LazyListMeasuredItem lazyListMeasuredItem4 = list4.get(i48);
                    if (lazyListMeasuredItem4 != lazyListMeasuredItem3) {
                        lazyListMeasuredItem4.place(placementScope, z8);
                    }
                }
                LazyListMeasuredItem lazyListMeasuredItem5 = lazyListMeasuredItemFindOrComposeLazyListHeader;
                if (lazyListMeasuredItem5 != null) {
                    lazyListMeasuredItem5.place(placementScope, z4);
                }
                ObservableScopeInvalidator.m722attachToScopeimpl(mutableState);
            }
        });
        if (z7) {
            list3 = listCalculateItemsOffsets;
        } else {
            ArrayList arrayList = new ArrayList(listCalculateItemsOffsets.size());
            int size4 = listCalculateItemsOffsets.size();
            for (int i48 = 0; i48 < size4; i48++) {
                LazyListMeasuredItem lazyListMeasuredItem3 = listCalculateItemsOffsets.get(i48);
                LazyListMeasuredItem lazyListMeasuredItem4 = lazyListMeasuredItem3;
                if ((lazyListMeasuredItem4.getIndex() >= ((LazyListMeasuredItem) arrayDeque.first()).getIndex() && lazyListMeasuredItem4.getIndex() <= ((LazyListMeasuredItem) arrayDeque.last()).getIndex()) || lazyListMeasuredItem4 == lazyListMeasuredItemFindOrComposeLazyListHeader) {
                    arrayList.add(lazyListMeasuredItem3);
                }
            }
            list3 = arrayList;
        }
        return new LazyListMeasureResult(lazyListMeasuredItem2, i13, z5, f6, measureResultInvoke, f5, z6, list3, i21, i24, i, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
    }
}
