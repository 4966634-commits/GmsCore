package com.heytap.sports.cast.floatwindow;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Dp;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.sports.cast.floatwindow.FloatWindowContentKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.e18;
import com.oplus.aiunit.vision.mz7;
import com.oplus.aiunit.vision.pz7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u009f\u0002\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0083\u0002\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u001c\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a%\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0003¢\u0006\u0004\b\"\u0010#¨\u0006'²\u0006\f\u0010$\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u00020%8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/o3p;", "data", "", "isExpanded", "isCourseProjection", "", "dataPanelHeightDp", "windowHeightDp", "enableDataPanelTopAnimation", "", "forcedDataPanelTopDp", "expandedDataPanelTopDp", "castScale", "contentOpacity", "Lkotlin/Function1;", "", "onContentOpacityChange", "Lkotlin/Function0;", "onContentOpacityChangeFinished", "Lkotlin/Function2;", "onDrag", "onDragStart", "onDragEnd", "onClick", "onCollapseClick", "onFullScreenClick", "onPauseResumeClick", "onOverlayClick", "fullscreenEnabled", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/o3p;ZZIIZLjava/lang/Float;IFFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;IIII)V", "t", "(Lcom/oplus/aiunit/vision/o3p;ZZIIZLjava/lang/Float;IFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;III)V", "visible", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "overlayAlpha", "Landroidx/compose/ui/unit/Dp;", "dataPanelTop", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowContent.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowContentKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,301:1\n1225#2,6:302\n1225#2,6:308\n1225#2,6:314\n1225#2,6:320\n1225#2,6:327\n1225#2,6:333\n1225#2,6:339\n1225#2,6:348\n1225#2,6:390\n1225#2,6:396\n1225#2,6:448\n1225#2,6:490\n1225#2,6:496\n1225#2,6:502\n1225#2,6:508\n1225#2,6:514\n1225#2,6:520\n1225#2,6:527\n1225#2,6:533\n1225#2,6:539\n1225#2,6:545\n1225#2,6:551\n1225#2,6:557\n77#3:326\n154#4:345\n154#4:346\n174#4:347\n154#4:389\n154#4:526\n68#5,6:354\n74#5:388\n68#5,6:402\n74#5:436\n78#5:442\n78#5:447\n78#6,11:360\n78#6,11:408\n91#6:441\n91#6:446\n78#6,11:461\n91#6:566\n456#7,8:371\n464#7,3:385\n456#7,8:419\n464#7,3:433\n467#7,3:438\n467#7,3:443\n456#7,8:472\n464#7,3:486\n467#7,3:563\n3737#8,6:379\n3737#8,6:427\n3737#8,6:480\n88#9:437\n86#10,7:454\n93#10:489\n97#10:567\n81#11:568\n81#11:569\n*S KotlinDebug\n*F\n+ 1 FloatWindowContent.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowContentKt\n*L\n58#1:302,6\n59#1:308,6\n61#1:314,6\n62#1:320,6\n71#1:327,6\n118#1:333,6\n119#1:339,6\n150#1:348,6\n163#1:390,6\n173#1:396,6\n242#1:448,6\n264#1:490,6\n265#1:496,6\n266#1:502,6\n267#1:508,6\n268#1:514,6\n269#1:520,6\n292#1:527,6\n293#1:533,6\n294#1:539,6\n295#1:545,6\n296#1:551,6\n297#1:557,6\n70#1:326\n134#1:345\n135#1:346\n137#1:347\n159#1:389\n271#1:526\n146#1:354,6\n146#1:388\n177#1:402,6\n177#1:436\n177#1:442\n146#1:447\n146#1:360,11\n177#1:408,11\n177#1:441\n146#1:446\n252#1:461,11\n252#1:566\n146#1:371,8\n146#1:385,3\n177#1:419,8\n177#1:433,3\n177#1:438,3\n146#1:443,3\n252#1:472,8\n252#1:486,3\n252#1:563,3\n146#1:379,6\n177#1:427,6\n252#1:480,6\n192#1:437\n252#1:454,7\n252#1:489\n252#1:567\n127#1:568\n136#1:569\n*E\n"})
/* loaded from: classes7.dex */
public final class FloatWindowContentKt {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void A(final boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1207629058);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1207629058, i2, -1, "com.heytap.sports.cast.floatwindow.FloatWindowExpandedTapLayer (FloatWindowContent.kt:235)");
            }
            if (!z) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.bz7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FloatWindowContentKt.B(z, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            BoxKt.Box(ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxSize$default, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0, 28, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.cz7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatWindowContentKt.C(z, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit B(boolean z, Function0 function0, int i, Composer composer, int i2) {
        A(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit C(boolean z, Function0 function0, int i, Composer composer, int i2) {
        A(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014d  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@NotNull final WatchSportDisplayData data, final boolean z, boolean z2, int i, final int i2, boolean z3, @Nullable Float f, int i3, float f2, float f3, @Nullable Function1<? super Float, Unit> function1, @Nullable Function0<Unit> function0, @NotNull final Function2<? super Float, ? super Float, Unit> onDrag, @Nullable Function0<Unit> function02, @Nullable Function0<Unit> function03, @NotNull final Function0<Unit> onClick, @NotNull final Function0<Unit> onCollapseClick, @NotNull final Function0<Unit> onFullScreenClick, @NotNull final Function0<Unit> onPauseResumeClick, @NotNull final Function0<Unit> onOverlayClick, boolean z4, @Nullable Composer composer, final int i4, final int i5, final int i6, final int i7) {
        int i8;
        boolean z5;
        boolean z6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        float f4;
        boolean z7;
        Function1<? super Float, Unit> function12;
        Function1<? super Float, Unit> function13;
        Function0<Unit> function04;
        Function0<Unit> function05;
        Function0<Unit> function06;
        Function0<Unit> function07;
        Function0<Unit> function08;
        Density density;
        boolean zChanged;
        Object objRememberedValue;
        final boolean z8;
        final boolean z9;
        final Float f5;
        final int i30;
        final int i31;
        Composer composer2;
        final Function0<Unit> function09;
        final Function0<Unit> function010;
        final Function1<? super Float, Unit> function14;
        final Function0<Unit> function011;
        final float f6;
        final float f7;
        final boolean z10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDrag, "onDrag");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onCollapseClick, "onCollapseClick");
        Intrinsics.checkNotNullParameter(onFullScreenClick, "onFullScreenClick");
        Intrinsics.checkNotNullParameter(onPauseResumeClick, "onPauseResumeClick");
        Intrinsics.checkNotNullParameter(onOverlayClick, "onOverlayClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1114365109);
        if ((i4 & 6) == 0) {
            i8 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i4;
        } else {
            i8 = i4;
        }
        if ((i4 & 48) == 0) {
            z5 = z;
            i8 |= composerStartRestartGroup.changed(z5) ? 32 : 16;
        } else {
            z5 = z;
        }
        int i32 = i7 & 4;
        if (i32 != 0) {
            i8 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                z6 = z2;
                i8 |= composerStartRestartGroup.changed(z6) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 == 0) {
                i8 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    i10 = i;
                    i8 |= composerStartRestartGroup.changed(i10) ? 2048 : 1024;
                }
                if ((i4 & 24576) == 0) {
                    i11 = i2;
                    i8 |= composerStartRestartGroup.changed(i11) ? 16384 : 8192;
                } else {
                    i11 = i2;
                }
                i12 = i7 & 32;
                if (i12 != 0) {
                    i8 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i8 |= composerStartRestartGroup.changed(z3) ? 131072 : 65536;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    i8 |= composerStartRestartGroup.changed(f) ? 1048576 : 524288;
                }
                i14 = i7 & 128;
                if (i14 != 0) {
                    i8 |= 12582912;
                } else {
                    if ((i4 & 12582912) == 0) {
                        i15 = i14;
                        i8 |= composerStartRestartGroup.changed(i3) ? 8388608 : 4194304;
                    }
                    i16 = i7 & 256;
                    if (i16 == 0) {
                        i8 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        i8 |= composerStartRestartGroup.changed(f2) ? 67108864 : 33554432;
                    }
                    i17 = i7 & 512;
                    if (i17 == 0) {
                        i8 |= 805306368;
                    } else {
                        if ((i4 & 805306368) == 0) {
                            i18 = i17;
                            i8 |= composerStartRestartGroup.changed(f3) ? 536870912 : 268435456;
                        }
                        i19 = i7 & 1024;
                        if (i19 != 0) {
                            i21 = i5 | 6;
                            i20 = i19;
                        } else if ((i5 & 6) == 0) {
                            i20 = i19;
                            i21 = i5 | (composerStartRestartGroup.changedInstance(function1) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i5;
                        }
                        i22 = i7 & 2048;
                        if (i22 != 0) {
                            i21 |= 48;
                        } else {
                            if ((i5 & 48) == 0) {
                                i23 = i22;
                                i21 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
                            }
                            if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                                i21 |= composerStartRestartGroup.changedInstance(onDrag) ? 256 : 128;
                            }
                            int i33 = i21;
                            i24 = i7 & 8192;
                            if (i24 == 0) {
                                i25 = i33 | ConfigPackage.FRAME_SIZE_4;
                            } else {
                                int i34 = i33;
                                if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
                                    i34 |= composerStartRestartGroup.changedInstance(function02) ? 2048 : 1024;
                                }
                                i25 = i34;
                            }
                            i26 = i7 & 16384;
                            if (i26 != 0) {
                                i27 = i25;
                                if ((i5 & 24576) == 0) {
                                    i27 |= composerStartRestartGroup.changedInstance(function03) ? 16384 : 8192;
                                }
                                if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                    i27 |= composerStartRestartGroup.changedInstance(onClick) ? 131072 : 65536;
                                }
                                if ((i5 & 1572864) == 0) {
                                    i27 |= composerStartRestartGroup.changedInstance(onCollapseClick) ? 1048576 : 524288;
                                }
                                if ((i5 & 12582912) == 0) {
                                    i27 |= composerStartRestartGroup.changedInstance(onFullScreenClick) ? 8388608 : 4194304;
                                }
                                if ((i5 & 100663296) == 0) {
                                    i27 |= composerStartRestartGroup.changedInstance(onPauseResumeClick) ? 67108864 : 33554432;
                                }
                                if ((i5 & 805306368) == 0) {
                                    i27 |= composerStartRestartGroup.changedInstance(onOverlayClick) ? 536870912 : 268435456;
                                }
                                int i35 = i27;
                                i28 = i7 & 1048576;
                                if (i28 != 0) {
                                    i29 = i6 | 6;
                                } else if ((i6 & 6) == 0) {
                                    i29 = i6 | (composerStartRestartGroup.changed(z4) ? 4 : 2);
                                } else {
                                    i29 = i6;
                                }
                                if ((i8 & 306783379) == 306783378 && (306783379 & i35) == 306783378 && (i29 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    z8 = z3;
                                    f5 = f;
                                    f7 = f2;
                                    f6 = f3;
                                    function09 = function0;
                                    function010 = function03;
                                    z10 = z4;
                                    composer2 = composerStartRestartGroup;
                                    z9 = z6;
                                    i31 = i10;
                                    i30 = i3;
                                    function14 = function1;
                                    function011 = function02;
                                } else {
                                    if (i32 != 0) {
                                        z6 = false;
                                    }
                                    if (i9 != 0) {
                                        i10 = 152;
                                    }
                                    boolean z11 = i12 == 0 ? true : z3;
                                    Float f8 = i13 == 0 ? null : f;
                                    int i36 = i15 == 0 ? 40 : i3;
                                    f4 = i16 == 0 ? 1.0f : f2;
                                    float f9 = i18 == 0 ? 1.0f : f3;
                                    if (i20 == 0) {
                                        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                        z7 = z11;
                                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.az7
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return FloatWindowContentKt.n(((Float) obj).floatValue());
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                        }
                                        function12 = (Function1) objRememberedValue2;
                                    } else {
                                        z7 = z11;
                                        function12 = function1;
                                    }
                                    if (i23 == 0) {
                                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                        function13 = function12;
                                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.dz7
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return FloatWindowContentKt.p();
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                        }
                                        function04 = (Function0) objRememberedValue3;
                                    } else {
                                        function13 = function12;
                                        function04 = function0;
                                    }
                                    if (i24 == 0) {
                                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                        function05 = function04;
                                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.ez7
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return FloatWindowContentKt.q();
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                        }
                                        function06 = (Function0) objRememberedValue4;
                                    } else {
                                        function05 = function04;
                                        function06 = function02;
                                    }
                                    if (i26 == 0) {
                                        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.fz7
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return FloatWindowContentKt.r();
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                        }
                                        function07 = (Function0) objRememberedValue5;
                                    } else {
                                        function07 = function03;
                                    }
                                    boolean z12 = i28 == 0 ? true : z4;
                                    final Function0<Unit> function012 = function06;
                                    if (ComposerKt.isTraceInProgress()) {
                                        function08 = function07;
                                    } else {
                                        function08 = function07;
                                        ComposerKt.traceEventStart(1114365109, i8, i35, "com.heytap.sports.cast.floatwindow.FloatWindowContent (FloatWindowContent.kt:68)");
                                    }
                                    density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                    zChanged = composerStartRestartGroup.changed(density) | ((234881024 & i8) != 67108864);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = DensityKt.Density(density.getDensity() * f4, 1.0f);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    ProvidedValue<Density> providedValueProvides = CompositionLocalsKt.getLocalDensity().provides((Density) objRememberedValue);
                                    z8 = z7;
                                    z9 = z6;
                                    final boolean z13 = z5;
                                    f5 = f8;
                                    i30 = i36;
                                    final float f10 = f9;
                                    final Function0<Unit> function013 = function05;
                                    final boolean z14 = z12;
                                    final int i37 = i11;
                                    i31 = i10;
                                    final Function1<? super Float, Unit> function15 = function13;
                                    final Function0<Unit> function014 = function08;
                                    Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.gz7
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return FloatWindowContentKt.s(data, z13, z9, i31, i37, z8, f5, i30, f10, function15, function013, onDrag, function012, function014, onClick, onCollapseClick, onFullScreenClick, onPauseResumeClick, onOverlayClick, z14, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    };
                                    composer2 = composerStartRestartGroup;
                                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-280612491, true, function2, composer2, 54), composer2, ProvidedValue.$stable | 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    function09 = function013;
                                    function010 = function014;
                                    function14 = function15;
                                    function011 = function012;
                                    f6 = f10;
                                    f7 = f4;
                                    z10 = z14;
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hz7
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return FloatWindowContentKt.o(data, z, z9, i31, i2, z8, f5, i30, f7, f6, function14, function09, onDrag, function011, function010, onClick, onCollapseClick, onFullScreenClick, onPauseResumeClick, onOverlayClick, z10, i4, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i27 = i25 | 24576;
                            if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            }
                            if ((i5 & 1572864) == 0) {
                            }
                            if ((i5 & 12582912) == 0) {
                            }
                            if ((i5 & 100663296) == 0) {
                            }
                            if ((i5 & 805306368) == 0) {
                            }
                            int i352 = i27;
                            i28 = i7 & 1048576;
                            if (i28 != 0) {
                            }
                            if ((i8 & 306783379) == 306783378) {
                                if (i32 != 0) {
                                }
                                if (i9 != 0) {
                                }
                                if (i12 == 0) {
                                }
                                if (i13 == 0) {
                                }
                                if (i15 == 0) {
                                }
                                if (i16 == 0) {
                                }
                                if (i18 == 0) {
                                }
                                if (i20 == 0) {
                                }
                                if (i23 == 0) {
                                }
                                if (i24 == 0) {
                                }
                                if (i26 == 0) {
                                }
                                if (i28 == 0) {
                                }
                                final Function0 function0122 = function06;
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                zChanged = composerStartRestartGroup.changed(density) | ((234881024 & i8) != 67108864);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = DensityKt.Density(density.getDensity() * f4, 1.0f);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    ProvidedValue<Density> providedValueProvides2 = CompositionLocalsKt.getLocalDensity().provides((Density) objRememberedValue);
                                    z8 = z7;
                                    z9 = z6;
                                    final boolean z132 = z5;
                                    f5 = f8;
                                    i30 = i36;
                                    final float f102 = f9;
                                    final Function0 function0132 = function05;
                                    final boolean z142 = z12;
                                    final int i372 = i11;
                                    i31 = i10;
                                    final Function1 function152 = function13;
                                    final Function0 function0142 = function08;
                                    Function2 function22 = new Function2() { // from class: com.oplus.aiunit.vision.gz7
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return FloatWindowContentKt.s(data, z132, z9, i31, i372, z8, f5, i30, f102, function152, function0132, onDrag, function0122, function0142, onClick, onCollapseClick, onFullScreenClick, onPauseResumeClick, onOverlayClick, z142, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    };
                                    composer2 = composerStartRestartGroup;
                                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides2, ComposableLambdaKt.rememberComposableLambda(-280612491, true, function22, composer2, 54), composer2, ProvidedValue.$stable | 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    function09 = function0132;
                                    function010 = function0142;
                                    function14 = function152;
                                    function011 = function0122;
                                    f6 = f102;
                                    f7 = f4;
                                    z10 = z142;
                                }
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        i23 = i22;
                        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                        }
                        int i332 = i21;
                        i24 = i7 & 8192;
                        if (i24 == 0) {
                        }
                        i26 = i7 & 16384;
                        if (i26 != 0) {
                        }
                        if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        }
                        if ((i5 & 1572864) == 0) {
                        }
                        if ((i5 & 12582912) == 0) {
                        }
                        if ((i5 & 100663296) == 0) {
                        }
                        if ((i5 & 805306368) == 0) {
                        }
                        int i3522 = i27;
                        i28 = i7 & 1048576;
                        if (i28 != 0) {
                        }
                        if ((i8 & 306783379) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    i18 = i17;
                    i19 = i7 & 1024;
                    if (i19 != 0) {
                    }
                    i22 = i7 & 2048;
                    if (i22 != 0) {
                    }
                    i23 = i22;
                    if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    }
                    int i3322 = i21;
                    i24 = i7 & 8192;
                    if (i24 == 0) {
                    }
                    i26 = i7 & 16384;
                    if (i26 != 0) {
                    }
                    if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    }
                    if ((i5 & 1572864) == 0) {
                    }
                    if ((i5 & 12582912) == 0) {
                    }
                    if ((i5 & 100663296) == 0) {
                    }
                    if ((i5 & 805306368) == 0) {
                    }
                    int i35222 = i27;
                    i28 = i7 & 1048576;
                    if (i28 != 0) {
                    }
                    if ((i8 & 306783379) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i15 = i14;
                i16 = i7 & 256;
                if (i16 == 0) {
                }
                i17 = i7 & 512;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i7 & 1024;
                if (i19 != 0) {
                }
                i22 = i7 & 2048;
                if (i22 != 0) {
                }
                i23 = i22;
                if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                }
                int i33222 = i21;
                i24 = i7 & 8192;
                if (i24 == 0) {
                }
                i26 = i7 & 16384;
                if (i26 != 0) {
                }
                if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                if ((i5 & 1572864) == 0) {
                }
                if ((i5 & 12582912) == 0) {
                }
                if ((i5 & 100663296) == 0) {
                }
                if ((i5 & 805306368) == 0) {
                }
                int i352222 = i27;
                i28 = i7 & 1048576;
                if (i28 != 0) {
                }
                if ((i8 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            i10 = i;
            if ((i4 & 24576) == 0) {
            }
            i12 = i7 & 32;
            if (i12 != 0) {
            }
            i13 = i7 & 64;
            if (i13 != 0) {
            }
            i14 = i7 & 128;
            if (i14 != 0) {
            }
            i15 = i14;
            i16 = i7 & 256;
            if (i16 == 0) {
            }
            i17 = i7 & 512;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i7 & 1024;
            if (i19 != 0) {
            }
            i22 = i7 & 2048;
            if (i22 != 0) {
            }
            i23 = i22;
            if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            }
            int i332222 = i21;
            i24 = i7 & 8192;
            if (i24 == 0) {
            }
            i26 = i7 & 16384;
            if (i26 != 0) {
            }
            if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i5 & 1572864) == 0) {
            }
            if ((i5 & 12582912) == 0) {
            }
            if ((i5 & 100663296) == 0) {
            }
            if ((i5 & 805306368) == 0) {
            }
            int i3522222 = i27;
            i28 = i7 & 1048576;
            if (i28 != 0) {
            }
            if ((i8 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        z6 = z2;
        i9 = i7 & 8;
        if (i9 == 0) {
        }
        i10 = i;
        if ((i4 & 24576) == 0) {
        }
        i12 = i7 & 32;
        if (i12 != 0) {
        }
        i13 = i7 & 64;
        if (i13 != 0) {
        }
        i14 = i7 & 128;
        if (i14 != 0) {
        }
        i15 = i14;
        i16 = i7 & 256;
        if (i16 == 0) {
        }
        i17 = i7 & 512;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i7 & 1024;
        if (i19 != 0) {
        }
        i22 = i7 & 2048;
        if (i22 != 0) {
        }
        i23 = i22;
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        int i3322222 = i21;
        i24 = i7 & 8192;
        if (i24 == 0) {
        }
        i26 = i7 & 16384;
        if (i26 != 0) {
        }
        if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i5 & 1572864) == 0) {
        }
        if ((i5 & 12582912) == 0) {
        }
        if ((i5 & 100663296) == 0) {
        }
        if ((i5 & 805306368) == 0) {
        }
        int i35222222 = i27;
        i28 = i7 & 1048576;
        if (i28 != 0) {
        }
        if ((i8 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final Unit n(float f) {
        return Unit.INSTANCE;
    }

    public static final Unit o(WatchSportDisplayData watchSportDisplayData, boolean z, boolean z2, int i, int i2, boolean z3, Float f, int i3, float f2, float f3, Function1 function1, Function0 function0, Function2 function2, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, boolean z4, int i4, int i5, int i6, int i7, Composer composer, int i8) {
        m(watchSportDisplayData, z, z2, i, i2, z3, f, i3, f2, f3, function1, function0, function2, function02, function03, function04, function05, function06, function07, function08, z4, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), RecomposeScopeImplKt.updateChangedFlags(i6), i7);
        return Unit.INSTANCE;
    }

    public static final Unit p() {
        return Unit.INSTANCE;
    }

    public static final Unit q() {
        return Unit.INSTANCE;
    }

    public static final Unit r() {
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit s(WatchSportDisplayData watchSportDisplayData, boolean z, boolean z2, int i, int i2, boolean z3, Float f, int i3, float f2, Function1 function1, Function0 function0, Function2 function2, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, boolean z4, Composer composer, int i4) {
        if ((i4 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-280612491, i4, -1, "com.heytap.sports.cast.floatwindow.FloatWindowContent.<anonymous> (FloatWindowContent.kt:78)");
            }
            t(watchSportDisplayData, z, z2, i, i2, z3, f, i3, f2, function1, function0, function2, function02, function03, function04, function05, function06, function07, function08, z4, composer, 0, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(final WatchSportDisplayData watchSportDisplayData, final boolean z, final boolean z2, final int i, final int i2, final boolean z3, final Float f, final int i3, final float f2, final Function1<? super Float, Unit> function1, final Function0<Unit> function0, final Function2<? super Float, ? super Float, Unit> function2, Function0<Unit> function02, Function0<Unit> function03, final Function0<Unit> function04, final Function0<Unit> function05, final Function0<Unit> function06, final Function0<Unit> function07, final Function0<Unit> function08, final boolean z4, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Function0<Unit> function09;
        Function0<Unit> function010;
        State<Float> stateAnimateFloatAsState;
        State stateRememberUpdatedState;
        Object objRememberedValue;
        Composer.Companion companion;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        Function0<Unit> function011;
        Function0<Unit> function012;
        final Function0<Unit> function013;
        Composer composer2;
        final Function0<Unit> function014;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-81269501);
        if ((i4 & 6) == 0) {
            i7 = i4 | (composerStartRestartGroup.changedInstance(watchSportDisplayData) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i7 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i7 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= composerStartRestartGroup.changed(i2) ? 16384 : 8192;
        }
        if ((1572864 & i4) == 0) {
            i7 |= composerStartRestartGroup.changed(f) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i7 |= composerStartRestartGroup.changed(i3) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i7 |= composerStartRestartGroup.changed(f2) ? 67108864 : 33554432;
        }
        if ((805306368 & i4) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function1) ? 536870912 : 268435456;
        }
        int i12 = i7;
        if ((i5 & 6) == 0) {
            i8 = i5 | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i13 = i8;
        int i14 = i6 & 4096;
        if (i14 != 0) {
            i9 = i13 | RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            int i15 = i13;
            if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i15 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
            }
            i9 = i15;
        }
        int i16 = i6 & 8192;
        if (i16 == 0) {
            i10 = i9;
            if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
                i10 |= composerStartRestartGroup.changedInstance(function03) ? 2048 : 1024;
            }
            if ((i5 & 24576) == 0) {
                i10 |= composerStartRestartGroup.changedInstance(function04) ? 16384 : 8192;
            }
            if ((196608 & i5) == 0) {
                i10 |= composerStartRestartGroup.changedInstance(function05) ? 131072 : 65536;
            }
            if ((i5 & 1572864) == 0) {
                i10 |= composerStartRestartGroup.changedInstance(function06) ? 1048576 : 524288;
            }
            if ((i5 & 12582912) == 0) {
                i10 |= composerStartRestartGroup.changedInstance(function07) ? 8388608 : 4194304;
            }
            if ((i5 & 100663296) == 0) {
                i10 |= composerStartRestartGroup.changedInstance(function08) ? 67108864 : 33554432;
            }
            if ((i5 & 805306368) == 0) {
                i10 |= composerStartRestartGroup.changed(z4) ? 536870912 : 268435456;
            }
            i11 = i10;
            if ((i12 & 306717843) != 306717842 && (306783379 & i11) == 306783378 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                function013 = function02;
                composer2 = composerStartRestartGroup;
                function014 = function03;
            } else {
                if (i14 == 0) {
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.iz7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FloatWindowContentKt.u();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function09 = (Function0) objRememberedValue2;
                } else {
                    function09 = function02;
                }
                if (i16 == 0) {
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.jz7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FloatWindowContentKt.v();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    function010 = (Function0) objRememberedValue3;
                } else {
                    function010 = function03;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-81269501, i12, i11, "com.heytap.sports.cast.floatwindow.FloatWindowContentBody (FloatWindowContent.kt:125)");
                }
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(!z ? 1.0f : 0.0f, AnimationSpecKt.tween$default(260, 0, EasingKt.getFastOutSlowInEasing(), 2, null), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                float fM4370constructorimpl = Dp.m4370constructorimpl(i2);
                float fM4370constructorimpl2 = !z ? Dp.m4370constructorimpl(i3) : mz7.d();
                if (f == null) {
                    composerStartRestartGroup.startReplaceGroup(1263021122);
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Dp.m4368boximpl(Dp.m4370constructorimpl(f.floatValue())), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1263087431);
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Dp.m4368boximpl(fM4370constructorimpl2), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                State state = stateRememberUpdatedState;
                float fCoerceIn = RangesKt.coerceIn(f2, 0.4f, 1.0f);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion2, mz7.u()), fM4370constructorimpl);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.kz7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FloatWindowContentKt.y((GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierM589height3ABfNKs, (Function1) objRememberedValue);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Alignment.Companion companion3 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierGraphicsLayer);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                Modifier modifierAlpha = AlphaKt.alpha(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(OffsetKt.m512absoluteOffsetVpY3zN4(BoxScopeInstance.INSTANCE.align(companion2, companion3.getTopStart()), mz7.h(), x(state)), mz7.g()), Dp.m4370constructorimpl(i)), fCoerceIn);
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(1347387129);
                    Unit unit = Unit.INSTANCE;
                    boolean z5 = ((i11 & 7168) == 2048) | ((i11 & 896) == 256) | ((i11 & 112) == 32);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z5 || objRememberedValue4 == companion.getEmpty()) {
                        objRememberedValue4 = new FloatWindowContentKt$FloatWindowContentBody$4$1$1(function09, function010, function2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierAlpha, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4);
                    boolean z6 = (57344 & i11) == 16384;
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (z6 || objRememberedValue5 == companion.getEmpty()) {
                        objRememberedValue5 = new FloatWindowContentKt$FloatWindowContentBody$4$2$1(function04, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    modifierAlpha = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1341333945);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(modifierAlpha, mz7.f()), mz7.a(), null, 0.0f, 6, null);
                pz7 pz7Var = pz7.a;
                Modifier modifierM213borderxT4_qwU = BorderKt.m213borderxT4_qwU(modifierBackground$default, pz7Var.c(), pz7Var.b(), mz7.f());
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM213borderxT4_qwU);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                int i17 = i12 >> 3;
                j.b(watchSportDisplayData, z2, BlurKt.m1714blurF8QBwvs$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(mz7.e() * w(stateAnimateFloatAsState)), null, 2, null), composerStartRestartGroup, (i12 & 14) | (i17 & 112), 0);
                if (w(stateAnimateFloatAsState) <= 0.0f) {
                    composerStartRestartGroup.startReplaceGroup(516579832);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), Color.m2058copywmQWz5c$default(mz7.i(), Color.m2061getAlphaimpl(mz7.i()) * w(stateAnimateFloatAsState), 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(509224307);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                A(z, function08, composerStartRestartGroup, (i17 & 14) | ((i11 >> 21) & 112));
                if (w(stateAnimateFloatAsState) <= 0.0f) {
                    composerStartRestartGroup.startReplaceGroup(1349244215);
                    int i18 = i11 >> 12;
                    function011 = function09;
                    function012 = function010;
                    e18.d(watchSportDisplayData, z, x(state), i, fCoerceIn, w(stateAnimateFloatAsState), fCoerceIn, function1, function0, null, z4, function05, function06, function07, composerStartRestartGroup, ((i12 >> 6) & 29360128) | (i12 & 7294) | ((i11 << 24) & 234881024), ((i11 >> 27) & 14) | (i18 & 112) | (i18 & 896) | (i18 & 7168), 512);
                } else {
                    function011 = function09;
                    function012 = function010;
                    composerStartRestartGroup.startReplaceGroup(1341333945);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function013 = function011;
                composer2 = composerStartRestartGroup;
                function014 = function012;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lz7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FloatWindowContentKt.z(watchSportDisplayData, z, z2, i, i2, z3, f, i3, f2, function1, function0, function2, function013, function014, function04, function05, function06, function07, function08, z4, i4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i10 = i9 | ConfigPackage.FRAME_SIZE_4;
        if ((i5 & 24576) == 0) {
        }
        if ((196608 & i5) == 0) {
        }
        if ((i5 & 1572864) == 0) {
        }
        if ((i5 & 12582912) == 0) {
        }
        if ((i5 & 100663296) == 0) {
        }
        if ((i5 & 805306368) == 0) {
        }
        i11 = i10;
        if ((i12 & 306717843) != 306717842) {
            if (i14 == 0) {
            }
            if (i16 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(!z ? 1.0f : 0.0f, AnimationSpecKt.tween$default(260, 0, EasingKt.getFastOutSlowInEasing(), 2, null), 0.0f, null, null, composerStartRestartGroup, 0, 28);
            float fM4370constructorimpl3 = Dp.m4370constructorimpl(i2);
            if (!z) {
            }
            if (f == null) {
            }
            State state2 = stateRememberUpdatedState;
            float fCoerceIn2 = RangesKt.coerceIn(f2, 0.4f, 1.0f);
            Modifier.Companion companion22 = Modifier.INSTANCE;
            Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion22, mz7.u()), fM4370constructorimpl3);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifierM589height3ABfNKs2, (Function1) objRememberedValue);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion32 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(companion32.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion42 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion42.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierGraphicsLayer2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy3, companion42.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion42.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion42.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                Modifier modifierAlpha2 = AlphaKt.alpha(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(OffsetKt.m512absoluteOffsetVpY3zN4(BoxScopeInstance.INSTANCE.align(companion22, companion32.getTopStart()), mz7.h(), x(state2)), mz7.g()), Dp.m4370constructorimpl(i)), fCoerceIn2);
                if (z) {
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierBackground$default2 = BackgroundKt.background$default(ClipKt.clip(modifierAlpha2, mz7.f()), mz7.a(), null, 0.0f, 6, null);
                pz7 pz7Var2 = pz7.a;
                Modifier modifierM213borderxT4_qwU2 = BorderKt.m213borderxT4_qwU(modifierBackground$default2, pz7Var2.c(), pz7Var2.b(), mz7.f());
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(companion32.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion42.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM213borderxT4_qwU2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy22, companion42.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion42.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion42.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    int i172 = i12 >> 3;
                    j.b(watchSportDisplayData, z2, BlurKt.m1714blurF8QBwvs$default(SizeKt.fillMaxWidth$default(companion22, 0.0f, 1, null), Dp.m4370constructorimpl(mz7.e() * w(stateAnimateFloatAsState)), null, 2, null), composerStartRestartGroup, (i12 & 14) | (i172 & 112), 0);
                    if (w(stateAnimateFloatAsState) <= 0.0f) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    A(z, function08, composerStartRestartGroup, (i172 & 14) | ((i11 >> 21) & 112));
                    if (w(stateAnimateFloatAsState) <= 0.0f) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    function013 = function011;
                    composer2 = composerStartRestartGroup;
                    function014 = function012;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit u() {
        return Unit.INSTANCE;
    }

    public static final Unit v() {
        return Unit.INSTANCE;
    }

    public static final float w(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final float x(State<Dp> state) {
        return state.getValue().m4384unboximpl();
    }

    public static final Unit y(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setClip(false);
        return Unit.INSTANCE;
    }

    public static final Unit z(WatchSportDisplayData watchSportDisplayData, boolean z, boolean z2, int i, int i2, boolean z3, Float f, int i3, float f2, Function1 function1, Function0 function0, Function2 function2, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, boolean z4, int i4, int i5, int i6, Composer composer, int i7) {
        t(watchSportDisplayData, z, z2, i, i2, z3, f, i3, f2, function1, function0, function2, function02, function03, function04, function05, function06, function07, function08, z4, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }
}
