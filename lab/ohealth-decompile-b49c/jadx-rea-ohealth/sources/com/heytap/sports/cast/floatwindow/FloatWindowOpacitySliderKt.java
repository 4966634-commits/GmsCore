package com.heytap.sports.cast.floatwindow;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sports.cast.floatwindow.FloatWindowOpacitySliderKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.mz7;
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

@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u007f\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015²\u0006\u0018\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00028\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\nX\u008a\u0084\u0002"}, d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChange", "Lkotlin/Function0;", "onValueChangeFinished", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/Dp;", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Landroidx/compose/ui/graphics/Color;", "activeColor", "inactiveColor", "thumbColor", "thumbSize", "c", "(FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FFJJJFLandroidx/compose/runtime/Composer;II)V", "latestOnChange", "latestOnFinished", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowOpacitySlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowOpacitySlider.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowOpacitySliderKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n77#2:94\n1225#3,6:95\n1225#3,6:136\n68#4,6:101\n74#4:135\n78#4:146\n78#5,11:107\n91#5:145\n456#6,8:118\n464#6,3:132\n467#6,3:142\n3737#7,6:126\n81#8:147\n81#8:148\n1#9:149\n*S KotlinDebug\n*F\n+ 1 FloatWindowOpacitySlider.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowOpacitySliderKt\n*L\n42#1:94\n50#1:95,6\n66#1:136,6\n46#1:101,6\n46#1:135\n46#1:146\n46#1:107,11\n46#1:145\n46#1:118,8\n46#1:132,3\n46#1:142,3\n46#1:126,6\n40#1:147\n41#1:148\n*E\n"})
/* loaded from: classes7.dex */
public final class FloatWindowOpacitySliderKt {
    /* JADX WARN: Removed duplicated region for block: B:103:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final float f, @NotNull final Function1<? super Float, Unit> onValueChange, @NotNull final Function0<Unit> onValueChangeFinished, @Nullable Modifier modifier, float f2, float f3, long j, long j2, long j3, float f4, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        float f5;
        int i5;
        int i6;
        float f6;
        int i7;
        int i8;
        int i9;
        long jN;
        int i10;
        int i11;
        final float fM;
        final long j4;
        boolean zChanged;
        State state;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean zChanged2;
        Object objRememberedValue;
        long j5;
        final long j6;
        final float f7;
        Composer composer2;
        final long j7;
        final Modifier modifier3;
        final float f8;
        final long j8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(onValueChangeFinished, "onValueChangeFinished");
        Composer composerStartRestartGroup = composer.startRestartGroup(621355157);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onValueChangeFinished) ? 256 : 128;
        }
        int i12 = i2 & 8;
        if (i12 != 0) {
            i3 |= ConfigPackage.FRAME_SIZE_4;
        } else {
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i4 = 16 & i2;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    f5 = f2;
                    i3 |= composerStartRestartGroup.changed(f5) ? 16384 : 8192;
                }
                i5 = 32 & i2;
                if (i5 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    i6 = 6;
                    f6 = f3;
                } else {
                    i6 = 6;
                    f6 = f3;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i3 |= composerStartRestartGroup.changed(f6) ? 131072 : 65536;
                    }
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                    i3 |= 1572864;
                    i8 = i4;
                } else {
                    i8 = i4;
                    if ((i & 1572864) == 0) {
                        i3 |= composerStartRestartGroup.changed(j) ? 1048576 : 524288;
                    }
                }
                i9 = 128 & i2;
                if (i9 != 0) {
                    i3 |= 12582912;
                    jN = j2;
                } else {
                    jN = j2;
                    if ((i & 12582912) == 0) {
                        i3 |= composerStartRestartGroup.changed(jN) ? 8388608 : 4194304;
                    }
                }
                i10 = 256 & i2;
                if (i10 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    i3 |= composerStartRestartGroup.changed(j3) ? 67108864 : 33554432;
                }
                i11 = i2 & 512;
                if (i11 != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    i3 |= composerStartRestartGroup.changed(f4) ? 536870912 : 268435456;
                }
                if ((i3 & 306783379) == 306783378 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    fM = f6;
                    j7 = j;
                    j6 = jN;
                    modifier3 = modifier2;
                    f8 = f5;
                    j8 = j3;
                    f7 = f4;
                } else {
                    Modifier modifier4 = i12 == 0 ? Modifier.INSTANCE : modifier2;
                    float fQ = i8 == 0 ? mz7.q() : f5;
                    fM = i5 == 0 ? mz7.m() : f6;
                    long jL = i7 == 0 ? mz7.l() : j;
                    if (i9 != 0) {
                        jN = mz7.n();
                    }
                    long jO = i10 == 0 ? mz7.o() : j3;
                    float fP = i11 == 0 ? mz7.p() : f4;
                    if (ComposerKt.isTraceInProgress()) {
                        j4 = jN;
                    } else {
                        j4 = jN;
                        ComposerKt.traceEventStart(621355157, i3, -1, "com.heytap.sports.cast.floatwindow.FloatWindowOpacitySlider (FloatWindowOpacitySlider.kt:36)");
                    }
                    State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onValueChange, composerStartRestartGroup, (i3 >> 3) & 14);
                    State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(onValueChangeFinished, composerStartRestartGroup, (i3 >> 6) & 14);
                    final Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    final float fCoerceIn = RangesKt.coerceIn((RangesKt.coerceIn(f, 0.4f, 1.0f) - 0.4f) / 0.6f, 0.0f, 1.0f);
                    Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(modifier4, fQ), fM);
                    Float fValueOf = Float.valueOf(0.4f);
                    Modifier modifier5 = modifier4;
                    Float fValueOf2 = Float.valueOf(1.0f);
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    float f9 = fQ;
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        state = stateRememberUpdatedState;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        }
                        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM589height3ABfNKs, fValueOf, fValueOf2, (Function2) objRememberedValue2);
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierPointerInput);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        zChanged2 = ((29360128 & i3) != 8388608) | composerStartRestartGroup.changed(fCoerceIn) | ((3670016 & i3) != 1048576) | composerStartRestartGroup.changed(density) | ((1879048192 & i3) != 536870912) | ((234881024 & i3) == 67108864);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            final float f10 = fP;
                            final long j9 = jL;
                            final long j10 = jO;
                            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.y08
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return FloatWindowOpacitySliderKt.f(j4, fCoerceIn, j9, density, j10, f10, (DrawScope) obj);
                                }
                            };
                            j5 = j4;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            j5 = j4;
                        }
                        CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) objRememberedValue, composerStartRestartGroup, i6);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j6 = j5;
                        f7 = fP;
                        composer2 = composerStartRestartGroup;
                        j7 = jL;
                        modifier3 = modifier5;
                        f8 = f9;
                        j8 = jO;
                    } else {
                        state = stateRememberUpdatedState;
                    }
                    objRememberedValue2 = new FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1(state, 0.4f, 1.0f, stateRememberUpdatedState2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierM589height3ABfNKs, fValueOf, fValueOf2, (Function2) objRememberedValue2);
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierPointerInput2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting()) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        zChanged2 = ((29360128 & i3) != 8388608) | composerStartRestartGroup.changed(fCoerceIn) | ((3670016 & i3) != 1048576) | composerStartRestartGroup.changed(density) | ((1879048192 & i3) != 536870912) | ((234881024 & i3) == 67108864);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChanged2) {
                            final float f102 = fP;
                            final long j92 = jL;
                            final long j102 = jO;
                            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.y08
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return FloatWindowOpacitySliderKt.f(j4, fCoerceIn, j92, density, j102, f102, (DrawScope) obj);
                                }
                            };
                            j5 = j4;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            CanvasKt.Canvas(modifierFillMaxSize$default2, (Function1) objRememberedValue, composerStartRestartGroup, i6);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            j6 = j5;
                            f7 = fP;
                            composer2 = composerStartRestartGroup;
                            j7 = jL;
                            modifier3 = modifier5;
                            f8 = f9;
                            j8 = jO;
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.z08
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FloatWindowOpacitySliderKt.g(f, onValueChange, onValueChangeFinished, modifier3, f8, fM, j7, j6, j8, f7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= 24576;
            f5 = f2;
            i5 = 32 & i2;
            if (i5 != 0) {
            }
            i7 = i2 & 64;
            if (i7 != 0) {
            }
            i9 = 128 & i2;
            if (i9 != 0) {
            }
            i10 = 256 & i2;
            if (i10 != 0) {
            }
            i11 = i2 & 512;
            if (i11 != 0) {
            }
            if ((i3 & 306783379) == 306783378) {
                if (i12 == 0) {
                }
                if (i8 == 0) {
                }
                if (i5 == 0) {
                }
                if (i7 == 0) {
                }
                if (i9 != 0) {
                }
                if (i10 == 0) {
                }
                if (i11 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                State stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(onValueChange, composerStartRestartGroup, (i3 >> 3) & 14);
                State stateRememberUpdatedState22 = SnapshotStateKt.rememberUpdatedState(onValueChangeFinished, composerStartRestartGroup, (i3 >> 6) & 14);
                final Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                final float fCoerceIn2 = RangesKt.coerceIn((RangesKt.coerceIn(f, 0.4f, 1.0f) - 0.4f) / 0.6f, 0.0f, 1.0f);
                Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(modifier4, fQ), fM);
                Float fValueOf3 = Float.valueOf(0.4f);
                Modifier modifier52 = modifier4;
                Float fValueOf22 = Float.valueOf(1.0f);
                zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState3) | composerStartRestartGroup.changed(stateRememberUpdatedState22);
                float f92 = fQ;
                Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                }
                objRememberedValue22 = new FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1(state, 0.4f, 1.0f, stateRememberUpdatedState22, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
                Modifier modifierPointerInput22 = SuspendingPointerInputFilterKt.pointerInput(modifierM589height3ABfNKs2, fValueOf3, fValueOf22, (Function2) objRememberedValue22);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierPointerInput22);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy22, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = 16 & i2;
        if (i4 != 0) {
        }
        f5 = f2;
        i5 = 32 & i2;
        if (i5 != 0) {
        }
        i7 = i2 & 64;
        if (i7 != 0) {
        }
        i9 = 128 & i2;
        if (i9 != 0) {
        }
        i10 = 256 & i2;
        if (i10 != 0) {
        }
        i11 = i2 & 512;
        if (i11 != 0) {
        }
        if ((i3 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final Function1<Float, Unit> d(State<? extends Function1<? super Float, Unit>> state) {
        return (Function1) state.getValue();
    }

    public static final Function0<Unit> e(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }

    public static final Unit f(long j, float f, long j2, Density density, long j3, float f2, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM1884getHeightimpl = Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) * 0.45f;
        float fM1884getHeightimpl2 = (Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) - fM1884getHeightimpl) / 2.0f;
        float f3 = fM1884getHeightimpl / 2.0f;
        long jCornerRadius = CornerRadiusKt.CornerRadius(f3, f3);
        DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, j, OffsetKt.Offset(0.0f, fM1884getHeightimpl2), androidx.compose.ui.geometry.SizeKt.Size(Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()), fM1884getHeightimpl), jCornerRadius, null, 0.0f, null, 0, 240, null);
        DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, j2, OffsetKt.Offset(0.0f, fM1884getHeightimpl2), androidx.compose.ui.geometry.SizeKt.Size(RangesKt.coerceAtLeast(Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) * f, fM1884getHeightimpl), fM1884getHeightimpl), jCornerRadius, null, 0.0f, null, 0, 240, null);
        float fMo305toPx0680j_4 = density.mo305toPx0680j_4(f2) / 2.0f;
        DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j3, fMo305toPx0680j_4, OffsetKt.Offset(RangesKt.coerceIn(Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) * f, fMo305toPx0680j_4, Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) - fMo305toPx0680j_4), Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) / 2.0f), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }

    public static final Unit g(float f, Function1 function1, Function0 function0, Modifier modifier, float f2, float f3, long j, long j2, long j3, float f4, int i, int i2, Composer composer, int i3) {
        c(f, function1, function0, modifier, f2, f3, j, j2, j3, f4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
