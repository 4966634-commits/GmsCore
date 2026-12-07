package com.heytap.sports.cast.floatwindow;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.WindowManager;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.cast.floatwindow.a;
import com.heytap.sports.cast.floatwindow.b;
import com.heytap.sports.cast.floatwindow.i;
import com.oplus.aiunit.vision.DesktopSafeInsetsPx;
import com.oplus.aiunit.vision.DragClampContext;
import com.oplus.aiunit.vision.FloatWindowDragClampRanges;
import com.oplus.aiunit.vision.f18;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g18;
import com.oplus.aiunit.vision.qz7;
import com.oplus.aiunit.vision.t08;
import com.oplus.aiunit.vision.tz7;
import com.oplus.aiunit.vision.u08;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\bJC\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u0003\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\bJ\u0017\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#JQ\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110,2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010*\u001a\u00020\u00192\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u0004\u0018\u00010&¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b3\u00102J\u001d\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0006¢\u0006\u0004\b8\u0010\bJ\u0015\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0019¢\u0006\u0004\b:\u0010#Ji\u0010B\u001a\u00020&2\u0006\u0010;\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u00112\b\b\u0002\u0010>\u001a\u00020\u00192\b\b\u0002\u0010?\u001a\u00020\u00192\n\b\u0002\u0010@\u001a\u0004\u0018\u0001042\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bB\u0010CJA\u0010F\u001a\u00020&2\u0006\u0010E\u001a\u00020D2\b\b\u0002\u0010>\u001a\u00020\u00192\b\b\u0002\u0010?\u001a\u00020\u00192\n\b\u0002\u0010@\u001a\u0004\u0018\u0001042\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010JR\u0016\u0010N\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010JR\u0018\u0010P\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010JR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010JR\u0016\u0010R\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0016\u0010T\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010MR\u0018\u0010U\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010JR\u0018\u0010V\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010JR\u0018\u0010W\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010JR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010JR\u0016\u0010\\\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010[¨\u0006]"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/l;", "", "Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", CmcdData.STREAMING_FORMAT_HLS, "<init>", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)V", "", "o", "()V", "n", "", "dx", "dy", CmcdData.STREAM_TYPE_LIVE, "(FF)V", "Landroid/view/WindowManager$LayoutParams;", "lp", "", "screenH", "density", "scale", "beforeTransY", "b", "(Landroid/view/WindowManager$LayoutParams;FIFFF)V", "f", "", "horizontalAlreadyClamped", "verticalAlreadyClamped", "intendedScreenXOverride", "intendedScreenYOverride", "persistRatio", "(ZZLjava/lang/Integer;Ljava/lang/Integer;Z)V", TtmlNode.TAG_P, "fromDisplayChange", "r", "(Z)V", "ratioX", "ratioY", "Lcom/oplus/aiunit/vision/rz7;", "targetRanges", "", "reason", "windowYIsScreenCoordinate", "layoutMinusScreenYOverride", "Lkotlin/Pair;", "d", "(FFLcom/oplus/aiunit/vision/rz7;Ljava/lang/String;ZLjava/lang/Integer;)Lkotlin/Pair;", "g", "()Lcom/oplus/aiunit/vision/rz7;", "q", "(Ljava/lang/String;)V", "k", "Lcom/heytap/sports/cast/floatwindow/a$a;", "bounds", "j", "(Lcom/heytap/sports/cast/floatwindow/a$a;Ljava/lang/String;)V", "e", DownloadService.KEY_FOREGROUND, "c", "screenW", "offsetY", "windowHeightPx", "ignoreVideoClamp", "forceVideoClamp", "videoBoundsOverride", "layoutMinusOverride", CmcdData.STREAMING_FORMAT_SS, "(IIFFIIZZLcom/heytap/sports/cast/floatwindow/a$a;Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/rz7;", "Lcom/oplus/aiunit/vision/mk6;", "context", "t", "(Lcom/oplus/aiunit/vision/mk6;ZZLcom/heytap/sports/cast/floatwindow/a$a;Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/rz7;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "Ljava/lang/Integer;", "dragAnchorScreenX", "dragAnchorLayoutX", "I", "dragAccumulatedDx", "dragAnchorScreenY", "dragAnchorLayoutY", "dragAnchorVisualScreenY", "dragAccumulatedDy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "dragDiagSeq", "dragDiagPrevLpX", "dragDiagPrevLpY", "dragDiagPrevScreenX", CmcdData.OBJECT_TYPE_MANIFEST, "dragDiagPrevScreenY", "", "J", "dragDiagPrevUptimeMs", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowDragController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowDragController.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowDragController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1244:1\n1#2:1245\n*E\n"})
/* loaded from: classes7.dex */
public final class l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SportFloatWindowHelper h;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Integer dragAnchorScreenX;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Integer dragAnchorLayoutX;

    /* renamed from: d, reason: from kotlin metadata */
    public int dragAccumulatedDx;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Integer dragAnchorScreenY;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Integer dragAnchorLayoutY;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Integer dragAnchorVisualScreenY;

    /* renamed from: h, reason: from kotlin metadata */
    public int dragAccumulatedDy;

    /* renamed from: i, reason: from kotlin metadata */
    public int dragDiagSeq;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Integer dragDiagPrevLpX;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Integer dragDiagPrevLpY;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Integer dragDiagPrevScreenX;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Integer dragDiagPrevScreenY;

    /* renamed from: n, reason: from kotlin metadata */
    public long dragDiagPrevUptimeMs;

    public l(@NotNull SportFloatWindowHelper h) {
        Intrinsics.checkNotNullParameter(h, "h");
        this.h = h;
    }

    public static /* synthetic */ void i(l lVar, boolean z, boolean z2, Integer num, Integer num2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        lVar.h(z, z2, num, num2, z3);
    }

    public static final void m(l lVar, SportFloatWindowHelper sportFloatWindowHelper, int i, int i2, int i3, int i4) {
        if (lVar.dragAnchorScreenX == null) {
            return;
        }
        int iS = n.S(sportFloatWindowHelper);
        int iT = n.T(sportFloatWindowHelper);
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams != null) {
            int i5 = layoutParams.x;
            WindowManager.LayoutParams layoutParams2 = sportFloatWindowHelper.getLayoutParams();
            if (layoutParams2 != null) {
                f2b.o("SportFloatWindowHelper", "dragDiagPost: seq=" + i2 + " targetSX=" + i + " lp=(" + i5 + Consistents.CONTACT_DOS + layoutParams2.y + ") screen=(" + iS + Consistents.CONTACT_DOS + iT + ") lagX=" + (iS - i) + " layoutMinus=" + (i5 - iS) + " vsAfterFrame screenWas=(" + i3 + Consistents.CONTACT_DOS + i4 + ") deltaScreenPost=(" + (iS - i3) + Consistents.CONTACT_DOS + (iT - i4) + ")");
            }
        }
    }

    public final void b(@NotNull WindowManager.LayoutParams lp, float dy, int screenH, float density, float scale, float beforeTransY) {
        float f;
        float fC;
        Intrinsics.checkNotNullParameter(lp, "lp");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView == null) {
            lp.y += (int) dy;
            return;
        }
        String strL = n.l(sportFloatWindowHelper);
        b bVar = b.a;
        boolean zC = bVar.c(strL);
        if (zC) {
            f = scale;
            fC = n.c(sportFloatWindowHelper, screenH, density, f);
        } else {
            f = scale;
            fC = 0.0f;
        }
        float f2 = fC;
        boolean z = zC && n.v(sportFloatWindowHelper, screenH, density, f, 0, 8, null);
        b.Result resultA = bVar.a(dy, beforeTransY, f2, z, zC);
        if (resultA.getTranslationY() != beforeTransY || resultA.getLayoutYDelta() != 0) {
            f2b.o("SportFloatWindowHelper", "collapsedVerticalDrag: dy=" + dy + " beforeTy=" + beforeTransY + " -> " + resultA.getTranslationY() + ", layoutYDelta=" + resultA.getLayoutYDelta() + ", wmAtBottom=" + z + ", budget=" + f2 + ", clamp=" + strL + ", useBottomTy=" + zC);
        }
        composeView.setTranslationY(resultA.getTranslationY());
        lp.y += resultA.getLayoutYDelta();
    }

    public final void c(boolean foreground) {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        boolean zBooleanValue = sportFloatWindowHelper.T0().getValue().booleanValue();
        f2b.o("SportFloatWindowHelper", "applyCourseActivityForegroundState: " + zBooleanValue + "->" + foreground + ", clamp=" + n.l(sportFloatWindowHelper) + ", ratio=" + n.G(sportFloatWindowHelper));
        if (zBooleanValue && !foreground) {
            sportFloatWindowHelper.U("courseActivityBackground");
            sportFloatWindowHelper.s1("course_activity_background");
            Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
            if (pairJ0 != null && f18.a.b(pairJ0.getFirst().intValue(), pairJ0.getSecond().intValue())) {
                sportFloatWindowHelper.V1(true);
                f2b.o("SportFloatWindowHelper", "course background: defer desktop reapply until portrait size=" + pairJ0);
            }
        }
        if (foreground && !zBooleanValue) {
            n.M(sportFloatWindowHelper, "courseActivityForeground_entry");
        }
        if (foreground && sportFloatWindowHelper.W0().getValue().booleanValue()) {
            t08.l(sportFloatWindowHelper, "course foreground -> snap collapse");
            sportFloatWindowHelper.l2("course_foreground");
        }
        sportFloatWindowHelper.T0().setValue(Boolean.valueOf(foreground));
        SportFloatWindowHelper.m1(sportFloatWindowHelper, "courseActivityForeground", false, 2, null);
        if (!foreground || zBooleanValue) {
            if (sportFloatWindowHelper.Z0() && foreground) {
                sportFloatWindowHelper.i1("courseActivityForeground");
                return;
            }
            return;
        }
        f2b.o("SportFloatWindowHelper", "applyCourseActivityForegroundState: entry, reapply with safe desktop clamp until plausible video bounds arrive");
        if (sportFloatWindowHelper.Z0()) {
            sportFloatWindowHelper.i1("courseActivityForeground_entry");
        }
    }

    @NotNull
    public final Pair<Integer, Integer> d(float ratioX, float ratioY, @NotNull FloatWindowDragClampRanges targetRanges, @NotNull String reason, boolean windowYIsScreenCoordinate, @Nullable Integer layoutMinusScreenYOverride) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(targetRanges, "targetRanges");
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null) {
            return TuplesKt.to(0, null);
        }
        Pair<Integer, Integer> pairD = n.d(sportFloatWindowHelper);
        Pair<Integer, Integer> pairB = g18.a.b(ratioX, ratioY, targetRanges, windowYIsScreenCoordinate ? pairD.getSecond().intValue() : tz7.a.d());
        int iIntValue = pairB.component1().intValue();
        int iIntValue2 = pairB.component2().intValue();
        Pair<Integer, Integer> pairP = windowYIsScreenCoordinate ? n.P(sportFloatWindowHelper, iIntValue, iIntValue2) : TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        int iIntValue3 = pairP.component1().intValue();
        int iIntValue4 = pairP.component2().intValue();
        int iS = n.S(sportFloatWindowHelper);
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null) {
            composeView.setTranslationX(0.0f);
        }
        int iA = n.a(sportFloatWindowHelper, iIntValue3);
        if (windowYIsScreenCoordinate && !sportFloatWindowHelper.W0().getValue().booleanValue() && pairD.getSecond().intValue() == 0) {
            Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
            if (pairJ0 == null) {
                layoutParams.y = iIntValue4;
                ComposeView composeView2 = sportFloatWindowHelper.getComposeView();
                if (composeView2 != null) {
                    composeView2.setTranslationY(0.0f);
                }
                return TuplesKt.to(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4));
            }
            int iIntValue5 = pairJ0.component2().intValue();
            float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
            float fM = sportFloatWindowHelper.M();
            int iD = n.D(sportFloatWindowHelper, iIntValue5, f, fM);
            i iVar = i.a;
            i.Result resultE = iVar.e(o.a.d(iIntValue4, targetRanges.getMinWindowY(), targetRanges.getMaxWindowY()), targetRanges.getMinWindowY(), targetRanges.getMaxWindowY(), iD, iVar.d(n.g(sportFloatWindowHelper, fM, f), n.i(sportFloatWindowHelper, fM, f)));
            layoutParams.y = resultE.getLayoutY();
            ComposeView composeView3 = sportFloatWindowHelper.getComposeView();
            if (composeView3 != null) {
                composeView3.setTranslationY(resultE.getTranslationY());
            }
            numValueOf = Integer.valueOf(resultE.getIntendedScreenY());
        } else {
            ComposeView composeView4 = sportFloatWindowHelper.getComposeView();
            if (composeView4 != null) {
                composeView4.setTranslationY(0.0f);
            }
            Pair<Integer, Integer> pairJ02 = sportFloatWindowHelper.j0();
            if (pairJ02 != null) {
                iIntValue4 = tz7.a.f(iIntValue4, layoutMinusScreenYOverride != null ? layoutMinusScreenYOverride.intValue() : n.x(sportFloatWindowHelper, pairJ02.getSecond().intValue(), sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density, sportFloatWindowHelper.M()));
            }
            layoutParams.y = iIntValue4;
            numValueOf = null;
        }
        int i = layoutParams.y;
        ComposeView composeView5 = sportFloatWindowHelper.getComposeView();
        f2b.o("SportFloatWindowHelper", "applyPositionForRatio: reason=" + reason + ", ratio=(" + ratioX + Consistents.CONTACT_DOS + ratioY + "), data=(" + iIntValue + Consistents.CONTACT_DOS + iIntValue2 + "), screenWindowX=" + iIntValue3 + ", layoutX=" + iA + " (screenBeforeX=" + iS + "), windowY=" + i + ", intendedScreenY=" + numValueOf + ", ty=" + (composeView5 != null ? Float.valueOf(composeView5.getTranslationY()) : null) + ", screenY=" + windowYIsScreenCoordinate + ", target=" + targetRanges);
        try {
            ComposeView composeView6 = sportFloatWindowHelper.getComposeView();
            if (composeView6 != null) {
                sportFloatWindowHelper.getWindowManager().updateViewLayout(composeView6, layoutParams);
            }
        } catch (Exception e) {
            f2b.g("SportFloatWindowHelper", "applyPositionForRatio updateLayout failed: " + e.getMessage());
        }
        return TuplesKt.to(Integer.valueOf(iIntValue3), numValueOf);
    }

    public final void e() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (sportFloatWindowHelper.Z0()) {
            SportFloatWindowHelper.n2(sportFloatWindowHelper, false, null, 0, false, 15, null);
            WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            Pair<Integer, Integer> pairK2 = sportFloatWindowHelper.k2();
            int iIntValue = pairK2.component1().intValue();
            int iIntValue2 = pairK2.component2().intValue();
            layoutParams.x = iIntValue;
            layoutParams.y = iIntValue2;
            sportFloatWindowHelper.Z1(null);
            try {
                ComposeView composeView = sportFloatWindowHelper.getComposeView();
                if (composeView != null) {
                    sportFloatWindowHelper.getWindowManager().updateViewLayout(composeView, layoutParams);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                f2b.g("SportFloatWindowHelper", "applySingleAppCastPosition failed: " + e.getMessage());
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final void f() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        ValueAnimator layoutOnlyAnimator = sportFloatWindowHelper.getLayoutOnlyAnimator();
        if (layoutOnlyAnimator != null) {
            layoutOnlyAnimator.removeAllListeners();
        }
        ValueAnimator layoutOnlyAnimator2 = sportFloatWindowHelper.getLayoutOnlyAnimator();
        if (layoutOnlyAnimator2 != null) {
            layoutOnlyAnimator2.cancel();
        }
        sportFloatWindowHelper.Q1(null);
        sportFloatWindowHelper.t0().setValue(null);
        sportFloatWindowHelper.k0().setValue(Boolean.TRUE);
    }

    @Nullable
    public final FloatWindowDragClampRanges g() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        DragClampContext dragClampContextE = n.e(sportFloatWindowHelper);
        if (dragClampContextE == null) {
            return null;
        }
        return SportFloatWindowHelper.p1(sportFloatWindowHelper, dragClampContextE.getScreenW(), dragClampContextE.getScreenH(), dragClampContextE.getDensity(), dragClampContextE.getScale(), tz7.a.d(), n.n(sportFloatWindowHelper, dragClampContextE.getScale(), dragClampContextE.getDensity(), 0), true, false, null, 0, RendererCapabilities.DECODER_SUPPORT_MASK, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x060c A[Catch: Exception -> 0x0616, TRY_LEAVE, TryCatch #0 {Exception -> 0x0616, blocks: (B:105:0x0606, B:107:0x060c), top: B:114:0x0606 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0618 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0563  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(boolean horizontalAlreadyClamped, boolean verticalAlreadyClamped, @Nullable Integer intendedScreenXOverride, @Nullable Integer intendedScreenYOverride, boolean persistRatio) {
        Pair<Integer, Integer> pairJ0;
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        ComposeView composeView;
        int i5;
        int i6;
        int i7;
        boolean z;
        int i8;
        String str;
        String str2;
        int i9;
        int i10;
        String str3;
        float f2;
        boolean z2;
        int i11;
        float f3;
        int i12;
        int iX;
        WindowManager.LayoutParams layoutParams;
        int iIntValue;
        int iRoundToInt;
        tz7 tz7Var;
        int iIntValue2;
        ComposeView composeView2;
        float f4;
        int iY;
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        WindowManager.LayoutParams layoutParams2 = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams2 == null || (pairJ0 = sportFloatWindowHelper.j0()) == null) {
            return;
        }
        int iIntValue3 = pairJ0.component1().intValue();
        int iIntValue4 = pairJ0.component2().intValue();
        float f5 = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairD = n.d(sportFloatWindowHelper);
        int iN = n.n(sportFloatWindowHelper, fM, f5, pairD.getSecond().intValue());
        FloatWindowDragClampRanges floatWindowDragClampRangesP1 = SportFloatWindowHelper.p1(sportFloatWindowHelper, iIntValue3, iIntValue4, f5, fM, pairD.getSecond().intValue(), iN, false, false, null, null, 960, null);
        Pair<Integer, Integer> pairQ = n.Q(sportFloatWindowHelper, floatWindowDragClampRangesP1.getMinDataX(), floatWindowDragClampRangesP1.getMaxDataX(), pairD.getFirst().intValue());
        int iIntValue5 = pairQ.component1().intValue();
        int iIntValue6 = pairQ.component2().intValue();
        int i13 = layoutParams2.x;
        int i14 = layoutParams2.y;
        ComposeView composeView3 = sportFloatWindowHelper.getComposeView();
        float translationY = composeView3 != null ? composeView3.getTranslationY() : 0.0f;
        int iS = n.S(sportFloatWindowHelper);
        int iA = u08.a.a(iS, sportFloatWindowHelper.getPendingTeleportIntendedScreenX());
        int iT = n.T(sportFloatWindowHelper);
        int i15 = i13 - iS;
        String strL = n.l(sportFloatWindowHelper);
        boolean zAreEqual = Intrinsics.areEqual(strL, MimeTypes.BASE_TYPE_VIDEO);
        if (!horizontalAlreadyClamped) {
            n.a(sportFloatWindowHelper, o.a.d(iA, iIntValue5, iIntValue6));
        }
        if (verticalAlreadyClamped) {
            i = i14;
        } else if (zAreEqual) {
            int iRoundToInt2 = iT + MathKt.roundToInt(translationY);
            i = i14;
            int iD = o.a.d(intendedScreenYOverride != null ? intendedScreenYOverride.intValue() : iRoundToInt2, floatWindowDragClampRangesP1.getMinWindowY(), floatWindowDragClampRangesP1.getMaxWindowY());
            int iD2 = n.D(sportFloatWindowHelper, iIntValue4, f5, fM);
            i iVar = i.a;
            i.Result resultB = iVar.b(iT, layoutParams2.y, iRoundToInt2, iD - iRoundToInt2, floatWindowDragClampRangesP1.getMinWindowY(), floatWindowDragClampRangesP1.getMaxWindowY(), iD2, iVar.d(n.g(sportFloatWindowHelper, fM, f5), n.i(sportFloatWindowHelper, fM, f5)));
            layoutParams2.y = resultB.getLayoutY();
            if (composeView3 != null) {
                composeView3.setTranslationY(resultB.getTranslationY());
            }
            iT = iT;
        } else {
            i = i14;
            layoutParams2.y = o.a.d(layoutParams2.y, floatWindowDragClampRangesP1.getMinWindowY(), floatWindowDragClampRangesP1.getMaxWindowY());
        }
        if (sportFloatWindowHelper.W0().getValue().booleanValue() || pairD.getSecond().intValue() != 0 || composeView3 == null) {
            i2 = iA;
            i3 = i15;
            i4 = iIntValue6;
        } else if (zAreEqual) {
            int iD3 = n.D(sportFloatWindowHelper, iIntValue4, f5, fM);
            i iVar2 = i.a;
            i2 = iA;
            i3 = i15;
            float fC = iVar2.c(floatWindowDragClampRangesP1.getMaxWindowY(), iD3, iVar2.d(n.g(sportFloatWindowHelper, fM, f5), n.i(sportFloatWindowHelper, fM, f5)));
            float fCoerceIn = RangesKt.coerceIn(composeView3.getTranslationY(), 0.0f, fC);
            if (fCoerceIn == composeView3.getTranslationY()) {
                i4 = iIntValue6;
            } else {
                float translationY2 = composeView3.getTranslationY();
                StringBuilder sb = new StringBuilder();
                i4 = iIntValue6;
                sb.append("clampTrans: video before=");
                sb.append(translationY2);
                sb.append(", after=");
                sb.append(fCoerceIn);
                sb.append(", budget=");
                sb.append(fC);
                t08.l(sportFloatWindowHelper, sb.toString());
            }
            composeView3.setTranslationY(fCoerceIn);
        } else {
            i2 = iA;
            i3 = i15;
            i4 = iIntValue6;
            if (b.a.c(strL)) {
                float f6 = translationY;
                float fC2 = n.c(sportFloatWindowHelper, iIntValue4, f5, fM);
                float fCoerceIn2 = RangesKt.coerceIn(f6, 0.0f, fC2);
                if (fCoerceIn2 != f6) {
                    t08.l(sportFloatWindowHelper, "clampTrans: before=" + f6 + ", after=" + fCoerceIn2 + ", budget=" + fC2);
                }
                composeView3.setTranslationY(fCoerceIn2);
            } else {
                if (translationY != 0.0f) {
                    t08.l(sportFloatWindowHelper, "clampTrans: clear leftover ty=" + translationY + " clamp=" + strL);
                }
                composeView3.setTranslationY(0.0f);
            }
        }
        int i16 = layoutParams2.x;
        if (i13 != i16) {
            int minDataX = floatWindowDragClampRangesP1.getMinDataX();
            int maxDataX = floatWindowDragClampRangesP1.getMaxDataX();
            composeView = composeView3;
            StringBuilder sb2 = new StringBuilder();
            f = fM;
            sb2.append("clampX: before=");
            sb2.append(i13);
            sb2.append(", after=");
            sb2.append(i16);
            sb2.append(", screenXRange=[");
            sb2.append(iIntValue5);
            sb2.append(Consistents.CONTACT_DOS);
            i6 = i4;
            sb2.append(i6);
            sb2.append("], layoutMinusScreenX=");
            i5 = i3;
            sb2.append(i5);
            sb2.append(", screenBeforeX=");
            i7 = i13;
            sb2.append(i2);
            sb2.append(", dataXScreen=[");
            sb2.append(minDataX);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(maxDataX);
            sb2.append("], horizontalAlreadyClamped=");
            sb2.append(horizontalAlreadyClamped);
            t08.l(sportFloatWindowHelper, sb2.toString());
        } else {
            f = fM;
            composeView = composeView3;
            i5 = i3;
            i6 = i4;
            i7 = i13;
        }
        int i17 = layoutParams2.y;
        int i18 = i;
        if (i18 != i17) {
            int minWindowY = floatWindowDragClampRangesP1.getMinWindowY();
            str = ", screenBeforeX=";
            int maxWindowY = floatWindowDragClampRangesP1.getMaxWindowY();
            i10 = i5;
            int top = n.m(sportFloatWindowHelper, iIntValue4, f5).getTop();
            if (zAreEqual || Intrinsics.areEqual(strL, "video-stale")) {
                str2 = "], layoutMinusScreenX=";
                f4 = f;
                iY = n.y(sportFloatWindowHelper);
            } else {
                str2 = "], layoutMinusScreenX=";
                f4 = f;
                iY = n.x(sportFloatWindowHelper, iIntValue4, f5, f4);
            }
            i8 = i6;
            int i19 = iY;
            i11 = iIntValue5;
            int iT2 = n.T(sportFloatWindowHelper);
            int maxWindowY2 = floatWindowDragClampRangesP1.getMaxWindowY();
            str3 = Consistents.CONTACT_DOS;
            int i20 = maxWindowY2 - i18;
            f2 = f4;
            StringBuilder sb3 = new StringBuilder();
            i9 = iIntValue4;
            sb3.append("clampY: before=");
            sb3.append(i18);
            sb3.append(", after=");
            sb3.append(i17);
            sb3.append(", minWindowY=");
            sb3.append(minWindowY);
            sb3.append(", maxWindowY=");
            sb3.append(maxWindowY);
            sb3.append(", safeTopScreen=");
            sb3.append(top);
            sb3.append(", layoutMinusScreen=");
            sb3.append(i19);
            sb3.append(", screenY=");
            sb3.append(iT2);
            sb3.append(", distBefore=");
            sb3.append(i20);
            sb3.append(", verticalAlreadyClamped=");
            z = verticalAlreadyClamped;
            sb3.append(z);
            sb3.append(", video=");
            z2 = zAreEqual;
            sb3.append(z2);
            t08.l(sportFloatWindowHelper, sb3.toString());
        } else {
            z = verticalAlreadyClamped;
            i8 = i6;
            str = ", screenBeforeX=";
            str2 = "], layoutMinusScreenX=";
            i9 = iIntValue4;
            i10 = i5;
            str3 = Consistents.CONTACT_DOS;
            f2 = f;
            z2 = zAreEqual;
            i11 = iIntValue5;
        }
        if (!z2 && !Intrinsics.areEqual(strL, "video-stale")) {
            f3 = f2;
            i12 = i9;
            iX = n.x(sportFloatWindowHelper, i12, f5, f3);
            Integer second = pairD.getSecond();
            int minDataX2 = floatWindowDragClampRangesP1.getMinDataX();
            int maxDataX2 = floatWindowDragClampRangesP1.getMaxDataX();
            int minWindowY2 = floatWindowDragClampRangesP1.getMinWindowY();
            int maxWindowY3 = floatWindowDragClampRangesP1.getMaxWindowY();
            Float fValueOf = composeView == null ? Float.valueOf(composeView.getTranslationY()) : null;
            a.VideoBoundsPx courseVideoDragBoundsPx = sportFloatWindowHelper.getCourseVideoDragBoundsPx();
            boolean z3 = z2;
            Boolean value = sportFloatWindowHelper.W0().getValue();
            StringBuilder sb4 = new StringBuilder();
            sb4.append("clampAndPersist: screen=");
            sb4.append(iIntValue3);
            sb4.append("x");
            sb4.append(i12);
            sb4.append(", clamp=");
            sb4.append(strL);
            sb4.append(", scale=");
            sb4.append(f3);
            sb4.append(", offsetY=");
            sb4.append(second);
            sb4.append(", verticalSpanH=");
            sb4.append(iN);
            sb4.append(", dataX=[");
            sb4.append(minDataX2);
            String str4 = str3;
            sb4.append(str4);
            sb4.append(maxDataX2);
            sb4.append("], screenXRange=[");
            sb4.append(i11);
            sb4.append(str4);
            sb4.append(i8);
            sb4.append(str2);
            int i21 = i10;
            sb4.append(i21);
            sb4.append(str);
            int i22 = i2;
            sb4.append(i22);
            sb4.append(", horizontalAlreadyClamped=");
            sb4.append(horizontalAlreadyClamped);
            sb4.append(", verticalAlreadyClamped=");
            sb4.append(z);
            sb4.append(", windowY=[");
            sb4.append(minWindowY2);
            sb4.append(str4);
            sb4.append(maxWindowY3);
            sb4.append("], layoutMinusScreenY=");
            sb4.append(iX);
            sb4.append(", screenBeforeY=");
            int i23 = iT;
            sb4.append(i23);
            sb4.append(", ty=");
            sb4.append(fValueOf);
            sb4.append(", intendedY=");
            sb4.append(intendedScreenYOverride);
            sb4.append(", courseVideoBounds=");
            sb4.append(courseVideoDragBoundsPx);
            sb4.append(", expanded=");
            sb4.append(value);
            sb4.append(", windowBefore=(");
            int i24 = i7;
            sb4.append(i24);
            sb4.append(str4);
            sb4.append(i18);
            sb4.append(")");
            f2b.o("SportFloatWindowHelper", sb4.toString());
            if (intendedScreenXOverride == null) {
                iIntValue = intendedScreenXOverride.intValue();
                layoutParams = layoutParams2;
            } else {
                layoutParams = layoutParams2;
                iIntValue = i22 + (layoutParams.x - i24);
            }
            if (intendedScreenYOverride == null) {
                iRoundToInt = intendedScreenYOverride.intValue();
            } else if (z3) {
                iRoundToInt = i23 + MathKt.roundToInt(composeView != null ? composeView.getTranslationY() : 0.0f);
            } else {
                iRoundToInt = layoutParams.y;
            }
            Pair<Integer, Integer> pairJ = n.j(sportFloatWindowHelper, iIntValue, iRoundToInt);
            int iIntValue7 = pairJ.component1().intValue();
            int iIntValue8 = pairJ.component2().intValue();
            tz7Var = tz7.a;
            if (tz7Var.h(strL, sportFloatWindowHelper.getPendingTeleportIntendedScreenX(), Integer.valueOf(iS), persistRatio)) {
                f2b.o("SportFloatWindowHelper", "clampAndPersist skip persist: clamp=" + strL + " data=(" + iIntValue7 + str4 + iIntValue8 + ") windowAfter=(" + layoutParams.x + str4 + layoutParams.y + ") liveScreenX=" + iS + " pendingX=" + sportFloatWindowHelper.getPendingTeleportIntendedScreenX() + " ranges=" + floatWindowDragClampRangesP1);
            } else {
                FloatWindowDragClampRanges floatWindowDragClampRanges = floatWindowDragClampRangesP1;
                FloatWindowPositionMode floatWindowPositionModeG = tz7Var.g(strL);
                if (floatWindowPositionModeG == FloatWindowPositionMode.DESKTOP) {
                    int iD4 = tz7Var.d();
                    int iB = tz7Var.b(iRoundToInt, iX);
                    FloatWindowDragClampRanges floatWindowDragClampRangesG = g();
                    if (floatWindowDragClampRangesG != null) {
                        floatWindowDragClampRanges = floatWindowDragClampRangesG;
                    }
                    iIntValue8 = iB;
                    iIntValue2 = iD4;
                    iIntValue7 = iIntValue;
                } else {
                    iIntValue2 = pairD.getSecond().intValue();
                }
                Pair<Float, Float> pairD2 = g18.a.d(iIntValue7, iIntValue8, floatWindowDragClampRanges, floatWindowDragClampRanges, iIntValue2);
                float fFloatValue = pairD2.component1().floatValue();
                float fFloatValue2 = pairD2.component2().floatValue();
                n.F(sportFloatWindowHelper, floatWindowPositionModeG, fFloatValue, fFloatValue2);
                f2b.o("SportFloatWindowHelper", "clampAndPersist persist: mode=" + floatWindowPositionModeG + " ratio=(" + fFloatValue + str4 + fFloatValue2 + ") data=(" + iIntValue7 + str4 + iIntValue8 + ") windowAfter=(" + layoutParams.x + str4 + layoutParams.y + ") intendedScreenX=" + iIntValue + " layoutMinusScreenX=" + i21);
            }
            try {
                composeView2 = sportFloatWindowHelper.getComposeView();
                if (composeView2 == null) {
                    sportFloatWindowHelper.getWindowManager().updateViewLayout(composeView2, layoutParams);
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
            } catch (Exception e) {
                f2b.g("SportFloatWindowHelper", "clampAndPersist updateLayout failed: " + e.getMessage());
                Unit unit2 = Unit.INSTANCE;
                return;
            }
        }
        iX = n.y(sportFloatWindowHelper);
        f3 = f2;
        i12 = i9;
        Integer second2 = pairD.getSecond();
        int minDataX22 = floatWindowDragClampRangesP1.getMinDataX();
        int maxDataX22 = floatWindowDragClampRangesP1.getMaxDataX();
        int minWindowY22 = floatWindowDragClampRangesP1.getMinWindowY();
        int maxWindowY32 = floatWindowDragClampRangesP1.getMaxWindowY();
        if (composeView == null) {
        }
        a.VideoBoundsPx courseVideoDragBoundsPx2 = sportFloatWindowHelper.getCourseVideoDragBoundsPx();
        boolean z32 = z2;
        Boolean value2 = sportFloatWindowHelper.W0().getValue();
        StringBuilder sb42 = new StringBuilder();
        sb42.append("clampAndPersist: screen=");
        sb42.append(iIntValue3);
        sb42.append("x");
        sb42.append(i12);
        sb42.append(", clamp=");
        sb42.append(strL);
        sb42.append(", scale=");
        sb42.append(f3);
        sb42.append(", offsetY=");
        sb42.append(second2);
        sb42.append(", verticalSpanH=");
        sb42.append(iN);
        sb42.append(", dataX=[");
        sb42.append(minDataX22);
        String str42 = str3;
        sb42.append(str42);
        sb42.append(maxDataX22);
        sb42.append("], screenXRange=[");
        sb42.append(i11);
        sb42.append(str42);
        sb42.append(i8);
        sb42.append(str2);
        int i212 = i10;
        sb42.append(i212);
        sb42.append(str);
        int i222 = i2;
        sb42.append(i222);
        sb42.append(", horizontalAlreadyClamped=");
        sb42.append(horizontalAlreadyClamped);
        sb42.append(", verticalAlreadyClamped=");
        sb42.append(z);
        sb42.append(", windowY=[");
        sb42.append(minWindowY22);
        sb42.append(str42);
        sb42.append(maxWindowY32);
        sb42.append("], layoutMinusScreenY=");
        sb42.append(iX);
        sb42.append(", screenBeforeY=");
        int i232 = iT;
        sb42.append(i232);
        sb42.append(", ty=");
        sb42.append(fValueOf);
        sb42.append(", intendedY=");
        sb42.append(intendedScreenYOverride);
        sb42.append(", courseVideoBounds=");
        sb42.append(courseVideoDragBoundsPx2);
        sb42.append(", expanded=");
        sb42.append(value2);
        sb42.append(", windowBefore=(");
        int i242 = i7;
        sb42.append(i242);
        sb42.append(str42);
        sb42.append(i18);
        sb42.append(")");
        f2b.o("SportFloatWindowHelper", sb42.toString());
        if (intendedScreenXOverride == null) {
        }
        if (intendedScreenYOverride == null) {
        }
        Pair<Integer, Integer> pairJ2 = n.j(sportFloatWindowHelper, iIntValue, iRoundToInt);
        int iIntValue72 = pairJ2.component1().intValue();
        int iIntValue82 = pairJ2.component2().intValue();
        tz7Var = tz7.a;
        if (tz7Var.h(strL, sportFloatWindowHelper.getPendingTeleportIntendedScreenX(), Integer.valueOf(iS), persistRatio)) {
        }
        composeView2 = sportFloatWindowHelper.getComposeView();
        if (composeView2 == null) {
        }
    }

    public final void j(@NotNull a.VideoBoundsPx bounds, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        sportFloatWindowHelper.D1(bounds);
        DragClampContext dragClampContextE = n.e(sportFloatWindowHelper);
        f2b.o("SportFloatWindowHelper", "enterCourseVideoClampMode: bounds=" + bounds + ", reason=" + reason);
        if (!sportFloatWindowHelper.Z0() || dragClampContextE == null) {
            f2b.v("SportFloatWindowHelper", "enterCourseVideoClampMode skipped: isShowing=" + sportFloatWindowHelper.Z0() + ", context=" + dragClampContextE);
            return;
        }
        if (!n.b(sportFloatWindowHelper, bounds, dragClampContextE.getScreenW(), dragClampContextE.getScreenH())) {
            sportFloatWindowHelper.X1(true);
            f2b.v("SportFloatWindowHelper", "enterCourseVideoClampMode deferred: bounds not plausible for screen=" + dragClampContextE.getScreenW() + "x" + dragClampContextE.getScreenH());
            return;
        }
        sportFloatWindowHelper.X1(false);
        sportFloatWindowHelper.Z1(null);
        FloatWindowDragClampRanges floatWindowDragClampRangesQ1 = SportFloatWindowHelper.q1(sportFloatWindowHelper, dragClampContextE, false, true, bounds, null, 18, null);
        FloatWindowPositionMode floatWindowPositionMode = FloatWindowPositionMode.COURSE_VIDEO;
        Pair<Float, Float> pairH = n.H(sportFloatWindowHelper, floatWindowPositionMode, floatWindowDragClampRangesQ1, dragClampContextE.getOffsetY());
        float fFloatValue = pairH.component1().floatValue();
        float fFloatValue2 = pairH.component2().floatValue();
        f2b.o("SportFloatWindowHelper", "enterCourseVideoClampMode apply: courseRatio=(" + fFloatValue + Consistents.CONTACT_DOS + fFloatValue2 + "), hasCourseRatio=" + n.t(sportFloatWindowHelper, floatWindowPositionMode));
        Pair pairX = SportFloatWindowHelper.x(sportFloatWindowHelper, fFloatValue, fFloatValue2, floatWindowDragClampRangesQ1, reason, true, null, 32, null);
        int iIntValue = ((Number) pairX.component1()).intValue();
        Integer num = (Integer) pairX.component2();
        i(this, true, num != null, Integer.valueOf(iIntValue), num, false, 16, null);
        sportFloatWindowHelper.s1("enter_video_clamp_plausible");
    }

    public final void k(@NotNull String reason) {
        boolean z;
        a.VideoBoundsPx videoBoundsPx;
        SportFloatWindowHelper sportFloatWindowHelper;
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper2 = this.h;
        a.VideoBoundsPx courseVideoDragBoundsPx = sportFloatWindowHelper2.getCourseVideoDragBoundsPx();
        if (courseVideoDragBoundsPx == null) {
            return;
        }
        DragClampContext dragClampContextE = n.e(sportFloatWindowHelper2);
        if (dragClampContextE != null && f18.a.b(dragClampContextE.getScreenW(), dragClampContextE.getScreenH())) {
            sportFloatWindowHelper2.V1(true);
            n.J(sportFloatWindowHelper2, "exitCourseVideo:deferPortrait:" + reason);
            sportFloatWindowHelper2.Z1(null);
            ComposeView composeView = sportFloatWindowHelper2.getComposeView();
            if (composeView != null) {
                composeView.setTranslationY(0.0f);
            }
            sportFloatWindowHelper2.D1(null);
            sportFloatWindowHelper2.X1(false);
            f2b.o("SportFloatWindowHelper", "exitCourseVideoClampMode defer desktop reapply until portrait: reason=" + reason + ", screen=" + dragClampContextE.getScreenW() + "x" + dragClampContextE.getScreenH());
            return;
        }
        sportFloatWindowHelper2.V1(false);
        if (!sportFloatWindowHelper2.Z0() || dragClampContextE == null) {
            z = false;
            videoBoundsPx = null;
        } else {
            n.J(sportFloatWindowHelper2, "exitCourseVideo:" + reason);
            sportFloatWindowHelper2.Z1(null);
            ComposeView composeView2 = sportFloatWindowHelper2.getComposeView();
            if (composeView2 != null) {
                composeView2.setTranslationY(0.0f);
            }
            FloatWindowDragClampRanges floatWindowDragClampRangesG = g();
            if (floatWindowDragClampRangesG == null) {
                sportFloatWindowHelper = sportFloatWindowHelper2;
                floatWindowDragClampRangesG = SportFloatWindowHelper.q1(sportFloatWindowHelper, dragClampContextE, true, false, null, 0, 12, null);
            } else {
                sportFloatWindowHelper = sportFloatWindowHelper2;
            }
            Pair<Float, Float> pairH = n.H(sportFloatWindowHelper, FloatWindowPositionMode.DESKTOP, floatWindowDragClampRangesG, tz7.a.d());
            float fFloatValue = pairH.component1().floatValue();
            float fFloatValue2 = pairH.component2().floatValue();
            int screenW = dragClampContextE.getScreenW();
            int screenH = dragClampContextE.getScreenH();
            int minWindowY = floatWindowDragClampRangesG.getMinWindowY();
            int maxWindowY = floatWindowDragClampRangesG.getMaxWindowY();
            StringBuilder sb = new StringBuilder();
            FloatWindowDragClampRanges floatWindowDragClampRanges = floatWindowDragClampRangesG;
            sb.append("exitCourseVideoClampMode: reason=");
            sb.append(reason);
            sb.append(", desktopRatio=(");
            sb.append(fFloatValue);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(fFloatValue2);
            sb.append("), videoBounds=");
            sb.append(courseVideoDragBoundsPx);
            sb.append(", screen=");
            sb.append(screenW);
            sb.append("x");
            sb.append(screenH);
            sb.append(", desktopY=[");
            sb.append(minWindowY);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(maxWindowY);
            sb.append("]");
            f2b.o("SportFloatWindowHelper", sb.toString());
            Integer numValueOf = Integer.valueOf(n.K(sportFloatWindowHelper, dragClampContextE.getScreenH()));
            sportFloatWindowHelper2 = sportFloatWindowHelper;
            videoBoundsPx = null;
            z = false;
            Pair pairX = SportFloatWindowHelper.x(sportFloatWindowHelper2, fFloatValue, fFloatValue2, floatWindowDragClampRanges, reason, false, numValueOf, 16, null);
            int iIntValue = ((Number) pairX.component1()).intValue();
            Integer num = (Integer) pairX.component2();
            i(this, true, num != null, Integer.valueOf(iIntValue), num, false, 16, null);
            n.J(sportFloatWindowHelper2, "exitCourseVideo:afterApply");
        }
        sportFloatWindowHelper2.D1(videoBoundsPx);
        sportFloatWindowHelper2.X1(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(float dx, float dy) {
        Pair<Integer, Integer> pairJ0;
        SportFloatWindowHelper sportFloatWindowHelper;
        int i;
        int i2;
        int i3;
        ComposeView composeView;
        float f;
        String str;
        int i4;
        int i5;
        WindowManager.LayoutParams layoutParams;
        boolean z;
        Integer num;
        int i6;
        int i7;
        boolean z2;
        l lVar;
        int i8;
        i.Result result;
        ComposeView composeView2;
        ComposeView composeView3;
        WindowManager.LayoutParams layoutParams2;
        Integer num2;
        SportFloatWindowHelper sportFloatWindowHelper2 = this.h;
        if (sportFloatWindowHelper2.X0()) {
            t08.l(sportFloatWindowHelper2, "drag_blocked: layoutOnly running");
            return;
        }
        sportFloatWindowHelper2.B();
        WindowManager.LayoutParams layoutParams3 = sportFloatWindowHelper2.getLayoutParams();
        if (layoutParams3 == null || (pairJ0 = sportFloatWindowHelper2.j0()) == null) {
            return;
        }
        int iIntValue = pairJ0.component1().intValue();
        int iIntValue2 = pairJ0.component2().intValue();
        float f2 = sportFloatWindowHelper2.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper2.M();
        Pair<Integer, Integer> pairD = n.d(sportFloatWindowHelper2);
        ComposeView composeView4 = sportFloatWindowHelper2.getComposeView();
        float translationY = composeView4 != null ? composeView4.getTranslationY() : 0.0f;
        if (this.dragAnchorScreenX == null || this.dragAnchorLayoutX == null) {
            sportFloatWindowHelper2.e1();
        }
        Integer num3 = this.dragAnchorScreenX;
        Intrinsics.checkNotNull(num3);
        int iIntValue3 = num3.intValue();
        Integer num4 = this.dragAnchorLayoutX;
        Intrinsics.checkNotNull(num4);
        int iIntValue4 = num4.intValue();
        int i9 = (int) dx;
        this.dragAccumulatedDx += i9;
        FloatWindowDragClampRanges floatWindowDragClampRangesP1 = SportFloatWindowHelper.p1(sportFloatWindowHelper2, iIntValue, iIntValue2, f2, fM, pairD.getSecond().intValue(), n.n(sportFloatWindowHelper2, fM, f2, pairD.getSecond().intValue()), false, false, null, null, 960, null);
        Pair<Integer, Integer> pairQ = n.Q(sportFloatWindowHelper2, floatWindowDragClampRangesP1.getMinDataX(), floatWindowDragClampRangesP1.getMaxDataX(), pairD.getFirst().intValue());
        int iIntValue5 = pairQ.component1().intValue();
        int iIntValue6 = pairQ.component2().intValue();
        final int iD = o.a.d(iIntValue3 + this.dragAccumulatedDx, iIntValue5, iIntValue6);
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iS = n.S(sportFloatWindowHelper2);
        int iT = n.T(sportFloatWindowHelper2);
        int i10 = layoutParams3.x;
        int i11 = layoutParams3.y;
        float translationX = composeView4 != null ? composeView4.getTranslationX() : 0.0f;
        float translationY2 = composeView4 != null ? composeView4.getTranslationY() : 0.0f;
        layoutParams3.x = iIntValue4 + (iD - iIntValue3);
        float f3 = translationX;
        if (Intrinsics.areEqual(n.l(sportFloatWindowHelper2), MimeTypes.BASE_TYPE_VIDEO) && !sportFloatWindowHelper2.W0().getValue().booleanValue() && pairD.getSecond().intValue() == 0) {
            this.dragAccumulatedDy += (int) dy;
            int iD2 = n.D(sportFloatWindowHelper2, iIntValue2, f2, fM);
            i iVar = i.a;
            int iD3 = iVar.d(n.g(sportFloatWindowHelper2, fM, f2), n.i(sportFloatWindowHelper2, fM, f2));
            Integer num5 = this.dragAnchorScreenY;
            Intrinsics.checkNotNull(num5);
            int iIntValue7 = num5.intValue();
            Integer num6 = this.dragAnchorLayoutY;
            Intrinsics.checkNotNull(num6);
            int iIntValue8 = num6.intValue();
            Integer num7 = this.dragAnchorVisualScreenY;
            Intrinsics.checkNotNull(num7);
            i.Result resultB = iVar.b(iIntValue7, iIntValue8, num7.intValue(), this.dragAccumulatedDy, floatWindowDragClampRangesP1.getMinWindowY(), floatWindowDragClampRangesP1.getMaxWindowY(), iD2, iD3);
            layoutParams3.y = resultB.getLayoutY();
            if (composeView4 != null) {
                float translationY3 = resultB.getTranslationY();
                result = resultB;
                composeView2 = composeView4;
                composeView2.setTranslationY(translationY3);
            } else {
                result = resultB;
                composeView2 = composeView4;
            }
            Integer numValueOf = Integer.valueOf(result.getIntendedScreenY());
            if (dy == 0.0f && result.getTranslationY() == translationY) {
                composeView3 = composeView2;
                layoutParams2 = layoutParams3;
                sportFloatWindowHelper = sportFloatWindowHelper2;
                num2 = numValueOf;
                i = i10;
                i2 = i11;
                i3 = iS;
            } else {
                composeView3 = composeView2;
                int i12 = this.dragAccumulatedDy;
                int intendedScreenY = result.getIntendedScreenY();
                layoutParams2 = layoutParams3;
                int layoutY = result.getLayoutY();
                sportFloatWindowHelper = sportFloatWindowHelper2;
                float translationY4 = result.getTranslationY();
                num2 = numValueOf;
                int minWindowY = floatWindowDragClampRangesP1.getMinWindowY();
                i3 = iS;
                int maxWindowY = floatWindowDragClampRangesP1.getMaxWindowY();
                i2 = i11;
                StringBuilder sb = new StringBuilder();
                i = i10;
                sb.append("courseVideoVerticalDrag: dy=");
                sb.append(dy);
                sb.append(" accDy=");
                sb.append(i12);
                sb.append(" intendedY=");
                sb.append(intendedScreenY);
                sb.append(" layoutY=");
                sb.append(layoutY);
                sb.append(" ty=");
                sb.append(translationY4);
                sb.append(" yRange=[");
                sb.append(minWindowY);
                sb.append(Consistents.CONTACT_DOS);
                sb.append(maxWindowY);
                sb.append("] maxWm=");
                sb.append(iD2);
                sb.append(" maxTyInside=");
                sb.append(iD3);
                f2b.o("SportFloatWindowHelper", sb.toString());
            }
            composeView = composeView3;
            f = dy;
            str = "SportFloatWindowHelper";
            num = num2;
            i4 = iIntValue3;
            i5 = iIntValue4;
            z = true;
            layoutParams = layoutParams2;
        } else {
            sportFloatWindowHelper = sportFloatWindowHelper2;
            i = i10;
            i2 = i11;
            i3 = iS;
            if (sportFloatWindowHelper.W0().getValue().booleanValue() || pairD.getSecond().intValue() != 0) {
                composeView = composeView4;
                f = dy;
                str = "SportFloatWindowHelper";
                i4 = iIntValue3;
                i5 = iIntValue4;
                layoutParams = layoutParams3;
                if (composeView != null) {
                    composeView.setTranslationY(0.0f);
                }
                layoutParams.y += (int) f;
            } else {
                str = "SportFloatWindowHelper";
                i4 = iIntValue3;
                i5 = iIntValue4;
                composeView = composeView4;
                sportFloatWindowHelper.t(layoutParams3, dy, iIntValue2, f2, fM, translationY);
                layoutParams = layoutParams3;
                f = dy;
            }
            z = false;
            num = null;
        }
        int i13 = layoutParams.x;
        int i14 = layoutParams.y;
        ComposeView composeView5 = composeView;
        int i15 = i5;
        String str2 = str;
        h(true, z, Integer.valueOf(iD), num, true);
        int iS2 = n.S(sportFloatWindowHelper);
        final int iT2 = n.T(sportFloatWindowHelper);
        int i16 = layoutParams.x;
        int i17 = layoutParams.y;
        float translationX2 = composeView5 != null ? composeView5.getTranslationX() : 0.0f;
        float translationY5 = composeView5 != null ? composeView5.getTranslationY() : 0.0f;
        int i18 = i4;
        final int i19 = this.dragDiagSeq + 1;
        this.dragDiagSeq = i19;
        float f4 = translationX2;
        float f5 = translationY5;
        long j = this.dragDiagPrevUptimeMs;
        long j2 = j != 0 ? jUptimeMillis - j : 0L;
        Integer num8 = this.dragDiagPrevLpX;
        Integer numValueOf2 = num8 != null ? Integer.valueOf(i16 - num8.intValue()) : null;
        Integer num9 = this.dragDiagPrevLpY;
        Integer numValueOf3 = num9 != null ? Integer.valueOf(i17 - num9.intValue()) : null;
        Integer num10 = this.dragDiagPrevScreenX;
        Integer numValueOf4 = num10 != null ? Integer.valueOf(iS2 - num10.intValue()) : null;
        Integer num11 = this.dragDiagPrevScreenY;
        Integer numValueOf5 = num11 != null ? Integer.valueOf(iT2 - num11.intValue()) : null;
        int i20 = iS2 - iD;
        if (numValueOf2 != null && numValueOf4 != null) {
            i6 = i20;
            i7 = iS2;
            if (Math.abs(numValueOf4.intValue() - numValueOf2.intValue()) >= 20) {
                z2 = true;
            }
            int i21 = (int) f;
            int i22 = this.dragAccumulatedDx;
            boolean z3 = z2;
            int minWindowY2 = floatWindowDragClampRangesP1.getMinWindowY();
            int maxWindowY2 = floatWindowDragClampRangesP1.getMaxWindowY();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("dragDiag: seq=");
            sb2.append(i19);
            sb2.append(" dtMs=");
            sb2.append(j2);
            sb2.append(" finger=(");
            sb2.append(i9);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(i21);
            sb2.append(") accDx=");
            sb2.append(i22);
            sb2.append(" targetSX=");
            sb2.append(iD);
            sb2.append(" clampX=[");
            sb2.append(iIntValue5);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(iIntValue6);
            sb2.append("] lpBefore=(");
            sb2.append(i);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(i2);
            sb2.append(")->assign=(");
            sb2.append(i13);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(i14);
            sb2.append(")->after=(");
            sb2.append(i16);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(i17);
            sb2.append(") screenBefore=(");
            sb2.append(i3);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(iT);
            sb2.append(")->after=(");
            final int i23 = i7;
            sb2.append(i23);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(iT2);
            sb2.append(") transBefore=(");
            sb2.append(f3);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(translationY2);
            sb2.append(")->after=(");
            sb2.append(f4);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(f5);
            sb2.append(") dLp=(");
            sb2.append(numValueOf2);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(numValueOf3);
            sb2.append(") dScreen=(");
            sb2.append(numValueOf4);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(numValueOf5);
            sb2.append(") lagX=");
            sb2.append(i6);
            sb2.append(" layoutMinusAfter=");
            sb2.append(i16 - i7);
            sb2.append(" jumpSuspect=");
            sb2.append(z3);
            sb2.append(" anchor=(");
            sb2.append(i18);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(i15);
            sb2.append(") yRange=[");
            sb2.append(minWindowY2);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(maxWindowY2);
            sb2.append("]");
            f2b.o(str2, sb2.toString());
            if (composeView5 == null) {
                i8 = i16;
                final SportFloatWindowHelper sportFloatWindowHelper3 = sportFloatWindowHelper;
                lVar = this;
                composeView5.post(new Runnable() { // from class: com.oplus.aiunit.vision.sz7
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.heytap.sports.cast.floatwindow.l.m(this.i, sportFloatWindowHelper3, iD, i19, i23, iT2);
                    }
                });
            } else {
                lVar = this;
                i8 = i16;
            }
            lVar.dragDiagPrevLpX = Integer.valueOf(i8);
            lVar.dragDiagPrevLpY = Integer.valueOf(i17);
            lVar.dragDiagPrevScreenX = Integer.valueOf(i23);
            lVar.dragDiagPrevScreenY = Integer.valueOf(iT2);
            lVar.dragDiagPrevUptimeMs = jUptimeMillis;
        }
        i6 = i20;
        i7 = iS2;
        z2 = false;
        int i212 = (int) f;
        int i222 = this.dragAccumulatedDx;
        boolean z32 = z2;
        int minWindowY22 = floatWindowDragClampRangesP1.getMinWindowY();
        int maxWindowY22 = floatWindowDragClampRangesP1.getMaxWindowY();
        StringBuilder sb22 = new StringBuilder();
        sb22.append("dragDiag: seq=");
        sb22.append(i19);
        sb22.append(" dtMs=");
        sb22.append(j2);
        sb22.append(" finger=(");
        sb22.append(i9);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(i212);
        sb22.append(") accDx=");
        sb22.append(i222);
        sb22.append(" targetSX=");
        sb22.append(iD);
        sb22.append(" clampX=[");
        sb22.append(iIntValue5);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(iIntValue6);
        sb22.append("] lpBefore=(");
        sb22.append(i);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(i2);
        sb22.append(")->assign=(");
        sb22.append(i13);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(i14);
        sb22.append(")->after=(");
        sb22.append(i16);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(i17);
        sb22.append(") screenBefore=(");
        sb22.append(i3);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(iT);
        sb22.append(")->after=(");
        final int i232 = i7;
        sb22.append(i232);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(iT2);
        sb22.append(") transBefore=(");
        sb22.append(f3);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(translationY2);
        sb22.append(")->after=(");
        sb22.append(f4);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(f5);
        sb22.append(") dLp=(");
        sb22.append(numValueOf2);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(numValueOf3);
        sb22.append(") dScreen=(");
        sb22.append(numValueOf4);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(numValueOf5);
        sb22.append(") lagX=");
        sb22.append(i6);
        sb22.append(" layoutMinusAfter=");
        sb22.append(i16 - i7);
        sb22.append(" jumpSuspect=");
        sb22.append(z32);
        sb22.append(" anchor=(");
        sb22.append(i18);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(i15);
        sb22.append(") yRange=[");
        sb22.append(minWindowY22);
        sb22.append(Consistents.CONTACT_DOS);
        sb22.append(maxWindowY22);
        sb22.append("]");
        f2b.o(str2, sb22.toString());
        if (composeView5 == null) {
        }
        lVar.dragDiagPrevLpX = Integer.valueOf(i8);
        lVar.dragDiagPrevLpY = Integer.valueOf(i17);
        lVar.dragDiagPrevScreenX = Integer.valueOf(i232);
        lVar.dragDiagPrevScreenY = Integer.valueOf(iT2);
        lVar.dragDiagPrevUptimeMs = jUptimeMillis;
    }

    public final void n() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        int iS = n.S(sportFloatWindowHelper);
        int iT = n.T(sportFloatWindowHelper);
        f2b.o("SportFloatWindowHelper", "dragEnd: seq=" + this.dragDiagSeq + ", accumulatedDx=" + this.dragAccumulatedDx + ", accumulatedDy=" + this.dragAccumulatedDy + ", anchorScreenX=" + this.dragAnchorScreenX + ", anchorLayoutX=" + this.dragAnchorLayoutX + ", anchorVisualY=" + this.dragAnchorVisualScreenY + ", lp=(" + (layoutParams != null ? Integer.valueOf(layoutParams.x) : null) + Consistents.CONTACT_DOS + (layoutParams != null ? Integer.valueOf(layoutParams.y) : null) + "), screen=(" + iS + Consistents.CONTACT_DOS + iT + "), trans=(" + (composeView != null ? Float.valueOf(composeView.getTranslationX()) : null) + Consistents.CONTACT_DOS + (composeView != null ? Float.valueOf(composeView.getTranslationY()) : null) + "), layoutMinusScreenX=" + ((layoutParams != null ? layoutParams.x : 0) - iS));
        this.dragAnchorScreenX = null;
        this.dragAnchorLayoutX = null;
        this.dragAccumulatedDx = 0;
        this.dragAnchorScreenY = null;
        this.dragAnchorLayoutY = null;
        this.dragAnchorVisualScreenY = null;
        this.dragAccumulatedDy = 0;
        this.h.Z1(null);
        this.dragDiagSeq = 0;
        this.dragDiagPrevLpX = null;
        this.dragDiagPrevLpY = null;
        this.dragDiagPrevScreenX = null;
        this.dragDiagPrevScreenY = null;
        this.dragDiagPrevUptimeMs = 0L;
    }

    public final void o() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        int iT = n.T(sportFloatWindowHelper);
        float translationY = composeView != null ? composeView.getTranslationY() : 0.0f;
        this.dragAnchorScreenX = Integer.valueOf(n.S(sportFloatWindowHelper));
        this.dragAnchorLayoutX = Integer.valueOf(layoutParams.x);
        this.dragAccumulatedDx = 0;
        this.dragAnchorScreenY = Integer.valueOf(iT);
        this.dragAnchorLayoutY = Integer.valueOf(layoutParams.y);
        this.dragAnchorVisualScreenY = Integer.valueOf(MathKt.roundToInt(translationY) + iT);
        this.dragAccumulatedDy = 0;
        sportFloatWindowHelper.Z1(null);
        this.dragDiagSeq = 0;
        this.dragDiagPrevLpX = null;
        this.dragDiagPrevLpY = null;
        this.dragDiagPrevScreenX = null;
        this.dragDiagPrevScreenY = null;
        this.dragDiagPrevUptimeMs = 0L;
        Integer num = this.dragAnchorScreenX;
        Integer num2 = this.dragAnchorLayoutX;
        Integer num3 = this.dragAnchorScreenY;
        Integer num4 = this.dragAnchorLayoutY;
        Integer num5 = this.dragAnchorVisualScreenY;
        int i = layoutParams.x;
        int i2 = layoutParams.y;
        Float fValueOf = composeView != null ? Float.valueOf(composeView.getTranslationX()) : null;
        int i3 = layoutParams.x;
        Integer num6 = this.dragAnchorScreenX;
        f2b.o("SportFloatWindowHelper", "dragStart: anchorScreenX=" + num + ", anchorLayoutX=" + num2 + ", anchorScreenY=" + num3 + ", anchorLayoutY=" + num4 + ", anchorVisualY=" + num5 + ", lp=(" + i + Consistents.CONTACT_DOS + i2 + "), screen=(" + num + Consistents.CONTACT_DOS + iT + "), trans=(" + fValueOf + Consistents.CONTACT_DOS + translationY + "), layoutMinusScreenX=" + (i3 - (num6 != null ? num6.intValue() : i3)));
    }

    public final void p() {
        Pair<Integer, Integer> pairJ0;
        int iRoundToInt;
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null || (pairJ0 = sportFloatWindowHelper.j0()) == null) {
            return;
        }
        int iIntValue = pairJ0.component1().intValue();
        int iIntValue2 = pairJ0.component2().intValue();
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairD = n.d(sportFloatWindowHelper);
        FloatWindowDragClampRanges floatWindowDragClampRangesP1 = SportFloatWindowHelper.p1(sportFloatWindowHelper, iIntValue, iIntValue2, f, fM, pairD.getSecond().intValue(), n.n(sportFloatWindowHelper, fM, f, pairD.getSecond().intValue()), false, false, null, null, 960, null);
        int iS = n.S(sportFloatWindowHelper);
        String strL = n.l(sportFloatWindowHelper);
        if (sportFloatWindowHelper.V0().getValue().booleanValue() && sportFloatWindowHelper.T0().getValue().booleanValue()) {
            k.a(sportFloatWindowHelper, "persistRatioOnly enter", "clamp=" + strL);
        }
        tz7 tz7Var = tz7.a;
        if (!tz7Var.h(strL, sportFloatWindowHelper.getPendingTeleportIntendedScreenX(), Integer.valueOf(iS), false)) {
            t08.l(sportFloatWindowHelper, "persistRatioOnly skip: clamp=" + strL + " layout=(" + layoutParams.x + Consistents.CONTACT_DOS + layoutParams.y + ")");
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(strL, MimeTypes.BASE_TYPE_VIDEO);
        if (zAreEqual) {
            int iT = n.T(sportFloatWindowHelper);
            ComposeView composeView = sportFloatWindowHelper.getComposeView();
            iRoundToInt = iT + MathKt.roundToInt(composeView != null ? composeView.getTranslationY() : 0.0f);
        } else {
            iRoundToInt = layoutParams.y;
        }
        int iIntValue3 = iS + pairD.getFirst().intValue();
        int iIntValue4 = iRoundToInt + pairD.getSecond().intValue();
        FloatWindowPositionMode floatWindowPositionModeG = tz7Var.g(strL);
        Pair<Float, Float> pairD2 = g18.a.d(iIntValue3, iIntValue4, floatWindowDragClampRangesP1, floatWindowDragClampRangesP1, pairD.getSecond().intValue());
        float fFloatValue = pairD2.component1().floatValue();
        float fFloatValue2 = pairD2.component2().floatValue();
        n.F(sportFloatWindowHelper, floatWindowPositionModeG, fFloatValue, fFloatValue2);
        Integer second = pairD.getSecond();
        int i = layoutParams.x;
        int i2 = layoutParams.y;
        int iO = n.o(sportFloatWindowHelper, pairD.getSecond());
        int i3 = layoutParams.x - iS;
        ComposeView composeView2 = sportFloatWindowHelper.getComposeView();
        Float fValueOf = composeView2 != null ? Float.valueOf(composeView2.getTranslationY()) : null;
        t08.l(sportFloatWindowHelper, "persistRatioOnly: mode=" + floatWindowPositionModeG + " ratio=(" + fFloatValue + Consistents.CONTACT_DOS + fFloatValue2 + ") data=(" + iIntValue3 + Consistents.CONTACT_DOS + iIntValue4 + ") offsetY=" + second + " windowYForData=" + iRoundToInt + " clamp=" + strL + " layout=(" + i + Consistents.CONTACT_DOS + i2 + ") screenX=" + iS + " screenDataTop=" + iO + " layoutMinusScreenX=" + i3 + " trans=" + fValueOf + " expanded=" + sportFloatWindowHelper.W0().getValue());
        StringBuilder sb = new StringBuilder();
        sb.append("mode=");
        sb.append(floatWindowPositionModeG);
        sb.append(", ratio=(");
        sb.append(fFloatValue);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(fFloatValue2);
        sb.append("), data=(");
        sb.append(iIntValue3);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(iIntValue4);
        sb.append("), windowYForData=");
        sb.append(iRoundToInt);
        sb.append(", ranges=");
        sb.append(floatWindowDragClampRangesP1);
        sb.append(", isVideoClamp=");
        sb.append(zAreEqual);
        t.c(sportFloatWindowHelper, "persistRatioOnly", sb.toString());
    }

    public final void q(@NotNull String reason) {
        FloatWindowDragClampRanges floatWindowDragClampRangesQ1;
        DragClampContext dragClampContext;
        float f;
        boolean z;
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        DragClampContext dragClampContextE = n.e(sportFloatWindowHelper);
        if (dragClampContextE == null) {
            return;
        }
        boolean zL = n.L(sportFloatWindowHelper);
        if (zL) {
            n.J(sportFloatWindowHelper, "reapplyForceDesktop:" + reason);
            ComposeView composeView = sportFloatWindowHelper.getComposeView();
            if (composeView != null) {
                composeView.setTranslationY(0.0f);
            }
        }
        if (zL) {
            floatWindowDragClampRangesQ1 = g();
            if (floatWindowDragClampRangesQ1 == null) {
                floatWindowDragClampRangesQ1 = SportFloatWindowHelper.q1(sportFloatWindowHelper, dragClampContextE, true, false, null, 0, 12, null);
            }
        } else {
            floatWindowDragClampRangesQ1 = SportFloatWindowHelper.q1(sportFloatWindowHelper, dragClampContextE, false, sportFloatWindowHelper.V0().getValue().booleanValue() && sportFloatWindowHelper.T0().getValue().booleanValue(), null, null, 24, null);
        }
        FloatWindowDragClampRanges floatWindowDragClampRanges = floatWindowDragClampRangesQ1;
        FloatWindowPositionMode floatWindowPositionModeG = zL ? FloatWindowPositionMode.DESKTOP : tz7.a.g(n.l(sportFloatWindowHelper));
        Pair<Float, Float> pairH = n.H(sportFloatWindowHelper, floatWindowPositionModeG, floatWindowDragClampRanges, zL ? tz7.a.d() : dragClampContextE.getOffsetY());
        float fFloatValue = pairH.component1().floatValue();
        float fFloatValue2 = pairH.component2().floatValue();
        if (zL || !Intrinsics.areEqual(n.l(sportFloatWindowHelper), MimeTypes.BASE_TYPE_VIDEO)) {
            dragClampContext = dragClampContextE;
            f = fFloatValue;
            z = false;
        } else {
            dragClampContext = dragClampContextE;
            f = fFloatValue;
            z = true;
        }
        f2b.o("SportFloatWindowHelper", "reapplyPositionForCurrentClampMode: reason=" + reason + ", forceDesktop=" + zL + ", mode=" + floatWindowPositionModeG + ", ratio=(" + f + Consistents.CONTACT_DOS + fFloatValue2 + "), clamp=" + n.l(sportFloatWindowHelper) + ", ranges=" + floatWindowDragClampRanges);
        Pair<Integer, Integer> pairW = sportFloatWindowHelper.w(f, fFloatValue2, floatWindowDragClampRanges, reason, z, zL ? Integer.valueOf(n.K(sportFloatWindowHelper, dragClampContext.getScreenH())) : null);
        int iIntValue = pairW.component1().intValue();
        Integer numComponent2 = pairW.component2();
        i(this, true, numComponent2 != null, Integer.valueOf(iIntValue), numComponent2, false, 16, null);
    }

    public final void r(boolean fromDisplayChange) {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (fromDisplayChange && sportFloatWindowHelper.X0()) {
            sportFloatWindowHelper.Y1(true);
            f2b.o("SportFloatWindowHelper", "reapplyPositionFromRatio deferred: layout motion running");
            return;
        }
        f2b.o("SportFloatWindowHelper", "reapplyPositionFromRatio start: fromDisplayChange=" + fromDisplayChange + ", mode=" + n.f(sportFloatWindowHelper) + ", hasRatio=" + n.t(sportFloatWindowHelper, n.f(sportFloatWindowHelper)) + ", clamp=" + n.l(sportFloatWindowHelper));
        int iC1 = sportFloatWindowHelper.c1();
        SportFloatWindowHelper.n2(sportFloatWindowHelper, true, fromDisplayChange ? "reapplyFromDisplayChange" : "reapplyManual", 0, false, 12, null);
        SportFloatWindowHelper.f2(sportFloatWindowHelper, sportFloatWindowHelper.L0().getValue().intValue(), "reapplyPositionFromRatio scale refresh", iC1, null, 8, null);
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        Pair<Integer, Integer> pairB = n.B(sportFloatWindowHelper);
        int iIntValue = pairB.component1().intValue();
        int iIntValue2 = pairB.component2().intValue();
        Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
        if (pairJ0 == null) {
            pairJ0 = TuplesKt.to(0, 0);
        }
        int iIntValue3 = pairJ0.component1().intValue();
        int iIntValue4 = pairJ0.component2().intValue();
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairD = n.d(sportFloatWindowHelper);
        int iD = iIntValue;
        FloatWindowDragClampRanges floatWindowDragClampRangesP1 = SportFloatWindowHelper.p1(sportFloatWindowHelper, iIntValue3, iIntValue4, f, fM, pairD.getSecond().intValue(), n.n(sportFloatWindowHelper, fM, f, pairD.getSecond().intValue()), false, false, null, null, 960, null);
        if (iIntValue3 > 0) {
            Pair<Integer, Integer> pairQ = n.Q(sportFloatWindowHelper, floatWindowDragClampRangesP1.getMinDataX(), floatWindowDragClampRangesP1.getMaxDataX(), pairD.getFirst().intValue());
            iD = o.a.d(iD, pairQ.component1().intValue(), pairQ.component2().intValue());
        }
        int iS = n.S(sportFloatWindowHelper);
        n.a(sportFloatWindowHelper, iD);
        int iW = n.w(sportFloatWindowHelper, iIntValue2);
        layoutParams.y = iW;
        if (iIntValue4 > 0) {
            layoutParams.y = o.a.d(iW, floatWindowDragClampRangesP1.getMinWindowY(), floatWindowDragClampRangesP1.getMaxWindowY());
        }
        if (fromDisplayChange) {
            t08.l(sportFloatWindowHelper, "reapplyPositionFromRatio applied from displayChanged, elapsed=" + (SystemClock.elapsedRealtime() - sportFloatWindowHelper.getLastDisplayChangedAtMs()) + "ms, screenX=" + iD + ", layoutX=" + layoutParams.x + ", screenBeforeX=" + iS);
        }
        try {
            ComposeView composeView = sportFloatWindowHelper.getComposeView();
            if (composeView != null) {
                sportFloatWindowHelper.getWindowManager().updateViewLayout(composeView, layoutParams);
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e) {
            f2b.g("SportFloatWindowHelper", "reapplyPositionFromRatio failed: " + e.getMessage());
            Unit unit2 = Unit.INSTANCE;
        }
    }

    @NotNull
    public final FloatWindowDragClampRanges s(int screenW, int screenH, float density, float scale, int offsetY, int windowHeightPx, boolean ignoreVideoClamp, boolean forceVideoClamp, @Nullable a.VideoBoundsPx videoBoundsOverride, @Nullable Integer layoutMinusOverride) {
        int iX;
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        int iRoundToInt = MathKt.roundToInt(122 * scale * density);
        if (!ignoreVideoClamp && videoBoundsOverride != null && videoBoundsOverride.e() && (forceVideoClamp || (sportFloatWindowHelper.V0().getValue().booleanValue() && sportFloatWindowHelper.T0().getValue().booleanValue() && n.b(sportFloatWindowHelper, videoBoundsOverride, screenW, screenH)))) {
            Intrinsics.checkNotNull(videoBoundsOverride);
            return n.O(sportFloatWindowHelper, videoBoundsOverride, density, iRoundToInt, windowHeightPx, offsetY);
        }
        Pair<Integer, Integer> pairH = n.h(sportFloatWindowHelper, screenW, density, scale);
        int iIntValue = pairH.component1().intValue();
        int iIntValue2 = pairH.component2().intValue();
        DesktopSafeInsetsPx desktopSafeInsetsPxM = n.m(sportFloatWindowHelper, screenH, density);
        boolean zAreEqual = Intrinsics.areEqual(n.l(sportFloatWindowHelper), "video-stale");
        if (layoutMinusOverride != null) {
            iX = layoutMinusOverride.intValue();
        } else if (zAreEqual) {
            o oVar = o.a;
            Integer cachedLayoutToScreenDeltaPx = sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx();
            iX = oVar.e(cachedLayoutToScreenDeltaPx != null ? cachedLayoutToScreenDeltaPx.intValue() : 0, screenH);
        } else {
            iX = n.x(sportFloatWindowHelper, screenH, density, scale);
        }
        Pair<Integer, Integer> pairA = o.a.a(desktopSafeInsetsPxM.getTop() + iX, layoutMinusOverride != null ? tz7.a.a(desktopSafeInsetsPxM.getTop(), ((screenH - n.m(sportFloatWindowHelper, screenH, density).getBottom()) - windowHeightPx) + 24) + layoutMinusOverride.intValue() : zAreEqual ? n.D(sportFloatWindowHelper, screenH, density, scale) + iX : n.r(sportFloatWindowHelper, screenH, density, scale));
        int iIntValue3 = pairA.component1().intValue();
        int iIntValue4 = pairA.component2().intValue();
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView == null || !composeView.isAttachedToWindow()) {
            qz7.a.h("ranges_desktop_detached", "safeTop=" + desktopSafeInsetsPxM.getTop() + ", layoutMinus=" + iX + ", minWindowY=" + iIntValue3 + ", maxWindowY=" + iIntValue4 + ", cachedDelta=" + sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx() + ", offsetY=" + offsetY + ", staleVideo=" + zAreEqual + ", screen=" + screenW + "x" + screenH);
        }
        return new FloatWindowDragClampRanges(iIntValue, iIntValue2, iIntValue3, iIntValue4);
    }

    @NotNull
    public final FloatWindowDragClampRanges t(@NotNull DragClampContext context, boolean ignoreVideoClamp, boolean forceVideoClamp, @Nullable a.VideoBoundsPx videoBoundsOverride, @Nullable Integer layoutMinusOverride) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.h.n1(context.getScreenW(), context.getScreenH(), context.getDensity(), context.getScale(), context.getOffsetY(), context.getWindowHeightPx(), ignoreVideoClamp, forceVideoClamp, videoBoundsOverride, layoutMinusOverride);
    }
}
