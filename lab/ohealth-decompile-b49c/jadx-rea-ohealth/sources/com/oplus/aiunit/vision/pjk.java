package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.heytap.sports.cast.data.HrCopyContext;
import com.heytap.sports.cast.data.HrZoneCopyResolver;
import com.heytap.sports.cast.data.SportGoalDisplayType;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import com.heytap.sports.cast.realtime.SportCastVisualTheme;
import com.heytap.sports.cast.realtime.SportRealtimeLayoutProfile;
import com.heytap.sports.cast.realtime.SportRealtimeUiState;
import com.heytap.sports.cast.realtime.SportTrackMapViewKt;
import com.heytap.sports.cast.realtime.WatchRealtimeHostCommand;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.realtimeui.RealtimeLayoutProfile;
import com.heytap.sports.realtimeui.RealtimePanelState;
import com.heytap.sports.realtimeui.RealtimeSportScreenKt;
import com.heytap.sports.realtimeui.RealtimeTheme;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.d0p;
import com.platform.account.webview.constant.Constants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u009b\u0001\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010!\u001a\u00020\t*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"\u001a'\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(\u001a'\u0010-\u001a\u00020,2\u0006\u0010$\u001a\u00020#2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0014H\u0000¢\u0006\u0004\b-\u0010.\u001a!\u0010/\u001a\u0004\u0018\u00010\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0014H\u0000¢\u0006\u0004\b/\u00100\u001a\u0017\u00101\u001a\u00020,2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b1\u00102\u001a)\u00104\u001a\u0004\u0018\u00010,2\u0006\u0010$\u001a\u00020#2\u0006\u0010*\u001a\u00020)2\u0006\u00103\u001a\u00020,H\u0002¢\u0006\u0004\b4\u00105\u001a\u0017\u00107\u001a\u00020,2\u0006\u00106\u001a\u00020\u0000H\u0002¢\u0006\u0004\b7\u00108\u001a\u0017\u00109\u001a\u00020,2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b9\u00102\u001a\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b;\u0010<\u001a\u0015\u0010=\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b=\u0010>\u001a\u0013\u0010A\u001a\u00020@*\u00020?H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0013\u0010E\u001a\u00020D*\u00020CH\u0002¢\u0006\u0004\bE\u0010F¨\u0006I²\u0006\u000e\u0010\u0016\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010G\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010H\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"", "c0", "()I", "Lcom/heytap/sports/cast/realtime/i;", "uiState", "Lcom/heytap/sports/realtimeui/RealtimeAction;", "pendingAction", "notificationPermissionRefreshToken", "Lkotlin/Function1;", "", "onStartCountdownConsumed", "Lkotlin/Function0;", "onOpenNotificationSettings", "onPause", Constants.JS_ACTION_ON_RESUME, "onStop", "onSportWindow", "onStopReceiving", "r", "(Lcom/heytap/sports/cast/realtime/i;Lcom/heytap/sports/realtimeui/RealtimeAction;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "", "notificationEnabled", "notificationTipDismissed", "isWatchConnected", "X", "(ZZZ)Z", "Landroidx/compose/ui/Modifier;", "modifier", "onOpenSettings", "onDismiss", "D", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/coui/appcompat/tips/def/COUIDefaultTopTips;", "U", "(Lcom/coui/appcompat/tips/def/COUIDefaultTopTips;)V", "Landroid/content/Context;", "context", "isDarkTheme", "Lcom/oplus/aiunit/vision/s1p;", "d0", "(Landroid/content/Context;Lcom/heytap/sports/cast/realtime/i;Z)Lcom/oplus/aiunit/vision/s1p;", "Lcom/oplus/aiunit/vision/o3p;", "data", "isPrimary", "", "S", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;Z)Ljava/lang/String;", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/oplus/aiunit/vision/o3p;Z)Ljava/lang/Integer;", "Q", "(Lcom/oplus/aiunit/vision/o3p;)Ljava/lang/String;", "formattedTarget", "R", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;)Ljava/lang/String;", "distanceMeters", "P", "(I)Ljava/lang/String;", UserInfo.SEX_OTHER, "Lcom/oplus/aiunit/vision/lof;", "b0", "(Lcom/heytap/sports/cast/realtime/i;)Lcom/oplus/aiunit/vision/lof;", "Y", "(I)Ljava/lang/Integer;", "Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;", "Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "Z", "(Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;)Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;", "Lcom/heytap/sports/realtimeui/RealtimeTheme;", "a0", "(Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;)Lcom/heytap/sports/realtimeui/RealtimeTheme;", "hasActualSize", "finalRefreshQueued", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRealTimeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRealTimeScreen.kt\ncom/heytap/sports/cast/realtime/SportRealTimeScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,503:1\n1225#2,6:504\n1225#2,6:510\n1225#2,6:516\n1225#2,6:523\n1225#2,6:529\n1225#2,6:535\n1225#2,6:541\n1225#2,6:547\n1225#2,6:553\n1225#2,6:560\n1225#2,6:566\n1225#2,6:572\n1225#2,6:581\n77#3:522\n154#4:559\n81#5:578\n107#5,2:579\n81#5:587\n107#5,2:588\n81#5:590\n107#5,2:591\n*S KotlinDebug\n*F\n+ 1 SportRealTimeScreen.kt\ncom/heytap/sports/cast/realtime/SportRealTimeScreenKt\n*L\n59#1:504,6\n60#1:510,6\n65#1:516,6\n71#1:523,6\n74#1:529,6\n126#1:535,6\n127#1:541,6\n157#1:547,6\n158#1:553,6\n162#1:560,6\n165#1:566,6\n190#1:572,6\n120#1:581,6\n67#1:522\n161#1:559\n74#1:578\n74#1:579,2\n157#1:587\n157#1:588,2\n158#1:590\n158#1:591,2\n*E\n"})
/* loaded from: classes7.dex */
public final class pjk {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[WatchRealtimeHostCommand.values().length];
            try {
                iArr[WatchRealtimeHostCommand.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatchRealtimeHostCommand.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatchRealtimeHostCommand.SWITCH_TO_FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatchRealtimeHostCommand.STOP_LOCAL_DISPLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatchRealtimeHostCommand.REQUEST_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SportGoalDisplayType.values().length];
            try {
                iArr2[SportGoalDisplayType.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SportGoalDisplayType.DURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SportGoalDisplayType.CALORIE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[SportGoalDisplayType.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SportRealtimeLayoutProfile.values().length];
            try {
                iArr3[SportRealtimeLayoutProfile.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[SportRealtimeLayoutProfile.TABLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[SportRealtimeLayoutProfile.TABLET_PORTRAIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[SportCastVisualTheme.values().length];
            try {
                iArr4[SportCastVisualTheme.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[SportCastVisualTheme.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[SportCastVisualTheme.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/pjk$b", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ COUIDefaultTopTips i;

        public b(COUIDefaultTopTips cOUIDefaultTopTips) {
            this.i = cOUIDefaultTopTips;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = this.i.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            this.i.setVisibility(0);
            return true;
        }
    }

    public static final Unit A() {
        return Unit.INSTANCE;
    }

    public static final boolean B(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void C(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void D(final Modifier modifier, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1152974951);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1152974951, i2, -1, "com.heytap.sports.cast.realtime.WatchNotificationPermissionTip (SportRealTimeScreen.kt:155)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(modifier, Dp.m4370constructorimpl(16), 0.0f, 2, null);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.ojk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pjk.I(mutableState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM556paddingVpY3zN4$default, (Function1) objRememberedValue3);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.zik
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pjk.J((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function1 function1 = (Function1) objRememberedValue4;
            boolean z = ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.ajk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pjk.K(function0, function02, mutableState, mutableState2, (COUIDefaultTopTips) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            AndroidView_androidKt.AndroidView(function1, modifierOnSizeChanged, (Function1) objRememberedValue5, composerStartRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bjk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pjk.N(modifier, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean E(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void F(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final boolean G(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void H(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit I(MutableState mutableState, IntSize intSize) {
        if (IntSize.m4540getWidthimpl(intSize.getPackedValue()) > 0 && IntSize.m4539getHeightimpl(intSize.getPackedValue()) > 0) {
            F(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    public static final COUIDefaultTopTips J(Context context) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        COUIDefaultTopTips cOUIDefaultTopTips = new COUIDefaultTopTips(context);
        cOUIDefaultTopTips.setVisibility(4);
        Drawable drawable = AppCompatResources.getDrawable(context, com.heytap.sports.realtimeui.R$drawable.sport_realtime_disconnect_info);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            drawableMutate = null;
        } else {
            DrawableCompat.setTint(drawableMutate, c0());
        }
        cOUIDefaultTopTips.setStartIcon(drawableMutate);
        cOUIDefaultTopTips.setTipsText(context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_notification_permission_tip));
        cOUIDefaultTopTips.setPositiveButton(context.getString(com.heytap.health.base.R$string.lib_base_dialog_notify_go_open));
        cOUIDefaultTopTips.setNegativeButton(null);
        cOUIDefaultTopTips.setCloseDrawable(AppCompatResources.getDrawable(context, com.support.tips.R$drawable.coui_ic_toptips_close));
        return cOUIDefaultTopTips;
    }

    public static final Unit K(final Function0 function0, final Function0 function02, MutableState mutableState, MutableState mutableState2, COUIDefaultTopTips tip) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        tip.setPositiveButtonListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cjk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pjk.L(function0, view);
            }
        });
        tip.setCloseBtnListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.djk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pjk.M(function02, view);
            }
        });
        if (E(mutableState) && !G(mutableState2)) {
            H(mutableState2, true);
            U(tip);
        }
        return Unit.INSTANCE;
    }

    public static final void L(Function0 function0, View view) {
        function0.invoke();
    }

    public static final void M(Function0 function0, View view) {
        function0.invoke();
    }

    public static final Unit N(Modifier modifier, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        D(modifier, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final String O(WatchSportDisplayData watchSportDisplayData) {
        String calories = watchSportDisplayData.getCalories();
        return (StringsKt.isBlank(calories) || Intrinsics.areEqual(calories, "---") || Intrinsics.areEqual(calories, "--")) ? calories : tyk.a.c(calories).getFirst();
    }

    public static final String P(int i) {
        Double dC = fwk.c(Double.valueOf(i / 1000.0d));
        int iDoubleValue = (int) dC.doubleValue();
        if (Math.abs(dC.doubleValue() - iDoubleValue) < 1.0E-9d) {
            return String.valueOf(iDoubleValue);
        }
        String plainString = new BigDecimal(dC.toString()).setScale(2, RoundingMode.DOWN).stripTrailingZeros().toPlainString();
        Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
        return plainString;
    }

    public static final String Q(WatchSportDisplayData watchSportDisplayData) {
        int i = a.$EnumSwitchMapping$1[watchSportDisplayData.getGoalType().ordinal()];
        if (i == 1) {
            return P(watchSportDisplayData.getGoalValue());
        }
        if (i == 2) {
            return r6k.a.c(watchSportDisplayData.getGoalValue());
        }
        if (i == 3) {
            return String.valueOf(fwk.e(watchSportDisplayData.getGoalValue()));
        }
        if (i == 4) {
            return "--";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String R(Context context, WatchSportDisplayData watchSportDisplayData, String str) {
        if (!watchSportDisplayData.v()) {
            return null;
        }
        SportGoalDisplayType goalType = watchSportDisplayData.getGoalType();
        int[] iArr = a.$EnumSwitchMapping$1;
        int i = iArr[goalType.ordinal()];
        if (i == 1 || i == 3) {
            t9k t9kVar = t9k.a;
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
            str = t9kVar.a(str, locale);
        }
        int i2 = iArr[watchSportDisplayData.getGoalType().ordinal()];
        if (i2 == 1) {
            return context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_goal_with_unit, str, e13.a.b());
        }
        if (i2 == 2) {
            return context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_goal_plain, str);
        }
        if (i2 == 3) {
            return context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_goal_with_unit, str, e13.a.a(fwk.e(watchSportDisplayData.getGoalValue())));
        }
        if (i2 == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final String S(@NotNull Context context, @NotNull WatchSportDisplayData data, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Integer numT = T(data, z);
        if (numT == null) {
            return "--";
        }
        String string = context.getString(numT.intValue());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Nullable
    public static final Integer T(@NotNull WatchSportDisplayData data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (z && data.getIsFatBurnMode()) {
            return Intrinsics.areEqual(data.getHeartRate(), "--") ? Integer.valueOf(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_heart_rate_label) : Integer.valueOf(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_heart_rate_unit_label);
        }
        if (Intrinsics.areEqual(data.getHeartRate(), "--")) {
            return Integer.valueOf(com.heytap.sports.sportcast.R$string.sport_cast_hr_zone_unavailable);
        }
        int iD = HrZoneCopyResolver.a.d(data.getHeartRateZone(), new HrCopyContext(null, null, false, data.getHrZonesVersion(), 7, null));
        return iD != 0 ? Integer.valueOf(iD) : Integer.valueOf(com.heytap.sports.sportcast.R$string.sport_cast_hr_zone_out_of_range);
    }

    public static final void U(final COUIDefaultTopTips cOUIDefaultTopTips) {
        cOUIDefaultTopTips.post(new Runnable() { // from class: com.oplus.aiunit.vision.ejk
            @Override // java.lang.Runnable
            public final void run() {
                pjk.V(cOUIDefaultTopTips);
            }
        });
    }

    public static final void V(final COUIDefaultTopTips cOUIDefaultTopTips) {
        cOUIDefaultTopTips.post(new Runnable() { // from class: com.oplus.aiunit.vision.fjk
            @Override // java.lang.Runnable
            public final void run() {
                pjk.W(cOUIDefaultTopTips);
            }
        });
    }

    public static final void W(COUIDefaultTopTips cOUIDefaultTopTips) {
        cOUIDefaultTopTips.getViewTreeObserver().addOnPreDrawListener(new b(cOUIDefaultTopTips));
    }

    public static final boolean X(boolean z, boolean z2, boolean z3) {
        return (z || z2 || !z3) ? false : true;
    }

    public static final Integer Y(int i) {
        if (i == 1) {
            return Integer.valueOf(com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart_zone1);
        }
        if (i == 2) {
            return Integer.valueOf(com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart_zone2);
        }
        if (i == 3) {
            return Integer.valueOf(com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart_zone3);
        }
        if (i == 4) {
            return Integer.valueOf(com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart_zone4);
        }
        if (i != 5) {
            return null;
        }
        return Integer.valueOf(com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart_zone5);
    }

    public static final RealtimeLayoutProfile Z(SportRealtimeLayoutProfile sportRealtimeLayoutProfile) {
        int i = a.$EnumSwitchMapping$2[sportRealtimeLayoutProfile.ordinal()];
        if (i == 1) {
            return RealtimeLayoutProfile.PHONE;
        }
        if (i == 2) {
            return RealtimeLayoutProfile.TABLET;
        }
        if (i == 3) {
            return RealtimeLayoutProfile.TABLET_PORTRAIT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final RealtimeTheme a0(SportCastVisualTheme sportCastVisualTheme) {
        int i = a.$EnumSwitchMapping$3[sportCastVisualTheme.ordinal()];
        if (i == 1) {
            return RealtimeTheme.SYSTEM;
        }
        if (i == 2) {
            return RealtimeTheme.LIGHT;
        }
        if (i == 3) {
            return RealtimeTheme.DARK;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final RealtimeCountdownUi b0(SportRealtimeUiState sportRealtimeUiState) {
        Integer fixedCountdown = sportRealtimeUiState.getFixedCountdown();
        if (fixedCountdown != null) {
            return new RealtimeCountdownUi(fixedCountdown.intValue(), fixedCountdown.toString(), false, false);
        }
        if (sportRealtimeUiState.getStartCountdownToken() <= 0 || !sportRealtimeUiState.getDisplayData().getIsWatchConnected()) {
            return null;
        }
        return new RealtimeCountdownUi(sportRealtimeUiState.getStartCountdownToken(), "3", true, true);
    }

    public static final int c0() {
        return -16744193;
    }

    public static final WatchRealtimePresentation d0(Context context, SportRealtimeUiState sportRealtimeUiState, boolean z) {
        WatchSportDisplayData displayData = sportRealtimeUiState.getDisplayData();
        Triple<Boolean, String, String> tripleH = tyk.a.h(displayData.getSportMode(), displayData.getDistanceM(), displayData.getIsFatBurnMode());
        String distanceLabelOverride = sportRealtimeUiState.getDistanceLabelOverride();
        if (distanceLabelOverride == null) {
            distanceLabelOverride = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_distance_label, tripleH.getThird());
            Intrinsics.checkNotNullExpressionValue(distanceLabelOverride, "getString(...)");
        }
        int i = fwk.K() ? com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_calories_kj : com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_calories;
        int i2 = fwk.L() ? com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_speed_label_mph : com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_speed_label;
        int i3 = fwk.L() ? com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_ascent_label_ft : com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_ascent_label;
        String strO = O(displayData);
        Pair pair = TuplesKt.to(SportRealtimeMetric.DURATION, context.getString(com.heytap.sports.sportcast.R$string.sport_cast_moving_duration));
        SportRealtimeMetric sportRealtimeMetric = SportRealtimeMetric.DISTANCE;
        Pair pair2 = TuplesKt.to(sportRealtimeMetric, distanceLabelOverride);
        SportRealtimeMetric sportRealtimeMetric2 = SportRealtimeMetric.HEART_RATE;
        Pair pair3 = TuplesKt.to(sportRealtimeMetric2, S(context, displayData, false));
        Pair pair4 = TuplesKt.to(SportRealtimeMetric.PACE, context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_pace_label));
        Pair pair5 = TuplesKt.to(SportRealtimeMetric.SPEED, context.getString(i2));
        SportRealtimeMetric sportRealtimeMetric3 = SportRealtimeMetric.CALORIES;
        Map mapMapOf = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, TuplesKt.to(sportRealtimeMetric3, context.getString(i)), TuplesKt.to(SportRealtimeMetric.CADENCE, context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_cadence_label)), TuplesKt.to(SportRealtimeMetric.CUMULATIVE_ASCENT, context.getString(i3)), TuplesKt.to(SportRealtimeMetric.FAT_GRAMS, context.getString(displayData.getIsFatBurnMode() ? com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_fat_total_label : com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_fat_label)), TuplesKt.to(SportRealtimeMetric.CARBOHYDRATE_GRAMS, context.getString(displayData.getIsFatBurnMode() ? com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_sugar_total_label : com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_carbohydrate_label)), TuplesKt.to(SportRealtimeMetric.STEPS, context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_steps_label)), TuplesKt.to(SportRealtimeMetric.FLOORS, context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_floors_label)), TuplesKt.to(SportRealtimeMetric.TRIPS, context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_trips_label)));
        WatchRealtimeMetricDecoration watchRealtimeMetricDecoration = (Intrinsics.areEqual(displayData.getHeartRate(), "--") || displayData.getHeartRateZone() <= 0) ? new WatchRealtimeMetricDecoration(null, null, null, null, 15, null) : new WatchRealtimeMetricDecoration(Integer.valueOf(ColorKt.m2113toArgb8_81llA(HeartRateZoneHelper.a.p(displayData.getHeartRateZone()))), Y(displayData.getHeartRateZone()), null, null, 12, null);
        d0p.Presentation presentationB = d0p.a.b(displayData, z);
        WatchRealtimeMetricDecoration watchRealtimeMetricDecoration2 = presentationB != null ? new WatchRealtimeMetricDecoration(null, Integer.valueOf(presentationB.getIconResourceId()), context.getString(presentationB.getCaptionResId()), Integer.valueOf(presentationB.getCaptionColorArgb()), 1, null) : null;
        String strQ = Q(displayData);
        i8k i8kVar = i8k.a;
        String strA = i8kVar.a(context, displayData.getSportMode(), displayData.getDeviceSportName());
        Integer numValueOf = Integer.valueOf(i8kVar.e(displayData.getSportMode()));
        Map mapPlus = MapsKt.plus(mapMapOf, sportRealtimeUiState.h());
        Map mapPlus2 = MapsKt.plus(mapMapOf, MapsKt.mapOf(TuplesKt.to(sportRealtimeMetric2, S(context, displayData, true))));
        Pair pair6 = TuplesKt.to(sportRealtimeMetric, displayData.getIsWatchConnected() ? tripleH.getSecond() : "---");
        Pair pair7 = TuplesKt.to(sportRealtimeMetric2, displayData.getIsWatchConnected() ? displayData.getHeartRate() : "--");
        if (!displayData.getIsWatchConnected()) {
            strO = "---";
        }
        Map mapMapOf2 = MapsKt.mapOf(pair6, pair7, TuplesKt.to(sportRealtimeMetric3, strO));
        Map mapMapOf3 = MapsKt.mapOf(TuplesKt.to(sportRealtimeMetric2, watchRealtimeMetricDecoration));
        Map mapMapOf4 = watchRealtimeMetricDecoration2 != null ? MapsKt.mapOf(TuplesKt.to(sportRealtimeMetric2, watchRealtimeMetricDecoration2)) : null;
        if (mapMapOf4 == null) {
            mapMapOf4 = MapsKt.emptyMap();
        }
        return new WatchRealtimePresentation(strA, numValueOf, mapPlus, mapPlus2, mapMapOf2, mapMapOf3, mapMapOf4, R(context, displayData, strQ), strQ, Integer.valueOf(displayData.getGoalType() == SportGoalDisplayType.CALORIE ? -1022922 : -15548942), null, context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_realtime_watch_disconnected), 1024, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@NotNull final SportRealtimeUiState uiState, @Nullable RealtimeAction realtimeAction, int i, @Nullable Function1<? super Integer, Unit> function1, @Nullable Function0<Unit> function0, @NotNull final Function0<Unit> onPause, @NotNull final Function0<Unit> onResume, @NotNull final Function0<Unit> onStop, @NotNull final Function0<Unit> onSportWindow, @Nullable Function0<Unit> function02, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Function1<? super Integer, Unit> function12;
        int i7;
        final Function0<Unit> function03;
        int i8;
        final Function0<Unit> function04;
        final Function1<? super Integer, Unit> function13;
        final Function0<Unit> function05;
        Context context;
        WatchSportDisplayData displayData;
        boolean z;
        Object objRememberedValue;
        boolean zBooleanValue;
        Object objRememberedValue2;
        Composer.Companion companion;
        final MutableState mutableState;
        RealtimeSportUiState realtimeSportUiState;
        ComposableLambda composableLambda;
        boolean z2;
        ComposableLambda composableLambda2;
        boolean z3;
        Object objRememberedValue3;
        boolean z4;
        Object objRememberedValue4;
        Composer composer2;
        final Function1<? super Integer, Unit> function14;
        final RealtimeAction realtimeAction2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onPause, "onPause");
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        Intrinsics.checkNotNullParameter(onStop, "onStop");
        Intrinsics.checkNotNullParameter(onSportWindow, "onSportWindow");
        Composer composerStartRestartGroup = composer.startRestartGroup(878911252);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(uiState) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(realtimeAction == null ? -1 : realtimeAction.ordinal()) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 != 0) {
            i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i5 = i;
                i4 |= composerStartRestartGroup.changed(i5) ? 256 : 128;
            }
            i6 = i3 & 8;
            if (i6 == 0) {
                i4 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    function12 = function1;
                    i4 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
                }
                i7 = i3 & 16;
                if (i7 == 0) {
                    if ((i2 & 24576) == 0) {
                        function03 = function0;
                        i4 |= composerStartRestartGroup.changedInstance(function03) ? 16384 : 8192;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(onPause) ? 131072 : 65536;
                    }
                    if ((i2 & 1572864) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(onResume) ? 1048576 : 524288;
                    }
                    if ((i2 & 12582912) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(onStop) ? 8388608 : 4194304;
                    }
                    if ((i2 & 100663296) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(onSportWindow) ? 67108864 : 33554432;
                    }
                    i8 = i3 & 512;
                    if (i8 == 0) {
                        i4 |= 805306368;
                        function04 = function02;
                    } else {
                        function04 = function02;
                        if ((i2 & 805306368) == 0) {
                            i4 |= composerStartRestartGroup.changedInstance(function04) ? 536870912 : 268435456;
                        }
                    }
                    if ((i4 & 306783379) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                        RealtimeAction realtimeAction3 = i9 == 0 ? null : realtimeAction;
                        if (i10 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.yik
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return pjk.s(((Integer) obj).intValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            function12 = (Function1) objRememberedValue5;
                        }
                        function13 = function12;
                        if (i7 != 0) {
                            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.gjk
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return pjk.z();
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            function03 = (Function0) objRememberedValue6;
                        }
                        if (i8 == 0) {
                            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.hjk
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return pjk.A();
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            function05 = (Function0) objRememberedValue7;
                        } else {
                            function05 = function04;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(878911252, i4, -1, "com.heytap.sports.cast.realtime.SportRealTimeScreen (SportRealTimeScreen.kt:65)");
                        }
                        context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                        displayData = uiState.getDisplayData();
                        boolean zB = tjk.b(uiState.getTheme(), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0));
                        RealtimeCountdownUi realtimeCountdownUiB0 = b0(uiState);
                        z = (i4 & 896) != 256;
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = Boolean.valueOf(twc.a(context));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue2 != companion.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        RealtimeSportUiState realtimeSportUiStateC = p3p.a.c(displayData, d0(context, uiState, zB), Z(uiState.getLayoutProfile()), !uiState.getInitialLocked() ? RealtimePanelState.LOCKED : uiState.getInitialControlPanelExpanded() ? RealtimePanelState.EXPANDED : RealtimePanelState.COLLAPSED, realtimeAction3, uiState.getFixedLockProgress(), realtimeCountdownUiB0, new RealtimeGpsUi(r0p.a(displayData.getGpsSatelliteCount()), "GPS"), a0(uiState.getTheme()), uiState.getMetricLayoutOverride(), uiState.getMetricPolicySportMode());
                        if (tyk.a.u(displayData.getSportMode())) {
                            realtimeSportUiState = realtimeSportUiStateC;
                            composerStartRestartGroup.startReplaceGroup(1526534162);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1526271716);
                            realtimeSportUiState = realtimeSportUiStateC;
                            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(245341167, true, new Function3() { // from class: com.oplus.aiunit.vision.ijk
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return pjk.t(uiState, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda;
                        }
                        if (X(zBooleanValue, B(mutableState), displayData.getIsWatchConnected())) {
                            z2 = true;
                            composerStartRestartGroup.startReplaceGroup(1527388274);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda2 = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1527100842);
                            z2 = true;
                            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1798428528, true, new Function3() { // from class: com.oplus.aiunit.vision.jjk
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return pjk.u(function03, mutableState, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda2 = composableLambdaRememberComposableLambda2;
                        }
                        z3 = (i4 & 7168) != 2048 ? z2 : false;
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!z3 || objRememberedValue3 == companion.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.kjk
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return pjk.w(function13, ((Long) obj).longValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        Function1 function15 = (Function1) objRememberedValue3;
                        boolean z5 = ((458752 & i4) != 131072 ? z2 : false) | ((3670016 & i4) != 1048576 ? z2 : false) | ((234881024 & i4) != 67108864 ? z2 : false) | ((1879048192 & i4) != 536870912 ? z2 : false);
                        if ((i4 & 29360128) != 8388608) {
                            z2 = false;
                        }
                        z4 = z5 | z2;
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!z4 || objRememberedValue4 == companion.getEmpty()) {
                            Function1 function16 = new Function1() { // from class: com.oplus.aiunit.vision.ljk
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return pjk.x(onPause, onResume, onSportWindow, function05, onStop, (RealtimeAction) obj);
                                }
                            };
                            function04 = function05;
                            composerStartRestartGroup.updateRememberedValue(function16);
                            objRememberedValue4 = function16;
                        } else {
                            function04 = function05;
                        }
                        composer2 = composerStartRestartGroup;
                        RealtimeSportScreenKt.i1(realtimeSportUiState, composableLambda, composableLambda2, function15, (Function1) objRememberedValue4, composer2, RealtimeSportUiState.n, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function13;
                        realtimeAction2 = realtimeAction3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        realtimeAction2 = realtimeAction;
                        function14 = function12;
                        composer2 = composerStartRestartGroup;
                    }
                    final Function0<Unit> function06 = function03;
                    final int i11 = i5;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mjk
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return pjk.y(uiState, realtimeAction2, i11, function14, function06, onPause, onResume, onStop, onSportWindow, function04, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i4 |= 24576;
                function03 = function0;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if ((i2 & 100663296) == 0) {
                }
                i8 = i3 & 512;
                if (i8 == 0) {
                }
                if ((i4 & 306783379) == 306783378) {
                    if (i9 == 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    function13 = function12;
                    if (i7 != 0) {
                    }
                    if (i8 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                    displayData = uiState.getDisplayData();
                    boolean zB2 = tjk.b(uiState.getTheme(), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0));
                    RealtimeCountdownUi realtimeCountdownUiB02 = b0(uiState);
                    if ((i4 & 896) != 256) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = Boolean.valueOf(twc.a(context));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue2 != companion.getEmpty()) {
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        RealtimeSportUiState realtimeSportUiStateC2 = p3p.a.c(displayData, d0(context, uiState, zB2), Z(uiState.getLayoutProfile()), !uiState.getInitialLocked() ? RealtimePanelState.LOCKED : uiState.getInitialControlPanelExpanded() ? RealtimePanelState.EXPANDED : RealtimePanelState.COLLAPSED, realtimeAction3, uiState.getFixedLockProgress(), realtimeCountdownUiB02, new RealtimeGpsUi(r0p.a(displayData.getGpsSatelliteCount()), "GPS"), a0(uiState.getTheme()), uiState.getMetricLayoutOverride(), uiState.getMetricPolicySportMode());
                        if (tyk.a.u(displayData.getSportMode())) {
                        }
                        if (X(zBooleanValue, B(mutableState), displayData.getIsWatchConnected())) {
                        }
                        if ((i4 & 7168) != 2048) {
                        }
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.kjk
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return pjk.w(function13, ((Long) obj).longValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            Function1 function152 = (Function1) objRememberedValue3;
                            boolean z52 = ((458752 & i4) != 131072 ? z2 : false) | ((3670016 & i4) != 1048576 ? z2 : false) | ((234881024 & i4) != 67108864 ? z2 : false) | ((1879048192 & i4) != 536870912 ? z2 : false);
                            if ((i4 & 29360128) != 8388608) {
                            }
                            z4 = z52 | z2;
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (z4) {
                                Function1 function162 = new Function1() { // from class: com.oplus.aiunit.vision.ljk
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return pjk.x(onPause, onResume, onSportWindow, function05, onStop, (RealtimeAction) obj);
                                    }
                                };
                                function04 = function05;
                                composerStartRestartGroup.updateRememberedValue(function162);
                                objRememberedValue4 = function162;
                                composer2 = composerStartRestartGroup;
                                RealtimeSportScreenKt.i1(realtimeSportUiState, composableLambda, composableLambda2, function152, (Function1) objRememberedValue4, composer2, RealtimeSportUiState.n, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                function14 = function13;
                                realtimeAction2 = realtimeAction3;
                            }
                        }
                    }
                }
                final Function0 function062 = function03;
                final int i112 = i5;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            function12 = function1;
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            function03 = function0;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            i8 = i3 & 512;
            if (i8 == 0) {
            }
            if ((i4 & 306783379) == 306783378) {
            }
            final Function0 function0622 = function03;
            final int i1122 = i5;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i5 = i;
        i6 = i3 & 8;
        if (i6 == 0) {
        }
        function12 = function1;
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        function03 = function0;
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        i8 = i3 & 512;
        if (i8 == 0) {
        }
        if ((i4 & 306783379) == 306783378) {
        }
        final Function0 function06222 = function03;
        final int i11222 = i5;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit s(int i) {
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit t(SportRealtimeUiState sportRealtimeUiState, Modifier modifier, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if ((i & 6) == 0) {
            i |= composer.changed(modifier) ? 4 : 2;
        }
        if ((i & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(245341167, i, -1, "com.heytap.sports.cast.realtime.SportRealTimeScreen.<anonymous> (SportRealTimeScreen.kt:96)");
            }
            SportTrackMapViewKt.i(sportRealtimeUiState.n(), sportRealtimeUiState.getTrackCameraFitToken(), modifier, composer, (i << 6) & 896, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit u(Function0 function0, final MutableState mutableState, Modifier modifier, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if ((i & 6) == 0) {
            i |= composer.changed(modifier) ? 4 : 2;
        }
        if ((i & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1798428528, i, -1, "com.heytap.sports.cast.realtime.SportRealTimeScreen.<anonymous> (SportRealTimeScreen.kt:116)");
            }
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.njk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return pjk.v(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            D(modifier, function0, (Function0) objRememberedValue, composer, (i & 14) | RendererCapabilities.DECODER_SUPPORT_MASK);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit v(MutableState mutableState) {
        C(mutableState, true);
        return Unit.INSTANCE;
    }

    public static final Unit w(Function1 function1, long j) {
        function1.invoke(Integer.valueOf((int) j));
        return Unit.INSTANCE;
    }

    public static final Unit x(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, RealtimeAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        WatchRealtimeHostCommand watchRealtimeHostCommandA = n1p.a.a(action);
        int i = watchRealtimeHostCommandA == null ? -1 : a.$EnumSwitchMapping$0[watchRealtimeHostCommandA.ordinal()];
        if (i != -1) {
            if (i == 1) {
                function0.invoke();
            } else if (i == 2) {
                function02.invoke();
            } else if (i == 3) {
                function03.invoke();
            } else if (i == 4) {
                function04.invoke();
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                function05.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit y(SportRealtimeUiState sportRealtimeUiState, RealtimeAction realtimeAction, int i, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, int i2, int i3, Composer composer, int i4) {
        r(sportRealtimeUiState, realtimeAction, i, function1, function0, function02, function03, function04, function05, function06, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final Unit z() {
        return Unit.INSTANCE;
    }
}
