package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.ui.Alignment;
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
import com.oplus.aiunit.vision.ff4;
import java.util.ArrayList;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/ui/Alignment$Vertical;", "verticalAlignment", "Landroidx/compose/ui/unit/Dp;", "verticalSpacing", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomFlowRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomFlowRow.kt\ncom/heytap/sporthealth/blib/compose/composable/CustomFlowRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,97:1\n154#2:98\n1116#3,6:99\n78#4,11:105\n91#4:136\n456#5,8:116\n464#5,6:130\n3737#6,6:124\n*S KotlinDebug\n*F\n+ 1 CustomFlowRow.kt\ncom/heytap/sporthealth/blib/compose/composable/CustomFlowRowKt\n*L\n22#1:98\n25#1:99,6\n25#1:105,11\n25#1:136\n25#1:116,8\n25#1:130,6\n25#1:124,6\n*E\n"})
/* loaded from: classes10.dex */
public final class ff4 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCustomFlowRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomFlowRow.kt\ncom/heytap/sporthealth/blib/compose/composable/CustomFlowRowKt$CustomFlowRow$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1878#2,2:98\n1878#2,3:100\n1880#2:103\n*S KotlinDebug\n*F\n+ 1 CustomFlowRow.kt\ncom/heytap/sporthealth/blib/compose/composable/CustomFlowRowKt$CustomFlowRow$1$1\n*L\n73#1:98,2\n87#1:100,3\n73#1:103\n*E\n"})
    public static final class a implements MeasurePolicy {
        public final /* synthetic */ float a;
        public final /* synthetic */ Arrangement.Horizontal b;
        public final /* synthetic */ Alignment.Vertical c;

        public a(float f, Arrangement.Horizontal horizontal, Alignment.Vertical vertical) {
            this.a = f;
            this.b = horizontal;
            this.c = vertical;
        }

        public static final Unit b(List list, Arrangement.Horizontal horizontal, MeasureScope measureScope, int i, Alignment.Vertical vertical, List list2, List list3, Placeable.PlacementScope placementScope) {
            Placeable.PlacementScope layout = placementScope;
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List list4 = (List) obj;
                int size = list4.size();
                int[] iArr = new int[size];
                for (int i4 = 0; i4 < size; i4++) {
                    iArr[i4] = ((Placeable) list4.get(i4)).getWidth();
                }
                int[] iArr2 = new int[size];
                for (int i5 = 0; i5 < size; i5++) {
                    iArr2[i5] = 0;
                }
                horizontal.arrange(measureScope, i, iArr, measureScope.getLayoutDirection(), iArr2);
                int i6 = 0;
                for (Object obj2 : list4) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Placeable placeable = (Placeable) obj2;
                    Placeable.PlacementScope.place$default(layout, placeable, iArr2[i6], vertical.align(0, ((Number) list2.get(i2)).intValue() - placeable.getHeight()) + ((Number) list3.get(i2)).intValue(), 0.0f, 4, null);
                    layout = placementScope;
                    i6 = i7;
                }
                layout = placementScope;
                i2 = i3;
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

        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* renamed from: measure-3p2s80s */
        public final MeasureResult mo31measure3p2s80s(final MeasureScope Layout, List<? extends Measurable> measurables, long j) {
            int i;
            Measurable measurable;
            int i2;
            long jM4317copyZbe2FdA$default;
            int i3;
            Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            long jM4317copyZbe2FdA$default2 = Constraints.m4317copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
            int iMo299roundToPx0680j_4 = Layout.mo299roundToPx0680j_4(this.a);
            int iMo299roundToPx0680j_42 = Layout.mo299roundToPx0680j_4(this.b.getSpacing());
            final int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j);
            final ArrayList arrayList = new ArrayList();
            final List listMutableListOf = CollectionsKt.mutableListOf(0);
            int iM4325getMaxHeightimpl = Constraints.m4325getMaxHeightimpl(j);
            boolean z = Constraints.m4325getMaxHeightimpl(j) != Integer.MAX_VALUE;
            final List listMutableListOf2 = CollectionsKt.mutableListOf(new ArrayList());
            List list = (List) listMutableListOf2.get(0);
            Iterator<? extends Measurable> it = measurables.iterator();
            int width = 0;
            int i4 = 0;
            int iMax = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = iMax;
                    break;
                }
                Measurable next = it.next();
                if (z) {
                    if (next.minIntrinsicWidth(iM4325getMaxHeightimpl) + width > iM4326getMaxWidthimpl) {
                        iM4325getMaxHeightimpl -= iMax;
                    }
                    int i5 = iM4325getMaxHeightimpl;
                    measurable = next;
                    i2 = iMo299roundToPx0680j_4;
                    jM4317copyZbe2FdA$default = Constraints.m4317copyZbe2FdA$default(jM4317copyZbe2FdA$default2, 0, 0, 0, i5, 7, null);
                    iM4325getMaxHeightimpl = i5;
                } else {
                    measurable = next;
                    i2 = iMo299roundToPx0680j_4;
                    jM4317copyZbe2FdA$default = jM4317copyZbe2FdA$default2;
                }
                Placeable placeableMo3323measureBRTryo0 = measurable.mo3323measureBRTryo0(jM4317copyZbe2FdA$default);
                if (placeableMo3323measureBRTryo0.getWidth() + width > iM4326getMaxWidthimpl) {
                    int i6 = i4 + iMax;
                    arrayList.add(Integer.valueOf(iMax));
                    listMutableListOf.add(Integer.valueOf(i6));
                    if (i6 >= Constraints.m4325getMaxHeightimpl(j)) {
                        i4 = i6;
                        i = 0;
                        break;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    listMutableListOf2.add(arrayList2);
                    i4 = i6;
                    list = arrayList2;
                    i3 = 0;
                    width = 0;
                } else {
                    i3 = iMax;
                }
                iMax = Integer.max(placeableMo3323measureBRTryo0.getHeight() + i2, i3);
                list.add(placeableMo3323measureBRTryo0);
                width += placeableMo3323measureBRTryo0.getWidth() + iMo299roundToPx0680j_42;
                iMo299roundToPx0680j_4 = i2;
            }
            arrayList.add(Integer.valueOf(i));
            final Arrangement.Horizontal horizontal = this.b;
            final Alignment.Vertical vertical = this.c;
            return MeasureScope.layout$default(Layout, iM4326getMaxWidthimpl, i4 + i, null, new Function1() { // from class: com.oplus.aiunit.vision.ef4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ff4.a.b(listMutableListOf2, horizontal, Layout, iM4326getMaxWidthimpl, vertical, arrayList, listMutableListOf, (Placeable.PlacementScope) obj);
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014f  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@Nullable Modifier modifier, @Nullable Arrangement.Horizontal horizontal, @Nullable Alignment.Vertical vertical, float f, @NotNull final Function2<? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Arrangement.Horizontal start;
        int i4;
        Alignment.Vertical top;
        int i5;
        float fM4370constructorimpl;
        Modifier modifier3;
        boolean z;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(186516112);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                start = horizontal;
                i3 |= composerStartRestartGroup.changed(start) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    top = vertical;
                    i3 |= composerStartRestartGroup.changed(top) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                        fM4370constructorimpl = f;
                        i3 |= composerStartRestartGroup.changed(fM4370constructorimpl) ? 2048 : 1024;
                    }
                    if ((i & 24576) == 0) {
                        i3 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        modifier3 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                        if (i7 != 0) {
                            start = Arrangement.INSTANCE.getStart();
                        }
                        if (i4 != 0) {
                            top = Alignment.INSTANCE.getTop();
                        }
                        if (i5 != 0) {
                            fM4370constructorimpl = Dp.m4370constructorimpl(0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(186516112, i3, -1, "com.heytap.sporthealth.blib.compose.composable.CustomFlowRow (CustomFlowRow.kt:23)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(-1746271574);
                        z = ((i3 & 7168) != 2048) | ((i3 & 112) != 32) | ((i3 & 896) == 256);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new a(fM4370constructorimpl, start, top);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        int i8 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier3);
                        int i9 = ((i8 << 9) & 7168) | 6;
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
                        content.invoke(composerStartRestartGroup, Integer.valueOf((i9 >> 9) & 14));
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
                    final Alignment.Vertical vertical2 = top;
                    final float f2 = fM4370constructorimpl;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        final Modifier modifier4 = modifier3;
                        final Arrangement.Horizontal horizontal2 = start;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.df4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ff4.c(modifier4, horizontal2, vertical2, f2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= ConfigPackage.FRAME_SIZE_4;
                fM4370constructorimpl = f;
                if ((i & 24576) == 0) {
                }
                if ((i3 & 9363) == 9362) {
                    if (i6 == 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1746271574);
                    z = ((i3 & 7168) != 2048) | ((i3 & 112) != 32) | ((i3 & 896) == 256);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new a(fM4370constructorimpl, start, top);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        MeasurePolicy measurePolicy2 = (MeasurePolicy) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        int i82 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier3);
                        int i92 = ((i82 << 9) & 7168) | 6;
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
                            content.invoke(composerStartRestartGroup, Integer.valueOf((i92 >> 9) & 14));
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                    }
                }
                final Alignment.Vertical vertical22 = top;
                final float f22 = fM4370constructorimpl;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            top = vertical;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            fM4370constructorimpl = f;
            if ((i & 24576) == 0) {
            }
            if ((i3 & 9363) == 9362) {
            }
            final Alignment.Vertical vertical222 = top;
            final float f222 = fM4370constructorimpl;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        start = horizontal;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        top = vertical;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        fM4370constructorimpl = f;
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
        }
        final Alignment.Vertical vertical2222 = top;
        final float f2222 = fM4370constructorimpl;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit c(Modifier modifier, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, float f, Function2 function2, int i, int i2, Composer composer, int i3) {
        b(modifier, horizontal, vertical, f, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
