package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "c", "(Landroidx/compose/runtime/Composer;I)V", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressDetailDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDetailDescriptionActivity.kt\ncom/heytap/health/hrv/ui/detail/StressDetailDescriptionActivityKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,122:1\n154#2:123\n1225#3,6:124\n*S KotlinDebug\n*F\n+ 1 StressDetailDescriptionActivity.kt\ncom/heytap/health/hrv/ui/detail/StressDetailDescriptionActivityKt\n*L\n73#1:123\n74#1:124,6\n*E\n"})
/* loaded from: classes10.dex */
public final class jll {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview(locale = "zh")
    public static final void c(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1481447123);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1481447123, i, -1, "com.heytap.health.hrv.ui.detail.DetailContent (StressDetailDescriptionActivity.kt:68)");
            }
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(OverScrollModifierKt.g(Modifier.INSTANCE, false, null, 0.0f, 0.0f, null, null, 63, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.hll
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return jll.d((LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            LazyDslKt.LazyColumn(modifierM557paddingqDBjuR0, null, null, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 100663296, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ill
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jll.e(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit d(LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, cp3.a.d(), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit e(int i, Composer composer, int i2) {
        c(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
