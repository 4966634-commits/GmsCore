package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/base/base/BaseActivity;", "baseActivity", "", "titleString", "", "d", "(Lcom/heytap/health/base/base/BaseActivity;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNearToolBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NearToolBar.kt\ncom/heytap/sporthealth/blib/compose/composable/NearToolBarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,48:1\n154#2:49\n1116#3,6:50\n1116#3,6:56\n*S KotlinDebug\n*F\n+ 1 NearToolBar.kt\ncom/heytap/sporthealth/blib/compose/composable/NearToolBarKt\n*L\n32#1:49\n34#1:50,6\n43#1:56,6\n*E\n"})
/* loaded from: classes10.dex */
public final class mqc {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void d(@NotNull final BaseActivity baseActivity, @NotNull final String titleString, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(titleString, "titleString");
        Composer composerStartRestartGroup = composer.startRestartGroup(-800055460);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(baseActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(titleString) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-800055460, i2, -1, "com.heytap.sporthealth.blib.compose.composable.NearTitle (NearToolBar.kt:30)");
            }
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(10)), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            boolean zChangedInstance = ((i2 & 112) == 32) | composerStartRestartGroup.changedInstance(baseActivity);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.jqc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return mqc.e(baseActivity, titleString, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(5004770);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(baseActivity);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.kqc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return mqc.f(baseActivity, (COUIToolbar) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            AndroidView_androidKt.AndroidView(function1, null, (Function1) objRememberedValue2, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lqc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return mqc.g(baseActivity, titleString, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final COUIToolbar e(BaseActivity baseActivity, String str, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        COUIToolbar cOUIToolbar = new COUIToolbar(baseActivity);
        cOUIToolbar.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        cOUIToolbar.setTitle(str);
        return cOUIToolbar;
    }

    public static final Unit f(BaseActivity baseActivity, COUIToolbar it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseActivity.initToolbar(baseActivity, it, true);
        return Unit.INSTANCE;
    }

    public static final Unit g(BaseActivity baseActivity, String str, int i, Composer composer, int i2) {
        d(baseActivity, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
