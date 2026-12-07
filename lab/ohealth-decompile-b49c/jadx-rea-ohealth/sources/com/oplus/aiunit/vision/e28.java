package com.oplus.aiunit.vision;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.e28;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/Dp;", "itemSpacing", "lineSpacing", "", "gravity", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, "b", "(Landroidx/compose/ui/Modifier;FFILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\ncom/heytap/sporthealth/blib/compose/composable/FlowLayoutKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,118:1\n154#2:119\n154#2:120\n1116#3,6:121\n78#4,11:127\n91#4:158\n456#5,8:138\n464#5,6:152\n3737#6,6:146\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\ncom/heytap/sporthealth/blib/compose/composable/FlowLayoutKt\n*L\n33#1:119\n34#1:120\n41#1:121,6\n38#1:127,11\n38#1:158\n38#1:138,8\n38#1:152,6\n38#1:146,6\n*E\n"})
/* loaded from: classes10.dex */
public final class e28 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\ncom/heytap/sporthealth/blib/compose/composable/FlowLayoutKt$FlowLayout$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1573#2:119\n1604#2,4:120\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\ncom/heytap/sporthealth/blib/compose/composable/FlowLayoutKt$FlowLayout$1$1\n*L\n52#1:119\n52#1:120,4\n*E\n"})
    public static final class a implements MeasurePolicy {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ int c;

        public a(float f, float f2, int i) {
            this.a = f;
            this.b = f2;
            this.c = i;
        }

        /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.Object] */
        public static final Unit b(List list, Ref.ObjectRef objectRef, Ref.IntRef intRef, List list2, int i, MeasureScope measureScope, float f, float f2, Placeable.PlacementScope placementScope) {
            Placeable.PlacementScope layout = placementScope;
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            int size = list.size();
            int i2 = 0;
            int iMo305toPx0680j_4 = 0;
            while (i2 < size) {
                objectRef.element = list.get(i2);
                intRef.element = ((Number) list2.get(i2)).intValue();
                int i3 = 0;
                int iMo305toPx0680j_42 = 0;
                for (int size2 = ((Collection) objectRef.element).size(); i3 < size2; size2 = size2) {
                    Placeable placeable = (Placeable) ((List) objectRef.element).get(i3);
                    int width = placeable.getWidth();
                    int height = placeable.getHeight();
                    int i4 = i3;
                    int i5 = iMo305toPx0680j_42;
                    Placeable.PlacementScope.placeRelative$default(layout, placeable, i5, i != 17 ? i != 80 ? iMo305toPx0680j_4 : (intRef.element + iMo305toPx0680j_4) - height : ((intRef.element - height) / 2) + iMo305toPx0680j_4, 0.0f, 4, null);
                    iMo305toPx0680j_42 = i5 + width + ((int) measureScope.mo305toPx0680j_4(f));
                    i3 = i4 + 1;
                    layout = placementScope;
                }
                iMo305toPx0680j_4 += intRef.element + ((int) measureScope.mo305toPx0680j_4(f2));
                i2++;
                layout = placementScope;
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
        }

        /* JADX WARN: Type inference failed for: r5v0, types: [T, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r5v23, types: [T, java.util.ArrayList] */
        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* renamed from: measure-3p2s80s */
        public final MeasureResult mo31measure3p2s80s(final MeasureScope Layout, List<? extends Measurable> measurables, long j) {
            Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j);
            final Ref.IntRef intRef = new Ref.IntRef();
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ArrayList();
            List<? extends Measurable> list = measurables;
            float f = this.a;
            float f2 = this.b;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            int iMo305toPx0680j_4 = 0;
            int i = 0;
            int iMo305toPx0680j_42 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int i3 = iMo305toPx0680j_4;
                Placeable placeableMo3323measureBRTryo0 = ((Measurable) next).mo3323measureBRTryo0(j);
                int width = placeableMo3323measureBRTryo0.getWidth();
                Iterator it2 = it;
                int height = placeableMo3323measureBRTryo0.getHeight();
                if (iMo305toPx0680j_42 + width > iM4326getMaxWidthimpl) {
                    int i4 = i3 + intRef.element;
                    intRef.element = height;
                    iMo305toPx0680j_4 = i4 + ((int) Layout.mo305toPx0680j_4(f));
                    arrayList2.add(Integer.valueOf(intRef.element));
                    arrayList.add(objectRef.element);
                    ?? arrayList4 = new ArrayList();
                    objectRef.element = arrayList4;
                    ((List) arrayList4).add(placeableMo3323measureBRTryo0);
                    iMo305toPx0680j_42 = width;
                } else {
                    iMo305toPx0680j_42 += width + (i == 0 ? 0 : (int) Layout.mo305toPx0680j_4(f2));
                    intRef.element = Math.max(intRef.element, height);
                    ((List) objectRef.element).add(placeableMo3323measureBRTryo0);
                    iMo305toPx0680j_4 = i3;
                }
                if (i == measurables.size() - 1) {
                    int i5 = intRef.element;
                    iMo305toPx0680j_4 += i5;
                    arrayList2.add(Integer.valueOf(i5));
                    arrayList.add(objectRef.element);
                }
                arrayList3.add(Unit.INSTANCE);
                i = i2;
                it = it2;
            }
            final int i6 = this.c;
            final float f3 = this.b;
            final float f4 = this.a;
            return MeasureScope.layout$default(Layout, iM4326getMaxWidthimpl, iMo305toPx0680j_4, null, new Function1() { // from class: com.oplus.aiunit.vision.d28
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e28.a.b(arrayList, objectRef, intRef, arrayList2, i6, Layout, f3, f4, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0149  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@Nullable Modifier modifier, float f, float f2, int i, @NotNull final Function2<? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        float fM4370constructorimpl;
        int i5;
        float fM4370constructorimpl2;
        int i6;
        int i7;
        Modifier modifier3;
        boolean z;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-395905021);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                fM4370constructorimpl = f;
                i4 |= composerStartRestartGroup.changed(fM4370constructorimpl) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    fM4370constructorimpl2 = f2;
                    i4 |= composerStartRestartGroup.changed(fM4370constructorimpl2) ? 256 : 128;
                }
                i6 = i3 & 8;
                if (i6 == 0) {
                    if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                        i7 = i;
                        i4 |= composerStartRestartGroup.changed(i7) ? 2048 : 1024;
                    }
                    if ((i2 & 24576) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
                    }
                    if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        modifier3 = i8 == 0 ? Modifier.INSTANCE : modifier2;
                        if (i9 != 0) {
                            fM4370constructorimpl = Dp.m4370constructorimpl(0);
                        }
                        if (i5 != 0) {
                            fM4370constructorimpl2 = Dp.m4370constructorimpl(0);
                        }
                        if (i6 != 0) {
                            i7 = 48;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-395905021, i4, -1, "com.heytap.sporthealth.blib.compose.composable.FlowLayout (FlowLayout.kt:36)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(-1746271574);
                        z = ((i4 & 896) != 256) | ((i4 & 112) != 32) | ((i4 & 7168) == 2048);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new a(fM4370constructorimpl2, fM4370constructorimpl, i7);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        int i10 = ((i4 >> 12) & 14) | ((i4 << 3) & 112);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier3);
                        int i11 = ((i10 << 9) & 7168) | 6;
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.useNode();
                        } else {
                            composerStartRestartGroup.createNode(constructor);
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicy, companion.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        content.invoke(composerStartRestartGroup, Integer.valueOf((i11 >> 9) & 14));
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                    }
                    final float f3 = fM4370constructorimpl2;
                    final int i12 = i7;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        final Modifier modifier4 = modifier3;
                        final float f4 = fM4370constructorimpl;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.c28
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return e28.c(modifier4, f4, f3, i12, content, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i4 |= ConfigPackage.FRAME_SIZE_4;
                i7 = i;
                if ((i2 & 24576) == 0) {
                }
                if ((i4 & 9363) == 9362) {
                    if (i8 == 0) {
                    }
                    if (i9 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1746271574);
                    z = ((i4 & 896) != 256) | ((i4 & 112) != 32) | ((i4 & 7168) == 2048);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new a(fM4370constructorimpl2, fM4370constructorimpl, i7);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        MeasurePolicy measurePolicy2 = (MeasurePolicy) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        int i102 = ((i4 >> 12) & 14) | ((i4 << 3) & 112);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier3);
                        int i112 = ((i102 << 9) & 7168) | 6;
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicy2, companion2.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting()) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            content.invoke(composerStartRestartGroup, Integer.valueOf((i112 >> 9) & 14));
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                    }
                }
                final float f32 = fM4370constructorimpl2;
                final int i122 = i7;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            fM4370constructorimpl2 = f2;
            i6 = i3 & 8;
            if (i6 == 0) {
            }
            i7 = i;
            if ((i2 & 24576) == 0) {
            }
            if ((i4 & 9363) == 9362) {
            }
            final float f322 = fM4370constructorimpl2;
            final int i1222 = i7;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        fM4370constructorimpl = f;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        fM4370constructorimpl2 = f2;
        i6 = i3 & 8;
        if (i6 == 0) {
        }
        i7 = i;
        if ((i2 & 24576) == 0) {
        }
        if ((i4 & 9363) == 9362) {
        }
        final float f3222 = fM4370constructorimpl2;
        final int i12222 = i7;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit c(Modifier modifier, float f, float f2, int i, Function2 function2, int i2, int i3, Composer composer, int i4) {
        b(modifier, f, f2, i, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
