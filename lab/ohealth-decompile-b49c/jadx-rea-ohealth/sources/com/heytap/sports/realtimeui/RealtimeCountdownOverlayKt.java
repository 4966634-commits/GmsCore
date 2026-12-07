package com.heytap.sports.realtimeui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieAnimationState;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sports.realtimeui.RealtimeCountdownOverlayKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.RealtimeCountdownUi;
import com.oplus.aiunit.vision.l4b;
import com.oplus.aiunit.vision.mof;
import com.oplus.aiunit.vision.vof;
import com.oplus.aiunit.vision.x3b;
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

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/lof;", "countdown", "", "displayedValue", "sportTitle", "", "sportIconResourceId", "", "isDarkTheme", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/lof;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLandroidx/compose/runtime/Composer;I)V", "", zzfjs.zzad, "animate", "rawResourceId", "Landroidx/compose/ui/Modifier;", "modifier", "e", "(JLjava/lang/String;ZILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "sport_realtime_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeCountdownOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeCountdownOverlay.kt\ncom/heytap/sports/realtimeui/RealtimeCountdownOverlayKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,126:1\n1116#2,6:127\n1116#2,6:177\n1116#2,6:183\n68#3,6:133\n74#3:167\n78#3:176\n78#4,11:139\n91#4:175\n456#5,8:150\n464#5,3:164\n467#5,3:172\n3737#6,6:158\n154#7:168\n154#7:169\n154#7:170\n154#7:171\n*S KotlinDebug\n*F\n+ 1 RealtimeCountdownOverlay.kt\ncom/heytap/sports/realtimeui/RealtimeCountdownOverlayKt\n*L\n44#1:127,6\n112#1:177,6\n119#1:183,6\n39#1:133,6\n39#1:167\n39#1:176\n39#1:139,11\n39#1:175\n39#1:150,8\n39#1:164,3\n39#1:172,3\n39#1:158,6\n67#1:168\n68#1:169\n70#1:170\n79#1:171\n*E\n"})
/* loaded from: classes7.dex */
public final class RealtimeCountdownOverlayKt {
    @Composable
    public static final void e(long j, final String str, final boolean z, int i, final Modifier modifier, Composer composer, final int i2) {
        final long j2;
        int i3;
        int i4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1034415200);
        if ((i2 & 6) == 0) {
            j2 = j;
            i3 = (composerStartRestartGroup.changed(j2) ? 4 : 2) | i2;
        } else {
            j2 = j;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 = i;
            i3 |= composerStartRestartGroup.changed(i4) ? 2048 : 1024;
        } else {
            i4 = i;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1034415200, i3, -1, "com.heytap.sports.realtimeui.RealtimeCountdownLottie (RealtimeCountdownOverlay.kt:101)");
            }
            LottieCompositionResult lottieCompositionResultR = RememberLottieCompositionKt.r(l4b.e.a(l4b.e.b(i4)), null, null, null, null, null, composerStartRestartGroup, 0, 62);
            composerStartRestartGroup.startMovableGroup(1935571025, composerStartRestartGroup.joinKey(Long.valueOf(j2), Integer.valueOf(i4)));
            if (z) {
                composerStartRestartGroup.startReplaceableGroup(-126801989);
                final LottieAnimationState lottieAnimationStateC = AnimateLottieCompositionAsStateKt.c(lottieCompositionResultR.getValue(), false, false, null, 0.0f, 1, null, false, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 222);
                x3b value = lottieCompositionResultR.getValue();
                ContentScale fit = ContentScale.INSTANCE.getFit();
                composerStartRestartGroup.startReplaceableGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(lottieAnimationStateC);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.iof
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(RealtimeCountdownOverlayKt.f(lottieAnimationStateC));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                composer2 = composerStartRestartGroup;
                LottieAnimationKt.c(value, (Function0) objRememberedValue, modifier, false, false, false, null, false, null, null, fit, false, composer2, (i3 >> 6) & 896, 6, 3064);
                composer2.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(-126411947);
                x3b value2 = lottieCompositionResultR.getValue();
                ContentScale fit2 = ContentScale.INSTANCE.getFit();
                composerStartRestartGroup.startReplaceableGroup(5004770);
                boolean z2 = (i3 & 112) == 32;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.jof
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(RealtimeCountdownOverlayKt.g(str));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                composer2 = composerStartRestartGroup;
                LottieAnimationKt.c(value2, (Function0) objRememberedValue2, modifier, false, false, false, null, false, null, null, fit2, false, composer2, (i3 >> 6) & 896, 6, 3064);
                composer2.endReplaceableGroup();
            }
            composer2.endMovableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i5 = i4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.kof
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeCountdownOverlayKt.h(j2, str, z, i5, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float f(LottieAnimationState lottieAnimationState) {
        return lottieAnimationState.getValue().floatValue();
    }

    public static final float g(String str) {
        return vof.g(str);
    }

    public static final Unit h(long j, String str, boolean z, int i, Modifier modifier, int i2, Composer composer, int i3) {
        e(j, str, z, i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i(@NotNull final RealtimeCountdownUi countdown, @NotNull final String displayedValue, @NotNull final String sportTitle, @Nullable final Integer num, final boolean z, @Nullable Composer composer, final int i) {
        int i2;
        Modifier modifierPointerInput;
        int i3;
        Object obj;
        BoxScopeInstance boxScopeInstance;
        float f;
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        Intrinsics.checkNotNullParameter(displayedValue, "displayedValue");
        Intrinsics.checkNotNullParameter(sportTitle, "sportTitle");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1916083093);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(countdown) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(displayedValue) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(sportTitle) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(num) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1916083093, i2, -1, "com.heytap.sports.realtimeui.RealtimeCountdownOverlay (RealtimeCountdownOverlay.kt:37)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            if (vof.B(countdown)) {
                composerStartRestartGroup.startReplaceableGroup(-1915703252);
                Long lValueOf = Long.valueOf(countdown.getToken());
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new RealtimeCountdownOverlayKt$RealtimeCountdownOverlay$1$1(null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, lValueOf, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(-1915285465);
                composerStartRestartGroup.endReplaceableGroup();
                modifierPointerInput = companion;
            }
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(modifierFillMaxSize$default.then(modifierPointerInput), z ? Color.INSTANCE.m2085getBlack0d7_KjU() : ColorKt.Color(4294375416L), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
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
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            if (num == null) {
                composerStartRestartGroup.startReplaceableGroup(655499504);
                composerStartRestartGroup.endReplaceableGroup();
                i3 = i2;
                boxScopeInstance = boxScopeInstance2;
                f = 0.0f;
                obj = null;
            } else {
                composerStartRestartGroup.startReplaceableGroup(655499505);
                Painter painterPainterResource = PainterResources_androidKt.painterResource(num.intValue(), composerStartRestartGroup, 0);
                i3 = i2;
                obj = null;
                boxScopeInstance = boxScopeInstance2;
                f = 0.0f;
                ImageKt.Image(painterPainterResource, (String) null, PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(OffsetKt.m515offsetVpY3zN4$default(boxScopeInstance2.align(companion, companion2.getCenter()), 0.0f, Dp.m4370constructorimpl(-154), 1, null), Dp.m4370constructorimpl(48)), ColorKt.Color(4280804712L), RoundedCornerShapeKt.getCircleShape()), Dp.m4370constructorimpl(6)), (Alignment) null, (ContentScale) null, 0.0f, painterPainterResource instanceof VectorPainter ? ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, Color.INSTANCE.m2085getBlack0d7_KjU(), 0, 2, null) : null, composerStartRestartGroup, 48, 56);
                composerStartRestartGroup.endReplaceableGroup();
            }
            TextKt.m1514Text4IGK_g(sportTitle, OffsetKt.m515offsetVpY3zN4$default(boxScopeInstance.align(companion, companion2.getCenter()), f, Dp.m4370constructorimpl(-108), 1, obj), ColorKt.Color(z ? 3875536895L : 3858759680L), TextUnitKt.getSp(24), (FontStyle) null, FontWeight.INSTANCE.getW600(), mof.b(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 6) & 14) | 199680, 0, 130960);
            composerStartRestartGroup = composerStartRestartGroup;
            e(countdown.getToken(), displayedValue, countdown.getAnimate(), z ? R$raw.sport_realtime_countdown_dark : R$raw.sport_realtime_countdown_light, SizeKt.fillMaxSize$default(companion, f, 1, obj), composerStartRestartGroup, (i3 & 112) | 24576);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hof
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RealtimeCountdownOverlayKt.j(countdown, displayedValue, sportTitle, num, z, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit j(RealtimeCountdownUi realtimeCountdownUi, String str, String str2, Integer num, boolean z, int i, Composer composer, int i2) {
        i(realtimeCountdownUi, str, str2, num, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
