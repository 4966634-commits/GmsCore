package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.TennisBattingSpeedCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.fwk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR.\u0010\"\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001f0\u001d0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/heytap/sports/record/details/cards/TennisBattingSpeedCard;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "index", UserInfo.SEX_OTHER, "(I)I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "preview", "J", "(ZLandroidx/compose/runtime/Composer;II)V", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOneTimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "Landroidx/compose/runtime/MutableState;", "Lkotlin/Pair;", "", "", "u", "Landroidx/compose/runtime/MutableState;", "data", "v", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTennisBattingSpeedCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TennisBattingSpeedCard.kt\ncom/heytap/sports/record/details/cards/TennisBattingSpeedCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,163:1\n1225#2,6:164\n1225#2,6:211\n1225#2,6:217\n1225#2,6:223\n86#3,7:170\n93#3:205\n97#3:210\n78#4,11:177\n91#4:209\n456#5,8:188\n464#5,3:202\n467#5,3:206\n3737#6,6:196\n470#7:229\n470#7:230\n470#7:231\n470#7:232\n470#7:233\n*S KotlinDebug\n*F\n+ 1 TennisBattingSpeedCard.kt\ncom/heytap/sports/record/details/cards/TennisBattingSpeedCard\n*L\n85#1:164,6\n101#1:211,6\n110#1:217,6\n111#1:223,6\n90#1:170,7\n90#1:205\n90#1:210\n90#1:177,11\n90#1:209\n90#1:188,8\n90#1:202,3\n90#1:206,3\n90#1:196,6\n127#1:229\n128#1:230\n129#1:231\n130#1:232\n131#1:233\n*E\n"})
/* loaded from: classes7.dex */
public final class TennisBattingSpeedCard extends e0 {
    public static final int w = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public MutableState<Pair<String, List<Integer>>> data;

    public TennisBattingSpeedCard(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.data = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TuplesKt.to(GLUtils.VERSION_UNKNOWN, ArraysKt.toList(new int[20])), null, 2, null);
    }

    public static final String K(int i, double d) {
        return c3d.h((int) Math.ceil(d));
    }

    public static final Unit L(TennisBattingSpeedCard tennisBattingSpeedCard, boolean z, int i, int i2, Composer composer, int i3) throws Resources.NotFoundException, NumberFormatException {
        tennisBattingSpeedCard.J(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final String M(float f, int i, double d) {
        return c3d.h((int) (i * f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int index) {
        if (index >= 0 && index < 4) {
            return Color.parseColor("#ff29CD68");
        }
        if (4 <= index && index < 8) {
            return Color.parseColor("#ff86D81E");
        }
        if (8 <= index && index < 12) {
            return Color.parseColor("#ffFFC30E");
        }
        if (12 <= index && index < 16) {
            return Color.parseColor("#ffFF8C19");
        }
        if (16 > index || index >= 20) {
            return 0;
        }
        return Color.parseColor("#ffF13B3B");
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit P(final TennisBattingSpeedCard tennisBattingSpeedCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(425057236, i, -1, "com.heytap.sports.record.details.cards.TennisBattingSpeedCard.initCompose.<anonymous> (TennisBattingSpeedCard.kt:77)");
            }
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(-1912022533, true, new Function3() { // from class: com.oplus.aiunit.vision.n5n
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TennisBattingSpeedCard.Q(this.i, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Q(TennisBattingSpeedCard tennisBattingSpeedCard, ColumnScope LayoutCardRoot, Composer composer, int i) throws Resources.NotFoundException, NumberFormatException {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1912022533, i, -1, "com.heytap.sports.record.details.cards.TennisBattingSpeedCard.initCompose.<anonymous>.<anonymous> (TennisBattingSpeedCard.kt:78)");
            }
            tennisBattingSpeedCard.J(false, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void J(boolean z, @Nullable Composer composer, final int i, final int i2) throws Resources.NotFoundException, NumberFormatException {
        boolean z2;
        int i3;
        final boolean z3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2055909324);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (composerStartRestartGroup.changed(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        int i5 = i3;
        if ((i5 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z3 = z2;
            composer2 = composerStartRestartGroup;
        } else {
            boolean z4 = i4 != 0 ? false : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2055909324, i5, -1, "com.heytap.sports.record.details.cards.TennisBattingSpeedCard.SwingSpeedCard (TennisBattingSpeedCard.kt:83)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.data);
            }
            SportCardComposeKt.h0(R$string.sports_record_tennis_speed_card_title, null, composerStartRestartGroup, 0, 2);
            boolean zL = fwk.L();
            String strO = fwk.o(this.data.getValue().getFirst());
            cwk.Companion companion2 = cwk.INSTANCE;
            Intrinsics.checkNotNull(strO);
            Float floatOrNull = StringsKt.toFloatOrNull(strO);
            String strH = companion2.h(floatOrNull != null ? (int) floatOrNull.floatValue() : 0);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion3);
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
            SportCardComposeKt.O(RowScopeInstance.INSTANCE, StringResources_androidKt.stringResource(R$string.sports_tennis_max_swing, composerStartRestartGroup, 0), strO, strH, null, composerStartRestartGroup, 6, 8);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            ArrayList arrayList = new ArrayList();
            final float f = zL ? 20.0f : 40.0f;
            float f2 = zL ? 5.0f : 10.0f;
            List<Integer> second = this.data.getValue().getSecond();
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new TennisBattingSpeedCard$SwingSpeedCard$yAxisMaxNumber$1$1(this);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            float fA0 = SportCardComposeKt.A0(second, arrayList, f2, (Function1) objRememberedValue2);
            float[] fArr = new float[6];
            for (int i6 = 0; i6 < 6; i6++) {
                fArr[i6] = i6 * f;
            }
            boolean zChanged = composerStartRestartGroup.changed(f);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.o5n
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TennisBattingSpeedCard.M(f, ((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function2 function2 = (Function2) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function2() { // from class: com.oplus.aiunit.vision.p5n
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TennisBattingSpeedCard.K(((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            z3 = z4;
            SportCardComposeKt.r0(z3, arrayList, fArr, fA0, f, function2, (Function2) objRememberedValue4, composerStartRestartGroup, (i5 & 14) | 1572864);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.q5n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TennisBattingSpeedCard.L(this.i, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(this.oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData != null) {
            RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
            boolean zL = fwk.L();
            List<Integer> bsTennisSpeed = zL ? runExtra.getBsTennisSpeed() : runExtra != null ? runExtra.getTennisSpeed() : null;
            MutableState<Pair<String, List<Integer>>> mutableState = this.data;
            String strH = c3d.h(BigDecimal.valueOf(Math.min(sportMetaData.getBestPace() == 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : sportMetaData.getBestPace() / 10.0d, 200.0d)).setScale(0, RoundingMode.DOWN).intValue());
            if (bsTennisSpeed == null || !(!bsTennisSpeed.isEmpty())) {
                if (zL) {
                    if (cardView != null) {
                        cardView.setVisibility(8);
                    }
                    l(false);
                    return;
                } else {
                    SportChartDataViewModel viewModel = getViewModel();
                    List<Integer> listH0 = viewModel != null ? viewModel.h0(this.oneTimeSport.getData()) : null;
                    List<Integer> list = listH0;
                    if (list != null && !list.isEmpty()) {
                        bsTennisSpeed = listH0;
                    }
                }
            }
            mutableState.setValue(new Pair<>(strH, bsTennisSpeed));
            return;
        }
        if (cardView != null) {
            cardView.setVisibility(8);
        }
        l(false);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(425057236, true, new Function2() { // from class: com.oplus.aiunit.vision.m5n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TennisBattingSpeedCard.P(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
