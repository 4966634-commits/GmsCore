package com.heytap.sports.cast.floatwindow;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabelKt;
import com.oplus.aiunit.vision.fc2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000f²\u0006\u000e\u0010\t\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\n\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000b\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\f\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "text", "Landroidx/compose/ui/text/TextStyle;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "", "c", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "outgoingText", "incomingText", "outgoingStyle", "incomingStyle", "", "hasShownInitial", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowFatMaxZoneLabel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowFatMaxZoneLabel.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowFatMaxZoneLabelKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,123:1\n1225#2,6:124\n1225#2,6:130\n1225#2,6:136\n1225#2,6:142\n1225#2,6:148\n1225#2,6:154\n1225#2,6:160\n1225#2,6:166\n1225#2,6:172\n68#3,6:178\n74#3:212\n78#3:217\n78#4,11:184\n91#4:216\n456#5,8:195\n464#5,3:209\n467#5,3:213\n3737#6,6:203\n81#7:218\n107#7,2:219\n81#7:221\n107#7,2:222\n81#7:224\n107#7,2:225\n81#7:227\n107#7,2:228\n81#7:230\n107#7,2:231\n*S KotlinDebug\n*F\n+ 1 FloatWindowFatMaxZoneLabel.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowFatMaxZoneLabelKt\n*L\n38#1:124,6\n42#1:130,6\n43#1:136,6\n44#1:142,6\n45#1:148,6\n46#1:154,6\n47#1:160,6\n48#1:166,6\n50#1:172,6\n96#1:178,6\n96#1:212\n96#1:217\n96#1:184,11\n96#1:216\n96#1:195,8\n96#1:209,3\n96#1:213,3\n96#1:203,6\n42#1:218\n42#1:219,2\n43#1:221\n43#1:222,2\n44#1:224\n44#1:225,2\n45#1:227\n45#1:228,2\n48#1:230\n48#1:231,2\n*E\n"})
/* loaded from: classes7.dex */
public final class FloatWindowFatMaxZoneLabelKt {
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f5  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@NotNull final String text, @NotNull final TextStyle style, @Nullable Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        Object objRememberedValue;
        Composer.Companion companion;
        Easing easing;
        Object objRememberedValue2;
        MutableState mutableState;
        Object objRememberedValue3;
        MutableState mutableState2;
        Object objRememberedValue4;
        MutableState mutableState3;
        Object objRememberedValue5;
        MutableState mutableState4;
        Object objRememberedValue6;
        Animatable animatable;
        Object objRememberedValue7;
        int i5;
        Animatable animatable2;
        Object objRememberedValue8;
        MutableState mutableState5;
        boolean zChangedInstance;
        Object floatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1;
        Animatable animatable3;
        MutableState mutableState6;
        int i6;
        MutableState mutableState7;
        Object obj;
        float f;
        MutableState mutableState8;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        float f2;
        Composer composer3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        Composer composerStartRestartGroup = composer.startRestartGroup(1787426558);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(style) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                modifier3 = i7 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1787426558, i4, -1, "com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabel (FloatWindowFatMaxZoneLabel.kt:36)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    final fc2 fc2Var = new fc2();
                    Easing easing2 = new Easing() { // from class: com.oplus.aiunit.vision.h08
                        @Override // androidx.compose.animation.core.Easing
                        public final float transform(float f3) {
                            return FloatWindowFatMaxZoneLabelKt.d(fc2Var, f3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(easing2);
                    objRememberedValue = easing2;
                }
                easing = (Easing) objRememberedValue;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(text, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(text, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(style, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState3 = (MutableState) objRememberedValue4;
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == companion.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(style, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState4 = (MutableState) objRememberedValue5;
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 != companion.getEmpty()) {
                    objRememberedValue6 = AnimatableKt.Animatable$default(1.0f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                animatable = (Animatable) objRememberedValue6;
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 != companion.getEmpty()) {
                    i5 = 2;
                    objRememberedValue7 = AnimatableKt.Animatable$default(1.0f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    i5 = 2;
                }
                animatable2 = (Animatable) objRememberedValue7;
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == companion.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, i5, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState5 = (MutableState) objRememberedValue8;
                zChangedInstance = ((i4 & 14) != 4) | ((i4 & 112) != 32) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changedInstance(animatable2);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue9 == companion.getEmpty()) {
                    animatable3 = animatable;
                    mutableState6 = mutableState3;
                    i6 = i4;
                    mutableState7 = mutableState2;
                    obj = null;
                    f = 0.0f;
                    mutableState8 = mutableState4;
                    floatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1 = new FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1(text, style, animatable3, animatable2, mutableState5, mutableState, mutableState7, mutableState6, mutableState8, easing, null);
                    composerStartRestartGroup.updateRememberedValue(floatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1);
                } else {
                    animatable3 = animatable;
                    floatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1 = objRememberedValue9;
                    mutableState6 = mutableState3;
                    i6 = i4;
                    mutableState7 = mutableState2;
                    obj = null;
                    f = 0.0f;
                    mutableState8 = mutableState4;
                }
                EffectsKt.LaunchedEffect(text, style, (Function2) floatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1, composerStartRestartGroup, i6 & 126);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier3, f, 1, obj);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                if (((Number) animatable3.getValue()).floatValue() > 0.01f || k(mutableState).length() <= 0) {
                    composer2 = composerStartRestartGroup;
                    modifier2 = modifier3;
                    f2 = 0.0f;
                    composer2.startReplaceGroup(-94259650);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-90697502);
                    String strK = k(mutableState);
                    TextStyle textStyleO = o(mutableState6);
                    modifier2 = modifier3;
                    f2 = 0.0f;
                    TextKt.m1514Text4IGK_g(strK, BasicMarqueeKt.m208basicMarquee1Mj1MLw$default(AlphaKt.alpha(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ((Number) animatable3.getValue()).floatValue()), Integer.MAX_VALUE, 0, 0, 0, null, 0.0f, 62, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4311getClipgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleO, composerStartRestartGroup, 0, 3504, 51196);
                    composer2 = composerStartRestartGroup;
                }
                composer2.endReplaceGroup();
                composer3 = composer2;
                TextKt.m1514Text4IGK_g(m(mutableState7), BasicMarqueeKt.m208basicMarquee1Mj1MLw$default(AlphaKt.alpha(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, 1, null), ((Number) animatable2.getValue()).floatValue()), Integer.MAX_VALUE, 0, 0, 0, null, 0.0f, 62, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4311getClipgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, f(mutableState8), composer3, 0, 3504, 51196);
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer3 = composerStartRestartGroup;
            }
            final Modifier modifier4 = modifier2;
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.i08
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FloatWindowFatMaxZoneLabelKt.j(text, style, modifier4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 147) == 146) {
            if (i7 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            easing = (Easing) objRememberedValue;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
            }
            mutableState = (MutableState) objRememberedValue2;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
            }
            mutableState2 = (MutableState) objRememberedValue3;
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
            }
            mutableState3 = (MutableState) objRememberedValue4;
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
            }
            mutableState4 = (MutableState) objRememberedValue5;
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 != companion.getEmpty()) {
            }
            animatable = (Animatable) objRememberedValue6;
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 != companion.getEmpty()) {
            }
            animatable2 = (Animatable) objRememberedValue7;
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == companion.getEmpty()) {
            }
            mutableState5 = (MutableState) objRememberedValue8;
            zChangedInstance = ((i4 & 14) != 4) | ((i4 & 112) != 32) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changedInstance(animatable2);
            Object objRememberedValue92 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                animatable3 = animatable;
                mutableState6 = mutableState3;
                i6 = i4;
                mutableState7 = mutableState2;
                obj = null;
                f = 0.0f;
                mutableState8 = mutableState4;
                floatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1 = new FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1(text, style, animatable3, animatable2, mutableState5, mutableState, mutableState7, mutableState6, mutableState8, easing, null);
                composerStartRestartGroup.updateRememberedValue(floatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1);
                EffectsKt.LaunchedEffect(text, style, (Function2) floatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1, composerStartRestartGroup, i6 & 126);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier3, f, 1, obj);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    if (((Number) animatable3.getValue()).floatValue() > 0.01f) {
                        composer2 = composerStartRestartGroup;
                        modifier2 = modifier3;
                        f2 = 0.0f;
                        composer2.startReplaceGroup(-94259650);
                        composer2.endReplaceGroup();
                        composer3 = composer2;
                        TextKt.m1514Text4IGK_g(m(mutableState7), BasicMarqueeKt.m208basicMarquee1Mj1MLw$default(AlphaKt.alpha(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, 1, null), ((Number) animatable2.getValue()).floatValue()), Integer.MAX_VALUE, 0, 0, 0, null, 0.0f, 62, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4311getClipgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, f(mutableState8), composer3, 0, 3504, 51196);
                        composer3.endReplaceableGroup();
                        composer3.endNode();
                        composer3.endReplaceableGroup();
                        composer3.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                }
            }
        }
        final Modifier modifier42 = modifier2;
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final float d(fc2 fc2Var, float f) {
        return fc2Var.getInterpolation(f);
    }

    public static final void e(MutableState<TextStyle> mutableState, TextStyle textStyle) {
        mutableState.setValue(textStyle);
    }

    public static final TextStyle f(MutableState<TextStyle> mutableState) {
        return mutableState.getValue();
    }

    public static final void g(MutableState<TextStyle> mutableState, TextStyle textStyle) {
        mutableState.setValue(textStyle);
    }

    public static final boolean h(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void i(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit j(String str, TextStyle textStyle, Modifier modifier, int i, int i2, Composer composer, int i3) {
        c(str, textStyle, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final String k(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final void l(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    public static final String m(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final void n(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    public static final TextStyle o(MutableState<TextStyle> mutableState) {
        return mutableState.getValue();
    }
}
