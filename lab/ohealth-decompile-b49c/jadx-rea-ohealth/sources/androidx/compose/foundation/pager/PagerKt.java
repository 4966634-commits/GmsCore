package androidx.compose.foundation.pager;

import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.FinalSnappingItem;
import androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayoutKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aØ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00012%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u001f21\u0010 \u001a-\u0012\u0004\u0012\u00020\"\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b$¢\u0006\u0002\b%H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a.\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00100\u001a\u00020/H\u0002\u001aØ\u0001\u00101\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u00102\u001a\u0002032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00012%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u001f21\u0010 \u001a-\u0012\u0004\u0012\u00020\"\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b$¢\u0006\u0002\b%H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020\u00062\f\u00107\u001a\b\u0012\u0004\u0012\u00020908H\u0082\b\u001a\f\u0010:\u001a\u00020/*\u00020\bH\u0002\u001a\f\u0010;\u001a\u00020\u0001*\u00020\bH\u0002\u001a!\u0010<\u001a\u00020\n*\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010>\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?"}, d2 = {"DEBUG", "", "LowVelocityAnimationDefaultDuration", "", "PagerDebugEnable", "HorizontalPager", "", "state", "Landroidx/compose/foundation/pager/PagerState;", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "beyondBoundsPageCount", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "flingBehavior", "Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;", "userScrollEnabled", "reverseLayout", "key", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "page", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "HorizontalPager-xYaah8o", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "SnapLayoutInfoProvider", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "pagerState", "pagerSnapDistance", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "snapPositionalThreshold", "VerticalPager", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "VerticalPager-xYaah8o", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "debugLog", "generateMsg", "Lkotlin/Function0;", "", "dragGestureDelta", "isScrollingForward", "pagerSemantics", "isVertical", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,967:1\n154#2:968\n154#2:969\n154#2:977\n154#2:978\n36#3:970\n36#3:979\n25#3:990\n1116#4,6:971\n1116#4,6:980\n1116#4,3:991\n1119#4,3:997\n487#5,4:986\n491#5,2:994\n495#5:1000\n487#6:996\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerKt\n*L\n112#1:968\n115#1:969\n192#1:977\n195#1:978\n121#1:970\n201#1:979\n913#1:990\n121#1:971,6\n201#1:980,6\n913#1:991,3\n913#1:997,3\n913#1:986,4\n913#1:994,2\n913#1:1000\n913#1:996\n*E\n"})
/* loaded from: classes.dex */
public final class PagerKt {
    private static final boolean DEBUG = false;
    private static final int LowVelocityAnimationDefaultDuration = 500;
    public static final boolean PagerDebugEnable = false;

    /* JADX WARN: Removed duplicated region for block: B:100:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    @Composable
    @ExperimentalFoundationApi
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* renamed from: HorizontalPager-xYaah8o, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m781HorizontalPagerxYaah8o(@NotNull final PagerState pagerState, @Nullable Modifier modifier, @Nullable PaddingValues paddingValues, @Nullable PageSize pageSize, int i, float f, @Nullable Alignment.Vertical vertical, @Nullable SnapFlingBehavior snapFlingBehavior, boolean z, boolean z2, @Nullable Function1<? super Integer, ? extends Object> function1, @Nullable NestedScrollConnection nestedScrollConnection, @NotNull final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> function4, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        PageSize pageSize2;
        int i8;
        int i9;
        int i10;
        float f2;
        int i11;
        Alignment.Vertical centerVertically;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z3;
        Composer composer2;
        PagerState pagerState2;
        int i21;
        SnapFlingBehavior snapFlingBehaviorFlingBehavior;
        NestedScrollConnection nestedScrollConnection2;
        SnapFlingBehavior snapFlingBehavior2;
        boolean z4;
        final Function1<? super Integer, ? extends Object> function12;
        PageSize pageSize3;
        Modifier modifier3;
        PaddingValues paddingValues3;
        boolean z5;
        int i22;
        Composer composer3;
        final PageSize pageSize4;
        final NestedScrollConnection nestedScrollConnection3;
        final boolean z6;
        final boolean z7;
        final float f3;
        final PaddingValues paddingValues4;
        final SnapFlingBehavior snapFlingBehavior3;
        final int i23;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1491175841);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changed(pagerState) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i24 = i4 & 2;
        if (i24 != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i2 & 896) == 0) {
                    paddingValues2 = paddingValues;
                    i5 |= composerStartRestartGroup.changed(paddingValues2) ? 256 : 128;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i2 & 7168) == 0) {
                        pageSize2 = pageSize;
                        i5 |= composerStartRestartGroup.changed(pageSize2) ? 2048 : 1024;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                        i9 = i;
                    } else {
                        i9 = i;
                        if ((i2 & 57344) == 0) {
                            i5 |= composerStartRestartGroup.changed(i9) ? 16384 : 8192;
                        }
                    }
                    i10 = i4 & 32;
                    if (i10 == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        f2 = f;
                    } else {
                        f2 = f;
                        if ((i2 & 458752) == 0) {
                            i5 |= composerStartRestartGroup.changed(f2) ? 131072 : 65536;
                        }
                    }
                    i11 = i4 & 64;
                    if (i11 == 0) {
                        i5 |= 1572864;
                        centerVertically = vertical;
                    } else {
                        centerVertically = vertical;
                        if ((i2 & 3670016) == 0) {
                            i5 |= composerStartRestartGroup.changed(centerVertically) ? 1048576 : 524288;
                        }
                    }
                    if ((i2 & 29360128) == 0) {
                        i5 |= ((i4 & 128) == 0 && composerStartRestartGroup.changed(snapFlingBehavior)) ? 8388608 : 4194304;
                    }
                    i12 = i4 & 256;
                    if (i12 == 0) {
                        i5 |= 100663296;
                    } else {
                        if ((i2 & 234881024) == 0) {
                            i13 = i12;
                            i5 |= composerStartRestartGroup.changed(z) ? 67108864 : 33554432;
                        }
                        i14 = i4 & 512;
                        if (i14 != 0) {
                            i16 = i5 | 805306368;
                            i15 = i14;
                        } else {
                            if ((i2 & 1879048192) == 0) {
                                i15 = i14;
                                i5 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
                            } else {
                                i15 = i14;
                            }
                            i16 = i5;
                        }
                        i17 = i4 & 1024;
                        if (i17 != 0) {
                            i18 = i3 | 6;
                        } else if ((i3 & 14) == 0) {
                            i18 = i3 | (composerStartRestartGroup.changedInstance(function1) ? 4 : 2);
                        } else {
                            i18 = i3;
                        }
                        i19 = i4 & 2048;
                        if (i19 != 0) {
                            i18 |= 16;
                        }
                        int i25 = i18;
                        if ((i4 & 4096) != 0) {
                            i25 |= RendererCapabilities.DECODER_SUPPORT_MASK;
                        } else if ((i3 & 896) == 0) {
                            i25 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
                        }
                        if (i19 == 2048) {
                            i20 = i19;
                            if ((i16 & 1533916891) == 306783378 && (i25 & 731) == 146 && composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                z6 = z2;
                                function12 = function1;
                                nestedScrollConnection3 = nestedScrollConnection;
                                pageSize4 = pageSize2;
                                modifier4 = modifier2;
                                i23 = i9;
                                f3 = f2;
                                paddingValues4 = paddingValues2;
                                snapFlingBehavior3 = snapFlingBehavior;
                                z7 = z;
                            }
                            final Alignment.Vertical vertical2 = centerVertically;
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$2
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

                                    public final void invoke(@Nullable Composer composer4, int i26) {
                                        PagerKt.m781HorizontalPagerxYaah8o(pagerState, modifier4, paddingValues4, pageSize4, i23, f3, vertical2, snapFlingBehavior3, z7, z6, function12, nestedScrollConnection3, function4, composer4, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i20 = i19;
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            Modifier modifier5 = i24 == 0 ? Modifier.INSTANCE : modifier2;
                            PaddingValues paddingValuesM547PaddingValues0680j_4 = i6 == 0 ? PaddingKt.m547PaddingValues0680j_4(Dp.m4370constructorimpl(0)) : paddingValues2;
                            PageSize pageSize5 = i7 == 0 ? PageSize.Fill.INSTANCE : pageSize2;
                            int i26 = i8 == 0 ? 0 : i9;
                            float fM4370constructorimpl = i10 == 0 ? Dp.m4370constructorimpl(0) : f2;
                            if (i11 != 0) {
                                centerVertically = Alignment.INSTANCE.getCenterVertically();
                            }
                            if ((i4 & 128) == 0) {
                                i21 = i25;
                                composer2 = composerStartRestartGroup;
                                z3 = false;
                                pagerState2 = pagerState;
                                snapFlingBehaviorFlingBehavior = PagerDefaults.INSTANCE.flingBehavior(pagerState2, null, null, null, null, 0.0f, composer2, (i16 & 14) | 2097152, 62);
                                i16 &= -29360129;
                            } else {
                                z3 = false;
                                composer2 = composerStartRestartGroup;
                                pagerState2 = pagerState;
                                i21 = i25;
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            boolean z8 = i13 == 0 ? true : z;
                            if (i15 == 0) {
                                z3 = z2;
                            }
                            Function1<? super Integer, ? extends Object> function13 = i17 == 0 ? null : function1;
                            if (i20 == 0) {
                                composer2.startReplaceableGroup(1157296644);
                                boolean zChanged = composer2.changed(pagerState2);
                                Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState2, Orientation.Horizontal);
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                z4 = z8;
                                function12 = function13;
                                nestedScrollConnection2 = (NestedScrollConnection) objRememberedValue;
                                i21 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                pageSize3 = pageSize5;
                                f2 = fM4370constructorimpl;
                                paddingValues3 = paddingValuesM547PaddingValues0680j_4;
                                z5 = z3;
                                i22 = i16;
                                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                                composer3 = composer2;
                                i9 = i26;
                                modifier3 = modifier5;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                                z4 = z8;
                                function12 = function13;
                                pageSize3 = pageSize5;
                                modifier3 = modifier5;
                                f2 = fM4370constructorimpl;
                                paddingValues3 = paddingValuesM547PaddingValues0680j_4;
                                z5 = z3;
                                i22 = i16;
                                composer3 = composer2;
                                i9 = i26;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i4 & 128) != 0) {
                                i16 &= -29360129;
                            }
                            if (i20 != 0) {
                                i25 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                            }
                            z4 = z;
                            function12 = function1;
                            nestedScrollConnection2 = nestedScrollConnection;
                            paddingValues3 = paddingValues2;
                            composer3 = composerStartRestartGroup;
                            i22 = i16;
                            i21 = i25;
                            pageSize3 = pageSize2;
                            modifier3 = modifier2;
                            snapFlingBehavior2 = snapFlingBehavior;
                            z5 = z2;
                        }
                        composer3.endDefaults();
                        Modifier modifier6 = modifier3;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1491175841, i22, i21, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
                        }
                        int i27 = i22 >> 6;
                        int i28 = ((i22 >> 3) & 14) | 24576 | ((i22 << 3) & 112) | (i22 & 896) | ((i22 >> 18) & 7168) | (i27 & 458752) | (i27 & 3670016);
                        int i29 = i22 << 9;
                        int i30 = ((i21 << 3) & 112) | 392 | ((i22 >> 9) & 7168) | ((i21 << 6) & 57344);
                        Composer composer4 = composer3;
                        LazyLayoutPagerKt.m776Pagerfs30GE4(modifier6, pagerState, paddingValues3, z5, Orientation.Horizontal, snapFlingBehavior2, z4, i9, f2, pageSize3, nestedScrollConnection2, function12, Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer4, i28 | (i29 & 29360128) | (i29 & 234881024) | ((i22 << 18) & 1879048192), i30, 0);
                        int i31 = i9;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composerStartRestartGroup = composer4;
                        pageSize4 = pageSize3;
                        nestedScrollConnection3 = nestedScrollConnection2;
                        z6 = z5;
                        z7 = z4;
                        f3 = f2;
                        paddingValues4 = paddingValues3;
                        snapFlingBehavior3 = snapFlingBehavior2;
                        i23 = i31;
                        modifier4 = modifier6;
                        final Alignment.Vertical vertical22 = centerVertically;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i13 = i12;
                    i14 = i4 & 512;
                    if (i14 != 0) {
                    }
                    i17 = i4 & 1024;
                    if (i17 != 0) {
                    }
                    i19 = i4 & 2048;
                    if (i19 != 0) {
                    }
                    int i252 = i18;
                    if ((i4 & 4096) != 0) {
                    }
                    if (i19 == 2048) {
                    }
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i24 == 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i7 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if ((i4 & 128) == 0) {
                        }
                        if (i13 == 0) {
                        }
                        if (i15 == 0) {
                        }
                        if (i17 == 0) {
                        }
                        if (i20 == 0) {
                        }
                        composer3.endDefaults();
                        Modifier modifier62 = modifier3;
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        int i272 = i22 >> 6;
                        int i282 = ((i22 >> 3) & 14) | 24576 | ((i22 << 3) & 112) | (i22 & 896) | ((i22 >> 18) & 7168) | (i272 & 458752) | (i272 & 3670016);
                        int i292 = i22 << 9;
                        int i302 = ((i21 << 3) & 112) | 392 | ((i22 >> 9) & 7168) | ((i21 << 6) & 57344);
                        Composer composer42 = composer3;
                        LazyLayoutPagerKt.m776Pagerfs30GE4(modifier62, pagerState, paddingValues3, z5, Orientation.Horizontal, snapFlingBehavior2, z4, i9, f2, pageSize3, nestedScrollConnection2, function12, Alignment.INSTANCE.getCenterHorizontally(), centerVertically, function4, composer42, i282 | (i292 & 29360128) | (i292 & 234881024) | ((i22 << 18) & 1879048192), i302, 0);
                        int i312 = i9;
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        composerStartRestartGroup = composer42;
                        pageSize4 = pageSize3;
                        nestedScrollConnection3 = nestedScrollConnection2;
                        z6 = z5;
                        z7 = z4;
                        f3 = f2;
                        paddingValues4 = paddingValues3;
                        snapFlingBehavior3 = snapFlingBehavior2;
                        i23 = i312;
                        modifier4 = modifier62;
                    }
                    final Alignment.Vertical vertical222 = centerVertically;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                pageSize2 = pageSize;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                i10 = i4 & 32;
                if (i10 == 0) {
                }
                i11 = i4 & 64;
                if (i11 == 0) {
                }
                if ((i2 & 29360128) == 0) {
                }
                i12 = i4 & 256;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i4 & 512;
                if (i14 != 0) {
                }
                i17 = i4 & 1024;
                if (i17 != 0) {
                }
                i19 = i4 & 2048;
                if (i19 != 0) {
                }
                int i2522 = i18;
                if ((i4 & 4096) != 0) {
                }
                if (i19 == 2048) {
                }
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                }
                final Alignment.Vertical vertical2222 = centerVertically;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            paddingValues2 = paddingValues;
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            pageSize2 = pageSize;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            i10 = i4 & 32;
            if (i10 == 0) {
            }
            i11 = i4 & 64;
            if (i11 == 0) {
            }
            if ((i2 & 29360128) == 0) {
            }
            i12 = i4 & 256;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i4 & 512;
            if (i14 != 0) {
            }
            i17 = i4 & 1024;
            if (i17 != 0) {
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
            }
            int i25222 = i18;
            if ((i4 & 4096) != 0) {
            }
            if (i19 == 2048) {
            }
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
            }
            final Alignment.Vertical vertical22222 = centerVertically;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        paddingValues2 = paddingValues;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        pageSize2 = pageSize;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        i10 = i4 & 32;
        if (i10 == 0) {
        }
        i11 = i4 & 64;
        if (i11 == 0) {
        }
        if ((i2 & 29360128) == 0) {
        }
        i12 = i4 & 256;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i4 & 512;
        if (i14 != 0) {
        }
        i17 = i4 & 1024;
        if (i17 != 0) {
        }
        i19 = i4 & 2048;
        if (i19 != 0) {
        }
        int i252222 = i18;
        if ((i4 & 4096) != 0) {
        }
        if (i19 == 2048) {
        }
        composerStartRestartGroup.startDefaults();
        if ((i2 & 1) == 0) {
        }
        final Alignment.Vertical vertical222222 = centerVertically;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnapLayoutInfoProvider SnapLayoutInfoProvider(final PagerState pagerState, final PagerSnapDistance pagerSnapDistance, final DecayAnimationSpec<Float> decayAnimationSpec, final float f) {
        return new SnapLayoutInfoProvider() { // from class: androidx.compose.foundation.pager.PagerKt.SnapLayoutInfoProvider.1
            private final Pair<Float, Float> searchForSnappingBounds() {
                int pageSize$foundation_release = pagerState.getPageSize$foundation_release() + pagerState.getPageSpacing$foundation_release();
                int currentPage = pagerState.getCurrentPage();
                int iCalculateCurrentPageLayoutOffset = PagerMeasurePolicyKt.calculateCurrentPageLayoutOffset(pagerState, pageSize$foundation_release);
                int size = getLayoutInfo().getVisiblePagesInfo().size() / 2;
                int i = iCalculateCurrentPageLayoutOffset;
                float f2 = Float.NEGATIVE_INFINITY;
                float f3 = Float.POSITIVE_INFINITY;
                for (int i2 = currentPage; i2 >= RangesKt.coerceAtLeast(currentPage - size, 0); i2--) {
                    float fCalculateDistanceToDesiredSnapPosition = SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(PagerLayoutInfoKt.getMainAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), getLayoutInfo().getPageSize(), i, i2, PagerStateKt.getSnapAlignmentStartToStart());
                    if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f2) {
                        f2 = fCalculateDistanceToDesiredSnapPosition;
                    }
                    if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f3) {
                        f3 = fCalculateDistanceToDesiredSnapPosition;
                    }
                    i -= pageSize$foundation_release;
                }
                int i3 = currentPage + 1;
                int i4 = iCalculateCurrentPageLayoutOffset + pageSize$foundation_release;
                while (i3 <= RangesKt.coerceAtMost(currentPage + size, pagerState.getPageCount() - 1)) {
                    int i5 = i3;
                    float fCalculateDistanceToDesiredSnapPosition2 = SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(PagerLayoutInfoKt.getMainAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), getLayoutInfo().getPageSize(), i4, i5, PagerStateKt.getSnapAlignmentStartToStart());
                    if (fCalculateDistanceToDesiredSnapPosition2 >= 0.0f && fCalculateDistanceToDesiredSnapPosition2 < f3) {
                        f3 = fCalculateDistanceToDesiredSnapPosition2;
                    }
                    if (fCalculateDistanceToDesiredSnapPosition2 <= 0.0f && fCalculateDistanceToDesiredSnapPosition2 > f2) {
                        f2 = fCalculateDistanceToDesiredSnapPosition2;
                    }
                    i4 += pageSize$foundation_release;
                    i3 = i5 + 1;
                }
                if (f2 == Float.NEGATIVE_INFINITY) {
                    f2 = f3;
                }
                if (f3 == Float.POSITIVE_INFINITY) {
                    f3 = f2;
                }
                return TuplesKt.to(Float.valueOf(f2), Float.valueOf(f3));
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            public float calculateApproachOffset(float initialVelocity) {
                int pageSize$foundation_release = pagerState.getPageSize$foundation_release() + pagerState.getPageSpacing$foundation_release();
                float fCalculateTargetValue = DecayAnimationSpecKt.calculateTargetValue(decayAnimationSpec, 0.0f, initialVelocity);
                int firstVisiblePage = initialVelocity < 0.0f ? pagerState.getFirstVisiblePage() + 1 : pagerState.getFirstVisiblePage();
                int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.abs((RangesKt.coerceIn(pagerSnapDistance.calculateTargetPage(firstVisiblePage, RangesKt.coerceIn(((int) (fCalculateTargetValue / pageSize$foundation_release)) + firstVisiblePage, 0, pagerState.getPageCount()), initialVelocity, pagerState.getPageSize$foundation_release(), pagerState.getPageSpacing$foundation_release()), 0, pagerState.getPageCount()) - firstVisiblePage) * pageSize$foundation_release) - pageSize$foundation_release, 0);
                return iCoerceAtLeast == 0 ? iCoerceAtLeast : iCoerceAtLeast * Math.signum(initialVelocity);
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            public float calculateSnappingOffset(float currentVelocity) {
                Pair<Float, Float> pairSearchForSnappingBounds = searchForSnappingBounds();
                float fFloatValue = pairSearchForSnappingBounds.component1().floatValue();
                float fFloatValue2 = pairSearchForSnappingBounds.component2().floatValue();
                boolean zIsScrollingForward = PagerKt.isScrollingForward(pagerState);
                float fDragGestureDelta = (PagerKt.dragGestureDelta(pagerState) / getLayoutInfo().getPageSize()) - ((int) r3);
                int iCalculateFinalSnappingItem = LazyListSnapLayoutInfoProviderKt.calculateFinalSnappingItem(pagerState.getDensity(), currentVelocity);
                FinalSnappingItem.Companion companion = FinalSnappingItem.INSTANCE;
                if (FinalSnappingItem.m422equalsimpl0(iCalculateFinalSnappingItem, companion.m426getClosestItembbeMdSM())) {
                    fFloatValue = Math.abs(fDragGestureDelta) > f ? fFloatValue2 : fFloatValue2;
                } else if (!FinalSnappingItem.m422equalsimpl0(iCalculateFinalSnappingItem, companion.m427getNextItembbeMdSM())) {
                    if (!FinalSnappingItem.m422equalsimpl0(iCalculateFinalSnappingItem, companion.m428getPreviousItembbeMdSM())) {
                        fFloatValue = 0.0f;
                    }
                }
                if (isValidDistance(fFloatValue)) {
                    return fFloatValue;
                }
                return 0.0f;
            }

            @NotNull
            public final PagerLayoutInfo getLayoutInfo() {
                return pagerState.getLayoutInfo();
            }

            public final boolean isValidDistance(float f2) {
                return (f2 == Float.POSITIVE_INFINITY || f2 == Float.NEGATIVE_INFINITY) ? false : true;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    @Composable
    @ExperimentalFoundationApi
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* renamed from: VerticalPager-xYaah8o, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m782VerticalPagerxYaah8o(@NotNull final PagerState pagerState, @Nullable Modifier modifier, @Nullable PaddingValues paddingValues, @Nullable PageSize pageSize, int i, float f, @Nullable Alignment.Horizontal horizontal, @Nullable SnapFlingBehavior snapFlingBehavior, boolean z, boolean z2, @Nullable Function1<? super Integer, ? extends Object> function1, @Nullable NestedScrollConnection nestedScrollConnection, @NotNull final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> function4, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        PageSize pageSize2;
        int i8;
        int i9;
        int i10;
        float f2;
        int i11;
        Alignment.Horizontal centerHorizontally;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z3;
        Composer composer2;
        PagerState pagerState2;
        int i21;
        SnapFlingBehavior snapFlingBehaviorFlingBehavior;
        NestedScrollConnection nestedScrollConnection2;
        SnapFlingBehavior snapFlingBehavior2;
        boolean z4;
        final Function1<? super Integer, ? extends Object> function12;
        Alignment.Horizontal horizontal2;
        PageSize pageSize3;
        Modifier modifier3;
        PaddingValues paddingValues3;
        boolean z5;
        int i22;
        Composer composer3;
        Modifier modifier4;
        final PageSize pageSize4;
        final Alignment.Horizontal horizontal3;
        final boolean z6;
        final float f3;
        final NestedScrollConnection nestedScrollConnection3;
        final boolean z7;
        final SnapFlingBehavior snapFlingBehavior3;
        final int i23;
        final PaddingValues paddingValues4;
        final Modifier modifier5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1457068767);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changed(pagerState) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i24 = i4 & 2;
        if (i24 != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i2 & 896) == 0) {
                    paddingValues2 = paddingValues;
                    i5 |= composerStartRestartGroup.changed(paddingValues2) ? 256 : 128;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= ConfigPackage.FRAME_SIZE_4;
                } else {
                    if ((i2 & 7168) == 0) {
                        pageSize2 = pageSize;
                        i5 |= composerStartRestartGroup.changed(pageSize2) ? 2048 : 1024;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                        i9 = i;
                    } else {
                        i9 = i;
                        if ((i2 & 57344) == 0) {
                            i5 |= composerStartRestartGroup.changed(i9) ? 16384 : 8192;
                        }
                    }
                    i10 = i4 & 32;
                    if (i10 == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        f2 = f;
                    } else {
                        f2 = f;
                        if ((i2 & 458752) == 0) {
                            i5 |= composerStartRestartGroup.changed(f2) ? 131072 : 65536;
                        }
                    }
                    i11 = i4 & 64;
                    if (i11 == 0) {
                        i5 |= 1572864;
                        centerHorizontally = horizontal;
                    } else {
                        centerHorizontally = horizontal;
                        if ((i2 & 3670016) == 0) {
                            i5 |= composerStartRestartGroup.changed(centerHorizontally) ? 1048576 : 524288;
                        }
                    }
                    if ((i2 & 29360128) == 0) {
                        i5 |= ((i4 & 128) == 0 && composerStartRestartGroup.changed(snapFlingBehavior)) ? 8388608 : 4194304;
                    }
                    i12 = i4 & 256;
                    if (i12 == 0) {
                        i5 |= 100663296;
                    } else {
                        if ((i2 & 234881024) == 0) {
                            i13 = i12;
                            i5 |= composerStartRestartGroup.changed(z) ? 67108864 : 33554432;
                        }
                        i14 = i4 & 512;
                        if (i14 != 0) {
                            i16 = i5 | 805306368;
                            i15 = i14;
                        } else {
                            if ((i2 & 1879048192) == 0) {
                                i15 = i14;
                                i5 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
                            } else {
                                i15 = i14;
                            }
                            i16 = i5;
                        }
                        i17 = i4 & 1024;
                        if (i17 != 0) {
                            i18 = i3 | 6;
                        } else if ((i3 & 14) == 0) {
                            i18 = i3 | (composerStartRestartGroup.changedInstance(function1) ? 4 : 2);
                        } else {
                            i18 = i3;
                        }
                        i19 = i4 & 2048;
                        if (i19 != 0) {
                            i18 |= 16;
                        }
                        int i25 = i18;
                        if ((i4 & 4096) != 0) {
                            i25 |= RendererCapabilities.DECODER_SUPPORT_MASK;
                        } else if ((i3 & 896) == 0) {
                            i25 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
                        }
                        if (i19 == 2048) {
                            i20 = i19;
                            if ((i16 & 1533916891) == 306783378 && (i25 & 731) == 146 && composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                z7 = z2;
                                function12 = function1;
                                nestedScrollConnection3 = nestedScrollConnection;
                                pageSize4 = pageSize2;
                                modifier5 = modifier2;
                                i23 = i9;
                                f3 = f2;
                                paddingValues4 = paddingValues2;
                                horizontal3 = centerHorizontally;
                                snapFlingBehavior3 = snapFlingBehavior;
                                z6 = z;
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$2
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

                                    public final void invoke(@Nullable Composer composer4, int i26) {
                                        PagerKt.m782VerticalPagerxYaah8o(pagerState, modifier5, paddingValues4, pageSize4, i23, f3, horizontal3, snapFlingBehavior3, z6, z7, function12, nestedScrollConnection3, function4, composer4, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i20 = i19;
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            Modifier modifier6 = i24 == 0 ? Modifier.INSTANCE : modifier2;
                            PaddingValues paddingValuesM547PaddingValues0680j_4 = i6 == 0 ? PaddingKt.m547PaddingValues0680j_4(Dp.m4370constructorimpl(0)) : paddingValues2;
                            PageSize pageSize5 = i7 == 0 ? PageSize.Fill.INSTANCE : pageSize2;
                            int i26 = i8 == 0 ? 0 : i9;
                            float fM4370constructorimpl = i10 == 0 ? Dp.m4370constructorimpl(0) : f2;
                            if (i11 != 0) {
                                centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            }
                            if ((i4 & 128) == 0) {
                                i21 = i25;
                                composer2 = composerStartRestartGroup;
                                z3 = false;
                                pagerState2 = pagerState;
                                snapFlingBehaviorFlingBehavior = PagerDefaults.INSTANCE.flingBehavior(pagerState2, null, null, null, null, 0.0f, composer2, (i16 & 14) | 2097152, 62);
                                i16 &= -29360129;
                            } else {
                                z3 = false;
                                composer2 = composerStartRestartGroup;
                                pagerState2 = pagerState;
                                i21 = i25;
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior;
                            }
                            boolean z8 = i13 == 0 ? true : z;
                            if (i15 == 0) {
                                z3 = z2;
                            }
                            Function1<? super Integer, ? extends Object> function13 = i17 == 0 ? null : function1;
                            if (i20 == 0) {
                                composer2.startReplaceableGroup(1157296644);
                                boolean zChanged = composer2.changed(pagerState2);
                                Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState2, Orientation.Vertical);
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                z4 = z8;
                                function12 = function13;
                                nestedScrollConnection2 = (NestedScrollConnection) objRememberedValue;
                                i21 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                horizontal2 = centerHorizontally;
                                pageSize3 = pageSize5;
                                f2 = fM4370constructorimpl;
                                paddingValues3 = paddingValuesM547PaddingValues0680j_4;
                                z5 = z3;
                                i22 = i16;
                                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                                composer3 = composer2;
                                i9 = i26;
                                modifier3 = modifier6;
                            } else {
                                nestedScrollConnection2 = nestedScrollConnection;
                                snapFlingBehavior2 = snapFlingBehaviorFlingBehavior;
                                z4 = z8;
                                function12 = function13;
                                horizontal2 = centerHorizontally;
                                pageSize3 = pageSize5;
                                modifier3 = modifier6;
                                f2 = fM4370constructorimpl;
                                paddingValues3 = paddingValuesM547PaddingValues0680j_4;
                                z5 = z3;
                                i22 = i16;
                                composer3 = composer2;
                                i9 = i26;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i4 & 128) != 0) {
                                i16 &= -29360129;
                            }
                            if (i20 != 0) {
                                i25 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                            }
                            pagerState2 = pagerState;
                            z4 = z;
                            function12 = function1;
                            nestedScrollConnection2 = nestedScrollConnection;
                            paddingValues3 = paddingValues2;
                            horizontal2 = centerHorizontally;
                            composer3 = composerStartRestartGroup;
                            i22 = i16;
                            i21 = i25;
                            pageSize3 = pageSize2;
                            modifier3 = modifier2;
                            snapFlingBehavior2 = snapFlingBehavior;
                            z5 = z2;
                        }
                        composer3.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            modifier4 = modifier3;
                        } else {
                            modifier4 = modifier3;
                            ComposerKt.traceEventStart(-1457068767, i22, i21, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:204)");
                        }
                        int i27 = i22 >> 6;
                        int i28 = ((i22 >> 3) & 14) | 24576 | ((i22 << 3) & 112) | (i22 & 896) | ((i22 >> 18) & 7168) | (i27 & 458752) | (i27 & 3670016);
                        int i29 = i22 << 9;
                        int i30 = i28 | (i29 & 29360128) | (i29 & 234881024) | ((i22 << 18) & 1879048192);
                        int i31 = ((i21 << 3) & 112) | 3080 | ((i22 >> 12) & 896) | ((i21 << 6) & 57344);
                        Modifier modifier7 = modifier4;
                        Composer composer4 = composer3;
                        LazyLayoutPagerKt.m776Pagerfs30GE4(modifier7, pagerState2, paddingValues3, z5, Orientation.Vertical, snapFlingBehavior2, z4, i9, f2, pageSize3, nestedScrollConnection2, function12, horizontal2, Alignment.INSTANCE.getCenterVertically(), function4, composer4, i30, i31, 0);
                        int i32 = i9;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composerStartRestartGroup = composer4;
                        pageSize4 = pageSize3;
                        horizontal3 = horizontal2;
                        z6 = z4;
                        f3 = f2;
                        nestedScrollConnection3 = nestedScrollConnection2;
                        z7 = z5;
                        snapFlingBehavior3 = snapFlingBehavior2;
                        i23 = i32;
                        paddingValues4 = paddingValues3;
                        modifier5 = modifier7;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i13 = i12;
                    i14 = i4 & 512;
                    if (i14 != 0) {
                    }
                    i17 = i4 & 1024;
                    if (i17 != 0) {
                    }
                    i19 = i4 & 2048;
                    if (i19 != 0) {
                    }
                    int i252 = i18;
                    if ((i4 & 4096) != 0) {
                    }
                    if (i19 == 2048) {
                    }
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i24 == 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i7 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if ((i4 & 128) == 0) {
                        }
                        if (i13 == 0) {
                        }
                        if (i15 == 0) {
                        }
                        if (i17 == 0) {
                        }
                        if (i20 == 0) {
                        }
                        composer3.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        int i272 = i22 >> 6;
                        int i282 = ((i22 >> 3) & 14) | 24576 | ((i22 << 3) & 112) | (i22 & 896) | ((i22 >> 18) & 7168) | (i272 & 458752) | (i272 & 3670016);
                        int i292 = i22 << 9;
                        int i302 = i282 | (i292 & 29360128) | (i292 & 234881024) | ((i22 << 18) & 1879048192);
                        int i312 = ((i21 << 3) & 112) | 3080 | ((i22 >> 12) & 896) | ((i21 << 6) & 57344);
                        Modifier modifier72 = modifier4;
                        Composer composer42 = composer3;
                        LazyLayoutPagerKt.m776Pagerfs30GE4(modifier72, pagerState2, paddingValues3, z5, Orientation.Vertical, snapFlingBehavior2, z4, i9, f2, pageSize3, nestedScrollConnection2, function12, horizontal2, Alignment.INSTANCE.getCenterVertically(), function4, composer42, i302, i312, 0);
                        int i322 = i9;
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        composerStartRestartGroup = composer42;
                        pageSize4 = pageSize3;
                        horizontal3 = horizontal2;
                        z6 = z4;
                        f3 = f2;
                        nestedScrollConnection3 = nestedScrollConnection2;
                        z7 = z5;
                        snapFlingBehavior3 = snapFlingBehavior2;
                        i23 = i322;
                        paddingValues4 = paddingValues3;
                        modifier5 = modifier72;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                pageSize2 = pageSize;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                i10 = i4 & 32;
                if (i10 == 0) {
                }
                i11 = i4 & 64;
                if (i11 == 0) {
                }
                if ((i2 & 29360128) == 0) {
                }
                i12 = i4 & 256;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i4 & 512;
                if (i14 != 0) {
                }
                i17 = i4 & 1024;
                if (i17 != 0) {
                }
                i19 = i4 & 2048;
                if (i19 != 0) {
                }
                int i2522 = i18;
                if ((i4 & 4096) != 0) {
                }
                if (i19 == 2048) {
                }
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            paddingValues2 = paddingValues;
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            pageSize2 = pageSize;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            i10 = i4 & 32;
            if (i10 == 0) {
            }
            i11 = i4 & 64;
            if (i11 == 0) {
            }
            if ((i2 & 29360128) == 0) {
            }
            i12 = i4 & 256;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i4 & 512;
            if (i14 != 0) {
            }
            i17 = i4 & 1024;
            if (i17 != 0) {
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
            }
            int i25222 = i18;
            if ((i4 & 4096) != 0) {
            }
            if (i19 == 2048) {
            }
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        paddingValues2 = paddingValues;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        pageSize2 = pageSize;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        i10 = i4 & 32;
        if (i10 == 0) {
        }
        i11 = i4 & 64;
        if (i11 == 0) {
        }
        if ((i2 & 29360128) == 0) {
        }
        i12 = i4 & 256;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i4 & 512;
        if (i14 != 0) {
        }
        i17 = i4 & 1024;
        if (i17 != 0) {
        }
        i19 = i4 & 2048;
        if (i19 != 0) {
        }
        int i252222 = i18;
        if ((i4 & 4096) != 0) {
        }
        if (i19 == 2048) {
        }
        composerStartRestartGroup.startDefaults();
        if ((i2 & 1) == 0) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    private static final void debugLog(Function0<String> function0) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float dragGestureDelta(PagerState pagerState) {
        return pagerState.getLayoutInfo().getOrientation() == Orientation.Horizontal ? Offset.m1818getXimpl(pagerState.m791getUpDownDifferenceF1C5BW0$foundation_release()) : Offset.m1819getYimpl(pagerState.m791getUpDownDifferenceF1C5BW0$foundation_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isScrollingForward(PagerState pagerState) {
        return dragGestureDelta(pagerState) < 0.0f;
    }

    @Composable
    @NotNull
    public static final Modifier pagerSemantics(@NotNull Modifier modifier, @NotNull final PagerState pagerState, final boolean z, @Nullable Composer composer, int i) {
        composer.startReplaceableGroup(1509835088);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1509835088, i, -1, "androidx.compose.foundation.pager.pagerSemantics (Pager.kt:911)");
        }
        composer.startReplaceableGroup(773894976);
        composer.startReplaceableGroup(-492369756);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer));
            composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            objRememberedValue = compositionScopedCoroutineScopeCanceller;
        }
        composer.endReplaceableGroup();
        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        composer.endReplaceableGroup();
        Modifier modifierThen = modifier.then(SemanticsModifierKt.semantics$default(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                invoke2(semanticsPropertyReceiver);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                if (z) {
                    final PagerState pagerState2 = pagerState;
                    final CoroutineScope coroutineScope2 = coroutineScope;
                    SemanticsPropertiesKt.pageUp$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Boolean invoke() {
                            return Boolean.valueOf(PagerKt.pagerSemantics$performBackwardPaging(pagerState2, coroutineScope2));
                        }
                    }, 1, null);
                    final PagerState pagerState3 = pagerState;
                    final CoroutineScope coroutineScope3 = coroutineScope;
                    SemanticsPropertiesKt.pageDown$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Boolean invoke() {
                            return Boolean.valueOf(PagerKt.pagerSemantics$performForwardPaging(pagerState3, coroutineScope3));
                        }
                    }, 1, null);
                    return;
                }
                final PagerState pagerState4 = pagerState;
                final CoroutineScope coroutineScope4 = coroutineScope;
                SemanticsPropertiesKt.pageLeft$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final Boolean invoke() {
                        return Boolean.valueOf(PagerKt.pagerSemantics$performBackwardPaging(pagerState4, coroutineScope4));
                    }
                }, 1, null);
                final PagerState pagerState5 = pagerState;
                final CoroutineScope coroutineScope5 = coroutineScope;
                SemanticsPropertiesKt.pageRight$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final Boolean invoke() {
                        return Boolean.valueOf(PagerKt.pagerSemantics$performForwardPaging(pagerState5, coroutineScope5));
                    }
                }, 1, null);
            }
        }, 1, null));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return modifierThen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pagerSemantics$performBackwardPaging(PagerState pagerState, CoroutineScope coroutineScope) {
        if (!pagerState.getCanScrollBackward()) {
            return false;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1(pagerState, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pagerSemantics$performForwardPaging(PagerState pagerState, CoroutineScope coroutineScope) {
        if (!pagerState.getCanScrollForward()) {
            return false;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PagerKt$pagerSemantics$performForwardPaging$1(pagerState, null), 3, null);
        return true;
    }
}
