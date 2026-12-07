package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.UiComposable;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a©\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000123\b\u0002\u0010\u0010\u001a-\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u0018\b\u0002\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u009f\u0001\u0010\u001e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r23\b\u0002\u0010\u0010\u001a-\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u0018\b\u0002\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"ScrollableTabRowMinimumTabWidth", "Landroidx/compose/ui/unit/Dp;", UserInfo.SEX_FEMALE, "ScrollableTabRowScrollSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "ScrollableTabRow", "", "selectedTabIndex", "", "modifier", "Landroidx/compose/ui/Modifier;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Color;", "contentColor", "edgePadding", "indicator", "Lkotlin/Function1;", "", "Landroidx/compose/material/TabPosition;", "Lkotlin/ParameterName;", "name", "tabPositions", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/UiComposable;", "divider", "Lkotlin/Function0;", "tabs", "ScrollableTabRow-sKfQg0A", "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TabRow", "TabRow-pAZo6Ak", "(ILandroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,521:1\n154#2:522\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n*L\n512#1:522\n*E\n"})
/* loaded from: classes.dex */
public final class TabRowKt {
    private static final float ScrollableTabRowMinimumTabWidth = Dp.m4370constructorimpl(90);

    @NotNull
    private static final AnimationSpec<Float> ScrollableTabRowScrollSpec = AnimationSpecKt.tween$default(250, 0, EasingKt.getFastOutSlowInEasing(), 2, null);

    /* JADX WARN: Removed duplicated region for block: B:107:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0111  */
    @Composable
    @UiComposable
    /* renamed from: ScrollableTabRow-sKfQg0A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1483ScrollableTabRowsKfQg0A(final int i, @Nullable Modifier modifier, long j, long j2, float f, @Nullable Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @NotNull final Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        long primarySurface;
        long jM1293contentColorForek8zF_U;
        int i5;
        float fM1482getScrollableTabRowPaddingD9Ej5fM;
        int i6;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3ComposableLambda;
        int i7;
        Function2<? super Composer, ? super Integer, Unit> function2M1313getLambda2$material_release;
        float f2;
        Modifier modifier3;
        int i8;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function32;
        long j3;
        int i9;
        long j4;
        int i10;
        Composer composer2;
        final float f3;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function33;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        final Modifier modifier4;
        final long j5;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1473476840);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 896) != 0) {
                if ((i3 & 4) == 0) {
                    primarySurface = j;
                    int i12 = composerStartRestartGroup.changed(primarySurface) ? 256 : 128;
                    i4 |= i12;
                } else {
                    primarySurface = j;
                }
                i4 |= i12;
            } else {
                primarySurface = j;
            }
            if ((i2 & 7168) != 0) {
                if ((i3 & 8) == 0) {
                    jM1293contentColorForek8zF_U = j2;
                    int i13 = composerStartRestartGroup.changed(jM1293contentColorForek8zF_U) ? 2048 : 1024;
                    i4 |= i13;
                } else {
                    jM1293contentColorForek8zF_U = j2;
                }
                i4 |= i13;
            } else {
                jM1293contentColorForek8zF_U = j2;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else {
                if ((57344 & i2) == 0) {
                    fM1482getScrollableTabRowPaddingD9Ej5fM = f;
                    i4 |= composerStartRestartGroup.changed(fM1482getScrollableTabRowPaddingD9Ej5fM) ? 16384 : 8192;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else {
                    if ((458752 & i2) == 0) {
                        function3ComposableLambda = function3;
                        i4 |= composerStartRestartGroup.changedInstance(function3ComposableLambda) ? 131072 : 65536;
                    }
                    i7 = i3 & 64;
                    if (i7 == 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 3670016) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(function2) ? 1048576 : 524288;
                    }
                    if ((i3 & 128) != 0) {
                        if ((29360128 & i2) == 0) {
                            i4 |= composerStartRestartGroup.changedInstance(function22) ? 8388608 : 4194304;
                        }
                        if ((i4 & 23967451) == 4793490 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            composer2 = composerStartRestartGroup;
                            modifier4 = modifier2;
                            j5 = primarySurface;
                            j6 = jM1293contentColorForek8zF_U;
                            f3 = fM1482getScrollableTabRowPaddingD9Ej5fM;
                            function33 = function3ComposableLambda;
                            function23 = function2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if ((i3 & 4) != 0) {
                                    primarySurface = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6));
                                    i4 &= -897;
                                }
                                if ((i3 & 8) != 0) {
                                    jM1293contentColorForek8zF_U = ColorsKt.m1293contentColorForek8zF_U(primarySurface, composerStartRestartGroup, (i4 >> 6) & 14);
                                    i4 &= -7169;
                                }
                                if (i5 != 0) {
                                    fM1482getScrollableTabRowPaddingD9Ej5fM = TabRowDefaults.INSTANCE.m1482getScrollableTabRowPaddingD9Ej5fM();
                                }
                                if (i6 != 0) {
                                    function3ComposableLambda = ComposableLambdaKt.composableLambda(composerStartRestartGroup, -655609869, true, new Function3<List<? extends TabPosition>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, Composer composer3, Integer num) {
                                            invoke((List<TabPosition>) list, composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                        @Composable
                                        public final void invoke(@NotNull List<TabPosition> list, @Nullable Composer composer3, int i14) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-655609869, i14, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:234)");
                                            }
                                            TabRowDefaults tabRowDefaults = TabRowDefaults.INSTANCE;
                                            tabRowDefaults.m1479Indicator9IZ8Weo(tabRowDefaults.tabIndicatorOffset(Modifier.INSTANCE, list.get(i)), 0.0f, 0L, composer3, ConfigPackage.FRAME_SIZE_4, 6);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    });
                                }
                                if (i7 == 0) {
                                    Modifier modifier5 = modifier2;
                                    function2M1313getLambda2$material_release = ComposableSingletons$TabRowKt.INSTANCE.m1313getLambda2$material_release();
                                    f2 = fM1482getScrollableTabRowPaddingD9Ej5fM;
                                    modifier3 = modifier5;
                                    long j7 = primarySurface;
                                    i8 = i4;
                                    function32 = function3ComposableLambda;
                                    j3 = j7;
                                    long j8 = jM1293contentColorForek8zF_U;
                                    i9 = 1572864;
                                    j4 = j8;
                                    i10 = -1473476840;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(i10, i8, -1, "androidx.compose.material.ScrollableTabRow (TabRow.kt:243)");
                                }
                                final float f4 = f2;
                                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function34 = function32;
                                final Function2<? super Composer, ? super Integer, Unit> function24 = function2M1313getLambda2$material_release;
                                composer2 = composerStartRestartGroup;
                                SurfaceKt.m1454SurfaceFjzlyU(modifier3, null, j3, j4, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1455860572, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    public final void invoke(@Nullable Composer composer3, int i14) {
                                        if ((i14 & 11) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1455860572, i14, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:249)");
                                        }
                                        ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composer3, 0, 1);
                                        composer3.startReplaceableGroup(773894976);
                                        composer3.startReplaceableGroup(-492369756);
                                        Object objRememberedValue = composer3.rememberedValue();
                                        Composer.Companion companion = Composer.INSTANCE;
                                        if (objRememberedValue == companion.getEmpty()) {
                                            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer3));
                                            composer3.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                            objRememberedValue = compositionScopedCoroutineScopeCanceller;
                                        }
                                        composer3.endReplaceableGroup();
                                        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                                        composer3.endReplaceableGroup();
                                        composer3.startReplaceableGroup(511388516);
                                        boolean zChanged = composer3.changed(scrollStateRememberScrollState) | composer3.changed(coroutineScope);
                                        Object objRememberedValue2 = composer3.rememberedValue();
                                        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                                            objRememberedValue2 = new ScrollableTabData(scrollStateRememberScrollState, coroutineScope);
                                            composer3.updateRememberedValue(objRememberedValue2);
                                        }
                                        composer3.endReplaceableGroup();
                                        final ScrollableTabData scrollableTabData = (ScrollableTabData) objRememberedValue2;
                                        Modifier modifierClipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), scrollStateRememberScrollState, false, null, false, 14, null)));
                                        final float f5 = f4;
                                        final Function2<Composer, Integer, Unit> function25 = function22;
                                        final Function2<Composer, Integer, Unit> function26 = function24;
                                        final int i15 = i;
                                        final Function3<List<TabPosition>, Composer, Integer, Unit> function35 = function34;
                                        SubcomposeLayoutKt.SubcomposeLayout(modifierClipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                                return m1485invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                            }

                                            @NotNull
                                            /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                            public final MeasureResult m1485invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, final long j9) {
                                                int iMo299roundToPx0680j_4 = subcomposeMeasureScope.mo299roundToPx0680j_4(TabRowKt.ScrollableTabRowMinimumTabWidth);
                                                final int iMo299roundToPx0680j_42 = subcomposeMeasureScope.mo299roundToPx0680j_4(f5);
                                                long jM4317copyZbe2FdA$default = Constraints.m4317copyZbe2FdA$default(j9, iMo299roundToPx0680j_4, 0, 0, 0, 14, null);
                                                List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(TabSlots.Tabs, function25);
                                                final ArrayList arrayList = new ArrayList(listSubcompose.size());
                                                int size = listSubcompose.size();
                                                for (int i16 = 0; i16 < size; i16++) {
                                                    arrayList.add(listSubcompose.get(i16).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                                                }
                                                final Ref.IntRef intRef = new Ref.IntRef();
                                                intRef.element = iMo299roundToPx0680j_42 * 2;
                                                final Ref.IntRef intRef2 = new Ref.IntRef();
                                                int size2 = arrayList.size();
                                                for (int i17 = 0; i17 < size2; i17++) {
                                                    Placeable placeable = (Placeable) arrayList.get(i17);
                                                    intRef.element += placeable.getWidth();
                                                    intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                                                }
                                                int i18 = intRef.element;
                                                int i19 = intRef2.element;
                                                final Function2<Composer, Integer, Unit> function27 = function26;
                                                final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                                final int i20 = i15;
                                                final Function3<List<TabPosition>, Composer, Integer, Unit> function36 = function35;
                                                return MeasureScope.layout$default(subcomposeMeasureScope, i18, i19, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                        invoke2(placementScope);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                                        final ArrayList arrayList2 = new ArrayList();
                                                        int i21 = iMo299roundToPx0680j_42;
                                                        List<Placeable> list = arrayList;
                                                        SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                        int size3 = list.size();
                                                        int width = i21;
                                                        for (int i22 = 0; i22 < size3; i22++) {
                                                            Placeable placeable2 = list.get(i22);
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, width, 0, 0.0f, 4, null);
                                                            arrayList2.add(new TabPosition(subcomposeMeasureScope2.mo302toDpu2uoSUM(width), subcomposeMeasureScope2.mo302toDpu2uoSUM(placeable2.getWidth()), null));
                                                            width += placeable2.getWidth();
                                                        }
                                                        List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(TabSlots.Divider, function27);
                                                        long j10 = j9;
                                                        Ref.IntRef intRef3 = intRef;
                                                        Ref.IntRef intRef4 = intRef2;
                                                        int size4 = listSubcompose2.size();
                                                        for (int i23 = 0; i23 < size4; i23++) {
                                                            Measurable measurable = listSubcompose2.get(i23);
                                                            int i24 = intRef3.element;
                                                            Placeable placeableMo3323measureBRTryo0 = measurable.mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j10, i24, i24, 0, 0, 8, null));
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3323measureBRTryo0, 0, intRef4.element - placeableMo3323measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                        }
                                                        SubcomposeMeasureScope subcomposeMeasureScope3 = subcomposeMeasureScope;
                                                        TabSlots tabSlots = TabSlots.Indicator;
                                                        final Function3<List<TabPosition>, Composer, Integer, Unit> function37 = function36;
                                                        List<Measurable> listSubcompose3 = subcomposeMeasureScope3.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-411868839, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            {
                                                                super(2);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function2
                                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                                invoke(composer4, num.intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            @Composable
                                                            public final void invoke(@Nullable Composer composer4, int i25) {
                                                                if ((i25 & 11) == 2 && composer4.getSkipping()) {
                                                                    composer4.skipToGroupEnd();
                                                                    return;
                                                                }
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(-411868839, i25, -1, "androidx.compose.material.ScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:305)");
                                                                }
                                                                function37.invoke(arrayList2, composer4, 8);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                }
                                                            }
                                                        }));
                                                        Ref.IntRef intRef5 = intRef;
                                                        Ref.IntRef intRef6 = intRef2;
                                                        int size5 = listSubcompose3.size();
                                                        for (int i25 = 0; i25 < size5; i25++) {
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, listSubcompose3.get(i25).mo3323measureBRTryo0(Constraints.INSTANCE.m4334fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                                        }
                                                        scrollableTabData2.onLaidOut(subcomposeMeasureScope, iMo299roundToPx0680j_42, arrayList2, i20);
                                                    }
                                                }, 4, null);
                                            }
                                        }, composer3, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composer2, ((i8 >> 3) & 14) | i9 | (i8 & 896) | (i8 & 7168), 50);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                f3 = f2;
                                function33 = function34;
                                function23 = function24;
                                modifier4 = modifier3;
                                j5 = j3;
                                j6 = j4;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                }
                                if ((i3 & 8) != 0) {
                                    i4 &= -7169;
                                }
                            }
                            long j9 = primarySurface;
                            i8 = i4;
                            function32 = function3ComposableLambda;
                            j3 = j9;
                            long j10 = jM1293contentColorForek8zF_U;
                            i9 = 1572864;
                            j4 = j10;
                            f2 = fM1482getScrollableTabRowPaddingD9Ej5fM;
                            i10 = -1473476840;
                            modifier3 = modifier2;
                            function2M1313getLambda2$material_release = function2;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            final float f42 = f2;
                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function342 = function32;
                            final Function2<? super Composer, ? super Integer, Unit> function242 = function2M1313getLambda2$material_release;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m1454SurfaceFjzlyU(modifier3, null, j3, j4, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1455860572, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                @Composable
                                public final void invoke(@Nullable Composer composer3, int i14) {
                                    if ((i14 & 11) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1455860572, i14, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:249)");
                                    }
                                    ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composer3, 0, 1);
                                    composer3.startReplaceableGroup(773894976);
                                    composer3.startReplaceableGroup(-492369756);
                                    Object objRememberedValue = composer3.rememberedValue();
                                    Composer.Companion companion = Composer.INSTANCE;
                                    if (objRememberedValue == companion.getEmpty()) {
                                        Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer3));
                                        composer3.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                        objRememberedValue = compositionScopedCoroutineScopeCanceller;
                                    }
                                    composer3.endReplaceableGroup();
                                    CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                                    composer3.endReplaceableGroup();
                                    composer3.startReplaceableGroup(511388516);
                                    boolean zChanged = composer3.changed(scrollStateRememberScrollState) | composer3.changed(coroutineScope);
                                    Object objRememberedValue2 = composer3.rememberedValue();
                                    if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                                        objRememberedValue2 = new ScrollableTabData(scrollStateRememberScrollState, coroutineScope);
                                        composer3.updateRememberedValue(objRememberedValue2);
                                    }
                                    composer3.endReplaceableGroup();
                                    final ScrollableTabData scrollableTabData = (ScrollableTabData) objRememberedValue2;
                                    Modifier modifierClipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), scrollStateRememberScrollState, false, null, false, 14, null)));
                                    final float f5 = f42;
                                    final Function2<? super Composer, ? super Integer, Unit> function25 = function22;
                                    final Function2<? super Composer, ? super Integer, Unit> function26 = function242;
                                    final int i15 = i;
                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35 = function342;
                                    SubcomposeLayoutKt.SubcomposeLayout(modifierClipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                            return m1485invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                        }

                                        @NotNull
                                        /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                        public final MeasureResult m1485invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, final long j92) {
                                            int iMo299roundToPx0680j_4 = subcomposeMeasureScope.mo299roundToPx0680j_4(TabRowKt.ScrollableTabRowMinimumTabWidth);
                                            final int iMo299roundToPx0680j_42 = subcomposeMeasureScope.mo299roundToPx0680j_4(f5);
                                            long jM4317copyZbe2FdA$default = Constraints.m4317copyZbe2FdA$default(j92, iMo299roundToPx0680j_4, 0, 0, 0, 14, null);
                                            List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(TabSlots.Tabs, function25);
                                            final List<? extends Placeable> arrayList = new ArrayList(listSubcompose.size());
                                            int size = listSubcompose.size();
                                            for (int i16 = 0; i16 < size; i16++) {
                                                arrayList.add(listSubcompose.get(i16).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                                            }
                                            final Ref.IntRef intRef = new Ref.IntRef();
                                            intRef.element = iMo299roundToPx0680j_42 * 2;
                                            final Ref.IntRef intRef2 = new Ref.IntRef();
                                            int size2 = arrayList.size();
                                            for (int i17 = 0; i17 < size2; i17++) {
                                                Placeable placeable = (Placeable) arrayList.get(i17);
                                                intRef.element += placeable.getWidth();
                                                intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                                            }
                                            int i18 = intRef.element;
                                            int i19 = intRef2.element;
                                            final Function2<? super Composer, ? super Integer, Unit> function27 = function26;
                                            final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                            final int i20 = i15;
                                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function35;
                                            return MeasureScope.layout$default(subcomposeMeasureScope, i18, i19, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                    invoke2(placementScope);
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                                    final List<TabPosition> arrayList2 = new ArrayList();
                                                    int i21 = iMo299roundToPx0680j_42;
                                                    List<Placeable> list = arrayList;
                                                    SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                    int size3 = list.size();
                                                    int width = i21;
                                                    for (int i22 = 0; i22 < size3; i22++) {
                                                        Placeable placeable2 = list.get(i22);
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, width, 0, 0.0f, 4, null);
                                                        arrayList2.add(new TabPosition(subcomposeMeasureScope2.mo302toDpu2uoSUM(width), subcomposeMeasureScope2.mo302toDpu2uoSUM(placeable2.getWidth()), null));
                                                        width += placeable2.getWidth();
                                                    }
                                                    List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(TabSlots.Divider, function27);
                                                    long j102 = j92;
                                                    Ref.IntRef intRef3 = intRef;
                                                    Ref.IntRef intRef4 = intRef2;
                                                    int size4 = listSubcompose2.size();
                                                    for (int i23 = 0; i23 < size4; i23++) {
                                                        Measurable measurable = listSubcompose2.get(i23);
                                                        int i24 = intRef3.element;
                                                        Placeable placeableMo3323measureBRTryo0 = measurable.mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j102, i24, i24, 0, 0, 8, null));
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3323measureBRTryo0, 0, intRef4.element - placeableMo3323measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                    }
                                                    SubcomposeMeasureScope subcomposeMeasureScope3 = subcomposeMeasureScope;
                                                    TabSlots tabSlots = TabSlots.Indicator;
                                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                                    List<Measurable> listSubcompose3 = subcomposeMeasureScope3.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-411868839, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(2);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                            invoke(composer4, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        @Composable
                                                        public final void invoke(@Nullable Composer composer4, int i25) {
                                                            if ((i25 & 11) == 2 && composer4.getSkipping()) {
                                                                composer4.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-411868839, i25, -1, "androidx.compose.material.ScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:305)");
                                                            }
                                                            function37.invoke(arrayList2, composer4, 8);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }));
                                                    Ref.IntRef intRef5 = intRef;
                                                    Ref.IntRef intRef6 = intRef2;
                                                    int size5 = listSubcompose3.size();
                                                    for (int i25 = 0; i25 < size5; i25++) {
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, listSubcompose3.get(i25).mo3323measureBRTryo0(Constraints.INSTANCE.m4334fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                                    }
                                                    scrollableTabData2.onLaidOut(subcomposeMeasureScope, iMo299roundToPx0680j_42, arrayList2, i20);
                                                }
                                            }, 4, null);
                                        }
                                    }, composer3, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), composer2, ((i8 >> 3) & 14) | i9 | (i8 & 896) | (i8 & 7168), 50);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            f3 = f2;
                            function33 = function342;
                            function23 = function242;
                            modifier4 = modifier3;
                            j5 = j3;
                            j6 = j4;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(@Nullable Composer composer3, int i14) {
                                    TabRowKt.m1483ScrollableTabRowsKfQg0A(i, modifier4, j5, j6, f3, function33, function23, function22, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i4 |= 12582912;
                    if ((i4 & 23967451) == 4793490) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i11 != 0) {
                            }
                            if ((i3 & 4) != 0) {
                            }
                            if ((i3 & 8) != 0) {
                            }
                            if (i5 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 == 0) {
                                long j92 = primarySurface;
                                i8 = i4;
                                function32 = function3ComposableLambda;
                                j3 = j92;
                                long j102 = jM1293contentColorForek8zF_U;
                                i9 = 1572864;
                                j4 = j102;
                                f2 = fM1482getScrollableTabRowPaddingD9Ej5fM;
                                i10 = -1473476840;
                                modifier3 = modifier2;
                                function2M1313getLambda2$material_release = function2;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            final float f422 = f2;
                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3422 = function32;
                            final Function2<? super Composer, ? super Integer, Unit> function2422 = function2M1313getLambda2$material_release;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m1454SurfaceFjzlyU(modifier3, null, j3, j4, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1455860572, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                @Composable
                                public final void invoke(@Nullable Composer composer3, int i14) {
                                    if ((i14 & 11) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1455860572, i14, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:249)");
                                    }
                                    ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composer3, 0, 1);
                                    composer3.startReplaceableGroup(773894976);
                                    composer3.startReplaceableGroup(-492369756);
                                    Object objRememberedValue = composer3.rememberedValue();
                                    Composer.Companion companion = Composer.INSTANCE;
                                    if (objRememberedValue == companion.getEmpty()) {
                                        Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer3));
                                        composer3.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                        objRememberedValue = compositionScopedCoroutineScopeCanceller;
                                    }
                                    composer3.endReplaceableGroup();
                                    CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                                    composer3.endReplaceableGroup();
                                    composer3.startReplaceableGroup(511388516);
                                    boolean zChanged = composer3.changed(scrollStateRememberScrollState) | composer3.changed(coroutineScope);
                                    Object objRememberedValue2 = composer3.rememberedValue();
                                    if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                                        objRememberedValue2 = new ScrollableTabData(scrollStateRememberScrollState, coroutineScope);
                                        composer3.updateRememberedValue(objRememberedValue2);
                                    }
                                    composer3.endReplaceableGroup();
                                    final ScrollableTabData scrollableTabData = (ScrollableTabData) objRememberedValue2;
                                    Modifier modifierClipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), false, 2, null), scrollStateRememberScrollState, false, null, false, 14, null)));
                                    final float f5 = f422;
                                    final Function2<? super Composer, ? super Integer, Unit> function25 = function22;
                                    final Function2<? super Composer, ? super Integer, Unit> function26 = function2422;
                                    final int i15 = i;
                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35 = function3422;
                                    SubcomposeLayoutKt.SubcomposeLayout(modifierClipToBounds, new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$ScrollableTabRow$2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                            return m1485invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                        }

                                        @NotNull
                                        /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                        public final MeasureResult m1485invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, final long j922) {
                                            int iMo299roundToPx0680j_4 = subcomposeMeasureScope.mo299roundToPx0680j_4(TabRowKt.ScrollableTabRowMinimumTabWidth);
                                            final int iMo299roundToPx0680j_42 = subcomposeMeasureScope.mo299roundToPx0680j_4(f5);
                                            long jM4317copyZbe2FdA$default = Constraints.m4317copyZbe2FdA$default(j922, iMo299roundToPx0680j_4, 0, 0, 0, 14, null);
                                            List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(TabSlots.Tabs, function25);
                                            final List<? extends Placeable> arrayList = new ArrayList(listSubcompose.size());
                                            int size = listSubcompose.size();
                                            for (int i16 = 0; i16 < size; i16++) {
                                                arrayList.add(listSubcompose.get(i16).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                                            }
                                            final Ref.IntRef intRef = new Ref.IntRef();
                                            intRef.element = iMo299roundToPx0680j_42 * 2;
                                            final Ref.IntRef intRef2 = new Ref.IntRef();
                                            int size2 = arrayList.size();
                                            for (int i17 = 0; i17 < size2; i17++) {
                                                Placeable placeable = (Placeable) arrayList.get(i17);
                                                intRef.element += placeable.getWidth();
                                                intRef2.element = Math.max(intRef2.element, placeable.getHeight());
                                            }
                                            int i18 = intRef.element;
                                            int i19 = intRef2.element;
                                            final Function2<? super Composer, ? super Integer, Unit> function27 = function26;
                                            final ScrollableTabData scrollableTabData2 = scrollableTabData;
                                            final int i20 = i15;
                                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function35;
                                            return MeasureScope.layout$default(subcomposeMeasureScope, i18, i19, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                    invoke2(placementScope);
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                                    final List<TabPosition> arrayList2 = new ArrayList();
                                                    int i21 = iMo299roundToPx0680j_42;
                                                    List<Placeable> list = arrayList;
                                                    SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                    int size3 = list.size();
                                                    int width = i21;
                                                    for (int i22 = 0; i22 < size3; i22++) {
                                                        Placeable placeable2 = list.get(i22);
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, width, 0, 0.0f, 4, null);
                                                        arrayList2.add(new TabPosition(subcomposeMeasureScope2.mo302toDpu2uoSUM(width), subcomposeMeasureScope2.mo302toDpu2uoSUM(placeable2.getWidth()), null));
                                                        width += placeable2.getWidth();
                                                    }
                                                    List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(TabSlots.Divider, function27);
                                                    long j1022 = j922;
                                                    Ref.IntRef intRef3 = intRef;
                                                    Ref.IntRef intRef4 = intRef2;
                                                    int size4 = listSubcompose2.size();
                                                    for (int i23 = 0; i23 < size4; i23++) {
                                                        Measurable measurable = listSubcompose2.get(i23);
                                                        int i24 = intRef3.element;
                                                        Placeable placeableMo3323measureBRTryo0 = measurable.mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j1022, i24, i24, 0, 0, 8, null));
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3323measureBRTryo0, 0, intRef4.element - placeableMo3323measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                    }
                                                    SubcomposeMeasureScope subcomposeMeasureScope3 = subcomposeMeasureScope;
                                                    TabSlots tabSlots = TabSlots.Indicator;
                                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function37 = function36;
                                                    List<Measurable> listSubcompose3 = subcomposeMeasureScope3.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-411868839, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.ScrollableTabRow.2.1.2.3
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(2);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                            invoke(composer4, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        @Composable
                                                        public final void invoke(@Nullable Composer composer4, int i25) {
                                                            if ((i25 & 11) == 2 && composer4.getSkipping()) {
                                                                composer4.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-411868839, i25, -1, "androidx.compose.material.ScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:305)");
                                                            }
                                                            function37.invoke(arrayList2, composer4, 8);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }));
                                                    Ref.IntRef intRef5 = intRef;
                                                    Ref.IntRef intRef6 = intRef2;
                                                    int size5 = listSubcompose3.size();
                                                    for (int i25 = 0; i25 < size5; i25++) {
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, listSubcompose3.get(i25).mo3323measureBRTryo0(Constraints.INSTANCE.m4334fixedJhjzzOo(intRef5.element, intRef6.element)), 0, 0, 0.0f, 4, null);
                                                    }
                                                    scrollableTabData2.onLaidOut(subcomposeMeasureScope, iMo299roundToPx0680j_42, arrayList2, i20);
                                                }
                                            }, 4, null);
                                        }
                                    }, composer3, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), composer2, ((i8 >> 3) & 14) | i9 | (i8 & 896) | (i8 & 7168), 50);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            f3 = f2;
                            function33 = function3422;
                            function23 = function2422;
                            modifier4 = modifier3;
                            j5 = j3;
                            j6 = j4;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                function3ComposableLambda = function3;
                i7 = i3 & 64;
                if (i7 == 0) {
                }
                if ((i3 & 128) != 0) {
                }
                if ((i4 & 23967451) == 4793490) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            fM1482getScrollableTabRowPaddingD9Ej5fM = f;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            function3ComposableLambda = function3;
            i7 = i3 & 64;
            if (i7 == 0) {
            }
            if ((i3 & 128) != 0) {
            }
            if ((i4 & 23967451) == 4793490) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 896) != 0) {
        }
        if ((i2 & 7168) != 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        fM1482getScrollableTabRowPaddingD9Ej5fM = f;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        function3ComposableLambda = function3;
        i7 = i3 & 64;
        if (i7 == 0) {
        }
        if ((i3 & 128) != 0) {
        }
        if ((i4 & 23967451) == 4793490) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0111  */
    @Composable
    @UiComposable
    /* renamed from: TabRow-pAZo6Ak, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1484TabRowpAZo6Ak(final int i, @Nullable Modifier modifier, long j, long j2, @Nullable Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @NotNull final Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        long primarySurface;
        long jM1293contentColorForek8zF_U;
        int i5;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3ComposableLambda;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function23;
        final Function2<? super Composer, ? super Integer, Unit> function2M1312getLambda1$material_release;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function32;
        long j3;
        int i7;
        Composer composer2;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function33;
        final Function2<? super Composer, ? super Integer, Unit> function24;
        final Modifier modifier3;
        final long j4;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-249175289);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 896) != 0) {
                if ((i3 & 4) == 0) {
                    primarySurface = j;
                    int i9 = composerStartRestartGroup.changed(primarySurface) ? 256 : 128;
                    i4 |= i9;
                } else {
                    primarySurface = j;
                }
                i4 |= i9;
            } else {
                primarySurface = j;
            }
            if ((i2 & 7168) != 0) {
                jM1293contentColorForek8zF_U = j2;
                i4 |= ((i3 & 8) == 0 && composerStartRestartGroup.changed(jM1293contentColorForek8zF_U)) ? 2048 : 1024;
            } else {
                jM1293contentColorForek8zF_U = j2;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else {
                if ((57344 & i2) == 0) {
                    function3ComposableLambda = function3;
                    i4 |= composerStartRestartGroup.changedInstance(function3ComposableLambda) ? 16384 : 8192;
                }
                i6 = i3 & 32;
                if (i6 == 0) {
                    if ((458752 & i2) == 0) {
                        function23 = function2;
                        i4 |= composerStartRestartGroup.changedInstance(function23) ? 131072 : 65536;
                    }
                    if ((i3 & 64) == 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 3670016) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(function22) ? 1048576 : 524288;
                    }
                    if ((i4 & 2995931) == 599186 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i8 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i3 & 4) != 0) {
                                primarySurface = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6));
                                i4 &= -897;
                            }
                            if ((i3 & 8) != 0) {
                                jM1293contentColorForek8zF_U = ColorsKt.m1293contentColorForek8zF_U(primarySurface, composerStartRestartGroup, (i4 >> 6) & 14);
                                i4 &= -7169;
                            }
                            if (i5 != 0) {
                                function3ComposableLambda = ComposableLambdaKt.composableLambda(composerStartRestartGroup, -553782708, true, new Function3<List<? extends TabPosition>, Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, Composer composer3, Integer num) {
                                        invoke((List<TabPosition>) list, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    public final void invoke(@NotNull List<TabPosition> list, @Nullable Composer composer3, int i10) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-553782708, i10, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:139)");
                                        }
                                        TabRowDefaults tabRowDefaults = TabRowDefaults.INSTANCE;
                                        tabRowDefaults.m1479Indicator9IZ8Weo(tabRowDefaults.tabIndicatorOffset(Modifier.INSTANCE, list.get(i)), 0.0f, 0L, composer3, ConfigPackage.FRAME_SIZE_4, 6);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                });
                            }
                            if (i6 == 0) {
                                int i10 = i4;
                                function2M1312getLambda1$material_release = ComposableSingletons$TabRowKt.INSTANCE.m1312getLambda1$material_release();
                                function32 = function3ComposableLambda;
                                j3 = primarySurface;
                                i7 = i10;
                            }
                            long j6 = jM1293contentColorForek8zF_U;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-249175289, i7, -1, "androidx.compose.material.TabRow (TabRow.kt:148)");
                            }
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m1454SurfaceFjzlyU(SelectableGroupKt.selectableGroup(modifier2), null, j3, j6, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1961746365, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                @Composable
                                public final void invoke(@Nullable Composer composer3, int i11) {
                                    if ((i11 & 11) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1961746365, i11, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:154)");
                                    }
                                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    composer3.startReplaceableGroup(1810840581);
                                    boolean zChangedInstance = composer3.changedInstance(function22) | composer3.changedInstance(function2M1312getLambda1$material_release) | composer3.changedInstance(function32);
                                    final Function2<Composer, Integer, Unit> function25 = function22;
                                    final Function2<Composer, Integer, Unit> function26 = function2M1312getLambda1$material_release;
                                    final Function3<List<TabPosition>, Composer, Integer, Unit> function34 = function32;
                                    Object objRememberedValue = composer3.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                                return m1486invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                            }

                                            @NotNull
                                            /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                            public final MeasureResult m1486invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, final long j7) {
                                                int i12;
                                                Object obj;
                                                final int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j7);
                                                List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(TabSlots.Tabs, function25);
                                                int size = listSubcompose.size();
                                                final int i13 = iM4326getMaxWidthimpl / size;
                                                final ArrayList arrayList = new ArrayList(listSubcompose.size());
                                                int size2 = listSubcompose.size();
                                                for (int i14 = 0; i14 < size2; i14++) {
                                                    arrayList.add(listSubcompose.get(i14).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j7, i13, i13, 0, 0, 12, null)));
                                                }
                                                if (arrayList.isEmpty()) {
                                                    obj = null;
                                                    i12 = 0;
                                                } else {
                                                    i12 = 0;
                                                    obj = arrayList.get(0);
                                                    int height = ((Placeable) obj).getHeight();
                                                    int lastIndex = CollectionsKt.getLastIndex(arrayList);
                                                    int i15 = 1;
                                                    if (1 <= lastIndex) {
                                                        while (true) {
                                                            Object obj2 = arrayList.get(i15);
                                                            int height2 = ((Placeable) obj2).getHeight();
                                                            if (height < height2) {
                                                                obj = obj2;
                                                                height = height2;
                                                            }
                                                            if (i15 == lastIndex) {
                                                                break;
                                                            }
                                                            i15++;
                                                        }
                                                    }
                                                }
                                                Placeable placeable = (Placeable) obj;
                                                int height3 = placeable != null ? placeable.getHeight() : i12;
                                                final ArrayList arrayList2 = new ArrayList(size);
                                                for (int i16 = i12; i16 < size; i16++) {
                                                    arrayList2.add(new TabPosition(Dp.m4370constructorimpl(subcomposeMeasureScope.mo302toDpu2uoSUM(i13) * i16), subcomposeMeasureScope.mo302toDpu2uoSUM(i13), null));
                                                }
                                                final Function2<Composer, Integer, Unit> function27 = function26;
                                                final Function3<List<TabPosition>, Composer, Integer, Unit> function35 = function34;
                                                final int i17 = height3;
                                                return MeasureScope.layout$default(subcomposeMeasureScope, iM4326getMaxWidthimpl, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                        invoke2(placementScope);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                                        List<Placeable> list = arrayList;
                                                        int i18 = i13;
                                                        int size3 = list.size();
                                                        for (int i19 = 0; i19 < size3; i19++) {
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, list.get(i19), i19 * i18, 0, 0.0f, 4, null);
                                                        }
                                                        List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(TabSlots.Divider, function27);
                                                        long j8 = j7;
                                                        int i20 = i17;
                                                        int size4 = listSubcompose2.size();
                                                        for (int i21 = 0; i21 < size4; i21++) {
                                                            Placeable placeableMo3323measureBRTryo0 = listSubcompose2.get(i21).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j8, 0, 0, 0, 0, 11, null));
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3323measureBRTryo0, 0, i20 - placeableMo3323measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                        }
                                                        SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                        TabSlots tabSlots = TabSlots.Indicator;
                                                        final Function3<List<TabPosition>, Composer, Integer, Unit> function36 = function35;
                                                        final List<TabPosition> list2 = arrayList2;
                                                        List<Measurable> listSubcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-641946361, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.TabRow.2.1.1.1.3
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            {
                                                                super(2);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function2
                                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                                invoke(composer4, num.intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            @Composable
                                                            public final void invoke(@Nullable Composer composer4, int i22) {
                                                                if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                                    composer4.skipToGroupEnd();
                                                                    return;
                                                                }
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(-641946361, i22, -1, "androidx.compose.material.TabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:180)");
                                                                }
                                                                function36.invoke(list2, composer4, 8);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                }
                                                            }
                                                        }));
                                                        int i22 = iM4326getMaxWidthimpl;
                                                        int i23 = i17;
                                                        int size5 = listSubcompose3.size();
                                                        for (int i24 = 0; i24 < size5; i24++) {
                                                            Placeable.PlacementScope.placeRelative$default(placementScope, listSubcompose3.get(i24).mo3323measureBRTryo0(Constraints.INSTANCE.m4334fixedJhjzzOo(i22, i23)), 0, 0, 0.0f, 4, null);
                                                        }
                                                    }
                                                }, 4, null);
                                            }
                                        };
                                        composer3.updateRememberedValue(objRememberedValue);
                                    }
                                    composer3.endReplaceableGroup();
                                    SubcomposeLayoutKt.SubcomposeLayout(modifierFillMaxWidth$default, (Function2) objRememberedValue, composer3, 6, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), composer2, (i7 & 896) | 1572864 | (i7 & 7168), 50);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function33 = function32;
                            function24 = function2M1312getLambda1$material_release;
                            modifier3 = modifier2;
                            j4 = j3;
                            j5 = j6;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            if ((i3 & 8) != 0) {
                                i4 &= -7169;
                            }
                        }
                        function32 = function3ComposableLambda;
                        j3 = primarySurface;
                        i7 = i4;
                        function2M1312getLambda1$material_release = function23;
                        long j62 = jM1293contentColorForek8zF_U;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m1454SurfaceFjzlyU(SelectableGroupKt.selectableGroup(modifier2), null, j3, j62, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1961746365, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                            @Composable
                            public final void invoke(@Nullable Composer composer3, int i11) {
                                if ((i11 & 11) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1961746365, i11, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:154)");
                                }
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                composer3.startReplaceableGroup(1810840581);
                                boolean zChangedInstance = composer3.changedInstance(function22) | composer3.changedInstance(function2M1312getLambda1$material_release) | composer3.changedInstance(function32);
                                final Function2<? super Composer, ? super Integer, Unit> function25 = function22;
                                final Function2<? super Composer, ? super Integer, Unit> function26 = function2M1312getLambda1$material_release;
                                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function34 = function32;
                                Object objRememberedValue = composer3.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                            return m1486invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                        }

                                        @NotNull
                                        /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                        public final MeasureResult m1486invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, final long j7) {
                                            int i12;
                                            Object obj;
                                            final int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j7);
                                            List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(TabSlots.Tabs, function25);
                                            int size = listSubcompose.size();
                                            final int i13 = iM4326getMaxWidthimpl / size;
                                            final List<? extends Placeable> arrayList = new ArrayList(listSubcompose.size());
                                            int size2 = listSubcompose.size();
                                            for (int i14 = 0; i14 < size2; i14++) {
                                                arrayList.add(listSubcompose.get(i14).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j7, i13, i13, 0, 0, 12, null)));
                                            }
                                            if (arrayList.isEmpty()) {
                                                obj = null;
                                                i12 = 0;
                                            } else {
                                                i12 = 0;
                                                obj = arrayList.get(0);
                                                int height = ((Placeable) obj).getHeight();
                                                int lastIndex = CollectionsKt.getLastIndex(arrayList);
                                                int i15 = 1;
                                                if (1 <= lastIndex) {
                                                    while (true) {
                                                        Object obj2 = arrayList.get(i15);
                                                        int height2 = ((Placeable) obj2).getHeight();
                                                        if (height < height2) {
                                                            obj = obj2;
                                                            height = height2;
                                                        }
                                                        if (i15 == lastIndex) {
                                                            break;
                                                        }
                                                        i15++;
                                                    }
                                                }
                                            }
                                            Placeable placeable = (Placeable) obj;
                                            int height3 = placeable != null ? placeable.getHeight() : i12;
                                            final List<TabPosition> arrayList2 = new ArrayList(size);
                                            for (int i16 = i12; i16 < size; i16++) {
                                                arrayList2.add(new TabPosition(Dp.m4370constructorimpl(subcomposeMeasureScope.mo302toDpu2uoSUM(i13) * i16), subcomposeMeasureScope.mo302toDpu2uoSUM(i13), null));
                                            }
                                            final Function2<? super Composer, ? super Integer, Unit> function27 = function26;
                                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35 = function34;
                                            final int i17 = height3;
                                            return MeasureScope.layout$default(subcomposeMeasureScope, iM4326getMaxWidthimpl, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                    invoke2(placementScope);
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                                    List<Placeable> list = arrayList;
                                                    int i18 = i13;
                                                    int size3 = list.size();
                                                    for (int i19 = 0; i19 < size3; i19++) {
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, list.get(i19), i19 * i18, 0, 0.0f, 4, null);
                                                    }
                                                    List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(TabSlots.Divider, function27);
                                                    long j8 = j7;
                                                    int i20 = i17;
                                                    int size4 = listSubcompose2.size();
                                                    for (int i21 = 0; i21 < size4; i21++) {
                                                        Placeable placeableMo3323measureBRTryo0 = listSubcompose2.get(i21).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j8, 0, 0, 0, 0, 11, null));
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3323measureBRTryo0, 0, i20 - placeableMo3323measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                    }
                                                    SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                    TabSlots tabSlots = TabSlots.Indicator;
                                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function35;
                                                    final List<TabPosition> list2 = arrayList2;
                                                    List<Measurable> listSubcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-641946361, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.TabRow.2.1.1.1.3
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(2);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                            invoke(composer4, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        @Composable
                                                        public final void invoke(@Nullable Composer composer4, int i22) {
                                                            if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                                composer4.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-641946361, i22, -1, "androidx.compose.material.TabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:180)");
                                                            }
                                                            function36.invoke(list2, composer4, 8);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }));
                                                    int i22 = iM4326getMaxWidthimpl;
                                                    int i23 = i17;
                                                    int size5 = listSubcompose3.size();
                                                    for (int i24 = 0; i24 < size5; i24++) {
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, listSubcompose3.get(i24).mo3323measureBRTryo0(Constraints.INSTANCE.m4334fixedJhjzzOo(i22, i23)), 0, 0, 0.0f, 4, null);
                                                    }
                                                }
                                            }, 4, null);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue);
                                }
                                composer3.endReplaceableGroup();
                                SubcomposeLayoutKt.SubcomposeLayout(modifierFillMaxWidth$default, (Function2) objRememberedValue, composer3, 6, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), composer2, (i7 & 896) | 1572864 | (i7 & 7168), 50);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        function33 = function32;
                        function24 = function2M1312getLambda1$material_release;
                        modifier3 = modifier2;
                        j4 = j3;
                        j5 = j62;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        j4 = primarySurface;
                        j5 = jM1293contentColorForek8zF_U;
                        function33 = function3ComposableLambda;
                        function24 = function23;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(@Nullable Composer composer3, int i11) {
                                TabRowKt.m1484TabRowpAZo6Ak(i, modifier3, j4, j5, function33, function24, function22, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                        return;
                    }
                    return;
                }
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function23 = function2;
                if ((i3 & 64) == 0) {
                }
                if ((i4 & 2995931) == 599186) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i8 != 0) {
                        }
                        if ((i3 & 4) != 0) {
                        }
                        if ((i3 & 8) != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                            function32 = function3ComposableLambda;
                            j3 = primarySurface;
                            i7 = i4;
                            function2M1312getLambda1$material_release = function23;
                        }
                        long j622 = jM1293contentColorForek8zF_U;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m1454SurfaceFjzlyU(SelectableGroupKt.selectableGroup(modifier2), null, j3, j622, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1961746365, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                            @Composable
                            public final void invoke(@Nullable Composer composer3, int i11) {
                                if ((i11 & 11) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1961746365, i11, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:154)");
                                }
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                composer3.startReplaceableGroup(1810840581);
                                boolean zChangedInstance = composer3.changedInstance(function22) | composer3.changedInstance(function2M1312getLambda1$material_release) | composer3.changedInstance(function32);
                                final Function2<? super Composer, ? super Integer, Unit> function25 = function22;
                                final Function2<? super Composer, ? super Integer, Unit> function26 = function2M1312getLambda1$material_release;
                                final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function34 = function32;
                                Object objRememberedValue = composer3.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                            return m1486invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                        }

                                        @NotNull
                                        /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                        public final MeasureResult m1486invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, final long j7) {
                                            int i12;
                                            Object obj;
                                            final int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j7);
                                            List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(TabSlots.Tabs, function25);
                                            int size = listSubcompose.size();
                                            final int i13 = iM4326getMaxWidthimpl / size;
                                            final List<? extends Placeable> arrayList = new ArrayList(listSubcompose.size());
                                            int size2 = listSubcompose.size();
                                            for (int i14 = 0; i14 < size2; i14++) {
                                                arrayList.add(listSubcompose.get(i14).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j7, i13, i13, 0, 0, 12, null)));
                                            }
                                            if (arrayList.isEmpty()) {
                                                obj = null;
                                                i12 = 0;
                                            } else {
                                                i12 = 0;
                                                obj = arrayList.get(0);
                                                int height = ((Placeable) obj).getHeight();
                                                int lastIndex = CollectionsKt.getLastIndex(arrayList);
                                                int i15 = 1;
                                                if (1 <= lastIndex) {
                                                    while (true) {
                                                        Object obj2 = arrayList.get(i15);
                                                        int height2 = ((Placeable) obj2).getHeight();
                                                        if (height < height2) {
                                                            obj = obj2;
                                                            height = height2;
                                                        }
                                                        if (i15 == lastIndex) {
                                                            break;
                                                        }
                                                        i15++;
                                                    }
                                                }
                                            }
                                            Placeable placeable = (Placeable) obj;
                                            int height3 = placeable != null ? placeable.getHeight() : i12;
                                            final List<TabPosition> arrayList2 = new ArrayList(size);
                                            for (int i16 = i12; i16 < size; i16++) {
                                                arrayList2.add(new TabPosition(Dp.m4370constructorimpl(subcomposeMeasureScope.mo302toDpu2uoSUM(i13) * i16), subcomposeMeasureScope.mo302toDpu2uoSUM(i13), null));
                                            }
                                            final Function2<? super Composer, ? super Integer, Unit> function27 = function26;
                                            final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function35 = function34;
                                            final int i17 = height3;
                                            return MeasureScope.layout$default(subcomposeMeasureScope, iM4326getMaxWidthimpl, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TabRowKt$TabRow$2$1$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                                    invoke2(placementScope);
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                                    List<Placeable> list = arrayList;
                                                    int i18 = i13;
                                                    int size3 = list.size();
                                                    for (int i19 = 0; i19 < size3; i19++) {
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, list.get(i19), i19 * i18, 0, 0.0f, 4, null);
                                                    }
                                                    List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(TabSlots.Divider, function27);
                                                    long j8 = j7;
                                                    int i20 = i17;
                                                    int size4 = listSubcompose2.size();
                                                    for (int i21 = 0; i21 < size4; i21++) {
                                                        Placeable placeableMo3323measureBRTryo0 = listSubcompose2.get(i21).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j8, 0, 0, 0, 0, 11, null));
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3323measureBRTryo0, 0, i20 - placeableMo3323measureBRTryo0.getHeight(), 0.0f, 4, null);
                                                    }
                                                    SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                    TabSlots tabSlots = TabSlots.Indicator;
                                                    final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function36 = function35;
                                                    final List<TabPosition> list2 = arrayList2;
                                                    List<Measurable> listSubcompose3 = subcomposeMeasureScope2.subcompose(tabSlots, ComposableLambdaKt.composableLambdaInstance(-641946361, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowKt.TabRow.2.1.1.1.3
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(2);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                            invoke(composer4, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        @Composable
                                                        public final void invoke(@Nullable Composer composer4, int i22) {
                                                            if ((i22 & 11) == 2 && composer4.getSkipping()) {
                                                                composer4.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-641946361, i22, -1, "androidx.compose.material.TabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:180)");
                                                            }
                                                            function36.invoke(list2, composer4, 8);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }));
                                                    int i22 = iM4326getMaxWidthimpl;
                                                    int i23 = i17;
                                                    int size5 = listSubcompose3.size();
                                                    for (int i24 = 0; i24 < size5; i24++) {
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, listSubcompose3.get(i24).mo3323measureBRTryo0(Constraints.INSTANCE.m4334fixedJhjzzOo(i22, i23)), 0, 0, 0.0f, 4, null);
                                                    }
                                                }
                                            }, 4, null);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue);
                                }
                                composer3.endReplaceableGroup();
                                SubcomposeLayoutKt.SubcomposeLayout(modifierFillMaxWidth$default, (Function2) objRememberedValue, composer3, 6, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), composer2, (i7 & 896) | 1572864 | (i7 & 7168), 50);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        function33 = function32;
                        function24 = function2M1312getLambda1$material_release;
                        modifier3 = modifier2;
                        j4 = j3;
                        j5 = j622;
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            function3ComposableLambda = function3;
            i6 = i3 & 32;
            if (i6 == 0) {
            }
            function23 = function2;
            if ((i3 & 64) == 0) {
            }
            if ((i4 & 2995931) == 599186) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 896) != 0) {
        }
        if ((i2 & 7168) != 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        function3ComposableLambda = function3;
        i6 = i3 & 32;
        if (i6 == 0) {
        }
        function23 = function2;
        if ((i3 & 64) == 0) {
        }
        if ((i4 & 2995931) == 599186) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
