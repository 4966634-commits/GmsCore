package com.heytap.sports.cast.floatwindow;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.cast.floatwindow.FloatWindowFullscreenLaunchPolicy;
import com.heytap.sports.cast.floatwindow.a;
import com.oplus.aiunit.vision.DragClampContext;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.a0p;
import com.oplus.aiunit.vision.a18;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qz7;
import com.oplus.aiunit.vision.t08;
import com.oplus.aiunit.vision.u84;
import com.oplus.aiunit.vision.w08;
import com.oplus.aiunit.vision.x08;
import com.oplus.aiunit.vision.x8k;
import com.oplus.aiunit.vision.xik;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0010J1\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\nJ\u001b\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0017H\u0007¢\u0006\u0004\b(\u0010'J\u001f\u0010*\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010)\u001a\u00020\u001d¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0017¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00069²\u0006\f\u00103\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u00020\u001d8\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u0002078\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/u;", "", "Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", CmcdData.STREAMING_FORMAT_HLS, "<init>", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)V", "Landroid/view/WindowManager$LayoutParams;", "lp", "", "q", "(Landroid/view/WindowManager$LayoutParams;)V", "Landroid/content/Context;", "context", "P", "(Landroid/content/Context;)V", ExifInterface.LONGITUDE_WEST, "()V", "", "reason", "U", "(Ljava/lang/String;)V", "u", "w", "", "targetDp", "traceId", "layoutY", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(ILjava/lang/String;ILjava/lang/Integer;)V", "", "forceReattach", "r", "(Landroid/view/WindowManager$LayoutParams;ILjava/lang/String;Z)V", "t", "Lkotlin/Pair;", "v", "()Lkotlin/Pair;", "displayId", "R", "(I)V", "Z", "applyLayout", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/String;Z)V", UserInfo.SEX_OTHER, "()Z", CmcdData.STREAMING_FORMAT_SS, "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "Lcom/oplus/aiunit/vision/o3p;", "data", "isExpanded", "castState", "windowHeightDp", "", "contentOpacity", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowWindowController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowWindowController.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowWindowController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,696:1\n1#2:697\n81#3:698\n81#3:699\n81#3:700\n81#3:701\n81#3:702\n1225#4,6:703\n1225#4,6:709\n1225#4,6:715\n1225#4,6:721\n1225#4,6:727\n1225#4,6:733\n1225#4,6:739\n1225#4,6:745\n1225#4,6:751\n1225#4,6:757\n*S KotlinDebug\n*F\n+ 1 FloatWindowWindowController.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowWindowController\n*L\n242#1:698\n243#1:699\n244#1:700\n245#1:701\n246#1:702\n263#1:703,6\n264#1:709,6\n269#1:715,6\n275#1:721,6\n280#1:727,6\n281#1:733,6\n294#1:739,6\n316#1:745,6\n339#1:751,6\n352#1:757,6\n*E\n"})
/* loaded from: classes7.dex */
public final class u {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SportFloatWindowHelper h;

    public u(@NotNull SportFloatWindowHelper h) {
        Intrinsics.checkNotNullParameter(h, "h");
        this.h = h;
    }

    public static final int A(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final float B(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final Unit C(SportFloatWindowHelper sportFloatWindowHelper, float f) {
        sportFloatWindowHelper.p2(f);
        return Unit.INSTANCE;
    }

    public static final Unit D(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.f1();
        return Unit.INSTANCE;
    }

    public static final Unit E(SportFloatWindowHelper sportFloatWindowHelper, MutableState mutableState, float f, float f2) {
        if (z(mutableState) != 2 && !sportFloatWindowHelper.X0()) {
            sportFloatWindowHelper.R0(f, f2);
        }
        return Unit.INSTANCE;
    }

    public static final Unit F(SportFloatWindowHelper sportFloatWindowHelper, MutableState mutableState) {
        if (z(mutableState) != 2 && !sportFloatWindowHelper.X0()) {
            sportFloatWindowHelper.e1();
        }
        return Unit.INSTANCE;
    }

    public static final Unit G(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.d1();
        return Unit.INSTANCE;
    }

    public static final Unit H(SportFloatWindowHelper sportFloatWindowHelper, MutableState mutableState) {
        w08 w08Var = w08.a;
        FloatWindowMode floatWindowModeF = w08Var.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue());
        qz7.a.a("tap data panel mode=" + floatWindowModeF + " expanded=" + y(mutableState));
        if (w08Var.c(floatWindowModeF)) {
            t08.l(sportFloatWindowHelper, "tap data panel -> expand");
            sportFloatWindowHelper.L1(true);
        } else {
            t08.l(sportFloatWindowHelper, "tap data panel blocked: mode=" + floatWindowModeF);
        }
        return Unit.INSTANCE;
    }

    public static final Unit I(SportFloatWindowHelper sportFloatWindowHelper, ComposeView composeView) {
        FloatWindowMode floatWindowModeF = w08.a.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue());
        qz7.a.a("tap shrink mode=" + floatWindowModeF + " -> fluid cloud");
        t08.l(sportFloatWindowHelper, "tap collapse button -> switch notification immediate");
        if (floatWindowModeF == FloatWindowMode.VIDEO_FG) {
            composeView.getContext().sendBroadcast(new Intent("com.heytap.health.sport.action.COURSE_PROJECTION_MOVE_TO_BACKGROUND").setPackage(composeView.getContext().getPackageName()));
        }
        composeView.getContext().sendBroadcast(new Intent("com.heytap.sports.ACTION_SWITCH_TO_NOTIFICATION").setPackage(composeView.getContext().getPackageName()));
        pqc.a().a("pageid", "cast.SportFloatWindowHelper").a("moduleid", 2).b();
        return Unit.INSTANCE;
    }

    public static final Unit J(SportFloatWindowHelper sportFloatWindowHelper, u uVar, ComposeView composeView) throws PendingIntent.CanceledException {
        if (w08.a.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue()) == FloatWindowMode.VIDEO_FG) {
            qz7.a.a("tap fullscreen ignored: VIDEO_FG disabled");
        } else {
            t08.l(sportFloatWindowHelper, "tap fullscreen button -> switch realtime immediate");
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            uVar.P(context);
            composeView.getContext().sendBroadcast(new Intent("com.heytap.sports.ACTION_SWITCH_TO_REALTIME").setPackage(composeView.getContext().getPackageName()).putExtra("extra_source", "float_window"));
            pqc.a().a("pageid", "cast.SportFloatWindowHelper").a("moduleid", 3).b();
        }
        return Unit.INSTANCE;
    }

    public static final Unit K(SportFloatWindowHelper sportFloatWindowHelper, ComposeView composeView) {
        t08.l(sportFloatWindowHelper, "tap pause/resume button, localIsPaused=" + sportFloatWindowHelper.g0().getValue().getIsPaused());
        f2b.o("SportFloatWindowHelper", "[V1] float pause/resume click, localIsPaused=" + sportFloatWindowHelper.g0().getValue().getIsPaused());
        composeView.getContext().sendBroadcast(new Intent("com.heytap.sports.ACTION_PAUSE_RESUME").setPackage(composeView.getContext().getPackageName()));
        sportFloatWindowHelper.L1(false);
        pqc.a().a("pageid", "cast.SportFloatWindowHelper").a("moduleid", 1).b();
        return Unit.INSTANCE;
    }

    public static final Unit L(SportFloatWindowHelper sportFloatWindowHelper) {
        t08.l(sportFloatWindowHelper, "tap overlay -> collapse (expanded=" + sportFloatWindowHelper.W0().getValue() + ", courseFg=" + sportFloatWindowHelper.T0().getValue() + ")");
        sportFloatWindowHelper.L1(false);
        return Unit.INSTANCE;
    }

    public static final WatchSportDisplayData M(MutableState<WatchSportDisplayData> mutableState) {
        return mutableState.getValue();
    }

    public static final boolean N(SportFloatWindowHelper sportFloatWindowHelper, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4 || !sportFloatWindowHelper.W0().getValue().booleanValue()) {
            return false;
        }
        t08.l(sportFloatWindowHelper, "tap outside -> collapse");
        sportFloatWindowHelper.L1(false);
        return true;
    }

    public static final Unit Q(Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.putExtra("extra_source", "float_window");
        return Unit.INSTANCE;
    }

    public static final Unit S(SportFloatWindowHelper sportFloatWindowHelper, int i) {
        boolean zZ0 = sportFloatWindowHelper.Z0();
        if (zZ0) {
            sportFloatWindowHelper.S();
        }
        sportFloatWindowHelper.o2(i);
        if (zZ0) {
            sportFloatWindowHelper.j2();
        }
        return Unit.INSTANCE;
    }

    public static final void X(SportFloatWindowHelper sportFloatWindowHelper) {
        t.d(sportFloatWindowHelper, "show_attached_post", null, 2, null);
    }

    public static final Unit Y(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.s1("timeout");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0256  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit x(final SportFloatWindowHelper sportFloatWindowHelper, final ComposeView composeView, final u uVar, Composer composer, int i) {
        Function1 function1;
        boolean zChanged;
        Object objRememberedValue;
        boolean zChangedInstance;
        Object objRememberedValue2;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        boolean zChangedInstance3;
        Object objRememberedValue4;
        boolean zChangedInstance4;
        Object objRememberedValue5;
        boolean zChangedInstance5;
        Object objRememberedValue6;
        boolean zChangedInstance6;
        Object objRememberedValue7;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1760872070, i, -1, "com.heytap.sports.cast.floatwindow.FloatWindowWindowController.initView.<anonymous>.<anonymous>.<anonymous> (FloatWindowWindowController.kt:241)");
            }
            MutableState<WatchSportDisplayData> mutableStateG0 = sportFloatWindowHelper.g0();
            final MutableState<Boolean> mutableStateW0 = sportFloatWindowHelper.W0();
            final MutableState<Integer> mutableStateW = sportFloatWindowHelper.W();
            MutableState<Integer> mutableStateL0 = sportFloatWindowHelper.L0();
            float fB = x08.a.b(B(sportFloatWindowHelper.Y()));
            WatchSportDisplayData watchSportDisplayDataM = M(mutableStateG0);
            boolean zY = y(mutableStateW0);
            boolean zBooleanValue = sportFloatWindowHelper.V0().getValue().booleanValue();
            int iIntValue = sportFloatWindowHelper.e0().getValue().intValue();
            int iA = A(mutableStateL0);
            boolean zBooleanValue2 = sportFloatWindowHelper.k0().getValue().booleanValue();
            Float value = sportFloatWindowHelper.t0().getValue();
            int iIntValue2 = sportFloatWindowHelper.s0().getValue().intValue();
            sportFloatWindowHelper.i0().getValue();
            float fM = sportFloatWindowHelper.M();
            boolean z = w08.a.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue()) != FloatWindowMode.VIDEO_FG;
            boolean zChangedInstance7 = composer.changedInstance(sportFloatWindowHelper);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.y18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.heytap.sports.cast.floatwindow.u.C(sportFloatWindowHelper, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            Function1 function12 = (Function1) objRememberedValue8;
            boolean zChangedInstance8 = composer.changedInstance(sportFloatWindowHelper);
            Object objRememberedValue9 = composer.rememberedValue();
            if (zChangedInstance8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.oplus.aiunit.vision.z18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.cast.floatwindow.u.D(sportFloatWindowHelper);
                    }
                };
                composer.updateRememberedValue(objRememberedValue9);
            }
            Function0 function0 = (Function0) objRememberedValue9;
            boolean zChanged2 = composer.changed(mutableStateW) | composer.changedInstance(sportFloatWindowHelper);
            Object objRememberedValue10 = composer.rememberedValue();
            if (zChanged2) {
                function1 = function12;
            } else {
                function1 = function12;
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                }
                Function2 function2 = (Function2) objRememberedValue10;
                zChanged = composer.changed(mutableStateW) | composer.changedInstance(sportFloatWindowHelper);
                objRememberedValue = composer.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.l18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.F(sportFloatWindowHelper, mutableStateW);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function02 = (Function0) objRememberedValue;
                zChangedInstance = composer.changedInstance(sportFloatWindowHelper);
                objRememberedValue2 = composer.rememberedValue();
                if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.m18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.G(sportFloatWindowHelper);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function0 function03 = (Function0) objRememberedValue2;
                zChangedInstance2 = composer.changedInstance(sportFloatWindowHelper) | composer.changed(mutableStateW0);
                objRememberedValue3 = composer.rememberedValue();
                if (!zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.n18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.H(sportFloatWindowHelper, mutableStateW0);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function0 function04 = (Function0) objRememberedValue3;
                zChangedInstance3 = composer.changedInstance(sportFloatWindowHelper) | composer.changedInstance(composeView);
                objRememberedValue4 = composer.rememberedValue();
                if (!zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.o18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.I(sportFloatWindowHelper, composeView);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function0 function05 = (Function0) objRememberedValue4;
                zChangedInstance4 = composer.changedInstance(sportFloatWindowHelper) | composer.changedInstance(uVar) | composer.changedInstance(composeView);
                objRememberedValue5 = composer.rememberedValue();
                if (!zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.p18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.J(sportFloatWindowHelper, uVar, composeView);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                Function0 function06 = (Function0) objRememberedValue5;
                zChangedInstance5 = composer.changedInstance(sportFloatWindowHelper) | composer.changedInstance(composeView);
                objRememberedValue6 = composer.rememberedValue();
                if (!zChangedInstance5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.q18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.K(sportFloatWindowHelper, composeView);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                Function0 function07 = (Function0) objRememberedValue6;
                zChangedInstance6 = composer.changedInstance(sportFloatWindowHelper);
                objRememberedValue7 = composer.rememberedValue();
                if (!zChangedInstance6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.r18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.L(sportFloatWindowHelper);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                FloatWindowContentKt.m(watchSportDisplayDataM, zY, zBooleanValue, iIntValue, iA, zBooleanValue2, value, iIntValue2, fM, fB, function1, function0, function2, function02, function03, function04, function05, function06, function07, (Function0) objRememberedValue7, z, composer, 0, 0, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            objRememberedValue10 = new Function2() { // from class: com.oplus.aiunit.vision.k18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.cast.floatwindow.u.E(sportFloatWindowHelper, mutableStateW, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue10);
            Function2 function22 = (Function2) objRememberedValue10;
            zChanged = composer.changed(mutableStateW) | composer.changedInstance(sportFloatWindowHelper);
            objRememberedValue = composer.rememberedValue();
            if (!zChanged) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.l18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.cast.floatwindow.u.F(sportFloatWindowHelper, mutableStateW);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
                Function0 function022 = (Function0) objRememberedValue;
                zChangedInstance = composer.changedInstance(sportFloatWindowHelper);
                objRememberedValue2 = composer.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.m18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.G(sportFloatWindowHelper);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                    Function0 function032 = (Function0) objRememberedValue2;
                    zChangedInstance2 = composer.changedInstance(sportFloatWindowHelper) | composer.changed(mutableStateW0);
                    objRememberedValue3 = composer.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.n18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.heytap.sports.cast.floatwindow.u.H(sportFloatWindowHelper, mutableStateW0);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                        Function0 function042 = (Function0) objRememberedValue3;
                        zChangedInstance3 = composer.changedInstance(sportFloatWindowHelper) | composer.changedInstance(composeView);
                        objRememberedValue4 = composer.rememberedValue();
                        if (!zChangedInstance3) {
                            objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.o18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return com.heytap.sports.cast.floatwindow.u.I(sportFloatWindowHelper, composeView);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue4);
                            Function0 function052 = (Function0) objRememberedValue4;
                            zChangedInstance4 = composer.changedInstance(sportFloatWindowHelper) | composer.changedInstance(uVar) | composer.changedInstance(composeView);
                            objRememberedValue5 = composer.rememberedValue();
                            if (!zChangedInstance4) {
                                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.p18
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return com.heytap.sports.cast.floatwindow.u.J(sportFloatWindowHelper, uVar, composeView);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue5);
                                Function0 function062 = (Function0) objRememberedValue5;
                                zChangedInstance5 = composer.changedInstance(sportFloatWindowHelper) | composer.changedInstance(composeView);
                                objRememberedValue6 = composer.rememberedValue();
                                if (!zChangedInstance5) {
                                    objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.q18
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return com.heytap.sports.cast.floatwindow.u.K(sportFloatWindowHelper, composeView);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue6);
                                    Function0 function072 = (Function0) objRememberedValue6;
                                    zChangedInstance6 = composer.changedInstance(sportFloatWindowHelper);
                                    objRememberedValue7 = composer.rememberedValue();
                                    if (!zChangedInstance6) {
                                        objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.r18
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return com.heytap.sports.cast.floatwindow.u.L(sportFloatWindowHelper);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue7);
                                        FloatWindowContentKt.m(watchSportDisplayDataM, zY, zBooleanValue, iIntValue, iA, zBooleanValue2, value, iIntValue2, fM, fB, function1, function0, function22, function022, function032, function042, function052, function062, function072, (Function0) objRememberedValue7, z, composer, 0, 0, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean y(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final int z(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public final boolean O() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        return u84.a.a(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.g0().getValue());
    }

    public final void P(Context context) throws PendingIntent.CanceledException {
        if (FloatWindowFullscreenLaunchPolicy.a.a(this.h.getCourseReturnPendingIntent() != null).getTarget() == FloatWindowFullscreenLaunchPolicy.Target.COURSE_PAGE) {
            PendingIntent courseReturnPendingIntent = this.h.getCourseReturnPendingIntent();
            if (courseReturnPendingIntent == null) {
                return;
            }
            try {
                courseReturnPendingIntent.send();
                f2b.o("SportFloatWindowHelper", "float fullscreen: course PendingIntent.send ok");
                return;
            } catch (PendingIntent.CanceledException unused) {
                f2b.g("SportFloatWindowHelper", "float fullscreen: course PendingIntent canceled");
                return;
            }
        }
        try {
            xik.d(context, "float_window", 0, 4, null).send();
            f2b.o("SportFloatWindowHelper", "float fullscreen: PendingIntent.send ok");
        } catch (PendingIntent.CanceledException unused2) {
            f2b.g("SportFloatWindowHelper", "float fullscreen: PendingIntent canceled, fallback startActivity");
            try {
                context.startActivity(xik.b(context, new Function1() { // from class: com.oplus.aiunit.vision.s18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.heytap.sports.cast.floatwindow.u.Q((Intent) obj);
                    }
                }));
            } catch (Exception e) {
                f2b.g("SportFloatWindowHelper", "float fullscreen: startActivity failed: " + e.getMessage());
            }
        }
    }

    public final void R(final int displayId) {
        final SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (displayId == sportFloatWindowHelper.getCurrentDisplayId()) {
            return;
        }
        sportFloatWindowHelper.getMainScope().c(new Function0() { // from class: com.oplus.aiunit.vision.v18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.floatwindow.u.S(sportFloatWindowHelper, displayId);
            }
        });
    }

    public final void T(@NotNull String reason, boolean applyLayout) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (sportFloatWindowHelper.X0()) {
            t08.l(sportFloatWindowHelper, "refreshWindowHeight skipped: motion running, reason=" + reason);
            return;
        }
        int iL = sportFloatWindowHelper.L();
        int iIntValue = sportFloatWindowHelper.e0().getValue().intValue();
        sportFloatWindowHelper.e0().setValue(Integer.valueOf(iL));
        w08 w08Var = w08.a;
        FloatWindowMode floatWindowModeF = w08Var.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue());
        int iJ = w08Var.j(floatWindowModeF, iL, sportFloatWindowHelper.W0().getValue().booleanValue());
        int iIntValue2 = sportFloatWindowHelper.L0().getValue().intValue();
        if (iIntValue == iL && iIntValue2 == iJ) {
            return;
        }
        f2b.o("SportFloatWindowHelper", "refreshWindowHeight: reason=" + reason + ", dataPanel=" + iIntValue + "->" + iL + ", window=" + iIntValue2 + "->" + iJ + ", mode=" + floatWindowModeF + ", expanded=" + sportFloatWindowHelper.W0().getValue() + ", fatBurn=" + sportFloatWindowHelper.U0());
        if (!applyLayout || !sportFloatWindowHelper.Z0() || sportFloatWindowHelper.getLayoutParams() == null) {
            sportFloatWindowHelper.L0().setValue(Integer.valueOf(iJ));
            return;
        }
        SportFloatWindowHelper.f2(sportFloatWindowHelper, iJ, "refresh_height_" + reason, sportFloatWindowHelper.c1(), null, 8, null);
        sportFloatWindowHelper.I();
    }

    public final void U(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (sportFloatWindowHelper.getCourseEntryRevealController().e()) {
            if (sportFloatWindowHelper.Z0() && sportFloatWindowHelper.getDesiredVisible()) {
                ComposeView composeView = sportFloatWindowHelper.getComposeView();
                if (composeView != null) {
                    composeView.setAlpha(1.0f);
                }
                f2b.o("SportFloatWindowHelper", "courseEntryReveal: reason=" + reason);
                return;
            }
            f2b.o("SportFloatWindowHelper", "courseEntryReveal skipped: showing=" + sportFloatWindowHelper.Z0() + ", desired=" + sportFloatWindowHelper.getDesiredVisible() + ", reason=" + reason);
        }
    }

    public final void V(int targetDp, @NotNull String reason, int traceId, @Nullable Integer layoutY) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        sportFloatWindowHelper.L0().setValue(Integer.valueOf(targetDp));
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (targetDp * sportFloatWindowHelper.M() * sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density), 1);
        boolean z = w08.a.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue()) == FloatWindowMode.VIDEO_FG;
        boolean z2 = layoutParams.height != iCoerceAtLeast;
        boolean z3 = (layoutY == null || layoutParams.y == layoutY.intValue()) ? false : true;
        if (!z2 && !z3) {
            if (z) {
                k.a(sportFloatWindowHelper, "setWindowHeightImmediate[" + traceId + "] skipSame", "targetDp=" + targetDp + " layoutY=" + layoutY + " reason=" + reason);
                return;
            }
            return;
        }
        int i = layoutParams.height;
        int i2 = layoutParams.y;
        int iP = n.p(sportFloatWindowHelper, null, 1, null);
        if (z2) {
            layoutParams.height = iCoerceAtLeast;
        }
        if (layoutY != null) {
            layoutParams.y = layoutY.intValue();
        }
        t08.l(sportFloatWindowHelper, "setWindowHeightImmediate[" + traceId + "] heightDp=" + targetDp + ", heightPx=" + iCoerceAtLeast + "(old=" + i + "), layoutY=" + i2 + "->" + layoutParams.y + ", reason=" + reason);
        sportFloatWindowHelper.v(layoutParams, traceId, reason, false);
        sportFloatWindowHelper.u1(Integer.valueOf(layoutParams.y - n.T(sportFloatWindowHelper)));
        if (z) {
            k.a(sportFloatWindowHelper, "setWindowHeightImmediate[" + traceId + "] after", "targetDp=" + targetDp + " oldH=" + i + " newH=" + iCoerceAtLeast + " oldY=" + i2 + " newY=" + layoutParams.y + " dataTopBefore=" + iP + " reason=" + reason);
        }
    }

    public final void W() {
        final SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (sportFloatWindowHelper.Z0()) {
            return;
        }
        try {
            sportFloatWindowHelper.S0();
            ComposeView composeView = sportFloatWindowHelper.getComposeView();
            if (composeView != null) {
                boolean zA = h.INSTANCE.a(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue());
                if (zA) {
                    composeView.setAlpha(0.0f);
                } else {
                    composeView.setAlpha(1.0f);
                    sportFloatWindowHelper.getCourseEntryRevealController().d();
                }
                sportFloatWindowHelper.getWindowManager().addView(composeView, sportFloatWindowHelper.getLayoutParams());
                sportFloatWindowHelper.b2(true);
                f2b.o("SportFloatWindowHelper", "show via WindowManager on displayId=" + sportFloatWindowHelper.getCurrentDisplayId() + ", deferReveal=" + zA);
                WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
                Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.x) : null;
                WindowManager.LayoutParams layoutParams2 = sportFloatWindowHelper.getLayoutParams();
                Integer numValueOf2 = layoutParams2 != null ? Integer.valueOf(layoutParams2.y) : null;
                t.c(sportFloatWindowHelper, "show_addView", "lp=(" + numValueOf + Consistents.CONTACT_DOS + numValueOf2 + "), deferReveal=" + zA + ", displayId=" + sportFloatWindowHelper.getCurrentDisplayId());
                composeView.post(new Runnable() { // from class: com.oplus.aiunit.vision.t18
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.heytap.sports.cast.floatwindow.u.X(sportFloatWindowHelper);
                    }
                });
                if (zA) {
                    sportFloatWindowHelper.getCourseEntryRevealController().b(new Function0() { // from class: com.oplus.aiunit.vision.u18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.u.Y(sportFloatWindowHelper);
                        }
                    });
                    a.VideoBoundsPx courseVideoDragBoundsPx = sportFloatWindowHelper.getCourseVideoDragBoundsPx();
                    DragClampContext dragClampContextE = n.e(sportFloatWindowHelper);
                    if (courseVideoDragBoundsPx == null || dragClampContextE == null || !n.b(sportFloatWindowHelper, courseVideoDragBoundsPx, dragClampContextE.getScreenW(), dragClampContextE.getScreenH()) || courseVideoDragBoundsPx == null) {
                        f2b.o("SportFloatWindowHelper", "courseEntryReveal: awaiting bounds or 400ms timeout");
                    } else {
                        sportFloatWindowHelper.T(courseVideoDragBoundsPx, "show_with_existing_plausible_bounds");
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e) {
            f2b.h("SportFloatWindowHelper", "show failed on displayId=" + sportFloatWindowHelper.getCurrentDisplayId() + ": " + e.getMessage(), e);
            x8k.a.a("float_addView_fail", "displayId=" + sportFloatWindowHelper.getCurrentDisplayId() + " err=" + e.getMessage(), e);
            sportFloatWindowHelper.getCourseEntryRevealController().d();
            ComposeView composeView2 = sportFloatWindowHelper.getComposeView();
            if (composeView2 != null) {
                composeView2.disposeComposition();
            }
            FloatingWindowLifecycleOwner lifecycleOwner = sportFloatWindowHelper.getLifecycleOwner();
            if (lifecycleOwner != null) {
                lifecycleOwner.b();
            }
            sportFloatWindowHelper.v1(null);
            sportFloatWindowHelper.S1(null);
            sportFloatWindowHelper.R1(null);
            sportFloatWindowHelper.b2(false);
            Unit unit2 = Unit.INSTANCE;
        }
    }

    @SuppressLint({"NewApi"})
    public final void Z(int displayId) {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (displayId == 0) {
            sportFloatWindowHelper.d2(sportFloatWindowHelper.getContext());
        } else {
            Display display = sportFloatWindowHelper.getDisplayManager().getDisplay(displayId);
            if (display == null) {
                f2b.v("SportFloatWindowHelper", "Display " + displayId + " not found, fallback to default");
                sportFloatWindowHelper.d2(sportFloatWindowHelper.getContext());
                sportFloatWindowHelper.E1(0);
                return;
            }
            Context contextCreateDisplayContext = sportFloatWindowHelper.getContext().createDisplayContext(display);
            try {
                Context contextCreateWindowContext = contextCreateDisplayContext.createWindowContext(2038, null);
                Intrinsics.checkNotNull(contextCreateWindowContext);
                contextCreateDisplayContext = contextCreateWindowContext;
            } catch (Exception e) {
                f2b.v("SportFloatWindowHelper", "createWindowContext failed, fallback to displayContext: " + e.getMessage());
                Intrinsics.checkNotNull(contextCreateDisplayContext);
            }
            sportFloatWindowHelper.d2(contextCreateDisplayContext);
        }
        Object systemService = sportFloatWindowHelper.getWindowContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        sportFloatWindowHelper.g2((WindowManager) systemService);
        sportFloatWindowHelper.E1(displayId);
        sportFloatWindowHelper.u1(null);
        sportFloatWindowHelper.Z1(null);
        DisplayMetrics displayMetrics = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        int i = displayMetrics.densityDpi;
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        f2b.c("SportFloatWindowHelper", "switched to displayId=" + displayId + ", windowContext.density=" + f + ", windowContext.densityDpi=" + i + ", windowContext.widthPixels=" + i2 + ", windowContext.heightPixels=" + i3 + ", dpSize=" + (i2 / f) + "x" + (i3 / f));
    }

    public final void q(WindowManager.LayoutParams lp) {
        int i = 1;
        boolean z = this.h.V0().getValue().booleanValue() && this.h.T0().getValue().booleanValue();
        lp.flags = z ? lp.flags | 256 : lp.flags & (-257);
        if (!z) {
            i = 0;
        } else if (Build.VERSION.SDK_INT >= 30) {
            i = 3;
        }
        lp.layoutInDisplayCutoutMode = i;
        if (Build.VERSION.SDK_INT >= 30) {
            lp.setFitInsetsTypes(z ? 0 : WindowInsets.Type.systemBars());
        }
    }

    public final void r(@NotNull WindowManager.LayoutParams lp, int traceId, @NotNull String reason, boolean forceReattach) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null && sportFloatWindowHelper.Z0() && composeView.isAttachedToWindow()) {
            try {
                q(lp);
                sportFloatWindowHelper.P(lp);
                sportFloatWindowHelper.getWindowManager().updateViewLayout(composeView, lp);
            } catch (Exception e) {
                f2b.g("SportFloatWindowHelper", "applyLayoutParams failed (reattach=" + forceReattach + "): " + e.getMessage());
            }
        }
    }

    public final int s() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (sportFloatWindowHelper.U0()) {
            return 200;
        }
        if (a0p.a.a(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.g0().getValue())) {
            return 176;
        }
        return DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE;
    }

    public final void t(@NotNull WindowManager.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        try {
            Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("privateFlags");
            declaredField.setAccessible(true);
            declaredField.setInt(lp, declaredField.getInt(lp) | 64);
        } catch (Exception e) {
            f2b.c("SportFloatWindowHelper", "disableWindowMoveAnimation failed: " + e.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:6:0x0014, B:8:0x0024, B:10:0x0031, B:16:0x003e, B:21:0x0053, B:23:0x008c, B:25:0x0094, B:27:0x009a, B:29:0x00a2, B:31:0x00a8, B:32:0x00ae, B:34:0x00d3, B:36:0x00db, B:37:0x00f7, B:39:0x0114, B:41:0x011c, B:43:0x0125, B:45:0x012d, B:47:0x0133, B:49:0x013b, B:53:0x01b6, B:55:0x01bc, B:57:0x01c5, B:58:0x01cc, B:60:0x01d2, B:51:0x0184, B:52:0x01af), top: B:65:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8 A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:6:0x0014, B:8:0x0024, B:10:0x0031, B:16:0x003e, B:21:0x0053, B:23:0x008c, B:25:0x0094, B:27:0x009a, B:29:0x00a2, B:31:0x00a8, B:32:0x00ae, B:34:0x00d3, B:36:0x00db, B:37:0x00f7, B:39:0x0114, B:41:0x011c, B:43:0x0125, B:45:0x012d, B:47:0x0133, B:49:0x013b, B:53:0x01b6, B:55:0x01bc, B:57:0x01c5, B:58:0x01cc, B:60:0x01d2, B:51:0x0184, B:52:0x01af), top: B:65:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3 A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:6:0x0014, B:8:0x0024, B:10:0x0031, B:16:0x003e, B:21:0x0053, B:23:0x008c, B:25:0x0094, B:27:0x009a, B:29:0x00a2, B:31:0x00a8, B:32:0x00ae, B:34:0x00d3, B:36:0x00db, B:37:0x00f7, B:39:0x0114, B:41:0x011c, B:43:0x0125, B:45:0x012d, B:47:0x0133, B:49:0x013b, B:53:0x01b6, B:55:0x01bc, B:57:0x01c5, B:58:0x01cc, B:60:0x01d2, B:51:0x0184, B:52:0x01af), top: B:65:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0184 A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:6:0x0014, B:8:0x0024, B:10:0x0031, B:16:0x003e, B:21:0x0053, B:23:0x008c, B:25:0x0094, B:27:0x009a, B:29:0x00a2, B:31:0x00a8, B:32:0x00ae, B:34:0x00d3, B:36:0x00db, B:37:0x00f7, B:39:0x0114, B:41:0x011c, B:43:0x0125, B:45:0x012d, B:47:0x0133, B:49:0x013b, B:53:0x01b6, B:55:0x01bc, B:57:0x01c5, B:58:0x01cc, B:60:0x01d2, B:51:0x0184, B:52:0x01af), top: B:65:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01af A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:6:0x0014, B:8:0x0024, B:10:0x0031, B:16:0x003e, B:21:0x0053, B:23:0x008c, B:25:0x0094, B:27:0x009a, B:29:0x00a2, B:31:0x00a8, B:32:0x00ae, B:34:0x00d3, B:36:0x00db, B:37:0x00f7, B:39:0x0114, B:41:0x011c, B:43:0x0125, B:45:0x012d, B:47:0x0133, B:49:0x013b, B:53:0x01b6, B:55:0x01bc, B:57:0x01c5, B:58:0x01cc, B:60:0x01d2, B:51:0x0184, B:52:0x01af), top: B:65:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01bc A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:6:0x0014, B:8:0x0024, B:10:0x0031, B:16:0x003e, B:21:0x0053, B:23:0x008c, B:25:0x0094, B:27:0x009a, B:29:0x00a2, B:31:0x00a8, B:32:0x00ae, B:34:0x00d3, B:36:0x00db, B:37:0x00f7, B:39:0x0114, B:41:0x011c, B:43:0x0125, B:45:0x012d, B:47:0x0133, B:49:0x013b, B:53:0x01b6, B:55:0x01bc, B:57:0x01c5, B:58:0x01cc, B:60:0x01d2, B:51:0x0184, B:52:0x01af), top: B:65:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d2 A[Catch: Exception -> 0x0036, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:6:0x0014, B:8:0x0024, B:10:0x0031, B:16:0x003e, B:21:0x0053, B:23:0x008c, B:25:0x0094, B:27:0x009a, B:29:0x00a2, B:31:0x00a8, B:32:0x00ae, B:34:0x00d3, B:36:0x00db, B:37:0x00f7, B:39:0x0114, B:41:0x011c, B:43:0x0125, B:45:0x012d, B:47:0x0133, B:49:0x013b, B:53:0x01b6, B:55:0x01bc, B:57:0x01c5, B:58:0x01cc, B:60:0x01d2, B:51:0x0184, B:52:0x01af), top: B:65:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        boolean z;
        ComposeView composeView;
        FloatingWindowLifecycleOwner lifecycleOwner;
        WindowManager.LayoutParams layoutParams;
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        sportFloatWindowHelper.getCourseEntryRevealController().d();
        if (sportFloatWindowHelper.Z0()) {
            try {
                if (sportFloatWindowHelper.W0().getValue().booleanValue()) {
                    z = true;
                    t.c(sportFloatWindowHelper, "dismiss_enter", "wasExpanded=" + z + ", ratioBefore=" + n.I(sportFloatWindowHelper, n.f(sportFloatWindowHelper)));
                    SportFloatWindowHelper.n2(sportFloatWindowHelper, false, "dismissInternal", 0, false, 13, null);
                    sportFloatWindowHelper.A("dismissInternal");
                    sportFloatWindowHelper.C("dismissInternal");
                    if (z && sportFloatWindowHelper.getLastExpandStrategy() == FloatWindowExpandStrategy.BOTTOM_LIFT) {
                        WindowManager.LayoutParams layoutParams2 = sportFloatWindowHelper.getLayoutParams();
                        Integer numValueOf = layoutParams2 == null ? Integer.valueOf(layoutParams2.y) : null;
                        layoutParams = sportFloatWindowHelper.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.y = sportFloatWindowHelper.getExpandStartLayoutY();
                        }
                        t08.l(sportFloatWindowHelper, "dismissInternal restore expandStartLayoutY=" + sportFloatWindowHelper.getExpandStartLayoutY() + " before persist (wasExpanded)");
                        WindowManager.LayoutParams layoutParams3 = sportFloatWindowHelper.getLayoutParams();
                        t.c(sportFloatWindowHelper, "dismiss_bottom_restore", "layoutYBefore=" + numValueOf + ", layoutYAfter=" + (layoutParams3 == null ? Integer.valueOf(layoutParams3.y) : null));
                    }
                    sportFloatWindowHelper.t0().setValue(null);
                    sportFloatWindowHelper.s0().setValue(0);
                    sportFloatWindowHelper.W0().setValue(Boolean.FALSE);
                    if (!z && sportFloatWindowHelper.getLastExpandStrategy() == FloatWindowExpandStrategy.BOTTOM_LIFT) {
                        sportFloatWindowHelper.g1();
                        WindowManager.LayoutParams layoutParams4 = sportFloatWindowHelper.getLayoutParams();
                        Integer numValueOf2 = layoutParams4 != null ? Integer.valueOf(layoutParams4.x) : null;
                        WindowManager.LayoutParams layoutParams5 = sportFloatWindowHelper.getLayoutParams();
                        Integer numValueOf3 = layoutParams5 != null ? Integer.valueOf(layoutParams5.y) : null;
                        t08.l(sportFloatWindowHelper, "dismissInternal persist collapsed ratio: layout=(" + numValueOf2 + Consistents.CONTACT_DOS + numValueOf3 + ") ratio=" + n.G(sportFloatWindowHelper));
                        Pair<Float, Float> pairI = n.I(sportFloatWindowHelper, n.f(sportFloatWindowHelper));
                        StringBuilder sb = new StringBuilder();
                        sb.append("ratioAfter=");
                        sb.append(pairI);
                        t.c(sportFloatWindowHelper, "dismiss_after_persist", sb.toString());
                    } else if (z) {
                        t.c(sportFloatWindowHelper, "dismiss_skip_persist", "wasExpanded=false");
                    } else {
                        t.c(sportFloatWindowHelper, "dismiss_skip_persist_keep_collapsed_ratio", "strategy=" + sportFloatWindowHelper.getLastExpandStrategy() + ", ratio=" + n.I(sportFloatWindowHelper, n.f(sportFloatWindowHelper)));
                    }
                    composeView = sportFloatWindowHelper.getComposeView();
                    if (composeView != null) {
                        composeView.disposeComposition();
                        if (composeView.isAttachedToWindow()) {
                            sportFloatWindowHelper.getWindowManager().removeViewImmediate(composeView);
                        }
                    }
                    lifecycleOwner = sportFloatWindowHelper.getLifecycleOwner();
                    if (lifecycleOwner != null) {
                        lifecycleOwner.b();
                    }
                } else {
                    Float value = sportFloatWindowHelper.t0().getValue();
                    if ((value != null ? value.floatValue() : 0.0f) <= 0.0f && sportFloatWindowHelper.s0().getValue().intValue() <= 0) {
                        z = false;
                    }
                    t.c(sportFloatWindowHelper, "dismiss_enter", "wasExpanded=" + z + ", ratioBefore=" + n.I(sportFloatWindowHelper, n.f(sportFloatWindowHelper)));
                    SportFloatWindowHelper.n2(sportFloatWindowHelper, false, "dismissInternal", 0, false, 13, null);
                    sportFloatWindowHelper.A("dismissInternal");
                    sportFloatWindowHelper.C("dismissInternal");
                    if (z) {
                        WindowManager.LayoutParams layoutParams22 = sportFloatWindowHelper.getLayoutParams();
                        if (layoutParams22 == null) {
                        }
                        layoutParams = sportFloatWindowHelper.getLayoutParams();
                        if (layoutParams != null) {
                        }
                        t08.l(sportFloatWindowHelper, "dismissInternal restore expandStartLayoutY=" + sportFloatWindowHelper.getExpandStartLayoutY() + " before persist (wasExpanded)");
                        WindowManager.LayoutParams layoutParams32 = sportFloatWindowHelper.getLayoutParams();
                        if (layoutParams32 == null) {
                        }
                        t.c(sportFloatWindowHelper, "dismiss_bottom_restore", "layoutYBefore=" + numValueOf + ", layoutYAfter=" + (layoutParams32 == null ? Integer.valueOf(layoutParams32.y) : null));
                    }
                    sportFloatWindowHelper.t0().setValue(null);
                    sportFloatWindowHelper.s0().setValue(0);
                    sportFloatWindowHelper.W0().setValue(Boolean.FALSE);
                    if (!z) {
                        if (z) {
                        }
                        composeView = sportFloatWindowHelper.getComposeView();
                        if (composeView != null) {
                        }
                        lifecycleOwner = sportFloatWindowHelper.getLifecycleOwner();
                        if (lifecycleOwner != null) {
                        }
                    }
                }
            } catch (Exception e) {
                f2b.g("SportFloatWindowHelper", "dismiss failed: " + e.getMessage());
            }
            sportFloatWindowHelper.v1(null);
            sportFloatWindowHelper.S1(null);
            sportFloatWindowHelper.b2(false);
            sportFloatWindowHelper.Z1(null);
            t.c(sportFloatWindowHelper, "dismiss_exit", "cachedDeltaKept=" + sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx() + ", ratioFinal=" + n.I(sportFloatWindowHelper, n.f(sportFloatWindowHelper)));
        }
    }

    @Nullable
    public final Pair<Integer, Integer> v() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        Display display = sportFloatWindowHelper.getDisplayManager().getDisplay(sportFloatWindowHelper.getCurrentDisplayId());
        if (display == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        return TuplesKt.to(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void w() {
        final SportFloatWindowHelper sportFloatWindowHelper = this.h;
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null) {
            composeView.disposeComposition();
        }
        sportFloatWindowHelper.v1(null);
        FloatingWindowLifecycleOwner lifecycleOwner = sportFloatWindowHelper.getLifecycleOwner();
        if (lifecycleOwner != null) {
            lifecycleOwner.b();
        }
        sportFloatWindowHelper.S1(null);
        sportFloatWindowHelper.l1("initView", false);
        sportFloatWindowHelper.Y().setValue(Float.valueOf(a18.a.a()));
        FloatingWindowLifecycleOwner floatingWindowLifecycleOwner = new FloatingWindowLifecycleOwner();
        floatingWindowLifecycleOwner.a();
        sportFloatWindowHelper.S1(floatingWindowLifecycleOwner);
        Context context = sportFloatWindowHelper.getCurrentDisplayId() == 0 ? sportFloatWindowHelper.getContext() : sportFloatWindowHelper.getWindowContext();
        f2b.o("SportFloatWindowHelper", "initView with context=" + context + ", displayId=" + sportFloatWindowHelper.getCurrentDisplayId());
        final ComposeView composeView2 = new ComposeView(context, null, 0, 6, null);
        composeView2.setClipChildren(false);
        composeView2.setClipToPadding(false);
        ViewTreeLifecycleOwner.set(composeView2, sportFloatWindowHelper.getLifecycleOwner());
        ViewTreeSavedStateRegistryOwner.set(composeView2, sportFloatWindowHelper.getLifecycleOwner());
        ViewTreeViewModelStoreOwner.set(composeView2, sportFloatWindowHelper.getLifecycleOwner());
        composeView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.w18
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.heytap.sports.cast.floatwindow.u.N(sportFloatWindowHelper, view, motionEvent);
            }
        });
        composeView2.setContent(ComposableLambdaKt.composableLambdaInstance(-1760872070, true, new Function2() { // from class: com.oplus.aiunit.vision.x18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.cast.floatwindow.u.x(sportFloatWindowHelper, composeView2, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        sportFloatWindowHelper.v1(composeView2);
        Pair<Integer, Integer> pairB = n.B(sportFloatWindowHelper);
        int iIntValue = pairB.component1().intValue();
        int iIntValue2 = pairB.component2().intValue();
        Pair<Integer, Integer> pairJ = n.j(sportFloatWindowHelper, iIntValue, iIntValue2);
        int iIntValue3 = pairJ.component1().intValue();
        int iIntValue4 = pairJ.component2().intValue();
        int iW = n.w(sportFloatWindowHelper, iIntValue2);
        f2b.o("SportFloatWindowHelper", "initView loadPosition: screenWindow=(" + iIntValue + Consistents.CONTACT_DOS + iIntValue2 + "), layoutY=" + iW + ", data=(" + iIntValue3 + Consistents.CONTACT_DOS + iIntValue4 + "), ratio=" + n.G(sportFloatWindowHelper) + ", clamp=" + n.l(sportFloatWindowHelper));
        StringBuilder sb = new StringBuilder();
        sb.append("screenWindow=(");
        sb.append(iIntValue);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(iIntValue2);
        sb.append("), layoutY=");
        sb.append(iW);
        sb.append(", data=(");
        sb.append(iIntValue3);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(iIntValue4);
        sb.append(")");
        t.c(sportFloatWindowHelper, "initView_after_load", sb.toString());
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (sportFloatWindowHelper.L0().getValue().floatValue() * sportFloatWindowHelper.M() * sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density), 1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2038;
        layoutParams.format = -2;
        layoutParams.flags = 262184;
        layoutParams.windowAnimations = 0;
        sportFloatWindowHelper.P(layoutParams);
        layoutParams.gravity = 8388659;
        layoutParams.width = -2;
        layoutParams.height = iCoerceAtLeast;
        layoutParams.x = iIntValue;
        layoutParams.y = iW;
        q(layoutParams);
        sportFloatWindowHelper.R1(layoutParams);
    }
}
