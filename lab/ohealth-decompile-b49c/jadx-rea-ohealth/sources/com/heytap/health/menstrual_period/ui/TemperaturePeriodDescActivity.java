package com.heytap.health.menstrual_period.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$drawable;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.ui.TemperaturePeriodDescActivity;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k9n;
import com.oplus.aiunit.vision.mqc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/menstrual_period/TemperaturePeriodDescActivity")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/TemperaturePeriodDescActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "allowViewSizeControl", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "va", "(Landroidx/compose/runtime/Composer;I)V", "", "desc1", "desc2", "", "drawableId", "Landroidx/compose/ui/text/TextStyle;", "contentStyle", "za", "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;I)V", DBHealthReviewPlan.TITLE, "xa", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemperaturePeriodDescActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemperaturePeriodDescActivity.kt\ncom/heytap/health/menstrual_period/ui/TemperaturePeriodDescActivity\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,156:1\n154#2:157\n154#2:193\n154#2:235\n154#2:248\n154#2:249\n154#2:255\n154#2:337\n74#3,6:158\n80#3:192\n84#3:198\n73#3,7:199\n80#3:234\n84#3:254\n73#3,7:256\n80#3:291\n74#3,6:292\n80#3:326\n84#3:331\n84#3:336\n78#4,11:164\n91#4:197\n78#4,11:206\n91#4:253\n78#4,11:263\n78#4,11:298\n91#4:330\n91#4:335\n456#5,8:175\n464#5,3:189\n467#5,3:194\n456#5,8:217\n464#5,3:231\n467#5,3:250\n456#5,8:274\n464#5,3:288\n456#5,8:309\n464#5,3:323\n467#5,3:327\n467#5,3:332\n3737#6,6:183\n3737#6,6:225\n3737#6,6:282\n3737#6,6:317\n1225#7,6:236\n1225#7,6:242\n*S KotlinDebug\n*F\n+ 1 TemperaturePeriodDescActivity.kt\ncom/heytap/health/menstrual_period/ui/TemperaturePeriodDescActivity\n*L\n74#1:157\n99#1:193\n116#1:235\n132#1:248\n138#1:249\n149#1:255\n42#1:337\n71#1:158,6\n71#1:192\n71#1:198\n113#1:199,7\n113#1:234\n113#1:254\n52#1:256,7\n52#1:291\n57#1:292,6\n57#1:326\n57#1:331\n52#1:336\n71#1:164,11\n71#1:197\n113#1:206,11\n113#1:253\n52#1:263,11\n57#1:298,11\n57#1:330\n52#1:335\n71#1:175,8\n71#1:189,3\n71#1:194,3\n113#1:217,8\n113#1:231,3\n113#1:250,3\n52#1:274,8\n52#1:288,3\n57#1:309,8\n57#1:323,3\n57#1:327,3\n52#1:332,3\n71#1:183,6\n113#1:225,6\n52#1:282,6\n57#1:317,6\n118#1:236,6\n127#1:242,6\n*E\n"})
/* loaded from: classes10.dex */
public final class TemperaturePeriodDescActivity extends BaseActivity {
    public static final int j = 8;
    public static final float k = Dp.m4370constructorimpl(50);

    public static final Unit Aa(int i, ImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setImageResource(i);
        return Unit.INSTANCE;
    }

    public static final ImageView Ba(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = new ImageView(it);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return imageView;
    }

    public static final Unit Ca(TemperaturePeriodDescActivity temperaturePeriodDescActivity, String str, String str2, int i, TextStyle textStyle, int i2, Composer composer, int i3) {
        temperaturePeriodDescActivity.za(str, str2, i, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Da(final TemperaturePeriodDescActivity temperaturePeriodDescActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-345240197, i, -1, "com.heytap.health.menstrual_period.ui.TemperaturePeriodDescActivity.onCreate.<anonymous> (TemperaturePeriodDescActivity.kt:50)");
            }
            k9n.b(false, ComposableLambdaKt.rememberComposableLambda(1557258970, true, new Function2() { // from class: com.oplus.aiunit.vision.hnm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemperaturePeriodDescActivity.Ea(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ea(TemperaturePeriodDescActivity temperaturePeriodDescActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1557258970, i, -1, "com.heytap.health.menstrual_period.ui.TemperaturePeriodDescActivity.onCreate.<anonymous>.<anonymous> (TemperaturePeriodDescActivity.kt:51)");
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = temperaturePeriodDescActivity.getString(R$string.health_menstrual_period_temperature_period_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mqc.d(temperaturePeriodDescActivity, string, composer, 0);
            Modifier modifierC = dv0.c(companion);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierC);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            temperaturePeriodDescActivity.va(composer, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit wa(TemperaturePeriodDescActivity temperaturePeriodDescActivity, int i, Composer composer, int i2) {
        temperaturePeriodDescActivity.va(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ya(TemperaturePeriodDescActivity temperaturePeriodDescActivity, String str, int i, Composer composer, int i2) {
        temperaturePeriodDescActivity.xa(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        f2b.o("TemperaturePeriodDescActivity", "onCreate");
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-345240197, true, new Function2() { // from class: com.oplus.aiunit.vision.gnm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TemperaturePeriodDescActivity.Da(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void va(@Nullable Composer composer, final int i) {
        int i2;
        final TemperaturePeriodDescActivity temperaturePeriodDescActivity;
        TemperaturePeriodDescActivity temperaturePeriodDescActivity2 = this;
        Composer composerStartRestartGroup = composer.startRestartGroup(-506664727);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(temperaturePeriodDescActivity2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            temperaturePeriodDescActivity = temperaturePeriodDescActivity2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-506664727, i2, -1, "com.heytap.health.menstrual_period.ui.TemperaturePeriodDescActivity.ContentView (TemperaturePeriodDescActivity.kt:65)");
            }
            TextStyle textStyle = new TextStyle(ColorResources_androidKt.colorResource(R$color.menstrual_55_8C000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(ScrollKt.verticalScroll$default(companion, ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m4370constructorimpl(24), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            int i3 = (i2 << 3) & 112;
            temperaturePeriodDescActivity2.xa(StringResources_androidKt.stringResource(R$string.health_menstrual_period_biphasic_temperature_curve, composerStartRestartGroup, 0), composerStartRestartGroup, i3);
            int i4 = (i2 << 12) & 57344;
            temperaturePeriodDescActivity2.za(StringResources_androidKt.stringResource(R$string.health_menstrual_period_biphasic_temperature_curve_desc1, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.health_menstrual_period_biphasic_temperature_curve_desc2, composerStartRestartGroup, 0), R$drawable.health_menstrual_period_biphasic_body_temperature_curve1, textStyle, composerStartRestartGroup, i4);
            temperaturePeriodDescActivity2.xa(StringResources_androidKt.stringResource(R$string.health_menstrual_period_abnormal_situations, composerStartRestartGroup, 0), composerStartRestartGroup, i3);
            int i5 = i4 | 48;
            temperaturePeriodDescActivity2.za(StringResources_androidKt.stringResource(R$string.health_menstrual_period_no_ovulation_desc, composerStartRestartGroup, 0), null, R$drawable.health_menstrual_period_biphasic_body_temperature_curve2, textStyle, composerStartRestartGroup, i5);
            TemperaturePeriodDescActivity temperaturePeriodDescActivity3 = this;
            temperaturePeriodDescActivity3.za(StringResources_androidKt.stringResource(R$string.health_menstrual_period_luteal_phase_defect_desc, composerStartRestartGroup, 0), null, R$drawable.health_menstrual_period_biphasic_body_temperature_curve3, textStyle, composerStartRestartGroup, i5);
            temperaturePeriodDescActivity3.xa(StringResources_androidKt.stringResource(R$string.health_menstrual_period_temperature_precautions, composerStartRestartGroup, 0), composerStartRestartGroup, i3);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_temperature_precautions_desc, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composerStartRestartGroup, 48, 0, 65532);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, k), composerStartRestartGroup, 6);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            temperaturePeriodDescActivity = temperaturePeriodDescActivity3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                temperaturePeriodDescActivity = temperaturePeriodDescActivity3;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.inm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemperaturePeriodDescActivity.wa(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void xa(@NotNull final String title, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer composerStartRestartGroup = composer.startRestartGroup(106895390);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(title) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(106895390, i2, -1, "com.heytap.health.menstrual_period.ui.TemperaturePeriodDescActivity.FirstLevelTitle (TemperaturePeriodDescActivity.kt:145)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(title, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(24), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(R$color.menstrual_85_D9000000, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i2 & 14) | 199728, 0, 131024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mnm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemperaturePeriodDescActivity.ya(this.i, title, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void za(@NotNull final String desc1, @Nullable final String str, final int i, @NotNull final TextStyle contentStyle, @Nullable Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(desc1, "desc1");
        Intrinsics.checkNotNullParameter(contentStyle, "contentStyle");
        Composer composerStartRestartGroup = composer.startRestartGroup(279991065);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(desc1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(contentStyle) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(279991065, i4, -1, "com.heytap.health.menstrual_period.ui.TemperaturePeriodDescActivity.TemperatureChartDesc (TemperaturePeriodDescActivity.kt:111)");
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
            float f = 12;
            Modifier modifierC = dv0.c(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.jnm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TemperaturePeriodDescActivity.Ba((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean z = (i4 & 896) == 256;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.knm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TemperaturePeriodDescActivity.Aa(i, (ImageView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierC, (Function1) objRememberedValue2, composerStartRestartGroup, 6, 0);
            int i5 = (i4 << 9) & 3670016;
            TextKt.m1514Text4IGK_g(desc1, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, contentStyle, composerStartRestartGroup, (i4 & 14) | 48, i5, 65532);
            if (str == null) {
                composerStartRestartGroup.startReplaceGroup(1389314866);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(1389314867);
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, contentStyle, composer2, 48, i5, 65532);
                composer2.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lnm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemperaturePeriodDescActivity.Ca(this.i, desc1, str, i, contentStyle, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
