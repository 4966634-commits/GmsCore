package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.sports.fatmax.FatMaxEvaluateTrend;
import com.heytap.sports.fatmax.FatMaxTrendPage;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "currentHr", "compareHr", "Lcom/heytap/sports/fatmax/FatMaxEvaluateTrend;", "f", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/sports/fatmax/FatMaxEvaluateTrend;", "previous", "current", "g", "(II)Lcom/heytap/sports/fatmax/FatMaxEvaluateTrend;", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "page", DBBloodSugar.TREND, "e", "(Lcom/heytap/sports/fatmax/FatMaxTrendPage;Lcom/heytap/sports/fatmax/FatMaxEvaluateTrend;)I", "d", "(Lcom/heytap/sports/fatmax/FatMaxEvaluateTrend;)I", "", "b", "(Lcom/heytap/sports/fatmax/FatMaxTrendPage;Lcom/heytap/sports/fatmax/FatMaxEvaluateTrend;Landroidx/compose/runtime/Composer;I)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEvaluateCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EvaluateCard.kt\ncom/heytap/sports/fatmax/EvaluateCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,129:1\n154#2:130\n154#2:131\n164#2:132\n154#2:133\n164#2:169\n164#2:170\n154#2:171\n154#2:172\n74#3,6:134\n80#3:168\n84#3:177\n78#4,11:140\n91#4:176\n456#5,8:151\n464#5,3:165\n467#5,3:173\n3737#6,6:159\n*S KotlinDebug\n*F\n+ 1 EvaluateCard.kt\ncom/heytap/sports/fatmax/EvaluateCardKt\n*L\n95#1:130\n96#1:131\n98#1:132\n98#1:133\n109#1:169\n110#1:170\n118#1:171\n125#1:172\n92#1:134,6\n92#1:168\n92#1:177\n92#1:140,11\n92#1:176\n92#1:151,8\n92#1:165,3\n92#1:173,3\n92#1:159,6\n*E\n"})
/* loaded from: classes7.dex */
public final class sz6 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FatMaxEvaluateTrend.values().length];
            try {
                iArr[FatMaxEvaluateTrend.UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FatMaxEvaluateTrend.FLAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FatMaxEvaluateTrend.DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FatMaxTrendPage.values().length];
            try {
                iArr2[FatMaxTrendPage.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[FatMaxTrendPage.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void b(@NotNull final FatMaxTrendPage page, @Nullable final FatMaxEvaluateTrend fatMaxEvaluateTrend, @Nullable Composer composer, final int i) {
        int i2;
        String strStringResource;
        String strStringResource2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(page, "page");
        Composer composerStartRestartGroup = composer.startRestartGroup(2065896332);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(page.ordinal()) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(fatMaxEvaluateTrend == null ? -1 : fatMaxEvaluateTrend.ordinal()) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2065896332, i2, -1, "com.heytap.sports.fatmax.EvaluateCard (EvaluateCard.kt:81)");
            }
            if (fatMaxEvaluateTrend == null) {
                composerStartRestartGroup.startReplaceGroup(-1763557294);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_no_data, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                strStringResource = "--";
            } else {
                composerStartRestartGroup.startReplaceGroup(-1763450902);
                strStringResource = StringResources_androidKt.stringResource(e(page, fatMaxEvaluateTrend), composerStartRestartGroup, 0);
                strStringResource2 = StringResources_androidKt.stringResource(d(fatMaxEvaluateTrend), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            String str = strStringResource2;
            String str2 = strStringResource;
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            float f2 = 16;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(24)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl((float) 14.5d), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            String strStringResource3 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_fat_max_trend_evaluate_card, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(14);
            FontFamily fontFamilyC = wyk.c(0, 1, null);
            int i3 = com.heytap.health.base.R$color.lib_base_black_90alpha;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(strStringResource3, (Modifier) null, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, fontFamilyC, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl((float) 12.5d), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl((float) 0.33d)), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_color_black, composer2, 0), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composer2, 0);
            TextKt.m1514Text4IGK_g(str2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(i3, composer2, 0), TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 130992);
            TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 130992);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rz6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sz6.c(page, fatMaxEvaluateTrend, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(FatMaxTrendPage fatMaxTrendPage, FatMaxEvaluateTrend fatMaxEvaluateTrend, int i, Composer composer, int i2) {
        b(fatMaxTrendPage, fatMaxEvaluateTrend, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final int d(FatMaxEvaluateTrend fatMaxEvaluateTrend) {
        int i = a.$EnumSwitchMapping$0[fatMaxEvaluateTrend.ordinal()];
        if (i == 1) {
            return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_up_desc;
        }
        if (i == 2) {
            return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_flat_desc;
        }
        if (i == 3) {
            return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_down_desc;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int e(FatMaxTrendPage fatMaxTrendPage, FatMaxEvaluateTrend fatMaxEvaluateTrend) {
        int i = a.$EnumSwitchMapping$1[fatMaxTrendPage.ordinal()];
        if (i == 1) {
            int i2 = a.$EnumSwitchMapping$0[fatMaxEvaluateTrend.ordinal()];
            if (i2 == 1) {
                return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_up_week;
            }
            if (i2 == 2) {
                return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_flat_week;
            }
            if (i2 == 3) {
                return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_down_week;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i != 2) {
            int i3 = a.$EnumSwitchMapping$0[fatMaxEvaluateTrend.ordinal()];
            if (i3 == 1) {
                return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_up_day;
            }
            if (i3 == 2) {
                return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_flat_day;
            }
            if (i3 == 3) {
                return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_down_day;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i4 = a.$EnumSwitchMapping$0[fatMaxEvaluateTrend.ordinal()];
        if (i4 == 1) {
            return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_up_month;
        }
        if (i4 == 2) {
            return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_flat_month;
        }
        if (i4 == 3) {
            return com.heytap.sports.R$string.sports_fat_max_trend_evaluate_down_month;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public static final FatMaxEvaluateTrend f(@Nullable Integer num, @Nullable Integer num2) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (num2 != null) {
                return g(num2.intValue(), iIntValue);
            }
        }
        return null;
    }

    public static final FatMaxEvaluateTrend g(int i, int i2) {
        return i2 > i ? FatMaxEvaluateTrend.UP : i2 < i ? FatMaxEvaluateTrend.DOWN : FatMaxEvaluateTrend.FLAT;
    }
}
