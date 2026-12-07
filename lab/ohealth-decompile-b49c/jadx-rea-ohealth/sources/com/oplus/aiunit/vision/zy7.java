package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.heytap.sports.cast.floatwindow.FloatWindowOpacitySliderKt;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a¯\u0001\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "isPaused", "pauseEnabled", "interactive", "Landroidx/compose/ui/unit/Dp;", "dataPanelTopDp", "", "dataPanelHeightDp", "", "panelOpacity", "overlayAlpha", "contentOpacity", "Lkotlin/Function1;", "", "onContentOpacityChange", "Lkotlin/Function0;", "onContentOpacityChangeFinished", "Landroidx/compose/ui/Modifier;", "modifier", "fullscreenEnabled", "onCollapseClick", "onFullScreenClick", "onPauseResumeClick", "b", "(ZZZFIFFFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowChromeOperationPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowChromeOperationPanel.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowChromeOperationPanelKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,161:1\n77#2:162\n154#3:163\n154#3:164\n154#3:234\n154#3:240\n154#3:280\n154#3:281\n154#3:348\n154#3:349\n68#4,6:165\n74#4:199\n69#4,5:200\n74#4:233\n78#4:239\n69#4,5:241\n74#4:274\n78#4:279\n69#4,5:283\n74#4:316\n78#4:359\n78#4:364\n78#5,11:171\n78#5,11:205\n91#5:238\n78#5,11:246\n91#5:278\n78#5,11:288\n78#5,11:319\n91#5:353\n91#5:358\n91#5:363\n456#6,8:182\n464#6,3:196\n456#6,8:216\n464#6,3:230\n467#6,3:235\n456#6,8:257\n464#6,3:271\n467#6,3:275\n456#6,8:299\n464#6,3:313\n456#6,8:330\n464#6,3:344\n467#6,3:350\n467#6,3:355\n467#6,3:360\n3737#7,6:190\n3737#7,6:224\n3737#7,6:265\n3737#7,6:307\n3737#7,6:338\n51#8:282\n91#9,2:317\n93#9:347\n97#9:354\n*S KotlinDebug\n*F\n+ 1 FloatWindowChromeOperationPanel.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowChromeOperationPanelKt\n*L\n48#1:162\n59#1:163\n60#1:164\n78#1:234\n101#1:240\n118#1:280\n119#1:281\n144#1:348\n145#1:349\n63#1:165,6\n63#1:199\n64#1:200,5\n64#1:233\n64#1:239\n93#1:241,5\n93#1:274\n93#1:279\n114#1:283,5\n114#1:316\n114#1:359\n63#1:364\n63#1:171,11\n64#1:205,11\n64#1:238\n93#1:246,11\n93#1:278\n114#1:288,11\n128#1:319,11\n128#1:353\n114#1:358\n63#1:363\n63#1:182,8\n63#1:196,3\n64#1:216,8\n64#1:230,3\n64#1:235,3\n93#1:257,8\n93#1:271,3\n93#1:275,3\n114#1:299,8\n114#1:313,3\n128#1:330,8\n128#1:344,3\n128#1:350,3\n114#1:355,3\n63#1:360,3\n63#1:190,6\n64#1:224,6\n93#1:265,6\n114#1:307,6\n128#1:338,6\n119#1:282\n128#1:317,2\n128#1:347\n128#1:354\n*E\n"})
/* loaded from: classes7.dex */
public final class zy7 {
    /* JADX WARN: Removed duplicated region for block: B:103:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0153  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final boolean z, final boolean z2, final boolean z3, final float f, final int i, final float f2, final float f3, final float f4, @NotNull final Function1<? super Float, Unit> onContentOpacityChange, @NotNull final Function0<Unit> onContentOpacityChangeFinished, @Nullable Modifier modifier, boolean z4, @NotNull final Function0<Unit> onCollapseClick, @NotNull final Function0<Unit> onFullScreenClick, @NotNull final Function0<Unit> onPauseResumeClick, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        Composer composer2;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        int currentCompositeKeyHash5;
        Composer composerM1583constructorimpl5;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5;
        final boolean z5;
        final Modifier modifier2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onContentOpacityChange, "onContentOpacityChange");
        Intrinsics.checkNotNullParameter(onContentOpacityChangeFinished, "onContentOpacityChangeFinished");
        Intrinsics.checkNotNullParameter(onCollapseClick, "onCollapseClick");
        Intrinsics.checkNotNullParameter(onFullScreenClick, "onFullScreenClick");
        Intrinsics.checkNotNullParameter(onPauseResumeClick, "onPauseResumeClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(2123390839);
        if ((i2 & 6) == 0) {
            i5 = i2 | (composerStartRestartGroup.changed(z) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(z3) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i5 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= composerStartRestartGroup.changed(f2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i5 |= composerStartRestartGroup.changed(f3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i5 |= composerStartRestartGroup.changed(f4) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onContentOpacityChange) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onContentOpacityChangeFinished) ? 536870912 : 268435456;
        }
        int i10 = i5;
        int i11 = i4 & 1024;
        if (i11 != 0) {
            i7 = i3 | 6;
            i6 = i11;
        } else if ((i3 & 6) == 0) {
            i6 = i11;
            i7 = i3 | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        } else {
            i6 = i11;
            i7 = i3;
        }
        int i12 = i4 & 2048;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                i8 = i12;
                i7 |= composerStartRestartGroup.changed(z4) ? 32 : 16;
            }
            if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(onCollapseClick) ? 256 : 128;
            }
            if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(onFullScreenClick) ? 2048 : 1024;
            }
            if ((i3 & 24576) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(onPauseResumeClick) ? 16384 : 8192;
            }
            i9 = i7;
            if ((i10 & 306783379) != 306783378 && (i9 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
                z5 = z4;
                composer2 = composerStartRestartGroup;
            } else {
                Modifier modifier3 = i6 == 0 ? Modifier.INSTANCE : modifier;
                boolean z6 = i8 == 0 ? true : z4;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2123390839, i10, i9, "com.heytap.sports.cast.floatwindow.FloatWindowChromeOperationPanel (FloatWindowChromeOperationPanel.kt:46)");
                }
                Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                String string = !z ? context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_notification_action_resume) : context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_notification_action_pause);
                Intrinsics.checkNotNull(string);
                int i13 = !z ? com.heytap.sports.sportcast.R$drawable.sport_cast_ic_float_play_plain : com.heytap.sports.sportcast.R$drawable.sport_cast_ic_float_pause_plain;
                float fM4370constructorimpl = Dp.m4370constructorimpl(36);
                float fM4370constructorimpl2 = Dp.m4370constructorimpl(4);
                String str = string;
                float fCoerceIn = RangesKt.coerceIn(f2 * f3, 0.0f, 1.0f);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Alignment.Companion companion = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Modifier modifier4 = modifier3;
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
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
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(boxScopeInstance.align(companion3, companion.getTopCenter()), mz7.g()), fM4370constructorimpl);
                Alignment center = companion.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(AlphaKt.alpha(SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null), fCoerceIn), mz7.c()).then(Build.VERSION.SDK_INT < 31 ? BlurKt.m1714blurF8QBwvs$default(companion3, Dp.m4370constructorimpl(2), null, 2, null) : companion3), mz7.b(), null, 2, null), composerStartRestartGroup, 0);
                FloatWindowOpacitySliderKt.c(f4, onContentOpacityChange, onContentOpacityChangeFinished, AlphaKt.alpha(companion3, f3), 0.0f, 0.0f, 0L, 0L, 0L, 0.0f, composerStartRestartGroup, (i10 >> 21) & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, 1008);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                float f5 = i;
                Modifier modifierAlpha = AlphaKt.alpha(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(OffsetKt.m512absoluteOffsetVpY3zN4(boxScopeInstance.align(companion3, companion.getTopStart()), mz7.h(), f), mz7.g()), Dp.m4370constructorimpl(f5)), fCoerceIn);
                Alignment center2 = companion.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierAlpha);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor3);
                }
                composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy3, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                int i14 = i9 << 3;
                e18.f(i13, str, z3, z2, null, onPauseResumeClick, composerStartRestartGroup, (i10 & 896) | ((i10 << 6) & 7168) | (458752 & i14), 16);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(AlphaKt.alpha(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(OffsetKt.m512absoluteOffsetVpY3zN4(boxScopeInstance.align(companion3, companion.getTopCenter()), Dp.m4370constructorimpl(0), Dp.m4370constructorimpl(Dp.m4370constructorimpl(f + Dp.m4370constructorimpl(f5)) + fM4370constructorimpl2)), mz7.g()), fM4370constructorimpl), fCoerceIn), mz7.c()), mz7.b(), null, 2, null);
                Alignment center3 = companion.getCenter();
                composer2.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(center3, false, composer2, 6);
                composer2.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
                if (composer2.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.useNode();
                } else {
                    composer2.createNode(constructor4);
                }
                composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy4, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash4 = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null);
                Alignment.Vertical centerVertically = companion.getCenterVertically();
                Arrangement.HorizontalOrVertical spaceEvenly = Arrangement.INSTANCE.getSpaceEvenly();
                composer2.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceEvenly, centerVertically, composer2, 54);
                composer2.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default2);
                if (composer2.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.useNode();
                } else {
                    composer2.createNode(constructor5);
                }
                composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer2);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash5 = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i15 = com.heytap.sports.sportcast.R$drawable.sport_cast_ic_float_collapse_plain;
                String string2 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_float_collapse);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                e18.h(i15, string2, SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null), 0.0f, 1, null), z3, onCollapseClick, composer2, ((i10 << 3) & 7168) | (57344 & (i9 << 6)), 0);
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl(1)), Dp.m4370constructorimpl(20)), ColorKt.Color(1728053247), null, 2, null), composer2, 6);
                int i16 = com.heytap.sports.sportcast.R$drawable.sport_cast_ic_float_fullscreen_plain;
                String string3 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_float_fullscreen);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                e18.h(i16, string3, SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null), 0.0f, 1, null), !z3 && z6, onFullScreenClick, composer2, i14 & 57344, 0);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z6;
                modifier2 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yy7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return zy7.c(z, z2, z3, f, i, f2, f3, f4, onContentOpacityChange, onContentOpacityChangeFinished, modifier2, z5, onCollapseClick, onFullScreenClick, onPauseResumeClick, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i7 |= 48;
        i8 = i12;
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i3 & 24576) == 0) {
        }
        i9 = i7;
        if ((i10 & 306783379) != 306783378) {
            if (i6 == 0) {
            }
            if (i8 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Context context2 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            if (!z) {
            }
            Intrinsics.checkNotNull(string);
            int i132 = !z ? com.heytap.sports.sportcast.R$drawable.sport_cast_ic_float_play_plain : com.heytap.sports.sportcast.R$drawable.sport_cast_ic_float_pause_plain;
            float fM4370constructorimpl3 = Dp.m4370constructorimpl(36);
            float fM4370constructorimpl22 = Dp.m4370constructorimpl(4);
            String str2 = string;
            float fCoerceIn2 = RangesKt.coerceIn(f2 * f3, 0.0f, 1.0f);
            Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy5 = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor6 = companion22.getConstructor();
            Modifier modifier42 = modifier3;
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default3);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy5, companion22.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap6, companion22.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion22.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion32 = Modifier.INSTANCE;
                Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(boxScopeInstance2.align(companion32, companion4.getTopCenter()), mz7.g()), fM4370constructorimpl3);
                Alignment center4 = companion4.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(center4, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy22, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion22.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(AlphaKt.alpha(SizeKt.fillMaxSize$default(companion32, 0.0f, 1, null), fCoerceIn2), mz7.c()).then(Build.VERSION.SDK_INT < 31 ? BlurKt.m1714blurF8QBwvs$default(companion32, Dp.m4370constructorimpl(2), null, 2, null) : companion32), mz7.b(), null, 2, null), composerStartRestartGroup, 0);
                    FloatWindowOpacitySliderKt.c(f4, onContentOpacityChange, onContentOpacityChangeFinished, AlphaKt.alpha(companion32, f3), 0.0f, 0.0f, 0L, 0L, 0L, 0.0f, composerStartRestartGroup, (i10 >> 21) & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, 1008);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    float f52 = i;
                    Modifier modifierAlpha2 = AlphaKt.alpha(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(OffsetKt.m512absoluteOffsetVpY3zN4(boxScopeInstance2.align(companion32, companion4.getTopStart()), mz7.h(), f), mz7.g()), Dp.m4370constructorimpl(f52)), fCoerceIn2);
                    Alignment center22 = companion4.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy32 = BoxKt.rememberBoxMeasurePolicy(center22, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor32 = companion22.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierAlpha2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy32, companion22.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion22.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion22.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting()) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        int i142 = i9 << 3;
                        e18.f(i132, str2, z3, z2, null, onPauseResumeClick, composerStartRestartGroup, (i10 & 896) | ((i10 << 6) & 7168) | (458752 & i142), 16);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(AlphaKt.alpha(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(OffsetKt.m512absoluteOffsetVpY3zN4(boxScopeInstance2.align(companion32, companion4.getTopCenter()), Dp.m4370constructorimpl(0), Dp.m4370constructorimpl(Dp.m4370constructorimpl(f + Dp.m4370constructorimpl(f52)) + fM4370constructorimpl22)), mz7.g()), fM4370constructorimpl3), fCoerceIn2), mz7.c()), mz7.b(), null, 2, null);
                        Alignment center32 = companion4.getCenter();
                        composer2.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy42 = BoxKt.rememberBoxMeasurePolicy(center32, false, composer2, 6);
                        composer2.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap42 = composer2.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor42 = companion22.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default2);
                        if (composer2.getApplier() == null) {
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                        }
                        composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy42, companion22.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion22.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = companion22.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl4.getInserting()) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            Modifier modifierFillMaxSize$default22 = SizeKt.fillMaxSize$default(companion32, 0.0f, 1, null);
                            Alignment.Vertical centerVertically2 = companion4.getCenterVertically();
                            Arrangement.HorizontalOrVertical spaceEvenly2 = Arrangement.INSTANCE.getSpaceEvenly();
                            composer2.startReplaceableGroup(693286680);
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceEvenly2, centerVertically2, composer2, 54);
                            composer2.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap52 = composer2.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor52 = companion22.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf52 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default22);
                            if (composer2.getApplier() == null) {
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                            }
                            composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy2, companion22.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap52, companion22.getSetResolvedCompositionLocals());
                            setCompositeKeyHash5 = companion22.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl5.getInserting()) {
                                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                                function3ModifierMaterializerOf52.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                int i152 = com.heytap.sports.sportcast.R$drawable.sport_cast_ic_float_collapse_plain;
                                String string22 = context2.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_float_collapse);
                                Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                                e18.h(i152, string22, SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance2, companion32, 1.0f, false, 2, null), 0.0f, 1, null), z3, onCollapseClick, composer2, ((i10 << 3) & 7168) | (57344 & (i9 << 6)), 0);
                                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion32, Dp.m4370constructorimpl(1)), Dp.m4370constructorimpl(20)), ColorKt.Color(1728053247), null, 2, null), composer2, 6);
                                int i162 = com.heytap.sports.sportcast.R$drawable.sport_cast_ic_float_fullscreen_plain;
                                String string32 = context2.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_float_fullscreen);
                                Intrinsics.checkNotNullExpressionValue(string32, "getString(...)");
                                if (z3) {
                                    e18.h(i162, string32, SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance2, companion32, 1.0f, false, 2, null), 0.0f, 1, null), !z3 && z6, onFullScreenClick, composer2, i142 & 57344, 0);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    z5 = z6;
                                    modifier2 = modifier42;
                                }
                            }
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit c(boolean z, boolean z2, boolean z3, float f, int i, float f2, float f3, float f4, Function1 function1, Function0 function0, Modifier modifier, boolean z4, Function0 function02, Function0 function03, Function0 function04, int i2, int i3, int i4, Composer composer, int i5) {
        b(z, z2, z3, f, i, f2, f3, f4, function1, function0, modifier, z4, function02, function03, function04, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
