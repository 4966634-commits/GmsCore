package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/Function0;", "", "onClickFinish", "", "isEnable", "Landroidx/compose/ui/Modifier;", "modifier", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "n", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonUi.kt\ncom/heytap/health/menstrual_period/view/compose/CommonUiKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,84:1\n1225#2,6:85\n1225#2,6:91\n1225#2,6:97\n1225#2,6:103\n*S KotlinDebug\n*F\n+ 1 CommonUi.kt\ncom/heytap/health/menstrual_period/view/compose/CommonUiKt\n*L\n39#1:85,6\n50#1:91,6\n63#1:97,6\n74#1:103,6\n*E\n"})
/* loaded from: classes10.dex */
public final class tj3 {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i(@NotNull final Function0<Unit> onClickFinish, final boolean z, @NotNull Modifier modifier, @Nullable Composer composer, final int i) {
        int i2;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onClickFinish, "onClickFinish");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1392564676);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onClickFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1392564676, i2, -1, "com.heytap.health.menstrual_period.view.compose.CommonFinishBtn (CommonUi.kt:34)");
            }
            f2b.o("MenstrualCommonFinishBtn", "CommonFinishBtn:" + z);
            boolean z2 = (i2 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.lj3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return tj3.j(onClickFinish, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean z3 = (i2 & 112) == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.mj3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return tj3.l(z, (COUIButton) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            modifier2 = modifier;
            AndroidView_androidKt.AndroidView(function1, modifier2, (Function1) objRememberedValue2, composerStartRestartGroup, (i2 >> 3) & 112, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.nj3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return tj3.m(onClickFinish, z, modifier2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final COUIButton j(final Function0 function0, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        COUIButton cOUIButton = new COUIButton(it, null, com.support.appcompat.R$attr.couiButtonColorfulDefaultStyle);
        cOUIButton.setText(w0h.j(com.heytap.health.menstrual_period.R$string.menstrual_finish));
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sj3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tj3.k(function0, view);
            }
        });
        return cOUIButton;
    }

    public static final void k(Function0 function0, View view) {
        function0.invoke();
    }

    public static final Unit l(boolean z, COUIButton it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setEnabled(z);
        return Unit.INSTANCE;
    }

    public static final Unit m(Function0 function0, boolean z, Modifier modifier, int i, Composer composer, int i2) {
        i(function0, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void n(@NotNull final Function0<Unit> onClickFinish, final boolean z, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onClickFinish, "onClickFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(718732156);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onClickFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(718732156, i2, -1, "com.heytap.health.menstrual_period.view.compose.FakeStateFinishBtn (CommonUi.kt:58)");
            }
            f2b.o("MenstrualCommonFinishBtn", "FakeStateFinishBtn:" + z);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z2 = (i2 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.oj3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return tj3.o(onClickFinish, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean z3 = (i2 & 112) == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.pj3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return tj3.q(z, (COUIButton) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierFillMaxWidth$default, (Function1) objRememberedValue2, composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qj3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return tj3.r(onClickFinish, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final COUIButton o(final Function0 function0, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        COUIButton cOUIButton = new COUIButton(it, null, com.support.appcompat.R$attr.couiButtonColorfulDefaultStyle);
        cOUIButton.setText(w0h.j(com.heytap.health.menstrual_period.R$string.menstrual_finish));
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rj3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tj3.p(function0, view);
            }
        });
        return cOUIButton;
    }

    public static final void p(Function0 function0, View view) {
        function0.invoke();
    }

    public static final Unit q(boolean z, COUIButton it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("MenstrualCommonFinishBtn", "FakeStateFinishBtn update:" + z);
        if (z) {
            it.setDrawableColor(zb2.a(it.getContext(), com.support.appcompat.R$attr.couiColorPrimary));
        } else {
            it.setDrawableColor(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_E5E5E5));
        }
        it.invalidate();
        return Unit.INSTANCE;
    }

    public static final Unit r(Function0 function0, boolean z, int i, Composer composer, int i2) {
        n(function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
