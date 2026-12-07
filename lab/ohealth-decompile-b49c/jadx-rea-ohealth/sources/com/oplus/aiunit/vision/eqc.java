package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.foundation.ClipScrollableContainerKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.view.BounceNestedScrollView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/fragment/app/FragmentActivity;", "parent", "Lkotlin/Function1;", "Lcom/heytap/health/base/view/BounceNestedScrollView;", "", "Lkotlin/ExtensionFunctionType;", "viewField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, "e", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNearBounceNestedScrollViewl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NearBounceNestedScrollViewl.kt\ncom/heytap/sporthealth/blib/compose/composable/NearBounceNestedScrollViewlKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,68:1\n1116#2,6:69\n1116#2,6:75\n*S KotlinDebug\n*F\n+ 1 NearBounceNestedScrollViewl.kt\ncom/heytap/sporthealth/blib/compose/composable/NearBounceNestedScrollViewlKt\n*L\n39#1:69,6\n53#1:75,6\n*E\n"})
/* loaded from: classes10.dex */
public final class eqc {
    @Deprecated(message = "please use { Modifier.overScrollVertical() } to instead of")
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void e(@NotNull final FragmentActivity parent, @Nullable final Function1<? super BounceNestedScrollView, Unit> function1, @NotNull final Function2<? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(395932849);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(parent) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(395932849, i3, -1, "com.heytap.sporthealth.blib.compose.composable.NearBounceNestedScrollView (NearBounceNestedScrollViewl.kt:36)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(parent) | ((i3 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.aqc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return eqc.f(parent, function1, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function12 = (Function1) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierClipScrollableContainer = ClipScrollableContainerKt.clipScrollableContainer(Modifier.INSTANCE, Orientation.Vertical);
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(parent) | ((i3 & 896) == 256);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.bqc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return eqc.g(parent, content, (BounceNestedScrollView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            AndroidView_androidKt.AndroidView(function12, modifierClipScrollableContainer, (Function1) objRememberedValue2, composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Function1<? super BounceNestedScrollView, Unit> function13 = function1;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cqc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eqc.i(parent, function13, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final BounceNestedScrollView f(FragmentActivity fragmentActivity, Function1 function1, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BounceNestedScrollView bounceNestedScrollView = new BounceNestedScrollView(fragmentActivity);
        bounceNestedScrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (function1 != null) {
            function1.invoke(bounceNestedScrollView);
        }
        return bounceNestedScrollView;
    }

    public static final Unit g(FragmentActivity fragmentActivity, final Function2 function2, BounceNestedScrollView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setFillViewport(true);
        if (it.getChildCount() <= 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            ComposeView composeView = new ComposeView(fragmentActivity, null, 0, 6, null);
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-752860548, true, new Function2() { // from class: com.oplus.aiunit.vision.dqc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return eqc.h(function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
            it.addView(composeView, layoutParams);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit h(Function2 function2, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-752860548, i, -1, "com.heytap.sporthealth.blib.compose.composable.NearBounceNestedScrollView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NearBounceNestedScrollViewl.kt:61)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit i(FragmentActivity fragmentActivity, Function1 function1, Function2 function2, int i, int i2, Composer composer, int i3) {
        e(fragmentActivity, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
