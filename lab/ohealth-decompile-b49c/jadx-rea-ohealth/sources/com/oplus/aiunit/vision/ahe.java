package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.floatwindow.FloatingWindowLifecycleOwner;
import com.heytap.sports.cast.phone.PhoneFloatExpandStrategy;
import com.heytap.sports.cast.phone.PhoneFloatWindowCleanupDecision;
import com.heytap.sports.cast.phone.PhoneFloatWindowContentKt;
import com.heytap.sports.cast.phone.PhoneSportOverlayAddResult;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u0000 :2\u00020\u0001:\u0001[B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJs\u00102\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u001cJ\u001f\u00107\u001a\u00020\u00052\u0006\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020'H\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020*H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020*2\u0006\u0010>\u001a\u00020*H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010\u001cJ\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010\u001cJ\u000f\u0010C\u001a\u00020'H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020'H\u0002¢\u0006\u0004\bE\u0010DJ\u001b\u0010G\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0FH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020*H\u0002¢\u0006\u0004\bI\u0010=J\u0017\u0010J\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010N\u001a\u00020*2\u0006\u0010L\u001a\u00020*2\u0006\u0010M\u001a\u00020'H\u0002¢\u0006\u0004\bN\u0010OJ\u001b\u0010P\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0FH\u0002¢\u0006\u0004\bP\u0010HJ\u001f\u0010S\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020*2\u0006\u0010R\u001a\u00020*H\u0002¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bU\u0010VJ\r\u0010Q\u001a\u00020\u0012¢\u0006\u0004\bQ\u0010\u001aJ\r\u0010W\u001a\u00020\u0012¢\u0006\u0004\bW\u0010\u001aJ\u0015\u0010Y\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\r¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010^R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010^R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010o\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010v\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR$\u0010y\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010\u007f\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0085\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010IR\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0088\u0001R\u001e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0088\u0001R\u001e\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0088\u0001R\u001e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0088\u0001R\u001d\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020*0\u0086\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0088\u0001¨\u0006\u0099\u0001²\u0006\f\u0010X\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\r\u0010\u0095\u0001\u001a\u00020'8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0096\u0001\u001a\u00020*8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0097\u0001\u001a\u00020'8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0098\u0001\u001a\u00020'8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/ahe;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onPauseResume", "onCollapseToBackground", "onReturnToFullscreen", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/ghe;", "command", "Lcom/oplus/aiunit/vision/fge;", "initialData", "Lcom/heytap/sports/cast/phone/PhoneSportOverlayAddResult;", "i0", "(Lcom/oplus/aiunit/vision/ghe;Lcom/oplus/aiunit/vision/fge;)Lcom/heytap/sports/cast/phone/PhoneSportOverlayAddResult;", "", "z", "(Lcom/oplus/aiunit/vision/ghe;)Z", "", "message", "B", "(Ljava/lang/String;)Lcom/heytap/sports/cast/phone/PhoneSportOverlayAddResult;", "v", "()Z", "D", "()V", "expanded", "f0", "(Z)V", "Landroidx/compose/ui/platform/ComposeView;", "view", "Landroid/view/WindowManager$LayoutParams;", Constants.EXTRA_PARAMS, "Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;", "strategy", "collapsing", "", "startDataTopDp", "endDataTopDp", "", "startLayoutY", "endLayoutY", "startHeightPx", "endHeightPx", "Lcom/oplus/aiunit/vision/lfe;", "settledData", "settledWindow", "j0", "(Landroidx/compose/ui/platform/ComposeView;Landroid/view/WindowManager$LayoutParams;Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;ZFFIIIILcom/oplus/aiunit/vision/lfe;Lcom/oplus/aiunit/vision/lfe;)V", "l0", "dx", "dy", "C", "(FF)V", "Lcom/oplus/aiunit/vision/hfe;", "w", "()Lcom/oplus/aiunit/vision/hfe;", "o0", "()I", "screenH", "X", "(I)I", "b0", "a0", ExifInterface.LONGITUDE_WEST, "()F", "c0", "Lkotlin/Pair;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lkotlin/Pair;", "Z", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Landroidx/compose/ui/platform/ComposeView;)Z", "value", "delta", "d0", "(IF)I", "Y", "x", "y", "e0", "(II)V", "g0", "(Lcom/oplus/aiunit/vision/fge;)Lcom/heytap/sports/cast/phone/PhoneSportOverlayAddResult;", "U", "data", "m0", "(Lcom/oplus/aiunit/vision/fge;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lkotlin/jvm/functions/Function0;", "c", "d", "Lcom/oplus/aiunit/vision/t2k;", "e", "Lcom/oplus/aiunit/vision/t2k;", "mainScope", "Lcom/oplus/aiunit/vision/hhe;", "f", "Lcom/oplus/aiunit/vision/hhe;", "commandState", "Landroid/view/WindowManager;", "g", "Landroid/view/WindowManager;", "windowManager", CmcdData.STREAMING_FORMAT_HLS, "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Lcom/heytap/sports/cast/floatwindow/FloatingWindowLifecycleOwner;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sports/cast/floatwindow/FloatingWindowLifecycleOwner;", "lifecycleOwner", "j", "Landroid/view/WindowManager$LayoutParams;", "layoutParams", "k", "Lkotlin/Pair;", "dataOriginBeforeExpanded", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/Integer;", "cachedLayoutToScreenDeltaY", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;", "lastExpandStrategy", "Landroid/animation/ValueAnimator;", "n", "Landroid/animation/ValueAnimator;", "expandAnimator", "o", "showing", "Landroidx/compose/runtime/MutableState;", TtmlNode.TAG_P, "Landroidx/compose/runtime/MutableState;", "displayDataState", "q", "isExpandedState", "r", "dataPanelTopDpState", CmcdData.STREAMING_FORMAT_SS, "contentOpacityState", "t", "uiScaleState", "u", "motionBusyState", "overlayMotionDurationMsState", "dataTopDp", "overlayDurationMs", "contentOpacity", "uiScale", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportFloatWindowHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportFloatWindowHelper.kt\ncom/heytap/sports/cast/phone/PhoneSportFloatWindowHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,800:1\n1#2:801\n81#3:802\n81#3:803\n81#3:804\n81#3:805\n81#3:806\n81#3:807\n1225#4,6:808\n1225#4,6:814\n1225#4,6:820\n1225#4,6:826\n1225#4,6:832\n1225#4,6:838\n1225#4,6:844\n1225#4,6:850\n*S KotlinDebug\n*F\n+ 1 PhoneSportFloatWindowHelper.kt\ncom/heytap/sports/cast/phone/PhoneSportFloatWindowHelper\n*L\n283#1:802\n284#1:803\n285#1:804\n286#1:805\n287#1:806\n288#1:807\n297#1:808,6\n300#1:814,6\n304#1:820,6\n305#1:826,6\n306#1:832,6\n314#1:838,6\n321#1:844,6\n329#1:850,6\n*E\n"})
/* loaded from: classes7.dex */
public final class ahe {
    public static final int x = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onPauseResume;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onCollapseToBackground;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onReturnToFullscreen;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final t2k mainScope;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final hhe commandState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final WindowManager windowManager;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public ComposeView composeView;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public FloatingWindowLifecycleOwner lifecycleOwner;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public WindowManager.LayoutParams layoutParams;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Pair<Integer, Integer> dataOriginBeforeExpanded;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Integer cachedLayoutToScreenDeltaY;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public PhoneFloatExpandStrategy lastExpandStrategy;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator expandAnimator;

    /* renamed from: o, reason: from kotlin metadata */
    public volatile boolean showing;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableState<PhoneSportDisplayData> displayDataState;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isExpandedState;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> dataPanelTopDpState;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> contentOpacityState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> uiScaleState;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> motionBusyState;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> overlayMotionDurationMsState;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhoneFloatExpandStrategy.values().length];
            try {
                iArr[PhoneFloatExpandStrategy.TOP_COMPENSATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhoneFloatExpandStrategy.BOTTOM_LIFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/ahe$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportFloatWindowHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportFloatWindowHelper.kt\ncom/heytap/sports/cast/phone/PhoneSportFloatWindowHelper$startExpandAnimation$animator$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,800:1\n1#2:801\n*E\n"})
    public static final class c extends AnimatorListenerAdapter {
        public final /* synthetic */ float j;
        public final /* synthetic */ WindowManager.LayoutParams k;
        public final /* synthetic */ int l;
        public final /* synthetic */ int m;
        public final /* synthetic */ boolean n;
        public final /* synthetic */ PhoneFloatWindowPositionPx o;
        public final /* synthetic */ PhoneFloatWindowPositionPx p;
        public final /* synthetic */ ComposeView q;

        public c(float f, WindowManager.LayoutParams layoutParams, int i, int i2, boolean z, PhoneFloatWindowPositionPx phoneFloatWindowPositionPx, PhoneFloatWindowPositionPx phoneFloatWindowPositionPx2, ComposeView composeView) {
            this.j = f;
            this.k = layoutParams;
            this.l = i;
            this.m = i2;
            this.n = z;
            this.o = phoneFloatWindowPositionPx;
            this.p = phoneFloatWindowPositionPx2;
            this.q = composeView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (ahe.this.expandAnimator == animation) {
                ahe.this.expandAnimator = null;
                ahe.this.motionBusyState.setValue(Boolean.FALSE);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Object objM4889constructorimpl;
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (ahe.this.expandAnimator != animation) {
                return;
            }
            ahe.this.expandAnimator = null;
            ahe.this.motionBusyState.setValue(Boolean.FALSE);
            ahe.this.dataPanelTopDpState.setValue(Float.valueOf(this.j));
            WindowManager.LayoutParams layoutParams = this.k;
            layoutParams.y = this.l;
            layoutParams.height = this.m;
            if (this.n) {
                ahe.this.dataOriginBeforeExpanded = null;
                PhoneFloatWindowPositionPx phoneFloatWindowPositionPx = this.o;
                if (phoneFloatWindowPositionPx != null) {
                    ahe.this.e0(phoneFloatWindowPositionPx.getX(), phoneFloatWindowPositionPx.getY());
                }
                PhoneFloatWindowPositionPx phoneFloatWindowPositionPx2 = this.p;
                if (phoneFloatWindowPositionPx2 != null) {
                    WindowManager.LayoutParams layoutParams2 = this.k;
                    layoutParams2.x = phoneFloatWindowPositionPx2.getX();
                    layoutParams2.y = phoneFloatWindowPositionPx2.getY();
                }
            }
            ahe aheVar = ahe.this;
            ComposeView composeView = this.q;
            WindowManager.LayoutParams layoutParams3 = this.k;
            try {
                Result.Companion companion = Result.INSTANCE;
                aheVar.windowManager.updateViewLayout(composeView, layoutParams3);
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                f2b.h("PhoneSportFloat", "expand animation end updateViewLayout failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
            }
        }
    }

    public ahe(@NotNull Context context, @NotNull Function0<Unit> onPauseResume, @NotNull Function0<Unit> onCollapseToBackground, @NotNull Function0<Unit> onReturnToFullscreen) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onPauseResume, "onPauseResume");
        Intrinsics.checkNotNullParameter(onCollapseToBackground, "onCollapseToBackground");
        Intrinsics.checkNotNullParameter(onReturnToFullscreen, "onReturnToFullscreen");
        this.context = context;
        this.onPauseResume = onPauseResume;
        this.onCollapseToBackground = onCollapseToBackground;
        this.onReturnToFullscreen = onReturnToFullscreen;
        this.mainScope = new t2k(null, 1, null);
        this.commandState = new hhe();
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.lastExpandStrategy = PhoneFloatExpandStrategy.TOP_COMPENSATE;
        this.displayDataState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new PhoneSportDisplayData(null, null, 0, false, null, false, null, false, null, null, 0, false, 4095, null), null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.isExpandedState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.dataPanelTopDpState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
        this.contentOpacityState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(a18.a.a()), null, 2, null);
        this.uiScaleState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), null, 2, null);
        this.motionBusyState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.overlayMotionDurationMsState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(y6a.PRIORITY_HIGH_20), null, 2, null);
    }

    public static final boolean E(ahe aheVar, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4 || !aheVar.isExpandedState.getValue().booleanValue()) {
            return false;
        }
        aheVar.f0(jfe.a.a(true));
        return true;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit F(final ahe aheVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1173451407, i, -1, "com.heytap.sports.cast.phone.PhoneSportFloatWindowHelper.initView.<anonymous>.<anonymous> (PhoneSportFloatWindowHelper.kt:282)");
            }
            MutableState<PhoneSportDisplayData> mutableState = aheVar.displayDataState;
            MutableState<Boolean> mutableState2 = aheVar.isExpandedState;
            MutableState<Float> mutableState3 = aheVar.dataPanelTopDpState;
            MutableState<Integer> mutableState4 = aheVar.overlayMotionDurationMsState;
            MutableState<Float> mutableState5 = aheVar.contentOpacityState;
            MutableState<Float> mutableState6 = aheVar.uiScaleState;
            PhoneSportDisplayData phoneSportDisplayDataG = G(mutableState);
            boolean zH = H(mutableState2);
            float fI = I(mutableState3);
            int iJ = J(mutableState4);
            boolean z = !H(mutableState2);
            float fB = x08.a.b(K(mutableState5));
            float fL = L(mutableState6);
            boolean zChangedInstance = composer.changedInstance(aheVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.wge
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ahe.M(this.i, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(aheVar);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.xge
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ahe.N(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            boolean zChangedInstance3 = composer.changedInstance(aheVar);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.yge
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ahe.O(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function2 function2 = (Function2) objRememberedValue3;
            boolean zChangedInstance4 = composer.changedInstance(aheVar);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.zge
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ahe.P(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            Function0 function02 = (Function0) objRememberedValue4;
            boolean zChangedInstance5 = composer.changedInstance(aheVar);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.nge
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ahe.Q(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            Function0 function03 = (Function0) objRememberedValue5;
            boolean zChangedInstance6 = composer.changedInstance(aheVar);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.oge
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ahe.R(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            Function0 function04 = (Function0) objRememberedValue6;
            boolean zChangedInstance7 = composer.changedInstance(aheVar);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.pge
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ahe.S(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            Function0 function05 = (Function0) objRememberedValue7;
            boolean zChangedInstance8 = composer.changedInstance(aheVar);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.oplus.aiunit.vision.qge
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ahe.T(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            PhoneFloatWindowContentKt.n(phoneSportDisplayDataG, zH, fI, iJ, z, fB, fL, function1, function0, function2, function02, function03, function04, function05, (Function0) objRememberedValue8, composer, 0, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final PhoneSportDisplayData G(MutableState<PhoneSportDisplayData> mutableState) {
        return mutableState.getValue();
    }

    public static final boolean H(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final float I(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final int J(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final float K(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final float L(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final Unit M(ahe aheVar, float f) {
        aheVar.contentOpacityState.setValue(Float.valueOf(x08.a.a(f)));
        return Unit.INSTANCE;
    }

    public static final Unit N(ahe aheVar) {
        MutableState<Float> mutableState = aheVar.contentOpacityState;
        mutableState.setValue(Float.valueOf(a18.a.b(mutableState.getValue().floatValue())));
        return Unit.INSTANCE;
    }

    public static final Unit O(ahe aheVar, float f, float f2) {
        aheVar.C(f, f2);
        return Unit.INSTANCE;
    }

    public static final Unit P(ahe aheVar) {
        aheVar.f0(true);
        return Unit.INSTANCE;
    }

    public static final Unit Q(ahe aheVar) {
        aheVar.f0(false);
        aheVar.onCollapseToBackground.invoke();
        pqc.a().a("pageid", "cast.SportFloatWindowHelper").a("moduleid", 2).b();
        return Unit.INSTANCE;
    }

    public static final Unit R(ahe aheVar) {
        aheVar.onReturnToFullscreen.invoke();
        pqc.a().a("pageid", "cast.SportFloatWindowHelper").a("moduleid", 3).b();
        return Unit.INSTANCE;
    }

    public static final Unit S(ahe aheVar) {
        aheVar.f0(false);
        aheVar.onPauseResume.invoke();
        pqc.a().a("pageid", "cast.SportFloatWindowHelper").a("moduleid", 1).b();
        return Unit.INSTANCE;
    }

    public static final Unit T(ahe aheVar) {
        aheVar.f0(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.heytap.sports.cast.phone.PhoneSportOverlayAddResult] */
    public static final Unit h0(Ref.ObjectRef objectRef, ahe aheVar, PhoneSportOverlayCommand phoneSportOverlayCommand, PhoneSportDisplayData phoneSportDisplayData, CountDownLatch countDownLatch) {
        try {
            objectRef.element = aheVar.i0(phoneSportOverlayCommand, phoneSportDisplayData);
            countDownLatch.countDown();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    public static final void k0(PhoneFloatExpandStrategy phoneFloatExpandStrategy, float f, float f2, int i, int i2, int i3, int i4, boolean z, ahe aheVar, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        aheVar.dataPanelTopDpState.setValue(Float.valueOf(wee.a.b(anim.getAnimatedFraction(), phoneFloatExpandStrategy, f, f2, i, i2, i3, i4, z).getDataTopDp()));
    }

    public static final Unit n0(ahe aheVar, PhoneSportDisplayData phoneSportDisplayData) {
        if (aheVar.showing) {
            aheVar.displayDataState.setValue(phoneSportDisplayData);
        }
        return Unit.INSTANCE;
    }

    public static final Unit y(Ref.BooleanRef booleanRef, PhoneSportOverlayCommand phoneSportOverlayCommand, ahe aheVar, CountDownLatch countDownLatch) {
        try {
            booleanRef.element = phoneSportOverlayCommand != null ? aheVar.z(phoneSportOverlayCommand) : aheVar.v();
            countDownLatch.countDown();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    public final Pair<Integer, Integer> A() {
        if (Build.VERSION.SDK_INT < 30) {
            DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
            return TuplesKt.to(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        }
        Rect bounds = this.windowManager.getCurrentWindowMetrics().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        return TuplesKt.to(Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height()));
    }

    public final PhoneSportOverlayAddResult B(String message) {
        f2b.g("PhoneSportFloat", message);
        v();
        return PhoneSportOverlayAddResult.FAILED;
    }

    public final void C(float dx, float dy) {
        WindowManager.LayoutParams layoutParams;
        ComposeView composeView;
        if (!this.showing || this.isExpandedState.getValue().booleanValue() || (layoutParams = this.layoutParams) == null || (composeView = this.composeView) == null) {
            return;
        }
        int iW = (int) (0 * W());
        int i = layoutParams.x;
        int i2 = layoutParams.y;
        PhoneFloatWindowDataClampRanges phoneFloatWindowDataClampRangesW = w();
        kfe kfeVar = kfe.a;
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPxA = kfeVar.a(new PhoneFloatWindowPositionPx(layoutParams.x, layoutParams.y), iW, 0);
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPxC = ife.a.c(new PhoneFloatWindowPositionPx(d0(phoneFloatWindowPositionPxA.getX(), dx), d0(phoneFloatWindowPositionPxA.getY(), dy)), phoneFloatWindowDataClampRangesW);
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPxE = kfeVar.e(phoneFloatWindowPositionPxC, iW, 0);
        layoutParams.x = phoneFloatWindowPositionPxE.getX();
        layoutParams.y = phoneFloatWindowPositionPxE.getY();
        try {
            this.windowManager.updateViewLayout(composeView, layoutParams);
            e0(phoneFloatWindowPositionPxC.getX(), phoneFloatWindowPositionPxC.getY());
        } catch (Exception e) {
            f2b.h("PhoneSportFloat", "handleDrag updateViewLayout failed: " + e.getMessage(), e);
            layoutParams.x = i;
            layoutParams.y = i2;
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void D() {
        FloatingWindowLifecycleOwner floatingWindowLifecycleOwner = new FloatingWindowLifecycleOwner();
        floatingWindowLifecycleOwner.a();
        this.lifecycleOwner = floatingWindowLifecycleOwner;
        ComposeView composeView = new ComposeView(this.context, null, 0, 6, null);
        ViewTreeLifecycleOwner.set(composeView, this.lifecycleOwner);
        ViewTreeSavedStateRegistryOwner.set(composeView, this.lifecycleOwner);
        ViewTreeViewModelStoreOwner.set(composeView, this.lifecycleOwner);
        composeView.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.tge
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ahe.E(this.i, view, motionEvent);
            }
        });
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1173451407, true, new Function2() { // from class: com.oplus.aiunit.vision.uge
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ahe.F(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        this.composeView = composeView;
        float fW = W();
        Pair<Integer, Integer> pairY = Y();
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPxE = kfe.a.e(ife.a.c(new PhoneFloatWindowPositionPx(pairY.component1().intValue(), pairY.component2().intValue()), w()), (int) (0 * fW), 0);
        this.contentOpacityState.setValue(Float.valueOf(a18.a.a()));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2038;
        layoutParams.format = -2;
        layoutParams.flags = 262184;
        layoutParams.windowAnimations = 0;
        layoutParams.gravity = 8388659;
        layoutParams.width = (int) (122 * fW);
        layoutParams.height = (int) (Opcodes.LCMP * fW);
        layoutParams.x = phoneFloatWindowPositionPxE.getX();
        layoutParams.y = phoneFloatWindowPositionPxE.getY();
        this.layoutParams = layoutParams;
    }

    /* renamed from: U, reason: from getter */
    public final boolean getShowing() {
        return this.showing;
    }

    public final boolean V(ComposeView view) {
        return view.isAttachedToWindow() || view.getParent() != null;
    }

    public final float W() {
        float fC0 = c0();
        this.uiScaleState.setValue(Float.valueOf(fC0));
        return this.context.getResources().getDisplayMetrics().density * fC0;
    }

    public final int X(int screenH) {
        WindowManager.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams != null) {
            int iE = ife.a.e(layoutParams.y - o0(), screenH);
            this.cachedLayoutToScreenDeltaY = Integer.valueOf(iE);
            return iE;
        }
        Integer num = this.cachedLayoutToScreenDeltaY;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final Pair<Integer, Integer> Y() {
        hnh hnhVarM = hnh.m("preference_sport");
        return TuplesKt.to(Integer.valueOf(hnhVarM.p("phone_sport_float_x", 32)), Integer.valueOf(hnhVarM.p("phone_sport_float_y", y6a.PRIORITY_HIGH_20)));
    }

    public final int Z() {
        Object objM4889constructorimpl;
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(this.windowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars()).bottom));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = 0;
        }
        return ((Number) objM4889constructorimpl).intValue();
    }

    public final void a0() {
        ComposeView composeView;
        Object objM4889constructorimpl;
        WindowManager.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams == null || (composeView = this.composeView) == null) {
            return;
        }
        b0();
        float fW = W();
        int i = (int) (0 * fW);
        kfe kfeVar = kfe.a;
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPxA = kfeVar.a(new PhoneFloatWindowPositionPx(layoutParams.x, layoutParams.y), i, 0);
        int iIntValue = A().component2().intValue();
        int iX = X(iIntValue);
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPx = new PhoneFloatWindowPositionPx(phoneFloatWindowPositionPxA.getX(), phoneFloatWindowPositionPxA.getY() - iX);
        ife ifeVar = ife.a;
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPxC = ifeVar.c(phoneFloatWindowPositionPx, ifeVar.d(A().getFirst().intValue(), iIntValue, oth.g(), fW, (int) (122 * fW), (int) (Opcodes.LCMP * fW), Z()));
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPx2 = new PhoneFloatWindowPositionPx(phoneFloatWindowPositionPxC.getX(), phoneFloatWindowPositionPxC.getY() + iX);
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPxE = kfeVar.e(phoneFloatWindowPositionPx2, i, 0);
        if (layoutParams.x == phoneFloatWindowPositionPxE.getX() && layoutParams.y == phoneFloatWindowPositionPxE.getY()) {
            return;
        }
        layoutParams.x = phoneFloatWindowPositionPxE.getX();
        layoutParams.y = phoneFloatWindowPositionPxE.getY();
        try {
            Result.Companion companion = Result.INSTANCE;
            this.windowManager.updateViewLayout(composeView, layoutParams);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.h("PhoneSportFloat", "relayout updateViewLayout failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
        }
        e0(phoneFloatWindowPositionPx2.getX(), phoneFloatWindowPositionPx2.getY());
    }

    public final void b0() {
        X(A().component2().intValue());
    }

    public final float c0() {
        Configuration configuration = this.context.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i <= 0 || i2 <= 0) {
            Pair<Integer, Integer> pairA = A();
            int iIntValue = pairA.component1().intValue();
            int iIntValue2 = pairA.component2().intValue();
            float f = this.context.getResources().getDisplayMetrics().density;
            if (f <= 0.0f) {
                return 1.0f;
            }
            i = (int) (iIntValue / f);
            i2 = (int) (iIntValue2 / f);
        }
        return j08.a.a(i, i2);
    }

    public final int d0(int value, float delta) {
        return (int) RangesKt.coerceIn(value + ((long) delta), -2147483648L, 2147483647L);
    }

    public final void e0(int x2, int y) {
        hnh.m("preference_sport").z("phone_sport_float_x", x2);
        hnh.m("preference_sport").z("phone_sport_float_y", y);
    }

    public final void f0(boolean expanded) {
        WindowManager.LayoutParams layoutParams;
        ComposeView composeView;
        float fFloatValue;
        int i;
        int y;
        int i2;
        float f;
        PhoneFloatExpandStrategy phoneFloatExpandStrategy;
        PhoneFloatWindowPositionPx first;
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPx;
        int i3;
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPx2;
        if (!this.showing || expanded == this.isExpandedState.getValue().booleanValue() || (layoutParams = this.layoutParams) == null || (composeView = this.composeView) == null) {
            return;
        }
        float fW = W();
        int i4 = (int) (0 * fW);
        PhoneFloatWindowPositionPx phoneFloatWindowPositionPx3 = new PhoneFloatWindowPositionPx(layoutParams.x, layoutParams.y);
        PhoneFloatWindowDataClampRanges phoneFloatWindowDataClampRangesW = w();
        int i5 = (int) (Opcodes.LCMP * fW);
        int i6 = (int) (ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE * fW);
        if (expanded) {
            kfe kfeVar = kfe.a;
            PhoneFloatWindowPositionPx phoneFloatWindowPositionPxA = kfeVar.a(phoneFloatWindowPositionPx3, i4, 0);
            Pair<PhoneFloatWindowPositionPx, PhoneFloatExpandStrategy> pairB = kfeVar.b(phoneFloatWindowPositionPxA, i4, fW, phoneFloatWindowDataClampRangesW.getMinDataY(), A().component2().intValue() - ife.a.b(fW, Z()), i6);
            PhoneFloatExpandStrategy second = pairB.getSecond();
            first = pairB.getFirst();
            int i7 = b.$EnumSwitchMapping$0[second.ordinal()];
            if (i7 == 1) {
                phoneFloatWindowPositionPx2 = new PhoneFloatWindowPositionPx(phoneFloatWindowPositionPxA.getX(), phoneFloatWindowPositionPxA.getY() + ((int) (40 * fW)));
            } else {
                if (i7 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                phoneFloatWindowPositionPx2 = new PhoneFloatWindowPositionPx(phoneFloatWindowPositionPxA.getX(), first.getY() + ((int) (40 * fW)));
            }
            this.dataOriginBeforeExpanded = TuplesKt.to(Integer.valueOf(phoneFloatWindowPositionPxA.getX()), Integer.valueOf(phoneFloatWindowPositionPxA.getY()));
            this.lastExpandStrategy = second;
            float fFloatValue2 = this.dataPanelTopDpState.getValue().floatValue();
            int i8 = layoutParams.y;
            int y2 = first.getY();
            int i9 = layoutParams.height;
            layoutParams.width = (int) (122 * fW);
            f = 40.0f;
            PhoneFloatWindowPositionPx phoneFloatWindowPositionPx4 = phoneFloatWindowPositionPx2;
            phoneFloatExpandStrategy = second;
            phoneFloatWindowPositionPx = phoneFloatWindowPositionPx4;
            i3 = i6;
            i2 = i9;
            y = y2;
            i = i8;
            fFloatValue = fFloatValue2;
        } else {
            PhoneFloatExpandStrategy phoneFloatExpandStrategy2 = this.lastExpandStrategy;
            Pair<Integer, Integer> pair = this.dataOriginBeforeExpanded;
            PhoneFloatWindowPositionPx phoneFloatWindowPositionPxC = ife.a.c(pair != null ? new PhoneFloatWindowPositionPx(pair.getFirst().intValue(), pair.getSecond().intValue()) : kfe.a.a(phoneFloatWindowPositionPx3, i4, (int) (40 * fW)), phoneFloatWindowDataClampRangesW);
            PhoneFloatWindowPositionPx phoneFloatWindowPositionPxD = kfe.a.d(phoneFloatWindowPositionPxC, i4);
            fFloatValue = this.dataPanelTopDpState.getValue().floatValue();
            i = layoutParams.y;
            y = phoneFloatWindowPositionPxD.getY();
            i2 = layoutParams.height;
            layoutParams.width = (int) (122 * fW);
            f = 0.0f;
            phoneFloatExpandStrategy = phoneFloatExpandStrategy2;
            first = phoneFloatWindowPositionPxD;
            phoneFloatWindowPositionPx = phoneFloatWindowPositionPxC;
            i3 = i5;
        }
        if (expanded) {
            layoutParams.x = first.getX();
        }
        this.overlayMotionDurationMsState.setValue(Integer.valueOf(wee.a.a(phoneFloatExpandStrategy)));
        this.isExpandedState.setValue(Boolean.valueOf(expanded));
        boolean z = !expanded;
        if (expanded) {
            phoneFloatWindowPositionPx = null;
        }
        j0(composeView, layoutParams, phoneFloatExpandStrategy, z, fFloatValue, f, i, y, i2, i3, phoneFloatWindowPositionPx, !expanded ? first : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.heytap.sports.cast.phone.PhoneSportOverlayAddResult] */
    @NotNull
    public final PhoneSportOverlayAddResult g0(@NotNull final PhoneSportDisplayData initialData) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(initialData, "initialData");
        final PhoneSportOverlayCommand phoneSportOverlayCommandD = this.commandState.d();
        if (phoneSportOverlayCommandD == null) {
            return PhoneSportOverlayAddResult.FAILED;
        }
        if (this.mainScope.e()) {
            return i0(phoneSportOverlayCommandD, initialData);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = PhoneSportOverlayAddResult.FAILED;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.sge
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ahe.h0(objectRef, this, phoneSportOverlayCommandD, initialData, countDownLatch);
            }
        });
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(countDownLatch.await(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        if (((Boolean) objM4889constructorimpl).booleanValue()) {
            return (PhoneSportOverlayAddResult) objectRef.element;
        }
        f2b.g("PhoneSportFloat", "show timed out waiting for owner thread");
        x();
        return PhoneSportOverlayAddResult.FAILED;
    }

    public final PhoneSportOverlayAddResult i0(PhoneSportOverlayCommand command, PhoneSportDisplayData initialData) {
        if (!command.getDesiredVisible() || !this.commandState.a(command)) {
            return PhoneSportOverlayAddResult.FAILED;
        }
        ComposeView composeView = this.composeView;
        if (this.showing && composeView != null && (composeView.isAttachedToWindow() || composeView.getParent() != null)) {
            return PhoneSportOverlayAddResult.ALREADY_ATTACHED;
        }
        if (!v()) {
            return this.showing ? PhoneSportOverlayAddResult.ALREADY_ATTACHED : PhoneSportOverlayAddResult.FAILED;
        }
        this.displayDataState.setValue(initialData);
        try {
            D();
            ComposeView composeView2 = this.composeView;
            if (composeView2 == null) {
                return B("ComposeView init returned null");
            }
            WindowManager.LayoutParams layoutParams = this.layoutParams;
            if (layoutParams == null) {
                return B("LayoutParams init returned null");
            }
            this.windowManager.addView(composeView2, layoutParams);
            if (this.commandState.a(command) && command.getDesiredVisible()) {
                if (!composeView2.isAttachedToWindow() && composeView2.getParent() == null) {
                    return B("addView returned without attaching view");
                }
                this.showing = true;
                f2b.o("PhoneSportFloat", "float shown, generation=" + command.getGeneration());
                a0();
                pqc.d().a("pageid", "cast.SportFloatWindowHelper").a("moduleid", -1).b();
                return PhoneSportOverlayAddResult.ADDED;
            }
            return B("show became stale after addView");
        } catch (Exception e) {
            f2b.h("PhoneSportFloat", "float show failed: " + e.getMessage(), e);
            v();
            return PhoneSportOverlayAddResult.FAILED;
        }
    }

    public final void j0(ComposeView view, WindowManager.LayoutParams params, final PhoneFloatExpandStrategy strategy, final boolean collapsing, final float startDataTopDp, final float endDataTopDp, final int startLayoutY, final int endLayoutY, final int startHeightPx, final int endHeightPx, PhoneFloatWindowPositionPx settledData, PhoneFloatWindowPositionPx settledWindow) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        l0();
        view.setTranslationY(0.0f);
        wee weeVar = wee.a;
        if (!weeVar.d(strategy)) {
            this.motionBusyState.setValue(Boolean.TRUE);
            int iA = weeVar.a(strategy);
            if (!collapsing) {
                params.height = endHeightPx;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.windowManager.updateViewLayout(view, params);
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    f2b.h("PhoneSportFloat", "expand raise height updateViewLayout failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
                }
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(iA);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.4f));
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.vge
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ahe.k0(strategy, startDataTopDp, endDataTopDp, startLayoutY, endLayoutY, startHeightPx, endHeightPx, collapsing, this, valueAnimator);
                }
            });
            valueAnimatorOfFloat.addListener(new c(endDataTopDp, params, endLayoutY, endHeightPx, collapsing, settledData, settledWindow, view));
            this.expandAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            return;
        }
        this.motionBusyState.setValue(Boolean.FALSE);
        this.dataPanelTopDpState.setValue(Float.valueOf(endDataTopDp));
        params.y = endLayoutY;
        params.height = endHeightPx;
        if (collapsing) {
            this.dataOriginBeforeExpanded = null;
            if (settledData != null) {
                e0(settledData.getX(), settledData.getY());
            }
            if (settledWindow != null) {
                params.x = settledWindow.getX();
                params.y = settledWindow.getY();
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            this.windowManager.updateViewLayout(view, params);
            objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
        if (thM4892exceptionOrNullimpl2 != null) {
            f2b.h("PhoneSportFloat", "expand snap updateViewLayout failed: " + thM4892exceptionOrNullimpl2.getMessage(), thM4892exceptionOrNullimpl2);
        }
    }

    public final void l0() {
        ValueAnimator valueAnimator = this.expandAnimator;
        if (valueAnimator == null) {
            return;
        }
        this.expandAnimator = null;
        this.motionBusyState.setValue(Boolean.FALSE);
        valueAnimator.cancel();
    }

    public final void m0(@NotNull final PhoneSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.showing) {
            if (!this.mainScope.e()) {
                this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.rge
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ahe.n0(this.i, data);
                    }
                });
            } else if (this.showing) {
                this.displayDataState.setValue(data);
            }
        }
    }

    public final int o0() {
        ComposeView composeView = this.composeView;
        if (composeView != null && composeView.isAttachedToWindow()) {
            int[] iArr = new int[2];
            composeView.getLocationOnScreen(iArr);
            return iArr[1];
        }
        WindowManager.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams != null) {
            return layoutParams.y;
        }
        return 0;
    }

    public final boolean v() {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Unit unit;
        Object objM4889constructorimpl3;
        ComposeView composeView = this.composeView;
        FloatingWindowLifecycleOwner floatingWindowLifecycleOwner = this.lifecycleOwner;
        boolean z = composeView != null && V(composeView);
        boolean zBooleanValue = !z;
        if (z && composeView != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this.windowManager.removeViewImmediate(composeView);
                objM4889constructorimpl3 = Result.m4889constructorimpl(Boolean.TRUE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl3);
            if (thM4892exceptionOrNullimpl != null) {
                f2b.h("PhoneSportFloat", "remove window failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m4895isFailureimpl(objM4889constructorimpl3)) {
                objM4889constructorimpl3 = bool;
            }
            zBooleanValue = ((Boolean) objM4889constructorimpl3).booleanValue();
        }
        if (xee.a.a(z, zBooleanValue, composeView != null && V(composeView)) == PhoneFloatWindowCleanupDecision.RETAIN_ATTACHED_RESOURCES) {
            this.showing = true;
            return false;
        }
        this.showing = false;
        this.displayDataState.setValue(new PhoneSportDisplayData(null, null, 0, false, null, false, null, false, null, null, 0, false, 4095, null));
        MutableState<Boolean> mutableState = this.isExpandedState;
        Boolean bool2 = Boolean.FALSE;
        mutableState.setValue(bool2);
        this.dataPanelTopDpState.setValue(Float.valueOf(0.0f));
        this.motionBusyState.setValue(bool2);
        this.overlayMotionDurationMsState.setValue(Integer.valueOf(y6a.PRIORITY_HIGH_20));
        Unit unit2 = null;
        this.dataOriginBeforeExpanded = null;
        this.cachedLayoutToScreenDeltaY = null;
        this.lastExpandStrategy = PhoneFloatExpandStrategy.TOP_COMPENSATE;
        l0();
        this.composeView = null;
        this.layoutParams = null;
        this.lifecycleOwner = null;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            if (composeView != null) {
                composeView.disposeComposition();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl2 != null) {
            f2b.h("PhoneSportFloat", "dispose composition failed: " + thM4892exceptionOrNullimpl2.getMessage(), thM4892exceptionOrNullimpl2);
        }
        if (floatingWindowLifecycleOwner != null) {
            try {
                floatingWindowLifecycleOwner.b();
                unit2 = Unit.INSTANCE;
            } catch (Throwable th3) {
                Result.Companion companion5 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th3));
            }
        }
        objM4889constructorimpl2 = Result.m4889constructorimpl(unit2);
        Throwable thM4892exceptionOrNullimpl3 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
        if (thM4892exceptionOrNullimpl3 != null) {
            f2b.h("PhoneSportFloat", "stop lifecycle failed: " + thM4892exceptionOrNullimpl3.getMessage(), thM4892exceptionOrNullimpl3);
        }
        return true;
    }

    public final PhoneFloatWindowDataClampRanges w() {
        float fW = W();
        Pair<Integer, Integer> pairA = A();
        int iIntValue = pairA.component1().intValue();
        int iIntValue2 = pairA.component2().intValue();
        ife ifeVar = ife.a;
        return ifeVar.a(ifeVar.d(iIntValue, iIntValue2, oth.g(), fW, (int) (122 * fW), (int) (Opcodes.LCMP * fW), Z()), X(iIntValue2));
    }

    public final boolean x() {
        Object objM4889constructorimpl;
        final PhoneSportOverlayCommand phoneSportOverlayCommandC = this.commandState.c();
        if (this.mainScope.e()) {
            return phoneSportOverlayCommandC != null ? z(phoneSportOverlayCommandC) : v();
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.mge
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ahe.y(booleanRef, phoneSportOverlayCommandC, this, countDownLatch);
            }
        });
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(countDownLatch.await(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        boolean zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
        if (!zBooleanValue) {
            f2b.g("PhoneSportFloat", "dismiss timed out waiting for owner thread");
        }
        return zBooleanValue && booleanRef.element;
    }

    public final boolean z(PhoneSportOverlayCommand command) {
        if (this.commandState.a(command) && !command.getDesiredVisible()) {
            if (v()) {
                f2b.o("PhoneSportFloat", "float dismissed, generation=" + command.getGeneration());
                return true;
            }
            f2b.g("PhoneSportFloat", "float dismiss pending retry, generation=" + command.getGeneration());
        }
        return false;
    }
}
