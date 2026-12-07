package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LiveData;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "c", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)F", "", "isFold", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutoClipContentModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoClipContentModifier.kt\ncom/heytap/sporthealth/blib/compose/modifier/AutoClipContentModifierKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,48:1\n81#2:49\n74#3:50\n74#3:58\n1116#4,6:51\n154#5:57\n174#5:59\n*S KotlinDebug\n*F\n+ 1 AutoClipContentModifier.kt\ncom/heytap/sporthealth/blib/compose/modifier/AutoClipContentModifierKt\n*L\n21#1:49\n20#1:50\n26#1:58\n21#1:51,6\n26#1:57\n26#1:59\n*E\n"})
/* loaded from: classes10.dex */
public final class dv0 {
    @NotNull
    public static final Modifier c(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.oplus.aiunit.vision.bv0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return dv0.d((Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    @Composable
    public static final Modifier d(Modifier composed, Composer composer, int i) {
        float fM4370constructorimpl;
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceableGroup(1735169301);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1735169301, i, -1, "com.heytap.sporthealth.blib.compose.modifier.autoClipContentForFold.<anonymous> (AutoClipContentModifier.kt:19)");
        }
        final LiveData<NearUIConfig.Status> liveDataP = com.heytap.health.base.resposiveui.config.a.m((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).p();
        composer.startReplaceableGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.cv0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(dv0.e(liveDataP));
                }
            });
            composer.updateRememberedValue(objRememberedValue);
        }
        State state = (State) objRememberedValue;
        composer.endReplaceableGroup();
        if (f(state)) {
            composer.startReplaceableGroup(1050395639);
            composer.endReplaceableGroup();
            fM4370constructorimpl = Dp.m4370constructorimpl(0);
        } else {
            composer.startReplaceableGroup(1050397303);
            fM4370constructorimpl = Dp.m4370constructorimpl(g((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())));
            composer.endReplaceableGroup();
        }
        f2b.o("autoClipContentForFold", "getUiStatus() observe status:" + f(state) + "; padding:" + Dp.m4381toStringimpl(fM4370constructorimpl));
        Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(composed, fM4370constructorimpl, 0.0f, 2, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return modifierM556paddingVpY3zN4$default;
    }

    public static final boolean e(LiveData liveData) {
        return liveData.getValue() == NearUIConfig.Status.FOLD;
    }

    public static final boolean f(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    public static final float g(Context context) {
        float f = 8;
        float f2 = (((r3 - 104) * 1.0f) / f) + f + f;
        f2b.o("autoClipContentForFold", "getUnfoldExtraPadding() screenWidthDp:" + context.getResources().getConfiguration().screenWidthDp + " extraPaddingDp:" + f2);
        return f2;
    }
}
