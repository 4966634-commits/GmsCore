package com.heytap.sports.cast.phone;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.cast.phone.PhoneFloatWindowContentKt;
import com.heytap.sports.cast.phone.PhoneFloatWindowMetricPolicy;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.PhoneSportDisplayData;
import com.oplus.aiunit.vision.e13;
import com.oplus.aiunit.vision.pz7;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.zy7;
import java.util.List;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÕ\u0001\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001aa\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a)\u0010%\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\"\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-\"\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00064²\u0006\f\u00103\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/fge;", "data", "", "isExpanded", "", "dataPanelTopDp", "", "overlayMotionDurationMs", "allowDataDrag", "contentOpacity", "uiScale", "Lkotlin/Function1;", "", "onContentOpacityChange", "Lkotlin/Function0;", "onContentOpacityChangeFinished", "Lkotlin/Function2;", "onDrag", "onClick", "onCollapseClick", "onFullScreenClick", "onPauseResumeClick", "onOverlayClick", "n", "(Lcom/oplus/aiunit/vision/fge;ZFIZFFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "interactionEnabled", "scrimAlpha", "panelOpacity", "Landroidx/compose/ui/Modifier;", "modifier", "j", "(Lcom/oplus/aiunit/vision/fge;ZFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "", "value", "label", "Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;", "emphasis", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/sports/cast/phone/PhoneFloatWindowMetricPolicy$Emphasis;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/shape/RoundedCornerShape;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/compose/foundation/shape/RoundedCornerShape;", "PhoneFloatShape", "Landroidx/compose/ui/graphics/Color;", "b", "J", "PhoneFloatExpandedDataScrim", "Landroidx/compose/ui/unit/Dp;", "c", UserInfo.SEX_FEMALE, "PhoneFloatDataBlurRadius", "overlayAlpha", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneFloatWindowContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneFloatWindowContent.kt\ncom/heytap/sports/cast/phone/PhoneFloatWindowContentKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,271:1\n1225#2,6:272\n1225#2,6:278\n1225#2,6:285\n1225#2,6:294\n1225#2,6:300\n1225#2,6:433\n1225#2,6:439\n77#3:284\n77#3:291\n154#4:292\n154#4:293\n154#4:341\n154#4:422\n164#4:423\n154#4:430\n174#4:431\n174#4:432\n154#4:485\n154#4:486\n68#5,6:306\n74#5:340\n78#5:385\n68#5,6:445\n74#5:479\n78#5:484\n78#6,11:312\n78#6,11:345\n91#6:379\n91#6:384\n78#6,11:393\n91#6:427\n78#6,11:451\n91#6:483\n456#7,8:323\n464#7,3:337\n456#7,8:356\n464#7,3:370\n467#7,3:376\n467#7,3:381\n456#7,8:404\n464#7,3:418\n467#7,3:424\n456#7,8:462\n464#7,3:476\n467#7,3:480\n3737#8,6:331\n3737#8,6:364\n3737#8,6:412\n3737#8,6:470\n88#9:342\n78#10,2:343\n80#10:373\n84#10:380\n1869#11,2:374\n86#12,7:386\n93#12:421\n97#12:428\n81#13:429\n*S KotlinDebug\n*F\n+ 1 PhoneFloatWindowContent.kt\ncom/heytap/sports/cast/phone/PhoneFloatWindowContentKt\n*L\n75#1:272,6\n76#1:278,6\n86#1:285,6\n194#1:294,6\n200#1:300,6\n142#1:433,6\n104#1:439,6\n84#1:284\n174#1:291\n187#1:292\n188#1:293\n218#1:341\n260#1:422\n266#1:423\n116#1:430\n117#1:431\n127#1:432\n50#1:485\n54#1:486\n184#1:306,6\n184#1:340\n184#1:385\n101#1:445,6\n101#1:479\n101#1:484\n184#1:312,11\n215#1:345,11\n215#1:379\n184#1:384\n251#1:393,11\n251#1:427\n101#1:451,11\n101#1:483\n184#1:323,8\n184#1:337,3\n215#1:356,8\n215#1:370,3\n215#1:376,3\n184#1:381,3\n251#1:404,8\n251#1:418,3\n251#1:424,3\n101#1:462,8\n101#1:476,3\n101#1:480,3\n184#1:331,6\n215#1:364,6\n251#1:412,6\n101#1:470,6\n219#1:342\n215#1:343,2\n215#1:373\n215#1:380\n223#1:374,2\n251#1:386,7\n251#1:421\n251#1:428\n90#1:429\n*E\n"})
/* loaded from: classes7.dex */
public final class PhoneFloatWindowContentKt {

    @NotNull
    public static final RoundedCornerShape a = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(18));
    public static final long b = ColorKt.Color(2147483648L);
    public static final float c = Dp.m4370constructorimpl(4);

    /* JADX WARN: Removed duplicated region for block: B:100:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0301 A[LOOP:0: B:119:0x02fb->B:121:0x0301, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01db  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final PhoneSportDisplayData phoneSportDisplayData, final boolean z, final float f, final float f2, final Function2<? super Float, ? super Float, Unit> function2, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) throws Resources.NotFoundException {
        Modifier modifier2;
        Modifier modifier3;
        Modifier modifierPointerInput;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(935518126);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changed(phoneSportDisplayData) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        int i4 = i2 & 64;
        if (i4 == 0) {
            if ((1572864 & i) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 1048576 : 524288;
            }
            if ((599187 & i3) == 599186 || !composerStartRestartGroup.getSkipping()) {
                modifier3 = i4 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(935518126, i3, -1, "com.heytap.sports.cast.phone.PhoneFloatDataCard (PhoneFloatWindowContent.kt:172)");
                }
                Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                PhoneFloatWindowMetricPolicy phoneFloatWindowMetricPolicy = PhoneFloatWindowMetricPolicy.a;
                e13 e13Var = e13.a;
                String strB = e13Var.b();
                Integer intOrNull = StringsKt.toIntOrNull(phoneSportDisplayData.getCaloriesText());
                String strA = e13Var.a(intOrNull == null ? intOrNull.intValue() : 0);
                String string = context.getString(R$string.sport_cast_watch_realtime_pace_label);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                List<PhoneFloatWindowMetricPolicy.Row> listA = phoneFloatWindowMetricPolicy.a(phoneSportDisplayData, strB, strA, string);
                Modifier modifierAlpha = AlphaKt.alpha(SizeKt.m605sizeVpY3zN4(modifier3, Dp.m4370constructorimpl(122), Dp.m4370constructorimpl(Opcodes.LCMP)), f2);
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(-20849212);
                    composerStartRestartGroup.endReplaceGroup();
                    modifierPointerInput = Modifier.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-21342918);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    boolean z2 = (i3 & 57344) == 16384;
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1(function2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(companion, boolValueOf, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue);
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    boolean z3 = (i3 & 458752) == 131072;
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new PhoneFloatWindowContentKt$PhoneFloatDataCard$2$1(function0, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput2, boolValueOf2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2);
                    composerStartRestartGroup.endReplaceGroup();
                }
                Modifier modifierThen = modifierAlpha.then(modifierPointerInput);
                RoundedCornerShape roundedCornerShape = a;
                Modifier modifierClip = ClipKt.clip(modifierThen, roundedCornerShape);
                pz7 pz7Var = pz7.a;
                Modifier modifierM213borderxT4_qwU = BorderKt.m213borderxT4_qwU(BackgroundKt.background$default(modifierClip, pz7Var.a(), null, 0.0f, 6, null), pz7Var.c(), pz7Var.b(), roundedCornerShape);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM213borderxT4_qwU);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                float f3 = 12;
                Modifier modifierM1714blurF8QBwvs$default = BlurKt.m1714blurF8QBwvs$default(PaddingKt.m555paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3)), Dp.m4370constructorimpl(c * f), null, 2, null);
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Horizontal start = companion2.getStart();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(spaceBetween, start, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM1714blurF8QBwvs$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(2143657306);
                for (PhoneFloatWindowMetricPolicy.Row row : listA) {
                    l(row.getValue(), row.getLabel(), row.getEmphasis(), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (f <= 0.0f) {
                    composerStartRestartGroup.startReplaceGroup(-1611026468);
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    long j = b;
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(modifierFillMaxSize$default, Color.m2058copywmQWz5c$default(j, Color.m2061getAlphaimpl(j) * f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1620437138);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                final Modifier modifier4 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gfe
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PhoneFloatWindowContentKt.k(phoneSportDisplayData, z, f, f2, function2, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 1572864;
        modifier2 = modifier;
        if ((599187 & i3) == 599186) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Context context2 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            PhoneFloatWindowMetricPolicy phoneFloatWindowMetricPolicy2 = PhoneFloatWindowMetricPolicy.a;
            e13 e13Var2 = e13.a;
            String strB2 = e13Var2.b();
            Integer intOrNull2 = StringsKt.toIntOrNull(phoneSportDisplayData.getCaloriesText());
            String strA2 = e13Var2.a(intOrNull2 == null ? intOrNull2.intValue() : 0);
            String string2 = context2.getString(R$string.sport_cast_watch_realtime_pace_label);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            List<PhoneFloatWindowMetricPolicy.Row> listA2 = phoneFloatWindowMetricPolicy2.a(phoneSportDisplayData, strB2, strA2, string2);
            Modifier modifierAlpha2 = AlphaKt.alpha(SizeKt.m605sizeVpY3zN4(modifier3, Dp.m4370constructorimpl(122), Dp.m4370constructorimpl(Opcodes.LCMP)), f2);
            if (z) {
            }
            Modifier modifierThen2 = modifierAlpha2.then(modifierPointerInput);
            RoundedCornerShape roundedCornerShape2 = a;
            Modifier modifierClip2 = ClipKt.clip(modifierThen2, roundedCornerShape2);
            pz7 pz7Var2 = pz7.a;
            Modifier modifierM213borderxT4_qwU2 = BorderKt.m213borderxT4_qwU(BackgroundKt.background$default(modifierClip2, pz7Var2.a(), null, 0.0f, 6, null), pz7Var2.c(), pz7Var2.b(), roundedCornerShape2);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion22 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion22.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion32.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM213borderxT4_qwU2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion32.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion32.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion32.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                float f32 = 12;
                Modifier modifierM1714blurF8QBwvs$default2 = BlurKt.m1714blurF8QBwvs$default(PaddingKt.m555paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(f32), Dp.m4370constructorimpl(f32)), Dp.m4370constructorimpl(c * f), null, 2, null);
                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Horizontal start2 = companion22.getStart();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(spaceBetween2, start2, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM1714blurF8QBwvs$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion32.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion32.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion32.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(2143657306);
                    while (r0.hasNext()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (f <= 0.0f) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit k(PhoneSportDisplayData phoneSportDisplayData, boolean z, float f, float f2, Function2 function2, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        j(phoneSportDisplayData, z, f, f2, function2, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(final String str, String str2, final PhoneFloatWindowMetricPolicy.Emphasis emphasis, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final String str3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1580741515);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(emphasis.ordinal()) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str2;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1580741515, i2, -1, "com.heytap.sports.cast.phone.PhoneFloatMetricRow (PhoneFloatWindowContent.kt:249)");
            }
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Color.Companion companion3 = Color.INSTANCE;
            int i3 = i2;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, companion3.m2096getWhite0d7_KjU(), TextUnitKt.getSp(PhoneFloatWindowMetricPolicy.a.b(emphasis)), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i2 & 14) | 196992, ConfigPackage.FRAME_SIZE_4, 122834);
            if (str2 == null || str2.length() == 0) {
                composer2 = composerStartRestartGroup;
                str3 = str2;
                composer2.startReplaceGroup(-2069310117);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2059104452);
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(2)), composerStartRestartGroup, 6);
                str3 = str2;
                TextKt.m1514Text4IGK_g(str3, OffsetKt.m515offsetVpY3zN4$default(companion, 0.0f, Dp.m4370constructorimpl((float) (-3.5d)), 1, null), companion3.m2096getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 3) & 14) | 3456, ConfigPackage.FRAME_SIZE_4, 122864);
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yee
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneFloatWindowContentKt.m(str, str3, emphasis, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m(String str, String str2, PhoneFloatWindowMetricPolicy.Emphasis emphasis, int i, Composer composer, int i2) {
        l(str, str2, emphasis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0158  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@NotNull final PhoneSportDisplayData data, final boolean z, final float f, int i, boolean z2, float f2, float f3, @Nullable Function1<? super Float, Unit> function1, @Nullable Function0<Unit> function0, @NotNull final Function2<? super Float, ? super Float, Unit> onDrag, @NotNull final Function0<Unit> onClick, @NotNull final Function0<Unit> onCollapseClick, @NotNull final Function0<Unit> onFullScreenClick, @NotNull final Function0<Unit> onPauseResumeClick, @NotNull final Function0<Unit> onOverlayClick, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        final boolean z3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f4;
        int i14;
        Function1<? super Float, Unit> function12;
        int i15;
        final Function1<? super Float, Unit> function13;
        final float f5;
        final Function0<Unit> function02;
        int i16;
        Density density;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer2;
        final int i17;
        final float f6;
        final Function1<? super Float, Unit> function14;
        final Function0<Unit> function03;
        final float f7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i18;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDrag, "onDrag");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onCollapseClick, "onCollapseClick");
        Intrinsics.checkNotNullParameter(onFullScreenClick, "onFullScreenClick");
        Intrinsics.checkNotNullParameter(onPauseResumeClick, "onPauseResumeClick");
        Intrinsics.checkNotNullParameter(onOverlayClick, "onOverlayClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-56998578);
        if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(data) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        int i19 = i4 & 8;
        if (i19 != 0) {
            i5 |= ConfigPackage.FRAME_SIZE_4;
        } else {
            if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                i6 = i;
                i5 |= composerStartRestartGroup.changed(i6) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                if ((i4 & 16) == 0) {
                    z3 = z2;
                    if (composerStartRestartGroup.changed(z3)) {
                        i18 = 16384;
                    }
                    i5 |= i18;
                } else {
                    z3 = z2;
                }
                i18 = 8192;
                i5 |= i18;
            } else {
                z3 = z2;
            }
            i7 = i4 & 32;
            if (i7 == 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i5 |= composerStartRestartGroup.changed(f2) ? 131072 : 65536;
            }
            i8 = i4 & 64;
            if (i8 == 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                i5 |= composerStartRestartGroup.changed(f3) ? 1048576 : 524288;
            }
            i9 = i4 & 128;
            if (i9 == 0) {
                i5 |= 12582912;
            } else {
                if ((i2 & 12582912) == 0) {
                    i10 = i9;
                    i5 |= composerStartRestartGroup.changedInstance(function1) ? 8388608 : 4194304;
                }
                i11 = i4 & 256;
                if (i11 == 0) {
                    if ((i2 & 100663296) == 0) {
                        i12 = i11;
                        i5 |= composerStartRestartGroup.changedInstance(function0) ? 67108864 : 33554432;
                    }
                    if ((i2 & 805306368) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(onDrag) ? 536870912 : 268435456;
                    }
                    if ((i3 & 6) != 0) {
                        i13 = i3 | (composerStartRestartGroup.changedInstance(onClick) ? 4 : 2);
                    } else {
                        i13 = i3;
                    }
                    if ((i3 & 48) == 0) {
                        i13 |= composerStartRestartGroup.changedInstance(onCollapseClick) ? 32 : 16;
                    }
                    if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                        i13 |= composerStartRestartGroup.changedInstance(onFullScreenClick) ? 256 : 128;
                    }
                    if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                        i13 |= composerStartRestartGroup.changedInstance(onPauseResumeClick) ? 2048 : 1024;
                    }
                    if ((i3 & 24576) == 0) {
                        i13 |= composerStartRestartGroup.changedInstance(onOverlayClick) ? 16384 : 8192;
                    }
                    int i20 = i13;
                    if ((i5 & 306783379) != 306783378 && (i20 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        f6 = f2;
                        f7 = f3;
                        function03 = function0;
                        composer2 = composerStartRestartGroup;
                        i17 = i6;
                        function14 = function1;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            int i21 = i19 == 0 ? y6a.PRIORITY_HIGH_20 : i6;
                            if ((i4 & 16) != 0) {
                                z3 = !z;
                                i5 &= -57345;
                            }
                            float f8 = i7 == 0 ? 1.0f : f2;
                            f4 = i8 == 0 ? 1.0f : f3;
                            if (i10 == 0) {
                                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                i14 = i21;
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.zee
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return PhoneFloatWindowContentKt.o(((Float) obj).floatValue());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                function12 = (Function1) objRememberedValue2;
                            } else {
                                i14 = i21;
                                function12 = function1;
                            }
                            if (i12 == 0) {
                                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                Function1<? super Float, Unit> function15 = function12;
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.afe
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneFloatWindowContentKt.v();
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                Function0<Unit> function04 = (Function0) objRememberedValue3;
                                i15 = i14;
                                function13 = function15;
                                f5 = f8;
                                function02 = function04;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    i16 = i15;
                                } else {
                                    i16 = i15;
                                    ComposerKt.traceEventStart(-56998578, i5, i20, "com.heytap.sports.cast.phone.PhoneFloatWindowContent (PhoneFloatWindowContent.kt:82)");
                                }
                                density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                zChanged = composerStartRestartGroup.changed(density) | ((3670016 & i5) != 1048576);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = DensityKt.Density(density.getDensity() * f4, 1.0f);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ProvidedValue<Density> providedValueProvides = CompositionLocalsKt.getLocalDensity().provides((Density) objRememberedValue);
                                final int i22 = i16;
                                composer2 = composerStartRestartGroup;
                                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-470263282, true, new Function2() { // from class: com.oplus.aiunit.vision.bfe
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return PhoneFloatWindowContentKt.p(z, i22, f5, data, z3, onDrag, onClick, f, onOverlayClick, function13, function02, onCollapseClick, onFullScreenClick, onPauseResumeClick, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                i17 = i22;
                                f6 = f5;
                                function14 = function13;
                                function03 = function02;
                                f7 = f4;
                            } else {
                                i15 = i14;
                                function13 = function12;
                                f5 = f8;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            f5 = f2;
                            f4 = f3;
                            function13 = function1;
                            i15 = i6;
                        }
                        function02 = function0;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                        zChanged = composerStartRestartGroup.changed(density) | ((3670016 & i5) != 1048576);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = DensityKt.Density(density.getDensity() * f4, 1.0f);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            ProvidedValue<Density> providedValueProvides2 = CompositionLocalsKt.getLocalDensity().provides((Density) objRememberedValue);
                            final int i222 = i16;
                            composer2 = composerStartRestartGroup;
                            CompositionLocalKt.CompositionLocalProvider(providedValueProvides2, ComposableLambdaKt.rememberComposableLambda(-470263282, true, new Function2() { // from class: com.oplus.aiunit.vision.bfe
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhoneFloatWindowContentKt.p(z, i222, f5, data, z3, onDrag, onClick, f, onOverlayClick, function13, function02, onCollapseClick, onFullScreenClick, onPauseResumeClick, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            i17 = i222;
                            f6 = f5;
                            function14 = function13;
                            function03 = function02;
                            f7 = f4;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cfe
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PhoneFloatWindowContentKt.u(data, z, f, i17, z3, f6, f7, function14, function03, onDrag, onClick, onCollapseClick, onFullScreenClick, onPauseResumeClick, onOverlayClick, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i5 |= 100663296;
                i12 = i11;
                if ((i2 & 805306368) == 0) {
                }
                if ((i3 & 6) != 0) {
                }
                if ((i3 & 48) == 0) {
                }
                if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                }
                if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                }
                if ((i3 & 24576) == 0) {
                }
                int i202 = i13;
                if ((i5 & 306783379) != 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i19 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                        }
                        if (i7 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 == 0) {
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i10 = i9;
            i11 = i4 & 256;
            if (i11 == 0) {
            }
            i12 = i11;
            if ((i2 & 805306368) == 0) {
            }
            if ((i3 & 6) != 0) {
            }
            if ((i3 & 48) == 0) {
            }
            if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            }
            if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            }
            if ((i3 & 24576) == 0) {
            }
            int i2022 = i13;
            if ((i5 & 306783379) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i6 = i;
        if ((i2 & 24576) != 0) {
        }
        i7 = i4 & 32;
        if (i7 == 0) {
        }
        i8 = i4 & 64;
        if (i8 == 0) {
        }
        i9 = i4 & 128;
        if (i9 == 0) {
        }
        i10 = i9;
        i11 = i4 & 256;
        if (i11 == 0) {
        }
        i12 = i11;
        if ((i2 & 805306368) == 0) {
        }
        if ((i3 & 6) != 0) {
        }
        if ((i3 & 48) == 0) {
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i3 & 24576) == 0) {
        }
        int i20222 = i13;
        if ((i5 & 306783379) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit o(float f) {
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit p(final boolean z, int i, float f, final PhoneSportDisplayData phoneSportDisplayData, final boolean z2, final Function2 function2, final Function0 function0, final float f2, final Function0 function02, final Function1 function1, final Function0 function03, final Function0 function04, final Function0 function05, final Function0 function06, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-470263282, i2, -1, "com.heytap.sports.cast.phone.PhoneFloatWindowContent.<anonymous> (PhoneFloatWindowContent.kt:89)");
            }
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.0f, AnimationSpecKt.tween$default(i, 0, EasingKt.getFastOutSlowInEasing(), 2, null), 0.0f, null, null, composer, 0, 28);
            final float fCoerceIn = RangesKt.coerceIn(f, 0.4f, 1.0f);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.dfe
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PhoneFloatWindowContentKt.t((GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) objRememberedValue);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierGraphicsLayer);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1136051224, true, new Function2() { // from class: com.oplus.aiunit.vision.efe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneFloatWindowContentKt.r(phoneSportDisplayData, z2, fCoerceIn, function2, function0, f2, stateAnimateFloatAsState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-46316680, true, new Function2() { // from class: com.oplus.aiunit.vision.ffe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneFloatWindowContentKt.q(phoneSportDisplayData, f2, z, function02, fCoerceIn, function1, function03, function04, function05, function06, stateAnimateFloatAsState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            if (z) {
                composer.startReplaceGroup(-1606350589);
                composableLambdaRememberComposableLambda.invoke(composer, 6);
                composableLambdaRememberComposableLambda2.invoke(composer, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1606270237);
                composableLambdaRememberComposableLambda2.invoke(composer, 6);
                composableLambdaRememberComposableLambda.invoke(composer, 6);
                composer.endReplaceGroup();
            }
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit q(PhoneSportDisplayData phoneSportDisplayData, float f, boolean z, Function0 function0, float f2, Function1 function1, Function0 function02, Function0 function03, Function0 function04, Function0 function05, State state, Composer composer, int i) {
        Modifier modifierM234clickableO2vRcR0$default;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-46316680, i, -1, "com.heytap.sports.cast.phone.PhoneFloatWindowContent.<anonymous>.<anonymous>.<anonymous> (PhoneFloatWindowContent.kt:121)");
            }
            if (s(state) > 0.0f) {
                composer.startReplaceGroup(-1135623450);
                boolean isPaused = phoneSportDisplayData.getIsPaused();
                float fM4370constructorimpl = Dp.m4370constructorimpl(f);
                float fS = s(state);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                if (z) {
                    composer.startReplaceGroup(-1134641401);
                    Object objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(companion, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0, 28, null);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1134291814);
                    composer.endReplaceGroup();
                    modifierM234clickableO2vRcR0$default = companion;
                }
                zy7.b(isPaused, true, z, fM4370constructorimpl, Opcodes.LCMP, f2, fS, f2, function1, function02, modifierFillMaxSize$default.then(modifierM234clickableO2vRcR0$default), false, function03, function04, function05, composer, 24624, 0, 2048);
            } else {
                composer.startReplaceGroup(-1140914902);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit r(PhoneSportDisplayData phoneSportDisplayData, boolean z, float f, Function2 function2, Function0 function0, float f2, State state, Composer composer, int i) throws Resources.NotFoundException {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1136051224, i, -1, "com.heytap.sports.cast.phone.PhoneFloatWindowContent.<anonymous>.<anonymous>.<anonymous> (PhoneFloatWindowContent.kt:107)");
            }
            j(phoneSportDisplayData, z, s(state), f, function2, function0, OffsetKt.m512absoluteOffsetVpY3zN4(Modifier.INSTANCE, Dp.m4370constructorimpl(0), Dp.m4370constructorimpl(f2)), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final float s(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final Unit t(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setClip(false);
        return Unit.INSTANCE;
    }

    public static final Unit u(PhoneSportDisplayData phoneSportDisplayData, boolean z, float f, int i, boolean z2, float f2, float f3, Function1 function1, Function0 function0, Function2 function2, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, int i2, int i3, int i4, Composer composer, int i5) {
        n(phoneSportDisplayData, z, f, i, z2, f2, f3, function1, function0, function2, function02, function03, function04, function05, function06, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    public static final Unit v() {
        return Unit.INSTANCE;
    }
}
