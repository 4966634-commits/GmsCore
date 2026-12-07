package com.heytap.sports.record.details.cards;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.SegmentDetailsActivity;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.sports.record.details.widget.SegmentTableColumnType;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.SegmentItem;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.lxh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0016\u001a\u00020\b2$\u0010\u0015\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u00110\u0010H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\u00020\b2\u001e\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u0011H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0013H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\b*\u00020\u001eH\u0003¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R+\u0010/\u001a\u00020!2\u0006\u0010*\u001a\u00020!8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010(\u001a\u0004\b,\u0010-\"\u0004\b.\u0010$¨\u00060"}, d2 = {"Lcom/heytap/sports/record/details/cards/d0;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/MutableState;", "", "", "", "Lcom/oplus/aiunit/vision/ryh;", "segmentState", "R", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "itemMap", "Z", "(Ljava/util/Map;Landroidx/compose/runtime/Composer;I)V", "itemList", "e0", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/ColumnScope;", ExifInterface.LONGITUDE_WEST, "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V", "", "isSegmentType", "k0", "(Z)V", "t", "isMetric", "u", "Landroidx/compose/runtime/MutableState;", "segmentTypeState", "<set-?>", "v", "i0", "()Z", "j0", "isExpand", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentDetailCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentDetailCard.kt\ncom/heytap/sports/record/details/cards/SegmentDetailCard\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,368:1\n81#2:369\n107#2,2:370\n1225#3,6:372\n1225#3,6:378\n1225#3,6:384\n1225#3,6:391\n1225#3,6:481\n1225#3,6:531\n1225#3,6:573\n1225#3,6:586\n154#4:390\n154#4:397\n154#4:438\n154#4:479\n154#4:480\n154#4:522\n154#4:585\n154#4:592\n154#4:593\n87#5,6:398\n93#5:432\n97#5:437\n87#5,6:439\n93#5:473\n97#5:478\n87#5,6:487\n93#5:521\n97#5:527\n78#6,11:404\n91#6:436\n78#6,11:445\n91#6:477\n78#6,11:493\n91#6:526\n78#6,11:544\n91#6:582\n78#6,11:600\n91#6:632\n456#7,8:415\n464#7,3:429\n467#7,3:433\n456#7,8:456\n464#7,3:470\n467#7,3:474\n456#7,8:504\n464#7,3:518\n467#7,3:523\n456#7,8:555\n464#7,3:569\n467#7,3:579\n456#7,8:611\n464#7,3:625\n467#7,3:629\n3737#8,6:423\n3737#8,6:464\n3737#8,6:512\n3737#8,6:563\n3737#8,6:619\n774#9:528\n865#9,2:529\n1869#9:584\n1870#9:634\n1#10:537\n68#11,6:538\n74#11:572\n78#11:583\n68#11,6:594\n74#11:628\n78#11:633\n*S KotlinDebug\n*F\n+ 1 SegmentDetailCard.kt\ncom/heytap/sports/record/details/cards/SegmentDetailCard\n*L\n81#1:369\n81#1:370,2\n97#1:372,6\n98#1:378,6\n99#1:384,6\n155#1:391,6\n265#1:481,6\n365#1:531,6\n122#1:573,6\n166#1:586,6\n154#1:390\n209#1:397\n228#1:438\n254#1:479\n263#1:480\n285#1:522\n162#1:585\n171#1:592\n173#1:593\n206#1:398,6\n206#1:432\n206#1:437\n225#1:439,6\n225#1:473\n225#1:478\n260#1:487,6\n260#1:521\n260#1:527\n206#1:404,11\n206#1:436\n225#1:445,11\n225#1:477\n260#1:493,11\n260#1:526\n117#1:544,11\n117#1:582\n160#1:600,11\n160#1:632\n206#1:415,8\n206#1:429,3\n206#1:433,3\n225#1:456,8\n225#1:470,3\n225#1:474,3\n260#1:504,8\n260#1:518,3\n260#1:523,3\n117#1:555,8\n117#1:569,3\n117#1:579,3\n160#1:611,8\n160#1:625,3\n160#1:629,3\n206#1:423,6\n225#1:464,6\n260#1:512,6\n117#1:563,6\n160#1:619,6\n308#1:528\n308#1:529,2\n157#1:584\n157#1:634\n117#1:538,6\n117#1:572\n117#1:583\n160#1:594,6\n160#1:628\n160#1:633\n*E\n"})
/* loaded from: classes7.dex */
public final class d0 extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isMetric = true;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> segmentTypeState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableState isExpand = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit S(final boolean z, final d0 d0Var, MutableState mutableState, ColumnScope LayoutCardRoot, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(LayoutCardRoot) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1348130978, i2, -1, "com.heytap.sports.record.details.cards.SegmentDetailCard.ComposeContent.<anonymous> (SegmentDetailCard.kt:116)");
            }
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            boolean zChangedInstance = composer.changedInstance(d0Var) | composer.changed(z);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.uxh
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.d0.T(this.i, z);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            SportCardComposeKt.y0((Function0) objRememberedValue, composer, 0);
            SportCardComposeKt.h0(z ? R$string.sports_segment_card_title : R$string.sports_interval_training_card_title, null, composer, 0, 2);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Iterator<T> it = lxh.X().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                i3 += ((Map) mutableState.getValue()).get(Integer.valueOf(((Number) it.next()).intValue())) == null ? 0 : 1;
            }
            if (!z || i3 <= 1) {
                composer.startReplaceGroup(63966660);
            } else {
                composer.startReplaceGroup(69900990);
                d0Var.Z((Map) mutableState.getValue(), composer, 0);
            }
            composer.endReplaceGroup();
            List<? extends List<SegmentItem>> list = (List) ((Map) mutableState.getValue()).get(d0Var.segmentTypeState.getValue());
            if (list == null) {
                composer.startReplaceGroup(70026198);
            } else {
                composer.startReplaceGroup(70026199);
                d0Var.e0(list, composer, 0);
            }
            composer.endReplaceGroup();
            List list2 = (List) ((Map) mutableState.getValue()).get(d0Var.segmentTypeState.getValue());
            if ((list2 != null ? list2.size() : 0) > 5) {
                composer.startReplaceGroup(70168024);
                d0Var.W(LayoutCardRoot, composer, i2 & 14);
            } else {
                composer.startReplaceGroup(63966660);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit T(d0 d0Var, boolean z) {
        d0Var.k0(z);
        return Unit.INSTANCE;
    }

    public static final Unit U(d0 d0Var, MutableState mutableState, int i, Composer composer, int i2) {
        d0Var.R(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit V(d0 d0Var, MutableState mutableState, int i, Composer composer, int i2) {
        d0Var.R(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit X(d0 d0Var) {
        d0Var.j0(!d0Var.i0());
        return Unit.INSTANCE;
    }

    public static final Unit Y(d0 d0Var, ColumnScope columnScope, int i, Composer composer, int i2) {
        d0Var.W(columnScope, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit a0(final Map map, final d0 d0Var, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyListScope.item$default(LazyRow, null, null, ComposableLambdaKt.composableLambdaInstance(-1889554811, true, new Function3() { // from class: com.oplus.aiunit.vision.pxh
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return com.heytap.sports.record.details.cards.d0.b0(map, d0Var, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit b0(Map map, final d0 d0Var, LazyItemScope item, Composer composer, int i) {
        int i2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        int i3 = 16;
        if ((i & 17) == 16 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1889554811, i, -1, "com.heytap.sports.record.details.cards.SegmentDetailCard.SegmentButtonGroup.<anonymous>.<anonymous>.<anonymous> (SegmentDetailCard.kt:156)");
            }
            Iterator<T> it = lxh.X().iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                if (map.get(Integer.valueOf(iIntValue)) != null) {
                    composer2.startReplaceGroup(-887638478);
                    boolean z = iIntValue == d0Var.segmentTypeState.getValue().intValue();
                    Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 11, null), null, false, 3, null);
                    Object objRememberedValue = composer2.rememberedValue();
                    Composer.Companion companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                    boolean zChangedInstance = composer2.changedInstance(d0Var) | composer2.changed(iIntValue);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.mxh
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.heytap.sports.record.details.cards.d0.c0(this.i, iIntValue);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(ClickableKt.m234clickableO2vRcR0$default(modifierWrapContentSize$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), ColorResources_androidKt.colorResource(z ? R$color.sports_segment_type_button_selected : R$color.sports_segment_type_button_unselected, composer2, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(30)));
                    float f = i3;
                    float f2 = 6;
                    Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(modifierM201backgroundbw27NRU, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2));
                    composer2.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    i2 = i3;
                    TextKt.m1514Text4IGK_g(lxh.F0(eq3.d(composer2, 0), iIntValue, d0Var.isMetric), (Modifier) null, ColorResources_androidKt.colorResource(z ? R$color.sports_segment_type_button_selected_text : R$color.sports_segment_type_button_unselected_text, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                    composer2 = composer;
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                } else {
                    i2 = i3;
                    composer2.startReplaceGroup(-894340027);
                }
                composer2.endReplaceGroup();
                i3 = i2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit c0(d0 d0Var, int i) {
        d0Var.segmentTypeState.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final Unit d0(d0 d0Var, Map map, int i, Composer composer, int i2) {
        d0Var.Z(map, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit f0(d0 d0Var, List list, int i, Composer composer, int i2) {
        d0Var.e0(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit g0(d0 d0Var, List list, int i, Composer composer, int i2) {
        d0Var.e0(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit h0(d0 d0Var, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1254219118, i, -1, "com.heytap.sports.record.details.cards.SegmentDetailCard.initCompose.<anonymous> (SegmentDetailCard.kt:87)");
            }
            SportRecordViewModel mSportRecordViewModel = d0Var.getMSportRecordViewModel();
            MutableState<Map<Integer, List<List<SegmentItem>>>> mutableStateT = mSportRecordViewModel != null ? mSportRecordViewModel.T() : null;
            if (mutableStateT == null) {
                composer.startReplaceGroup(-1773683431);
            } else {
                composer.startReplaceGroup(-1773683430);
                d0Var.R(mutableStateT, composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean i0() {
        return ((Boolean) this.isExpand.getValue()).booleanValue();
    }

    private final void j0(boolean z) {
        this.isExpand.setValue(Boolean.valueOf(z));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void R(final MutableState<Map<Integer, List<List<SegmentItem>>>> mutableState, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-581212635);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mutableState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-581212635, i2, -1, "com.heytap.sports.record.details.cards.SegmentDetailCard.ComposeContent (SegmentDetailCard.kt:95)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(mutableState);
            }
            if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.segmentTypeState);
            }
            if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(Boolean.valueOf(i0()));
            }
            if (mutableState.getValue().isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.rxh
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return com.heytap.sports.record.details.cards.d0.V(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            int i3 = 0;
            List<List<SegmentItem>> list = mutableState.getValue().get(0);
            final boolean z = list == null || list.isEmpty();
            if (this.segmentTypeState.getValue().intValue() == -1) {
                if (z) {
                    int size = lxh.X().size();
                    while (true) {
                        if (i3 < size) {
                            if (mutableState.getValue().get(lxh.X().get(i3)) != null && (!r4.isEmpty())) {
                                this.segmentTypeState.setValue(lxh.X().get(i3));
                                break;
                            }
                            i3++;
                        } else {
                            break;
                        }
                    }
                } else {
                    this.segmentTypeState.setValue(0);
                }
            }
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(-1348130978, true, new Function3() { // from class: com.oplus.aiunit.vision.sxh
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return com.heytap.sports.record.details.cards.d0.S(z, this, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.txh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.d0.U(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void W(final ColumnScope columnScope, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1993399402);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(columnScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1993399402, i2, -1, "com.heytap.sports.record.details.cards.SegmentDetailCard.MoreButton (SegmentDetailCard.kt:258)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(columnScope.align(companion, companion2.getCenterHorizontally()), 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.xxh
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.d0.X(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierM558paddingqDBjuR0$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i0() ? R$string.sports_ski_detail_hide : R$string.sports_ski_detail_more, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_segment_more_button, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_ic_expand, composerStartRestartGroup, 0), (String) null, RotateKt.rotate(SizeKt.m603size3ABfNKs(rowScopeInstance.align(companion, companion2.getTop()), Dp.m4370constructorimpl(24)), i0() ? 180.0f : 0.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            composer2 = composerStartRestartGroup;
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yxh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.d0.Y(this.i, columnScope, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Z(final Map<Integer, ? extends List<? extends List<SegmentItem>>> map, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(113742947);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(map) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(113742947, i2, -1, "com.heytap.sports.record.details.cards.SegmentDetailCard.SegmentButtonGroup (SegmentDetailCard.kt:148)");
            }
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(map) | composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.nxh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.heytap.sports.record.details.cards.d0.a0(map, this, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            LazyDslKt.LazyRow(modifierM558paddingqDBjuR0$default, null, null, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 6, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.oxh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.d0.d0(this.i, map, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void e0(final List<? extends List<SegmentItem>> list, Composer composer, final int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        int i2;
        List list2;
        int i3;
        float f;
        Map<SegmentTableColumnType, Float> map;
        float f2;
        int i4;
        List list3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1649286035);
        int i5 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        int i6 = 16;
        if ((i & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1649286035, i5, -1, "com.heytap.sports.record.details.cards.SegmentDetailCard.Table (SegmentDetailCard.kt:187)");
            }
            if (list.isEmpty() || ((List) CollectionsKt.first((List) list)).isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.vxh
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return com.heytap.sports.record.details.cards.d0.f0(this.i, list, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            int size = i0() ? list.size() : 5;
            ArrayList arrayList = new ArrayList();
            int size2 = list.size();
            for (int i7 = 0; i7 < size2 && i7 < size; i7++) {
                ArrayList arrayList2 = new ArrayList();
                int size3 = list.get(i7).size();
                for (int i8 = 0; i8 < size3 && i8 < 5; i8++) {
                    arrayList2.add(list.get(i7).get(i8));
                }
                arrayList.add(arrayList2);
            }
            Map<SegmentTableColumnType, Float> mapW = lxh.W(arrayList, composerStartRestartGroup, 0);
            int size4 = arrayList.size();
            int i9 = 0;
            while (i9 < size4) {
                List list4 = (List) arrayList.get(i9);
                int i10 = size4;
                if (i9 == 0) {
                    composerStartRestartGroup.startReplaceGroup(546352128);
                    float f3 = i6;
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f3), 0.0f, 8, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    int i11 = i9;
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(102215360);
                    int i12 = 0;
                    for (int size5 = list4.size(); i12 < size5; size5 = size5) {
                        Float f4 = mapW.get(((SegmentItem) list4.get(i12)).getColumnType());
                        Intrinsics.checkNotNull(f4);
                        float fFloatValue = f4.floatValue();
                        Integer num = lxh.E0().get(((SegmentItem) list4.get(i12)).getColumnType());
                        Intrinsics.checkNotNull(num);
                        List list5 = list4;
                        lxh.N(rowScopeInstance, StringResources_androidKt.stringResource(num.intValue(), composerStartRestartGroup, 0), fFloatValue + 8.0f, 0.0f, i12 != 4 ? Alignment.INSTANCE.getCenterStart() : Alignment.INSTANCE.getCenterEnd(), composerStartRestartGroup, 3078);
                        i12++;
                        list4 = list5;
                        i11 = i11;
                    }
                    i2 = i11;
                    i3 = 1;
                    f = 0.0f;
                    list2 = list4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    i2 = i9;
                    list2 = list4;
                    i3 = 1;
                    f = 0.0f;
                    composerStartRestartGroup.startReplaceGroup(537471093);
                }
                composerStartRestartGroup.endReplaceGroup();
                float f5 = 16;
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i3, null), Dp.m4370constructorimpl(f5), 0.0f, Dp.m4370constructorimpl(f5), 0.0f, 10, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                float f6 = f5;
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(1631128951);
                int size6 = list2.size();
                int i13 = 0;
                while (i13 < size6) {
                    SegmentItem segmentItem = (SegmentItem) list2.get(i13);
                    Float f7 = mapW.get(segmentItem.getColumnType());
                    Intrinsics.checkNotNull(f7);
                    float fFloatValue2 = f7.floatValue();
                    String strInvoke = segmentItem.b().invoke(eq3.d(composerStartRestartGroup, 0));
                    if (segmentItem.getColumnType() == SegmentTableColumnType.AVG_PACE) {
                        composerStartRestartGroup.startReplaceGroup(-974343779);
                        map = mapW;
                        list3 = list2;
                        Composer composer2 = composerStartRestartGroup;
                        f2 = f6;
                        i4 = i13;
                        rowScopeInstance2 = rowScopeInstance2;
                        lxh.P(rowScopeInstance2, strInvoke, segmentItem.getIsBest(), (float) segmentItem.getValue(), fFloatValue2 + 8.0f, 0.0f, i13 != 4 ? Alignment.INSTANCE.getCenterStart() : Alignment.INSTANCE.getCenterEnd(), composer2, 196614);
                        composerStartRestartGroup = composer2;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        map = mapW;
                        f2 = f6;
                        i4 = i13;
                        list3 = list2;
                        composerStartRestartGroup.startReplaceGroup(-973876423);
                        float f8 = fFloatValue2 + 8.0f;
                        Alignment.Companion companion3 = Alignment.INSTANCE;
                        lxh.U(rowScopeInstance2, strInvoke, f8, 0.0f, i4 != 4 ? companion3.getCenterStart() : companion3.getCenterEnd(), composerStartRestartGroup, 3078);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    i13 = i4 + 1;
                    mapW = map;
                    f6 = f2;
                    list2 = list3;
                }
                float f9 = f6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                lxh.L(null, PaddingKt.m551PaddingValuesa9UjIt4$default(Dp.m4370constructorimpl(f9), 0.0f, Dp.m4370constructorimpl(f9), 0.0f, 10, null), composerStartRestartGroup, 48, 1);
                i9 = i2 + 1;
                size4 = i10;
                mapW = mapW;
                i6 = 16;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.wxh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.d0.g0(this.i, list, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        this.isMetric = !fwk.L();
        super.k(context, cardView);
    }

    public final void k0(boolean isSegmentType) {
        Context mContext = getMContext();
        Activity activity = mContext instanceof Activity ? (Activity) mContext : null;
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) SegmentDetailsActivity.class);
            intent.putExtra("is_segment", isSegmentType);
            intent.putExtras(activity.getIntent());
            activity.startActivity(intent);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @Nullable
    public Object o(@NotNull Continuation<? super Unit> continuation) {
        j0(true);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1254219118, true, new Function2() { // from class: com.oplus.aiunit.vision.qxh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.d0.h0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
