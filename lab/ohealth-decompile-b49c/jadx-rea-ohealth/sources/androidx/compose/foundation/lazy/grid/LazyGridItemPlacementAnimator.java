package androidx.compose.foundation.lazy.grid;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0004J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0002JL\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020\u001bJ\u0010\u0010,\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\u00020\u0013*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "", "()V", "firstVisibleIndex", "", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "keyToItemInfoMap", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/foundation/lazy/grid/ItemInfo;", "movingAwayKeys", "Landroidx/collection/MutableScatterSet;", "movingAwayToEndBound", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "movingAwayToStartBound", "movingInFromEndBound", "movingInFromStartBound", "hasAnimations", "", "getHasAnimations", "(Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;)Z", "getAnimation", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "key", "placeableIndex", "initializeAnimation", "", "item", "mainAxisOffset", "itemInfo", "onMeasured", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "isVertical", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "reset", "startAnimationsIfNeeded", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridItemPlacementAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridItemPlacementAnimator.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n1#1,368:1\n101#2,2:369\n33#2,6:371\n103#2:377\n33#2,4:403\n38#2:411\n33#2,6:414\n33#2,6:422\n33#2,6:459\n33#2,6:467\n405#3,3:378\n363#3,6:381\n373#3,3:388\n376#3,2:392\n409#3,2:394\n379#3,6:396\n411#3:402\n1828#4:387\n1690#4:391\n1828#4:439\n1690#4:443\n1#5:407\n13579#6:408\n13580#6:410\n12744#6,2:447\n13579#6:473\n13580#6:476\n13579#6:477\n13580#6:479\n86#7:409\n79#7:474\n86#7:475\n79#7:478\n1011#8,2:412\n1002#8,2:420\n1011#8,2:457\n1002#8,2:465\n267#9,4:428\n237#9,7:432\n248#9,3:440\n251#9,2:444\n272#9:446\n273#9:449\n254#9,6:450\n274#9:456\n*S KotlinDebug\n*F\n+ 1 LazyGridItemPlacementAnimator.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator\n*L\n68#1:369,2\n68#1:371,6\n68#1:377\n91#1:403,4\n91#1:411\n138#1:414,6\n155#1:422,6\n206#1:459,6\n232#1:467,6\n89#1:378,3\n89#1:381,6\n89#1:388,3\n89#1:392,2\n89#1:394,2\n89#1:396,6\n89#1:402\n89#1:387\n89#1:391\n169#1:439\n169#1:443\n117#1:408\n117#1:410\n189#1:447,2\n286#1:473\n286#1:476\n297#1:477\n297#1:479\n121#1:409\n289#1:474\n290#1:475\n304#1:478\n137#1:412,2\n154#1:420,2\n205#1:457,2\n231#1:465,2\n169#1:428,4\n169#1:432,7\n169#1:440,3\n169#1:444,2\n169#1:446\n169#1:449\n169#1:450,6\n169#1:456\n*E\n"})
/* loaded from: classes.dex */
public final class LazyGridItemPlacementAnimator {
    public static final int $stable = 8;
    private int firstVisibleIndex;

    @NotNull
    private final MutableScatterMap<Object, ItemInfo> keyToItemInfoMap = ScatterMapKt.mutableScatterMapOf();

    @NotNull
    private LazyLayoutKeyIndexMap keyIndexMap = LazyLayoutKeyIndexMap.INSTANCE;

    @NotNull
    private final MutableScatterSet<Object> movingAwayKeys = ScatterSetKt.mutableScatterSetOf();

    @NotNull
    private final List<LazyGridMeasuredItem> movingInFromStartBound = new ArrayList();

    @NotNull
    private final List<LazyGridMeasuredItem> movingInFromEndBound = new ArrayList();

    @NotNull
    private final List<LazyGridMeasuredItem> movingAwayToStartBound = new ArrayList();

    @NotNull
    private final List<LazyGridMeasuredItem> movingAwayToEndBound = new ArrayList();

    private final boolean getHasAnimations(LazyGridMeasuredItem lazyGridMeasuredItem) {
        int placeablesCount = lazyGridMeasuredItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            if (LazyGridItemPlacementAnimatorKt.getSpecs(lazyGridMeasuredItem.getParentData(i)) != null) {
                return true;
            }
        }
        return false;
    }

    private final void initializeAnimation(LazyGridMeasuredItem item, int mainAxisOffset, ItemInfo itemInfo) {
        long offset = item.getOffset();
        long jM4494copyiSbpLlY$default = item.getIsVertical() ? IntOffset.m4494copyiSbpLlY$default(offset, 0, mainAxisOffset, 1, null) : IntOffset.m4494copyiSbpLlY$default(offset, mainAxisOffset, 0, 2, null);
        LazyLayoutAnimation[] animations = itemInfo.getAnimations();
        for (LazyLayoutAnimation lazyLayoutAnimation : animations) {
            if (lazyLayoutAnimation != null) {
                long offset2 = item.getOffset();
                long jIntOffset = IntOffsetKt.IntOffset(IntOffset.m4498getXimpl(offset2) - IntOffset.m4498getXimpl(offset), IntOffset.m4499getYimpl(offset2) - IntOffset.m4499getYimpl(offset));
                lazyLayoutAnimation.m707setRawOffsetgyyYBs(IntOffsetKt.IntOffset(IntOffset.m4498getXimpl(jM4494copyiSbpLlY$default) + IntOffset.m4498getXimpl(jIntOffset), IntOffset.m4499getYimpl(jM4494copyiSbpLlY$default) + IntOffset.m4499getYimpl(jIntOffset)));
            }
        }
    }

    public static /* synthetic */ void initializeAnimation$default(LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator, LazyGridMeasuredItem lazyGridMeasuredItem, int i, ItemInfo itemInfo, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            ItemInfo itemInfo2 = lazyGridItemPlacementAnimator.keyToItemInfoMap.get(lazyGridMeasuredItem.getKey());
            Intrinsics.checkNotNull(itemInfo2);
            itemInfo = itemInfo2;
        }
        lazyGridItemPlacementAnimator.initializeAnimation(lazyGridMeasuredItem, i, itemInfo);
    }

    private final void startAnimationsIfNeeded(LazyGridMeasuredItem item) {
        ItemInfo itemInfo = this.keyToItemInfoMap.get(item.getKey());
        Intrinsics.checkNotNull(itemInfo);
        for (LazyLayoutAnimation lazyLayoutAnimation : itemInfo.getAnimations()) {
            if (lazyLayoutAnimation != null) {
                long offset = item.getOffset();
                long rawOffset = lazyLayoutAnimation.getRawOffset();
                if (!IntOffset.m4497equalsimpl0(rawOffset, LazyLayoutAnimation.INSTANCE.m708getNotInitializednOccac()) && !IntOffset.m4497equalsimpl0(rawOffset, offset)) {
                    lazyLayoutAnimation.m702animatePlacementDeltagyyYBs(IntOffsetKt.IntOffset(IntOffset.m4498getXimpl(offset) - IntOffset.m4498getXimpl(rawOffset), IntOffset.m4499getYimpl(offset) - IntOffset.m4499getYimpl(rawOffset)));
                }
                lazyLayoutAnimation.m707setRawOffsetgyyYBs(offset);
            }
        }
    }

    @Nullable
    public final LazyLayoutAnimation getAnimation(@NotNull Object key, int placeableIndex) {
        ItemInfo itemInfo;
        LazyLayoutAnimation[] animations;
        if (this.keyToItemInfoMap.isEmpty() || (itemInfo = this.keyToItemInfoMap.get(key)) == null || (animations = itemInfo.getAnimations()) == null) {
            return null;
        }
        return animations[placeableIndex];
    }

    public final void onMeasured(int consumedScroll, int layoutWidth, int layoutHeight, @NotNull List<LazyGridMeasuredItem> positionedItems, @NotNull LazyGridMeasuredItemProvider itemProvider, @NotNull LazyGridSpanLayoutProvider spanLayoutProvider, boolean isVertical, @NotNull CoroutineScope coroutineScope) {
        long j;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap;
        long j2;
        long j3;
        int i;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        int i2;
        long jM4335fixedHeightOenEA2s;
        int i3;
        int mainAxisSize;
        int i4;
        int mainAxisSize2;
        int i5;
        int i6;
        int i7;
        LazyLayoutAnimation[] lazyLayoutAnimationArr;
        long[] jArr3;
        long[] jArr4;
        long j4;
        int size = positionedItems.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                if (this.keyToItemInfoMap.isEmpty()) {
                    reset();
                    return;
                }
            } else if (getHasAnimations(positionedItems.get(i8))) {
                break;
            } else {
                i8++;
            }
        }
        int i9 = this.firstVisibleIndex;
        LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) CollectionsKt.firstOrNull((List) positionedItems);
        this.firstVisibleIndex = lazyGridMeasuredItem != null ? lazyGridMeasuredItem.getIndex() : 0;
        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = this.keyIndexMap;
        this.keyIndexMap = itemProvider.getKeyIndexMap();
        int i10 = isVertical ? layoutHeight : layoutWidth;
        long jIntOffset = isVertical ? IntOffsetKt.IntOffset(0, consumedScroll) : IntOffsetKt.IntOffset(consumedScroll, 0);
        MutableScatterMap<Object, ItemInfo> mutableScatterMap = this.keyToItemInfoMap;
        Object[] objArr3 = mutableScatterMap.keys;
        long[] jArr5 = mutableScatterMap.metadata;
        int length = jArr5.length - 2;
        if (length >= 0) {
            int i11 = 0;
            j2 = 128;
            j3 = 255;
            while (true) {
                long j5 = jArr5[i11];
                lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap2;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j5 & 255) < 128) {
                            jArr4 = jArr5;
                            j4 = jIntOffset;
                            this.movingAwayKeys.add(objArr3[(i11 << 3) + i13]);
                        } else {
                            jArr4 = jArr5;
                            j4 = jIntOffset;
                        }
                        j5 >>= 8;
                        i13++;
                        jArr5 = jArr4;
                        jIntOffset = j4;
                    }
                    jArr3 = jArr5;
                    j = jIntOffset;
                    if (i12 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                    j = jIntOffset;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                jArr5 = jArr3;
                jIntOffset = j;
            }
        } else {
            j = jIntOffset;
            lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap2;
            j2 = 128;
            j3 = 255;
        }
        int size2 = positionedItems.size();
        int i14 = 0;
        while (true) {
            i = -1;
            if (i14 >= size2) {
                break;
            }
            LazyGridMeasuredItem lazyGridMeasuredItem2 = positionedItems.get(i14);
            this.movingAwayKeys.remove(lazyGridMeasuredItem2.getKey());
            if (getHasAnimations(lazyGridMeasuredItem2)) {
                ItemInfo itemInfo = this.keyToItemInfoMap.get(lazyGridMeasuredItem2.getKey());
                if (itemInfo == null) {
                    ItemInfo itemInfo2 = new ItemInfo(lazyGridMeasuredItem2.getCrossAxisSize(), lazyGridMeasuredItem2.getCrossAxisOffset());
                    itemInfo2.updateAnimation(lazyGridMeasuredItem2, coroutineScope);
                    this.keyToItemInfoMap.set(lazyGridMeasuredItem2.getKey(), itemInfo2);
                    int index = lazyLayoutKeyIndexMap.getIndex(lazyGridMeasuredItem2.getKey());
                    if (index == -1 || lazyGridMeasuredItem2.getIndex() == index) {
                        long offset = lazyGridMeasuredItem2.getOffset();
                        initializeAnimation(lazyGridMeasuredItem2, lazyGridMeasuredItem2.getIsVertical() ? IntOffset.m4499getYimpl(offset) : IntOffset.m4498getXimpl(offset), itemInfo2);
                    } else if (index < i9) {
                        this.movingInFromStartBound.add(lazyGridMeasuredItem2);
                    } else {
                        this.movingInFromEndBound.add(lazyGridMeasuredItem2);
                    }
                    i6 = size2;
                    i7 = i9;
                } else {
                    LazyLayoutAnimation[] animations = itemInfo.getAnimations();
                    int length2 = animations.length;
                    int i15 = 0;
                    while (i15 < length2) {
                        LazyLayoutAnimation lazyLayoutAnimation = animations[i15];
                        int i16 = size2;
                        int i17 = i9;
                        if (lazyLayoutAnimation != null) {
                            lazyLayoutAnimationArr = animations;
                            if (!IntOffset.m4497equalsimpl0(lazyLayoutAnimation.getRawOffset(), LazyLayoutAnimation.INSTANCE.m708getNotInitializednOccac())) {
                                long rawOffset = lazyLayoutAnimation.getRawOffset();
                                lazyLayoutAnimation.m707setRawOffsetgyyYBs(IntOffsetKt.IntOffset(IntOffset.m4498getXimpl(rawOffset) + IntOffset.m4498getXimpl(j), IntOffset.m4499getYimpl(rawOffset) + IntOffset.m4499getYimpl(j)));
                            }
                        } else {
                            lazyLayoutAnimationArr = animations;
                        }
                        i15++;
                        i9 = i17;
                        size2 = i16;
                        animations = lazyLayoutAnimationArr;
                    }
                    i6 = size2;
                    i7 = i9;
                    itemInfo.setCrossAxisSize(lazyGridMeasuredItem2.getCrossAxisSize());
                    itemInfo.setCrossAxisOffset(lazyGridMeasuredItem2.getCrossAxisOffset());
                    startAnimationsIfNeeded(lazyGridMeasuredItem2);
                }
            } else {
                i6 = size2;
                i7 = i9;
                this.keyToItemInfoMap.remove(lazyGridMeasuredItem2.getKey());
            }
            i14++;
            i9 = i7;
            size2 = i6;
        }
        List<LazyGridMeasuredItem> list = this.movingInFromStartBound;
        if (list.size() > 1) {
            CollectionsKt.sortWith(list, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((LazyGridMeasuredItem) t2).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((LazyGridMeasuredItem) t).getKey())));
                }
            });
        }
        List<LazyGridMeasuredItem> list2 = this.movingInFromStartBound;
        int size3 = list2.size();
        int i18 = -1;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i21 < size3) {
            LazyGridMeasuredItem lazyGridMeasuredItem3 = list2.get(i21);
            int row = isVertical ? lazyGridMeasuredItem3.getRow() : lazyGridMeasuredItem3.getColumn();
            if (row == -1 || row != i18) {
                i20 += i19;
                mainAxisSize2 = lazyGridMeasuredItem3.getMainAxisSize();
                i5 = row;
            } else {
                i5 = i18;
                mainAxisSize2 = Math.max(i19, lazyGridMeasuredItem3.getMainAxisSize());
            }
            int i22 = i20;
            initializeAnimation$default(this, lazyGridMeasuredItem3, (0 - i22) - lazyGridMeasuredItem3.getMainAxisSize(), null, 4, null);
            startAnimationsIfNeeded(lazyGridMeasuredItem3);
            i21++;
            i18 = i5;
            i19 = mainAxisSize2;
            i20 = i22;
        }
        List<LazyGridMeasuredItem> list3 = this.movingInFromEndBound;
        if (list3.size() > 1) {
            CollectionsKt.sortWith(list3, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((LazyGridMeasuredItem) t).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((LazyGridMeasuredItem) t2).getKey())));
                }
            });
        }
        List<LazyGridMeasuredItem> list4 = this.movingInFromEndBound;
        int size4 = list4.size();
        int i23 = -1;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        while (i26 < size4) {
            LazyGridMeasuredItem lazyGridMeasuredItem4 = list4.get(i26);
            int row2 = isVertical ? lazyGridMeasuredItem4.getRow() : lazyGridMeasuredItem4.getColumn();
            if (row2 == -1 || row2 != i23) {
                i25 += i24;
                mainAxisSize = lazyGridMeasuredItem4.getMainAxisSize();
                i4 = row2;
            } else {
                i4 = i23;
                mainAxisSize = Math.max(i24, lazyGridMeasuredItem4.getMainAxisSize());
            }
            int i27 = i25;
            initializeAnimation$default(this, lazyGridMeasuredItem4, i10 + i27, null, 4, null);
            startAnimationsIfNeeded(lazyGridMeasuredItem4);
            i26++;
            i23 = i4;
            i24 = mainAxisSize;
            i25 = i27;
        }
        MutableScatterSet<Object> mutableScatterSet = this.movingAwayKeys;
        Object[] objArr4 = mutableScatterSet.elements;
        long[] jArr6 = mutableScatterSet.metadata;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i28 = 0;
            while (true) {
                long j6 = jArr6[i28];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i29 = 8 - ((~(i28 - length3)) >>> 31);
                    int i30 = 0;
                    while (i30 < i29) {
                        if ((j6 & j3) < j2) {
                            Object obj = objArr4[(i28 << 3) + i30];
                            ItemInfo itemInfo3 = this.keyToItemInfoMap.get(obj);
                            Intrinsics.checkNotNull(itemInfo3);
                            ItemInfo itemInfo4 = itemInfo3;
                            jArr2 = jArr6;
                            int index2 = this.keyIndexMap.getIndex(obj);
                            if (index2 == i) {
                                this.keyToItemInfoMap.remove(obj);
                            } else {
                                if (isVertical) {
                                    i2 = index2;
                                    jM4335fixedHeightOenEA2s = Constraints.INSTANCE.m4336fixedWidthOenEA2s(itemInfo4.getCrossAxisSize());
                                } else {
                                    i2 = index2;
                                    jM4335fixedHeightOenEA2s = Constraints.INSTANCE.m4335fixedHeightOenEA2s(itemInfo4.getCrossAxisSize());
                                }
                                LazyGridMeasuredItem lazyGridMeasuredItemM695getAndMeasure3p2s80s$default = LazyGridMeasuredItemProvider.m695getAndMeasure3p2s80s$default(itemProvider, i2, 0, jM4335fixedHeightOenEA2s, 2, null);
                                objArr2 = objArr4;
                                int i31 = i2;
                                lazyGridMeasuredItemM695getAndMeasure3p2s80s$default.setNonScrollableItem(true);
                                LazyLayoutAnimation[] animations2 = itemInfo4.getAnimations();
                                int length4 = animations2.length;
                                int i32 = 0;
                                while (true) {
                                    if (i32 < length4) {
                                        LazyLayoutAnimation lazyLayoutAnimation2 = animations2[i32];
                                        int i33 = length4;
                                        if (lazyLayoutAnimation2 != null) {
                                            boolean zIsPlacementAnimationInProgress = lazyLayoutAnimation2.isPlacementAnimationInProgress();
                                            i3 = i32;
                                            if (zIsPlacementAnimationInProgress) {
                                                break;
                                            }
                                        } else {
                                            i3 = i32;
                                        }
                                        i32 = i3 + 1;
                                        length4 = i33;
                                    } else if (i31 == lazyLayoutKeyIndexMap.getIndex(obj)) {
                                        this.keyToItemInfoMap.remove(obj);
                                    }
                                }
                                if (i31 < this.firstVisibleIndex) {
                                    this.movingAwayToStartBound.add(lazyGridMeasuredItemM695getAndMeasure3p2s80s$default);
                                } else {
                                    this.movingAwayToEndBound.add(lazyGridMeasuredItemM695getAndMeasure3p2s80s$default);
                                }
                                j6 >>= 8;
                                i30++;
                                jArr6 = jArr2;
                                objArr4 = objArr2;
                                i = -1;
                            }
                        } else {
                            jArr2 = jArr6;
                        }
                        objArr2 = objArr4;
                        j6 >>= 8;
                        i30++;
                        jArr6 = jArr2;
                        objArr4 = objArr2;
                        i = -1;
                    }
                    jArr = jArr6;
                    objArr = objArr4;
                    if (i29 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    objArr = objArr4;
                }
                if (i28 == length3) {
                    break;
                }
                i28++;
                jArr6 = jArr;
                objArr4 = objArr;
                i = -1;
            }
        }
        List<LazyGridMeasuredItem> list5 = this.movingAwayToStartBound;
        if (list5.size() > 1) {
            CollectionsKt.sortWith(list5, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(this.this$0.keyIndexMap.getIndex(((LazyGridMeasuredItem) t2).getKey())), Integer.valueOf(this.this$0.keyIndexMap.getIndex(((LazyGridMeasuredItem) t).getKey())));
                }
            });
        }
        List<LazyGridMeasuredItem> list6 = this.movingAwayToStartBound;
        int size5 = list6.size();
        int i34 = -1;
        int mainAxisSize3 = 0;
        int i35 = 0;
        for (int i36 = 0; i36 < size5; i36++) {
            LazyGridMeasuredItem lazyGridMeasuredItem5 = list6.get(i36);
            int lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(lazyGridMeasuredItem5.getIndex());
            if (lineIndexOfItem == -1 || lineIndexOfItem != i34) {
                i35 += mainAxisSize3;
                mainAxisSize3 = lazyGridMeasuredItem5.getMainAxisSize();
                i34 = lineIndexOfItem;
            } else {
                mainAxisSize3 = Math.max(mainAxisSize3, lazyGridMeasuredItem5.getMainAxisSize());
            }
            int mainAxisSize4 = (0 - i35) - lazyGridMeasuredItem5.getMainAxisSize();
            ItemInfo itemInfo5 = this.keyToItemInfoMap.get(lazyGridMeasuredItem5.getKey());
            Intrinsics.checkNotNull(itemInfo5);
            LazyGridMeasuredItem.position$default(lazyGridMeasuredItem5, mainAxisSize4, itemInfo5.getCrossAxisOffset(), layoutWidth, layoutHeight, 0, 0, 48, null);
            positionedItems.add(lazyGridMeasuredItem5);
            startAnimationsIfNeeded(lazyGridMeasuredItem5);
        }
        List<LazyGridMeasuredItem> list7 = this.movingAwayToEndBound;
        if (list7.size() > 1) {
            CollectionsKt.sortWith(list7, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(this.this$0.keyIndexMap.getIndex(((LazyGridMeasuredItem) t).getKey())), Integer.valueOf(this.this$0.keyIndexMap.getIndex(((LazyGridMeasuredItem) t2).getKey())));
                }
            });
        }
        List<LazyGridMeasuredItem> list8 = this.movingAwayToEndBound;
        int size6 = list8.size();
        int mainAxisSize5 = 0;
        int i37 = -1;
        int i38 = 0;
        for (int i39 = 0; i39 < size6; i39++) {
            LazyGridMeasuredItem lazyGridMeasuredItem6 = list8.get(i39);
            int lineIndexOfItem2 = spanLayoutProvider.getLineIndexOfItem(lazyGridMeasuredItem6.getIndex());
            if (lineIndexOfItem2 == -1 || lineIndexOfItem2 != i37) {
                i38 += mainAxisSize5;
                mainAxisSize5 = lazyGridMeasuredItem6.getMainAxisSize();
                i37 = lineIndexOfItem2;
            } else {
                mainAxisSize5 = Math.max(mainAxisSize5, lazyGridMeasuredItem6.getMainAxisSize());
            }
            ItemInfo itemInfo6 = this.keyToItemInfoMap.get(lazyGridMeasuredItem6.getKey());
            Intrinsics.checkNotNull(itemInfo6);
            LazyGridMeasuredItem.position$default(lazyGridMeasuredItem6, i10 + i38, itemInfo6.getCrossAxisOffset(), layoutWidth, layoutHeight, 0, 0, 48, null);
            positionedItems.add(lazyGridMeasuredItem6);
            startAnimationsIfNeeded(lazyGridMeasuredItem6);
        }
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
    }

    public final void reset() {
        this.keyToItemInfoMap.clear();
        this.keyIndexMap = LazyLayoutKeyIndexMap.INSTANCE;
        this.firstVisibleIndex = -1;
    }
}
