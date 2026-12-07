package com.heytap.sports.recommend.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ButtonColors;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.sports.recommend.R$color;
import com.heytap.sports.recommend.R$drawable;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.ui.SettingStartKt;
import com.heytap.sports.recommend.viewmodel.RecommendDataVM;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.jo3;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.tlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xye;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/base/base/BaseActivity;", "activity", "", "f", "(Lcom/heytap/health/base/base/BaseActivity;Landroidx/compose/runtime/Composer;II)V", "j", "(Lcom/heytap/health/base/base/BaseActivity;)V", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", CmcdData.STREAM_TYPE_LIVE, "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)V", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSettingStart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingStart.kt\ncom/heytap/sports/recommend/ui/SettingStartKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,180:1\n1225#2,6:181\n1225#2,6:267\n154#3:187\n154#3:188\n154#3:189\n154#3:225\n154#3:261\n154#3:262\n154#3:263\n154#3:264\n154#3:265\n154#3:266\n68#4,6:190\n74#4:224\n78#4:282\n78#5,11:196\n78#5,11:232\n91#5:276\n91#5:281\n456#6,8:207\n464#6,3:221\n456#6,8:243\n464#6,3:257\n467#6,3:273\n467#6,3:278\n3737#7,6:215\n3737#7,6:251\n74#8,6:226\n80#8:260\n84#8:277\n*S KotlinDebug\n*F\n+ 1 SettingStart.kt\ncom/heytap/sports/recommend/ui/SettingStartKt\n*L\n54#1:181,6\n99#1:267,6\n63#1:187\n64#1:188\n65#1:189\n75#1:225\n81#1:261\n85#1:262\n92#1:263\n106#1:264\n107#1:265\n109#1:266\n61#1:190,6\n61#1:224\n61#1:282\n61#1:196,11\n74#1:232,11\n74#1:276\n61#1:281\n61#1:207,8\n61#1:221,3\n74#1:243,8\n74#1:257,3\n74#1:273,3\n61#1:278,3\n61#1:215,6\n74#1:251,6\n74#1:226,6\n74#1:260\n74#1:277\n*E\n"})
/* loaded from: classes7.dex */
public final class SettingStartKt {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview
    public static final void f(@Nullable BaseActivity baseActivity, @Nullable Composer composer, final int i, final int i2) {
        BaseActivity baseActivity2;
        int i3;
        final BaseActivity baseActivity3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1553228067);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            baseActivity2 = baseActivity;
        } else if ((i & 6) == 0) {
            baseActivity2 = baseActivity;
            i3 = (composerStartRestartGroup.changedInstance(baseActivity2) ? 4 : 2) | i;
        } else {
            baseActivity2 = baseActivity;
            i3 = i;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            baseActivity3 = baseActivity2;
            composer2 = composerStartRestartGroup;
        } else {
            BaseActivity baseActivity4 = i4 != 0 ? null : baseActivity2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1553228067, i3, -1, "com.heytap.sports.recommend.ui.SettingStart (SettingStart.kt:52)");
            }
            Unit unit = Unit.INSTANCE;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(baseActivity4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SettingStartKt$SettingStart$1$1(baseActivity4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue, composerStartRestartGroup, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierClip = ClipKt.clip(PaddingKt.m556paddingVpY3zN4$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(240)), Dp.m4370constructorimpl(f), 0.0f, 2, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierClip);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BaseActivity baseActivity5 = baseActivity4;
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_main_bg2, composerStartRestartGroup, 0), (String) null, BoxScopeInstance.INSTANCE.matchParentSize(companion), (Alignment) null, ContentScale.INSTANCE.getFillBounds(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(22), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f));
            Alignment.Horizontal centerHorizontally = companion2.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f2 = 36;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.ui.R$drawable.lib_ui_ic_ai, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f2)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_start_desc_main, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorKt.Color(4294967295L), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(16), (FontStyle) null, new FontWeight(500), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200112, 0, 131024);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_start_desc_sub_1, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorKt.Color(4294967295L), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, new FontWeight(400), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200112, 0, 130512);
            RoundedCornerShape roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2));
            float f3 = 54;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(24), Dp.m4370constructorimpl(f3), 0.0f, 8, null), 0.0f, 1, null), Dp.m4370constructorimpl(44));
            ButtonColors buttonColorsM1240buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1240buttonColorsro_MJ88(ColorResources_androidKt.colorResource(R$color.recommend_guide_next_enable, composerStartRestartGroup, 0), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_white, composerStartRestartGroup, 0), 0L, 0L, composerStartRestartGroup, ButtonDefaults.$stable << 12, 12);
            baseActivity3 = baseActivity5;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(baseActivity3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.u7i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingStartKt.g(baseActivity3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composer2 = composerStartRestartGroup;
            ButtonKt.Button((Function0) objRememberedValue2, modifierM589height3ABfNKs, false, null, null, roundedCornerShapeM823RoundedCornerShape0680j_4, null, buttonColorsM1240buttonColorsro_MJ88, null, jo3.a.b(), composer2, 805306368, 348);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.v7i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingStartKt.h(baseActivity3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit g(BaseActivity baseActivity) {
        pqc.a().a("moduleid", 2).a("position1", 15).a("position2", 1).b();
        j(baseActivity);
        return Unit.INSTANCE;
    }

    public static final Unit h(BaseActivity baseActivity, int i, int i2, Composer composer, int i3) {
        f(baseActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void j(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return;
        }
        euf eufVar = euf.a;
        if (!eufVar.s()) {
            eufVar.w();
            return;
        }
        if (xye.f()) {
            xye.i();
            return;
        }
        if (!eufVar.b()) {
            u1.c().a("/recommend/AiTrainerSettingsActivity").navigation();
            return;
        }
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new GuidePanelFragment(new Function1() { // from class: com.oplus.aiunit.vision.r7i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingStartKt.k(cOUIBottomSheetDialogFragment, ((Integer) obj).intValue());
            }
        }));
        cOUIBottomSheetDialogFragment.setHeight(bc6.a(baseActivity, 480.0f));
        FragmentManager supportFragmentManager = baseActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        cOUIBottomSheetDialogFragment.setCancelable(false);
        cOUIBottomSheetDialogFragment.setDraggable(false);
        cOUIBottomSheetDialogFragment.show(supportFragmentManager, "guide");
    }

    public static final Unit k(COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, int i) throws Resources.NotFoundException {
        if (i == 0) {
            cOUIBottomSheetDialogFragment.dismiss();
            RecommendDataVM.a.s().setValue(tlo.c.a);
        } else if (i == 1) {
            l(cOUIBottomSheetDialogFragment);
        }
        return Unit.INSTANCE;
    }

    public static final void l(final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment) throws Resources.NotFoundException {
        Context contextRequireContext = cOUIBottomSheetDialogFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(contextRequireContext);
        healthAlertDialogBuilder.setTitle(w0h.j(R$string.recommend_start_tip_title));
        healthAlertDialogBuilder.setMessage(w0h.j(R$string.recommend_start_tip_content));
        healthAlertDialogBuilder.setPositiveButton(w0h.j(R$string.recommend_start_continue), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.s7i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingStartKt.m(dialogInterface, i);
            }
        });
        healthAlertDialogBuilder.setNegativeButton(w0h.j(R$string.recommend_start_back), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.t7i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingStartKt.n(cOUIBottomSheetDialogFragment, dialogInterface, i);
            }
        });
        healthAlertDialogBuilder.show();
    }

    public static final void m(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void n(COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        cOUIBottomSheetDialogFragment.dismiss();
    }
}
