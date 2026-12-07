package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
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
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepSettingForWatchActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepSettingForWatchViewModel;
import com.heytap.sporthealth.blib.weiget.COUISwitchExKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingForWatchActivity;", "activity", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingForWatchViewModel;", "viewModel", "", "e", "(Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingForWatchActivity;Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingForWatchViewModel;Landroidx/compose/runtime/Composer;I)V", "settings_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepSettingForWatchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepSettingForWatchActivity.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingForWatchActivityKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,116:1\n73#2,7:117\n80#2:152\n74#2,6:154\n80#2:188\n84#2:215\n84#2:220\n78#3,11:124\n78#3,11:160\n91#3:214\n91#3:219\n456#4,8:135\n464#4,3:149\n456#4,8:171\n464#4,3:185\n467#4,3:211\n467#4,3:216\n3737#5,6:143\n3737#5,6:179\n154#6:153\n154#6:195\n164#6:196\n154#6:203\n164#6:204\n1225#7,6:189\n1225#7,6:197\n1225#7,6:205\n*S KotlinDebug\n*F\n+ 1 SleepSettingForWatchActivity.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingForWatchActivityKt\n*L\n50#1:117,7\n50#1:152\n57#1:154,6\n57#1:188\n57#1:215\n50#1:220\n50#1:124,11\n57#1:160,11\n57#1:214\n50#1:219\n50#1:135,8\n50#1:149,3\n57#1:171,8\n57#1:185,3\n57#1:211,3\n50#1:216,3\n50#1:143,6\n57#1:179,6\n62#1:153\n79#1:195\n80#1:196\n97#1:203\n98#1:204\n69#1:189,6\n88#1:197,6\n106#1:205,6\n*E\n"})
/* loaded from: classes11.dex */
public final class xbj {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void e(@NotNull final SleepSettingForWatchActivity activity, @NotNull final SleepSettingForWatchViewModel viewModel, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1348906944);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(activity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1348906944, i2, -1, "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepSettingForWatch (SleepSettingForWatchActivity.kt:47)");
            }
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = activity.getString(com.heytap.health.settings.R$string.settings_bedtime_mode);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mqc.d(activity, string, composerStartRestartGroup, i2 & 14);
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.settings.R$drawable.settings_device_bedtime_mode, composerStartRestartGroup, 0), "", SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), (Alignment) null, ContentScale.INSTANCE.getFillWidth(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 25008, 104);
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(dv0.c(ScrollKt.verticalScroll$default(companion, scrollStateRememberScrollState, false, null, false, 14, null)), Dp.m4370constructorimpl(24));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            String string2 = activity.getString(com.heytap.health.settings.R$string.settings_sleep_mode_open_now);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = activity.getString(com.heytap.health.settings.R$string.settings_sleep_mode_open_now_desc);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Object value = LiveDataAdapterKt.observeAsState(viewModel.p(), composerStartRestartGroup, 0).getValue();
            Intrinsics.checkNotNull(value);
            Pair pair = (Pair) value;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.tbj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return xbj.f(viewModel, (COUISwitch) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pyl.e(modifierFillMaxWidth$default, string2, string3, pair, false, (Function1) objRememberedValue, composerStartRestartGroup, 6, 16);
            float f = 8;
            float f2 = (float) 0.3d;
            DividerKt.m1316DivideroMI9zvI(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 5, null), Dp.m4370constructorimpl(f2)), ColorKt.Color(4294178038L), null, 2, null), 0L, 0.0f, 0.0f, composerStartRestartGroup, 6, 14);
            String string4 = activity.getString(com.heytap.health.settings.R$string.settings_sleep_mode_ai);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = activity.getString(com.heytap.health.settings.R$string.settings_sleep_mode_ai_desc);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            Object value2 = LiveDataAdapterKt.observeAsState(viewModel.r(), composerStartRestartGroup, 0).getValue();
            Intrinsics.checkNotNull(value2);
            Pair pair2 = (Pair) value2;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ubj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return xbj.g(viewModel, (COUISwitch) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            pyl.e(modifierFillMaxWidth$default, string4, string5, pair2, false, (Function1) objRememberedValue2, composerStartRestartGroup, 6, 16);
            DividerKt.m1316DivideroMI9zvI(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 5, null), Dp.m4370constructorimpl(f2)), ColorKt.Color(4294178038L), null, 2, null), 0L, 0.0f, 0.0f, composerStartRestartGroup, 6, 14);
            composerStartRestartGroup = composerStartRestartGroup;
            String string6 = activity.getString(com.heytap.health.settings.R$string.settings_sleep_mode_rest);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String string7 = activity.getString(com.heytap.health.settings.R$string.settings_sleep_mode_rest_desc);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            Object value3 = LiveDataAdapterKt.observeAsState(viewModel.s(), composerStartRestartGroup, 0).getValue();
            Intrinsics.checkNotNull(value3);
            Pair pair3 = (Pair) value3;
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModel);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.vbj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return xbj.h(viewModel, (COUISwitch) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            pyl.e(modifierFillMaxWidth$default, string6, string7, pair3, false, (Function1) objRememberedValue3, composerStartRestartGroup, 6, 16);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wbj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return xbj.i(activity, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f(SleepSettingForWatchViewModel sleepSettingForWatchViewModel, COUISwitch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!sleepSettingForWatchViewModel.t()) {
            COUISwitchExKt.a(it);
        }
        sleepSettingForWatchViewModel.v();
        return Unit.INSTANCE;
    }

    public static final Unit g(SleepSettingForWatchViewModel sleepSettingForWatchViewModel, COUISwitch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!sleepSettingForWatchViewModel.t()) {
            COUISwitchExKt.a(it);
        }
        sleepSettingForWatchViewModel.w();
        return Unit.INSTANCE;
    }

    public static final Unit h(SleepSettingForWatchViewModel sleepSettingForWatchViewModel, COUISwitch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!sleepSettingForWatchViewModel.t()) {
            COUISwitchExKt.a(it);
        }
        sleepSettingForWatchViewModel.x();
        return Unit.INSTANCE;
    }

    public static final Unit i(SleepSettingForWatchActivity sleepSettingForWatchActivity, SleepSettingForWatchViewModel sleepSettingForWatchViewModel, int i, Composer composer, int i2) {
        e(sleepSettingForWatchActivity, sleepSettingForWatchViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
