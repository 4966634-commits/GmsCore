package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.heytap.sports.cast.FatMaxProgressView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/o3p;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "d", "(Lcom/oplus/aiunit/vision/o3p;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowFatMaxProgressBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowFatMaxProgressBar.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowFatMaxProgressBarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,51:1\n174#2:52\n1225#3,6:53\n1225#3,6:59\n*S KotlinDebug\n*F\n+ 1 FloatWindowFatMaxProgressBar.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowFatMaxProgressBarKt\n*L\n48#1:52\n28#1:53,6\n38#1:59,6\n*E\n"})
/* loaded from: classes7.dex */
public final class g08 {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void d(@NotNull final WatchSportDisplayData data, @Nullable final Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1985022998);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1985022998, i3, -1, "com.heytap.sports.cast.floatwindow.FloatWindowFatMaxProgressBar (FloatWindowFatMaxProgressBar.kt:21)");
            }
            final FatMaxNotifyArgs fatMaxNotifyArgsA = zzo.a.a(data, 1);
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m4370constructorimpl(12.0f));
            boolean zChanged = composerStartRestartGroup.changed(fatMaxNotifyArgsA);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.d08
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return g08.e(fatMaxNotifyArgsA, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChanged2 = composerStartRestartGroup.changed(fatMaxNotifyArgsA);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.e08
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return g08.f(fatMaxNotifyArgsA, (FatMaxProgressView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierM589height3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.f08
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return g08.g(data, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final FatMaxProgressView e(FatMaxNotifyArgs fatMaxNotifyArgs, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FatMaxProgressView fatMaxProgressView = new FatMaxProgressView(context);
        fatMaxProgressView.t(fatMaxNotifyArgs.getData(), fatMaxNotifyArgs.getDataLow(), fatMaxNotifyArgs.getDataHigh(), fatMaxNotifyArgs.getType());
        return fatMaxProgressView;
    }

    public static final Unit f(FatMaxNotifyArgs fatMaxNotifyArgs, FatMaxProgressView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.t(fatMaxNotifyArgs.getData(), fatMaxNotifyArgs.getDataLow(), fatMaxNotifyArgs.getDataHigh(), fatMaxNotifyArgs.getType());
        return Unit.INSTANCE;
    }

    public static final Unit g(WatchSportDisplayData watchSportDisplayData, Modifier modifier, int i, int i2, Composer composer, int i3) {
        d(watchSportDisplayData, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
