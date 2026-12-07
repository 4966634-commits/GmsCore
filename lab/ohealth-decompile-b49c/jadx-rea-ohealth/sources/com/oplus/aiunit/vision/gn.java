package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;Landroidx/compose/runtime/Composer;I)V", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchDescriptionActivity.kt\ncom/heytap/health/hrv/ui/achievement/AchDescriptionActivityKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,111:1\n1225#2,6:112\n1225#2,6:119\n154#3:118\n154#3:125\n154#3:126\n154#3:127\n154#3:128\n*S KotlinDebug\n*F\n+ 1 AchDescriptionActivity.kt\ncom/heytap/health/hrv/ui/achievement/AchDescriptionActivityKt\n*L\n73#1:112,6\n80#1:119,6\n79#1:118\n84#1:125\n93#1:126\n99#1:127\n107#1:128\n*E\n"})
/* loaded from: classes10.dex */
public final class gn {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview(locale = "zh")
    public static final void d(final Context context, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1323989443);
        if ((i & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1323989443, i, -1, "com.heytap.health.hrv.ui.achievement.DetailContent (AchDescriptionActivity.kt:70)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion.getEmpty()) {
                Boolean second = g9o.a.b().getSecond();
                second.booleanValue();
                composerStartRestartGroup.updateRememberedValue(second);
                obj = second;
            }
            final boolean zBooleanValue = ((Boolean) obj).booleanValue();
            float f = 24;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(OverScrollModifierKt.g(Modifier.INSTANCE, false, null, 0.0f, 0.0f, null, null, 63, null), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 2, null);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.dn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return gn.e(zBooleanValue, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            LazyDslKt.LazyColumn(modifierM558paddingqDBjuR0$default, null, null, false, null, null, null, false, (Function1) objRememberedValue2, composerStartRestartGroup, 100663296, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.en
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return gn.g(context, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit e(final boolean z, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1479118377, true, new Function3() { // from class: com.oplus.aiunit.vision.fn
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return gn.f(z, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f(boolean z, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1479118377, i, -1, "com.heytap.health.hrv.ui.achievement.DetailContent.<anonymous>.<anonymous>.<anonymous> (AchDescriptionActivity.kt:81)");
            }
            ho5.n(com.heytap.health.hrv.R$string.health_hrv_achiev_description_habit_formation, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_achiev_description_habit_formation_des_3, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            SpacerKt.Spacer(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), composer, 6);
            if (z) {
                composer.startReplaceGroup(-1948393518);
                ho5.f(com.heytap.health.hrv.R$string.health_hrv_achiev_description_habit_formation_des_6, composer, 0);
                ho5.n(com.heytap.health.hrv.R$string.health_hrv_achiev_description_custom_des_1, composer, 0);
                ho5.f(com.heytap.health.hrv.R$string.health_hrv_achiev_description_custom_des_2, composer, 0);
                float f = 12;
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composer, 6);
                ho5.n(com.heytap.health.hrv.R$string.health_hrv_achiev_description_skip_des_1, composer, 0);
                ho5.f(com.heytap.health.hrv.R$string.health_hrv_achiev_description_skip_des_2, composer, 0);
                ho5.h(com.heytap.health.hrv.R$string.health_hrv_achiev_description_skip_des_3, composer, 0);
                ho5.h(com.heytap.health.hrv.R$string.health_hrv_achiev_description_skip_des_4, composer, 0);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composer, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1948589810);
                ho5.f(com.heytap.health.hrv.R$string.health_hrv_achiev_description_habit_formation_des_4_v1, composer, 0);
                composer.endReplaceGroup();
            }
            ho5.n(com.heytap.health.hrv.R$string.health_hrv_achiev_description_level, composer, 0);
            ho5.l(com.heytap.health.hrv.R$string.health_hrv_achiev_description_level_1, com.heytap.health.hrv.R$drawable.health_hrv_perfect_star_icon, composer, 0);
            ho5.l(com.heytap.health.hrv.R$string.health_hrv_achiev_description_level_2, com.heytap.health.hrv.R$drawable.health_hrv_good_star_icon, composer, 0);
            ho5.l(com.heytap.health.hrv.R$string.health_hrv_achiev_description_level_3_v1, com.heytap.health.hrv.R$drawable.health_hrv_normal_star_icon, composer, 0);
            SpacerKt.Spacer(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), composer, 6);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_achiev_description_month_v1, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit g(Context context, int i, Composer composer, int i2) {
        d(context, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
