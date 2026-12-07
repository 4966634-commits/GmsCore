package com.heytap.health.sleep.description;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.description.SleepEnvironNoiseDescriptionActivity;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.pt8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/sleep/description/SleepEnvironNoiseDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", "allowViewSizeControl", "()Z", "Landroidx/appcompat/app/AppCompatActivity;", "attachedActivity", "sa", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/compose/runtime/Composer;I)V", "va", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepEnvironNoiseDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepEnvironNoiseDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepEnvironNoiseDescriptionActivity\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,107:1\n73#2,7:108\n80#2:143\n84#2:148\n74#2,6:153\n80#2:187\n84#2:196\n78#3,11:115\n91#3:147\n78#3,11:159\n91#3:195\n456#4,8:126\n464#4,3:140\n467#4,3:144\n456#4,8:170\n464#4,3:184\n467#4,3:192\n3737#5,6:134\n3737#5,6:178\n154#6:149\n154#6:150\n154#6:151\n154#6:152\n154#6:188\n154#6:189\n154#6:190\n154#6:191\n*S KotlinDebug\n*F\n+ 1 SleepEnvironNoiseDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepEnvironNoiseDescriptionActivity\n*L\n49#1:108,7\n49#1:143\n49#1:148\n60#1:153,6\n60#1:187\n60#1:196\n49#1:115,11\n49#1:147\n60#1:159,11\n60#1:195\n49#1:126,8\n49#1:140,3\n49#1:144,3\n60#1:170,8\n60#1:184,3\n60#1:192,3\n49#1:134,6\n60#1:178,6\n60#1:149\n61#1:150\n62#1:151\n63#1:152\n72#1:188\n80#1:189\n89#1:190\n97#1:191\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepEnvironNoiseDescriptionActivity extends BaseActivity {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ta(SleepEnvironNoiseDescriptionActivity sleepEnvironNoiseDescriptionActivity, AppCompatActivity appCompatActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1453646733, i, -1, "com.heytap.health.sleep.description.SleepEnvironNoiseDescriptionActivity.ContentView.<anonymous>.<anonymous> (SleepEnvironNoiseDescriptionActivity.kt:52)");
            }
            sleepEnvironNoiseDescriptionActivity.va(appCompatActivity, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ua(SleepEnvironNoiseDescriptionActivity sleepEnvironNoiseDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepEnvironNoiseDescriptionActivity.sa(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit wa(SleepEnvironNoiseDescriptionActivity sleepEnvironNoiseDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepEnvironNoiseDescriptionActivity.va(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit xa(SleepEnvironNoiseDescriptionActivity sleepEnvironNoiseDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-995076483, i, -1, "com.heytap.health.sleep.description.SleepEnvironNoiseDescriptionActivity.onCreate.<anonymous> (SleepEnvironNoiseDescriptionActivity.kt:34)");
            }
            sleepEnvironNoiseDescriptionActivity.sa(sleepEnvironNoiseDescriptionActivity, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-995076483, true, new Function2() { // from class: com.oplus.aiunit.vision.n3j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SleepEnvironNoiseDescriptionActivity.xa(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void sa(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        final AppCompatActivity appCompatActivity;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1340247095);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            appCompatActivity = attachedActivity;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1340247095, i2, -1, "com.heytap.health.sleep.description.SleepEnvironNoiseDescriptionActivity.ContentView (SleepEnvironNoiseDescriptionActivity.kt:47)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            String string = attachedActivity.getString(R$string.health_sleep_environ_noise);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pt8.n(attachedActivity, true, string, composerStartRestartGroup, (i2 & 14) | 48);
            appCompatActivity = attachedActivity;
            pt8.i(null, appCompatActivity, ComposableLambdaKt.rememberComposableLambda(-1453646733, true, new Function2() { // from class: com.oplus.aiunit.vision.o3j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepEnvironNoiseDescriptionActivity.ta(this.i, attachedActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 112) | RendererCapabilities.DECODER_SUPPORT_MASK, 1);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.p3j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepEnvironNoiseDescriptionActivity.ua(this.i, appCompatActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void va(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1883256629);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1883256629, i2, -1, "com.heytap.health.sleep.description.SleepEnvironNoiseDescriptionActivity.Description (SleepEnvironNoiseDescriptionActivity.kt:58)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(dv0.c(companion), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(40));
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
            String string = attachedActivity.getString(R$string.health_sleep_phone_measure_description_tip1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            long sp = TextUnitKt.getSp(16);
            int i3 = R$color.health_base_black;
            long jColorResource = ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(string, (Modifier) null, jColorResource, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            float f2 = 8;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composer2, 6);
            String string2 = attachedActivity.getString(R$string.health_sleep_environ_noise_description_tip1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            long sp2 = TextUnitKt.getSp(14);
            int i4 = R$color.health_base_black_55alpha;
            TextKt.m1514Text4IGK_g(string2, (Modifier) null, ColorResources_androidKt.colorResource(i4, composer2, 0), sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(30)), composer2, 6);
            String string3 = attachedActivity.getString(R$string.health_sleep_environ_noise_description_tip2);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            long sp3 = TextUnitKt.getSp(16);
            long jColorResource2 = ColorResources_androidKt.colorResource(i3, composer2, 0);
            Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextKt.m1514Text4IGK_g(string3, (Modifier) null, jColorResource2, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composer2, 6);
            String string4 = attachedActivity.getString(R$string.health_sleep_environ_noise_description_tip3);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            TextKt.m1514Text4IGK_g(string4, (Modifier) null, ColorResources_androidKt.colorResource(i4, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composer2, 6);
            String string5 = attachedActivity.getString(R$string.health_sleep_environ_noise_description_tip4);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            TextKt.m1514Text4IGK_g(string5, (Modifier) null, ColorResources_androidKt.colorResource(i4, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.q3j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepEnvironNoiseDescriptionActivity.wa(this.i, attachedActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
