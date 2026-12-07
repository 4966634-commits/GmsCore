package com.heytap.sporthealth.blib.compose.modifier;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\f²\u0006\u000e\u0010\t\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "", XmlReader.VALUE_ENABLE, "Lkotlin/Function0;", "", "onClick", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Lcom/heytap/sporthealth/blib/compose/modifier/AnimationButtonState;", "buttonState", "", "scale", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimateButtonClickModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateButtonClickModifier.kt\ncom/heytap/sporthealth/blib/compose/modifier/AnimateButtonClickModifierKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,67:1\n81#2:68\n107#2,2:69\n81#2:71\n1116#3,6:72\n1116#3,6:78\n1116#3,6:84\n1116#3,6:90\n*S KotlinDebug\n*F\n+ 1 AnimateButtonClickModifier.kt\ncom/heytap/sporthealth/blib/compose/modifier/AnimateButtonClickModifierKt\n*L\n38#1:68\n38#1:69,2\n42#1:71\n38#1:72,6\n47#1:78,6\n53#1:84,6\n56#1:90,6\n*E\n"})
/* loaded from: classes10.dex */
public final class AnimateButtonClickModifierKt {
    @NotNull
    public static final Modifier e(@NotNull final Modifier modifier, @Nullable final Boolean bool, @NotNull final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.oplus.aiunit.vision.pe0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AnimateButtonClickModifierKt.g(bool, modifier, onClick, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    public static /* synthetic */ Modifier f(Modifier modifier, Boolean bool, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = Boolean.TRUE;
        }
        return e(modifier, bool, function0);
    }

    @Composable
    public static final Modifier g(Boolean bool, Modifier modifier, Function0 function0, Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceableGroup(-1745283535);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1745283535, i, -1, "com.heytap.sporthealth.blib.compose.modifier.animateButtonClick.<anonymous> (AnimateButtonClickModifier.kt:35)");
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return modifier;
        }
        composer.startReplaceableGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AnimationButtonState.Idle, null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        composer.endReplaceableGroup();
        final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(h(mutableState) == AnimationButtonState.Pressed ? 0.95f : 1.0f, AnimationSpecKt.tween$default(100, 0, null, 6, null), 0.0f, null, null, composer, 48, 28);
        composer.startReplaceableGroup(5004770);
        boolean zChanged = composer.changed(stateAnimateFloatAsState);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.qe0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AnimateButtonClickModifierKt.k(stateAnimateFloatAsState, (GraphicsLayerScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(composed, (Function1) objRememberedValue2);
        composer.startReplaceableGroup(1849434622);
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceableGroup();
        Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierGraphicsLayer, (MutableInteractionSource) objRememberedValue3, null, false, null, null, function0, 28, null);
        AnimationButtonState animationButtonStateH = h(mutableState);
        composer.startReplaceableGroup(5004770);
        Object objRememberedValue4 = composer.rememberedValue();
        if (objRememberedValue4 == companion.getEmpty()) {
            objRememberedValue4 = new AnimateButtonClickModifierKt$animateButtonClick$1$3$1(mutableState, null);
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceableGroup();
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM234clickableO2vRcR0$default, animationButtonStateH, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return modifierPointerInput;
    }

    public static final AnimationButtonState h(MutableState<AnimationButtonState> mutableState) {
        return mutableState.getValue();
    }

    public static final void i(MutableState<AnimationButtonState> mutableState, AnimationButtonState animationButtonState) {
        mutableState.setValue(animationButtonState);
    }

    public static final float j(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final Unit k(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(j(state));
        graphicsLayer.setScaleY(j(state));
        return Unit.INSTANCE;
    }
}
