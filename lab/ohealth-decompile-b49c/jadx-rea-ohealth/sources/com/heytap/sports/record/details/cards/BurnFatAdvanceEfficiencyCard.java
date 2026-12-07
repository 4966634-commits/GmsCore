package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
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
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$color;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.cards.BurnFatAdvanceEfficiencyCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.ibh;
import com.oplus.aiunit.vision.ni7;
import com.oplus.aiunit.vision.nk8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\f*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00101¨\u00064"}, d2 = {"Lcom/heytap/sports/record/details/cards/BurnFatAdvanceEfficiencyCard;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "", "value", "b0", "(F)F", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "M", "(Landroidx/compose/runtime/Composer;I)V", "", "minuteUnit", UserInfo.SEX_OTHER, "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "t", "Landroidx/compose/runtime/MutableState;", "chartList", "", "u", "J", "duration", "Lcom/heytap/databaseengine/model/RunExtra;", "v", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "w", UserInfo.SEX_FEMALE, "maxHr", "", "x", "I", "proportion", "y", "Ljava/lang/String;", "fatLossDur", "totalDur", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBurnFatAdvanceEfficiencyCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BurnFatAdvanceEfficiencyCard.kt\ncom/heytap/sports/record/details/cards/BurnFatAdvanceEfficiencyCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,184:1\n1225#2,6:185\n1225#2,6:237\n1225#2,6:243\n1225#2,6:249\n154#3:191\n154#3:192\n154#3:193\n154#3:229\n154#3:230\n74#4,6:194\n80#4:228\n84#4:235\n78#5,11:200\n91#5:234\n456#6,8:211\n464#6,3:225\n467#6,3:231\n3737#7,6:219\n77#8:236\n*S KotlinDebug\n*F\n+ 1 BurnFatAdvanceEfficiencyCard.kt\ncom/heytap/sports/record/details/cards/BurnFatAdvanceEfficiencyCard\n*L\n100#1:185,6\n158#1:237,6\n168#1:243,6\n173#1:249,6\n105#1:191\n108#1:192\n110#1:193\n125#1:229\n131#1:230\n101#1:194,6\n101#1:228\n101#1:235\n101#1:200,11\n101#1:234\n101#1:211,8\n101#1:225,3\n101#1:231,3\n101#1:219,6\n149#1:236\n*E\n"})
/* loaded from: classes7.dex */
public final class BurnFatAdvanceEfficiencyCard extends e0 {

    /* renamed from: x, reason: from kotlin metadata */
    public int proportion;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<TimeStampedData>> chartList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ArrayList(), null, 2, null);

    /* renamed from: u, reason: from kotlin metadata */
    public long duration = 120000;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public RunExtra runExtra = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);

    /* renamed from: w, reason: from kotlin metadata */
    public float maxHr = 40.0f;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public String fatLossDur = "--";

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public String totalDur = "--";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit N(BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard, int i, Composer composer, int i2) {
        burnFatAdvanceEfficiencyCard.M(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final float P(Float f, Float f2) {
        if (f != null) {
            return 40.0f;
        }
        if (f2 == null) {
            return 0.0f;
        }
        float fFloatValue = f2.floatValue();
        if (fFloatValue > 200.0f) {
            return 220.0f;
        }
        if (fFloatValue > 160.0f) {
            return 200.0f;
        }
        return fFloatValue > 100.0f ? 160.0f : 100.0f;
    }

    public static final String Q(String str, int i, double d, double d2) {
        int i2 = (int) ((d * d2) / 60000);
        if (i != 0) {
            return String.valueOf(i2);
        }
        return i2 + str;
    }

    public static final String R(int i, double d) {
        return c3d.h((int) d);
    }

    public static final Unit S(BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard, String str, int i, Composer composer, int i2) {
        burnFatAdvanceEfficiencyCard.O(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float b0(float value) {
        return Math.min(Math.max(value, 40.0f), 220.0f);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c0(BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(688819476, i, -1, "com.heytap.sports.record.details.cards.BurnFatAdvanceEfficiencyCard.initCompose.<anonymous> (BurnFatAdvanceEfficiencyCard.kt:95)");
            }
            burnFatAdvanceEfficiencyCard.M(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit d0(final BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard, LifecycleOwner lifecycleOwner, OneTimeSport oneTimeSport) {
        LiveData<List<TimeStampedData>> liveDataQ;
        final SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport != null ? oneTimeSport.getMetaData() : null, SportMetaData.class);
        if (sportMetaData == null) {
            return Unit.INSTANCE;
        }
        if (sportMetaData.getTotalTime() > 0) {
            burnFatAdvanceEfficiencyCard.duration = sportMetaData.getTotalTime();
        }
        RunExtra runExtra = (RunExtra) nk8.a(sportMetaData.getRunExtra(), RunExtra.class);
        if (runExtra != null) {
            burnFatAdvanceEfficiencyCard.runExtra = runExtra;
        }
        SportChartDataViewModel viewModel = burnFatAdvanceEfficiencyCard.getViewModel();
        if (viewModel != null && (liveDataQ = viewModel.Q()) != null) {
            liveDataQ.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.f42
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BurnFatAdvanceEfficiencyCard.e0(this.i, sportMetaData, (List) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static final Unit e0(BurnFatAdvanceEfficiencyCard burnFatAdvanceEfficiencyCard, SportMetaData sportMetaData, List list) {
        burnFatAdvanceEfficiencyCard.s().add(BuildersKt__Builders_commonKt.launch$default(burnFatAdvanceEfficiencyCard.r(), null, null, new BurnFatAdvanceEfficiencyCard$renderView$1$1$2$1(list, burnFatAdvanceEfficiencyCard, sportMetaData, null), 3, null));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void M(Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1313619232);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1313619232, i2, -1, "com.heytap.sports.record.details.cards.BurnFatAdvanceEfficiencyCard.ComposeContent (BurnFatAdvanceEfficiencyCard.kt:98)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.chartList);
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            float f2 = 12;
            float f3 = 14;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 0.0f, 8, null), ColorResources_androidKt.colorResource(R$color.sports_record_detail_card, composerStartRestartGroup, 0), RoundedCornerShapeKt.m824RoundedCornerShapea9UjIt4(Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3))), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(20), 7, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ibh.i(StringResources_androidKt.stringResource(R$string.sports_record_burn_fat_efficiency, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(ni7.a.a(this.proportion), composerStartRestartGroup, 0), this.proportion, composerStartRestartGroup, 0);
            if (this.chartList.getValue().isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-664927764);
            } else {
                composerStartRestartGroup.startReplaceGroup(-659950094);
                O(StringResources_androidKt.stringResource(R$string.sports_minute, composerStartRestartGroup, 0), composerStartRestartGroup, (i2 << 3) & 112);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_advanced_burn_fat_total_time, new Object[]{this.totalDur}, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 12, null), ColorResources_androidKt.colorResource(R$color.sports_fat_card_tv_color, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 131056);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_advanced_burn_fat_best_time, new Object[]{this.fatLossDur}, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null), ColorKt.Color(4294947584L), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3504, 0, 131056);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.e42
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BurnFatAdvanceEfficiencyCard.N(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void O(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(852440852);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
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
                ComposerKt.traceEventStart(852440852, i2, -1, "com.heytap.sports.record.details.cards.BurnFatAdvanceEfficiencyCard.HeartRateLineChart (BurnFatAdvanceEfficiencyCard.kt:139)");
            }
            List<? extends TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) this.chartList.getValue());
            long timestamp = (mutableList.isEmpty() || ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp() <= this.duration) ? this.duration : ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp();
            int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.sports_black_ap_20, composerStartRestartGroup, 0));
            int color = ((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getColor(R$color.sports_chart_in_mask_color);
            int iM2113toArgb8_81llA2 = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.sports_chart_mask_color, composerStartRestartGroup, 0));
            float fatBurningHrmMax = this.runExtra.getFatBurningHrmMax();
            float fatBurningHrmMin = this.runExtra.getFatBurningHrmMin();
            float unit = timestamp / ((float) TimeUnit.SECOND.getUnit());
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            float fU = sportChartDataUtils.u(timestamp) * 60.0f;
            float fI = sportChartDataUtils.i(mutableList);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function2() { // from class: com.oplus.aiunit.vision.g42
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Float.valueOf(BurnFatAdvanceEfficiencyCard.P((Float) obj, (Float) obj2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function2 function2 = (Function2) objRememberedValue;
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function3() { // from class: com.oplus.aiunit.vision.h42
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return BurnFatAdvanceEfficiencyCard.Q(str, ((Integer) obj).intValue(), ((Double) obj2).doubleValue(), ((Double) obj3).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function3 function3 = (Function3) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.i42
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BurnFatAdvanceEfficiencyCard.R(((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composer2 = composerStartRestartGroup;
            SportCardComposeKt.Q(iM2113toArgb8_81llA, color, iM2113toArgb8_81llA2, fatBurningHrmMax, fatBurningHrmMin, 100, unit, fU, fI, mutableList, null, function2, function3, (Function2) objRememberedValue3, composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 3120, 1024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.j42
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BurnFatAdvanceEfficiencyCard.S(this.i, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        SportRecordViewModel mSportRecordViewModel;
        MutableLiveData<OneTimeSport> mutableLiveDataP;
        super.k(context, cardView);
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner == null || (mSportRecordViewModel = getMSportRecordViewModel()) == null || (mutableLiveDataP = mSportRecordViewModel.P()) == null) {
            return;
        }
        mutableLiveDataP.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.d42
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BurnFatAdvanceEfficiencyCard.d0(this.i, lifecycleOwner, (OneTimeSport) obj);
            }
        }));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_HEART_RATE);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(688819476, true, new Function2() { // from class: com.oplus.aiunit.vision.c42
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BurnFatAdvanceEfficiencyCard.c0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
