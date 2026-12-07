package com.heytap.sports.cast.floatwindow;

import android.animation.ValueAnimator;
import android.view.WindowManager;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.cast.floatwindow.a;
import com.oplus.aiunit.vision.DragClampContext;
import com.oplus.aiunit.vision.ExpandMotionGeometry;
import com.oplus.aiunit.vision.FloatWindowExpandDecision;
import com.oplus.aiunit.vision.MotionSyncSpec;
import com.oplus.aiunit.vision.qz7;
import com.oplus.aiunit.vision.t08;
import com.oplus.aiunit.vision.w08;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\nJ\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#J/\u0010%\u001a\u00020\b*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b%\u0010&JG\u0010/\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0.*\u00020\u00022\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/m;", "", "Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", CmcdData.STREAMING_FORMAT_HLS, "<init>", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;)V", "", "reason", "", "u", "(Ljava/lang/String;)V", "", "expanded", "r", "(Z)V", "j", "", "traceId", "Lcom/oplus/aiunit/vision/u87;", "n", "(I)Lcom/oplus/aiunit/vision/u87;", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "(I)V", CmcdData.STREAM_TYPE_LIVE, "()Z", CmcdData.OBJECT_TYPE_MANIFEST, "()I", "restoreDataPanelTopAnimation", "clearScreenCompensation", "v", "(ZLjava/lang/String;IZ)V", "geometry", "k", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;ILcom/oplus/aiunit/vision/u87;)V", "layoutY", "g", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;ZLjava/lang/String;Ljava/lang/Integer;)V", "Lcom/heytap/sports/cast/floatwindow/FloatWindowMode;", "mode", "visualDataTop", "", "pxPerDp", "safeTop", "maxWmTop", "Lkotlin/Pair;", "o", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Lcom/heytap/sports/cast/floatwindow/FloatWindowMode;IFII)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SportFloatWindowHelper h;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FloatWindowExpandStrategy.values().length];
            try {
                iArr[FloatWindowExpandStrategy.TOP_COMPENSATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FloatWindowExpandStrategy.BOTTOM_LIFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public m(@NotNull SportFloatWindowHelper h) {
        Intrinsics.checkNotNullParameter(h, "h");
        this.h = h;
    }

    public static final Unit f(SportFloatWindowHelper sportFloatWindowHelper, m mVar, int i) {
        sportFloatWindowHelper.t0().setValue(null);
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null) {
            composeView.setTranslationY(sportFloatWindowHelper.getExpandStartTranslationY());
        }
        h(mVar, sportFloatWindowHelper, false, "collapse_top_" + i, null, 4, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void h(m mVar, SportFloatWindowHelper sportFloatWindowHelper, boolean z, String str, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        mVar.g(sportFloatWindowHelper, z, str, num);
    }

    public static final Unit q(SportFloatWindowHelper sportFloatWindowHelper, String str) {
        t08.l(sportFloatWindowHelper, "expand idle timeout -> collapse, reason=" + str);
        k.b(sportFloatWindowHelper, "idleCollapse reason=" + str, null, 2, null);
        sportFloatWindowHelper.L1(false);
        return Unit.INSTANCE;
    }

    public static final Unit s(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.t0().setValue(null);
        sportFloatWindowHelper.s0().setValue(0);
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null) {
            composeView.setTranslationY(0.0f);
        }
        return Unit.INSTANCE;
    }

    public static final Unit t(SportFloatWindowHelper sportFloatWindowHelper, m mVar, int i) {
        sportFloatWindowHelper.t0().setValue(null);
        sportFloatWindowHelper.s0().setValue(0);
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null) {
            composeView.setTranslationY(sportFloatWindowHelper.getExpandStartTranslationY());
        }
        h(mVar, sportFloatWindowHelper, false, "collapse_bottom_" + i, null, 4, null);
        return Unit.INSTANCE;
    }

    public final void e(final int traceId) {
        final SportFloatWindowHelper sportFloatWindowHelper = this.h;
        Float value = sportFloatWindowHelper.t0().getValue();
        float fFloatValue = value != null ? value.floatValue() : sportFloatWindowHelper.s0().getValue().intValue();
        int iP = n.p(sportFloatWindowHelper, null, 1, null);
        t08.l(sportFloatWindowHelper, "collapse[" + traceId + "] plan: strategy=" + sportFloatWindowHelper.getLastExpandStrategy() + " reason=" + sportFloatWindowHelper.getLastExpandReason() + ", offset=" + fFloatValue + "->0, dataTopNow=" + iP + ", anchor=" + sportFloatWindowHelper.getExpandAnchorDataTopPx() + ", ty=" + sportFloatWindowHelper.getExpandStartTranslationY());
        sportFloatWindowHelper.s0().setValue(0);
        t08.d(sportFloatWindowHelper, "collapse_top_compensate", traceId, new MotionSyncSpec(fFloatValue, 0.0f, iP, sportFloatWindowHelper.getExpandAnchorDataTopPx(), sportFloatWindowHelper.getExpandStartTranslationY(), sportFloatWindowHelper.getExpandStartTranslationY(), null, null, 192, null), 0L, new Function0() { // from class: com.oplus.aiunit.vision.xz7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.floatwindow.m.f(sportFloatWindowHelper, this, traceId);
            }
        }, 8, null);
    }

    public final void g(SportFloatWindowHelper sportFloatWindowHelper, boolean z, String str, Integer num) {
        w08 w08Var = w08.a;
        FloatWindowMode floatWindowModeF = w08Var.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue());
        if (floatWindowModeF != FloatWindowMode.VIDEO_FG) {
            return;
        }
        int iJ = w08Var.j(floatWindowModeF, sportFloatWindowHelper.L(), z);
        k.b(sportFloatWindowHelper, "wmResize before reason=" + str + " expanded=" + z + " targetDp=" + iJ + " layoutY=" + num, null, 2, null);
        sportFloatWindowHelper.e2(iJ, str, sportFloatWindowHelper.getMotionTraceSeq(), num);
        k.b(sportFloatWindowHelper, "wmResize after reason=" + str + " expanded=" + z + " targetDp=" + iJ + " layoutY=" + num, null, 2, null);
    }

    public final void i(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (sportFloatWindowHelper.getExpandIdleController().getScheduled()) {
            sportFloatWindowHelper.getExpandIdleController().b();
            t08.l(sportFloatWindowHelper, "cancel expand idle collapse, reason=" + reason);
        }
    }

    public final void j(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        Runnable pendingCollapseDataRunnable = sportFloatWindowHelper.getPendingCollapseDataRunnable();
        if (pendingCollapseDataRunnable == null) {
            return;
        }
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null) {
            composeView.removeCallbacks(pendingCollapseDataRunnable);
        }
        sportFloatWindowHelper.U1(null);
        t08.l(sportFloatWindowHelper, "cancelPendingCollapseData: reason=" + reason);
    }

    public final void k(SportFloatWindowHelper sportFloatWindowHelper, int i, ExpandMotionGeometry expandMotionGeometry) {
        String str = "expand[" + i + "] overflowTopOnly";
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.y) : null;
        k.a(sportFloatWindowHelper, str, "keepY=" + numValueOf + " screenY=" + n.T(sportFloatWindowHelper) + " wantEndData=" + expandMotionGeometry.getEndDataTopPx());
        StringBuilder sb = new StringBuilder();
        sb.append("expand_bottom_grow_inplace_");
        sb.append(i);
        h(this, sportFloatWindowHelper, true, sb.toString(), null, 4, null);
        k.b(sportFloatWindowHelper, "expand[" + i + "] afterInPlaceGrow", null, 2, null);
        sportFloatWindowHelper.s0().setValue(40);
        sportFloatWindowHelper.W0().setValue(Boolean.TRUE);
        int iP = n.p(sportFloatWindowHelper, null, 1, null);
        sportFloatWindowHelper.t1("expand_bottom_overflow");
        t08.d(sportFloatWindowHelper, "expand_top_overflow", i, new MotionSyncSpec(0.0f, 40.0f, iP, iP + ((int) (40 * sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density * sportFloatWindowHelper.M())), 0.0f, 0.0f, null, null, 192, null), 0L, null, 24, null);
    }

    public final boolean l() {
        ValueAnimator layoutOnlyAnimator = this.h.getLayoutOnlyAnimator();
        return layoutOnlyAnimator != null && layoutOnlyAnimator.isRunning();
    }

    public final int m() {
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        sportFloatWindowHelper.T1(sportFloatWindowHelper.getMotionTraceSeq() + 1);
        return sportFloatWindowHelper.getMotionTraceSeq();
    }

    @Nullable
    public final ExpandMotionGeometry n(int traceId) {
        Pair pair;
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
        if (pairJ0 == null) {
            return null;
        }
        int iIntValue = pairJ0.component2().intValue();
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        float f2 = f * fM;
        if (f2 <= 0.0f) {
            return null;
        }
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        float translationY = composeView != null ? composeView.getTranslationY() : 0.0f;
        int iP = n.p(sportFloatWindowHelper, null, 1, null);
        sportFloatWindowHelper.F1(iP);
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        sportFloatWindowHelper.I1(layoutParams != null ? layoutParams.y : 0);
        sportFloatWindowHelper.K1(n.T(sportFloatWindowHelper));
        sportFloatWindowHelper.J1(translationY);
        sportFloatWindowHelper.H1(0.0f);
        int top = n.m(sportFloatWindowHelper, iIntValue, f).getTop();
        int iD = n.D(sportFloatWindowHelper, iIntValue, f, fM);
        w08 w08Var = w08.a;
        Pair<Float, Float> pairO = o(sportFloatWindowHelper, w08Var.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue()), iP, f2, top, iD);
        float fFloatValue = pairO.component1().floatValue();
        float fFloatValue2 = pairO.component2().floatValue();
        FloatWindowExpandDecision floatWindowExpandDecisionE = w08Var.e(fFloatValue, fFloatValue2);
        sportFloatWindowHelper.P1(floatWindowExpandDecisionE.getStrategy());
        sportFloatWindowHelper.O1(floatWindowExpandDecisionE.getReason());
        int iRoundToInt = MathKt.roundToInt(80 * f2);
        int i = a.$EnumSwitchMapping$0[floatWindowExpandDecisionE.getStrategy().ordinal()];
        if (i == 1) {
            sportFloatWindowHelper.H1(translationY);
            pair = TuplesKt.to(Integer.valueOf(sportFloatWindowHelper.getExpandStartLayoutY()), Integer.valueOf(MathKt.roundToInt(f2 * 40.0f) + iP));
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int expandStartLayoutY = sportFloatWindowHelper.getExpandStartLayoutY() - w08Var.b(iRoundToInt, translationY);
            sportFloatWindowHelper.G1(expandStartLayoutY);
            pair = TuplesKt.to(Integer.valueOf(expandStartLayoutY), Integer.valueOf(MathKt.roundToInt(w08Var.a(true) * f2) + iP));
        }
        int iIntValue2 = ((Number) pair.component1()).intValue();
        int iIntValue3 = ((Number) pair.component2()).intValue();
        sportFloatWindowHelper.G1(iIntValue2);
        t.b(sportFloatWindowHelper, sportFloatWindowHelper.getExpandStartLayoutY(), sportFloatWindowHelper.getExpandStartWmScreenTopPx(), iP, floatWindowExpandDecisionE.getStrategy() + "/" + floatWindowExpandDecisionE.getReason());
        t.c(sportFloatWindowHelper, "expand_prepare", "traceId=" + traceId + ", endLayoutY=" + iIntValue2 + ", endDataTop=" + iIntValue3 + ", endOffsetDp=40.0, fullLiftPx=" + iRoundToInt + ", topSpaceDp=" + fFloatValue + ", bottomRoomDp=" + fFloatValue2);
        FloatWindowExpandStrategy strategy = floatWindowExpandDecisionE.getStrategy();
        String reason = floatWindowExpandDecisionE.getReason();
        int expandStartWmScreenTopPx = sportFloatWindowHelper.getExpandStartWmScreenTopPx();
        int expandStartLayoutY2 = sportFloatWindowHelper.getExpandStartLayoutY();
        float expandEndTranslationY = sportFloatWindowHelper.getExpandEndTranslationY();
        StringBuilder sb = new StringBuilder();
        float f3 = translationY;
        sb.append("prepareExpand[");
        sb.append(traceId);
        sb.append("]: strategy=");
        sb.append(strategy);
        sb.append(", reason=");
        sb.append(reason);
        sb.append(", visualDataTop=");
        sb.append(iP);
        sb.append(", safeTop=");
        sb.append(top);
        sb.append(", maxWmTop=");
        sb.append(iD);
        sb.append(", wmScreen=");
        sb.append(expandStartWmScreenTopPx);
        sb.append(", topSpaceDp=");
        sb.append(fFloatValue);
        sb.append(", bottomRoomDp=");
        sb.append(fFloatValue2);
        sb.append(", layoutY=");
        sb.append(expandStartLayoutY2);
        sb.append("->");
        sb.append(iIntValue2);
        sb.append(", offset=0->");
        sb.append(40.0f);
        sb.append(", wantEndDataTop=");
        sb.append(iIntValue3);
        sb.append(", ty=");
        sb.append(f3);
        sb.append("->");
        sb.append(expandEndTranslationY);
        sb.append(", fullLiftPx=");
        sb.append(iRoundToInt);
        t08.l(sportFloatWindowHelper, sb.toString());
        k.a(sportFloatWindowHelper, "prepareExpand[" + traceId + "]", "strategy=" + floatWindowExpandDecisionE.getStrategy() + "/" + floatWindowExpandDecisionE.getReason() + " topSpaceDp=" + fFloatValue + " bottomRoomDp=" + fFloatValue2 + " layoutY=" + sportFloatWindowHelper.getExpandStartLayoutY() + "->" + iIntValue2 + " wantEndDataTop=" + iIntValue3 + " ty=" + f3 + "->" + sportFloatWindowHelper.getExpandEndTranslationY());
        return new ExpandMotionGeometry(floatWindowExpandDecisionE.getStrategy(), floatWindowExpandDecisionE.getReason(), iP, iIntValue3, 0.0f, 40.0f, f3, sportFloatWindowHelper.getExpandEndTranslationY(), sportFloatWindowHelper.getExpandStartLayoutY(), iIntValue2, top, iD, fFloatValue, fFloatValue2);
    }

    public final Pair<Float, Float> o(SportFloatWindowHelper sportFloatWindowHelper, FloatWindowMode floatWindowMode, int i, float f, int i2, int i3) {
        int i4;
        float f2;
        if (floatWindowMode == FloatWindowMode.VIDEO_FG) {
            a.VideoBoundsPx courseVideoDragBoundsPx = sportFloatWindowHelper.getCourseVideoDragBoundsPx();
            DragClampContext dragClampContextE = n.e(sportFloatWindowHelper);
            if (courseVideoDragBoundsPx != null && dragClampContextE != null && n.b(sportFloatWindowHelper, courseVideoDragBoundsPx, dragClampContextE.getScreenW(), dragClampContextE.getScreenH())) {
                int density = (int) (10 * dragClampContextE.getDensity());
                int i5 = n.i(sportFloatWindowHelper, dragClampContextE.getScale(), dragClampContextE.getDensity());
                Pair<Float, Float> pairH = w08.a.h(i, i5, courseVideoDragBoundsPx.getTop(), courseVideoDragBoundsPx.getBottom(), density, f);
                qz7.a.a("expandSpace VIDEO_FG topDp=" + pairH.getFirst() + " bottomDp=" + pairH.getSecond() + " dataTop=" + i + " dataH=" + i5 + " video=[" + courseVideoDragBoundsPx.getLeft() + Consistents.CONTACT_DOS + courseVideoDragBoundsPx.getTop() + Consistents.CONTACT_DOS + courseVideoDragBoundsPx.getRight() + Consistents.CONTACT_DOS + courseVideoDragBoundsPx.getBottom() + "] margin=" + density);
                return pairH;
            }
            i4 = i;
            f2 = f;
            qz7.a.a("expandSpace VIDEO_FG fallback desktop, bounds=" + courseVideoDragBoundsPx);
        } else {
            i4 = i;
            f2 = f;
        }
        return TuplesKt.to(Float.valueOf((i4 - i2) / f2), Float.valueOf((i3 - sportFloatWindowHelper.getExpandStartWmScreenTopPx()) / f2));
    }

    public final void p(@NotNull final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        final SportFloatWindowHelper sportFloatWindowHelper = this.h;
        sportFloatWindowHelper.getExpandIdleController().d(new Function0() { // from class: com.oplus.aiunit.vision.yz7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.floatwindow.m.q(sportFloatWindowHelper, reason);
            }
        });
        t08.l(sportFloatWindowHelper, "schedule expand idle collapse 5000ms, reason=" + reason);
    }

    public final void r(boolean expanded) {
        final SportFloatWindowHelper sportFloatWindowHelper;
        String str;
        int iIntValue;
        String str2;
        SportFloatWindowHelper sportFloatWindowHelper2 = this.h;
        sportFloatWindowHelper2.A("setExpanded_" + expanded);
        if (sportFloatWindowHelper2.W0().getValue().booleanValue() == expanded && sportFloatWindowHelper2.getPendingCollapseDataRunnable() == null && sportFloatWindowHelper2.getLayoutOnlyAnimator() == null) {
            t08.l(sportFloatWindowHelper2, "setExpanded ignored: already expanded=" + expanded);
            return;
        }
        final int iC1 = sportFloatWindowHelper2.c1();
        t08.l(sportFloatWindowHelper2, "setExpanded[" + iC1 + "] start: target=" + expanded);
        k.b(sportFloatWindowHelper2, "setExpanded[" + iC1 + "] start target=" + expanded, null, 2, null);
        StringBuilder sb = new StringBuilder();
        sb.append("setExpanded_");
        sb.append(expanded);
        sportFloatWindowHelper2.C(sb.toString());
        if (expanded) {
            w08 w08Var = w08.a;
            FloatWindowMode floatWindowModeF = w08Var.f(sportFloatWindowHelper2.V0().getValue().booleanValue(), sportFloatWindowHelper2.T0().getValue().booleanValue());
            if (!w08Var.c(floatWindowModeF)) {
                t08.l(sportFloatWindowHelper2, "setExpanded[" + iC1 + "] aborted: mode=" + floatWindowModeF + " cannot expand");
                return;
            }
            if (sportFloatWindowHelper2.W0().getValue().booleanValue()) {
                sportFloatWindowHelper2.W0().setValue(Boolean.FALSE);
            }
            Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper2.j0();
            int iIntValue2 = pairJ0 != null ? pairJ0.getSecond().intValue() : 0;
            int iJ = (int) (w08Var.j(floatWindowModeF, sportFloatWindowHelper2.L(), true) * sportFloatWindowHelper2.M() * sportFloatWindowHelper2.getWindowContext().getResources().getDisplayMetrics().density);
            int iT = n.T(sportFloatWindowHelper2);
            if (floatWindowModeF == FloatWindowMode.VIDEO_FG && w08Var.i(iT, iJ, iIntValue2)) {
                ExpandMotionGeometry expandMotionGeometryH1 = sportFloatWindowHelper2.h1(iC1);
                if (expandMotionGeometryH1 == null) {
                    t08.l(sportFloatWindowHelper2, "expand[" + iC1 + "] aborted: geometry=null before overflow grow");
                    return;
                }
                sportFloatWindowHelper2.P1(expandMotionGeometryH1.getStrategy());
                sportFloatWindowHelper2.O1(expandMotionGeometryH1.getReason());
                if (expandMotionGeometryH1.getStrategy() == FloatWindowExpandStrategy.BOTTOM_LIFT) {
                    k(sportFloatWindowHelper2, iC1, expandMotionGeometryH1);
                    return;
                }
            }
            sportFloatWindowHelper = sportFloatWindowHelper2;
            h(this, sportFloatWindowHelper, true, "expand_" + iC1, null, 4, null);
            k.b(sportFloatWindowHelper, "expand[" + iC1 + "] afterGrowWm", null, 2, null);
            ExpandMotionGeometry expandMotionGeometryH12 = sportFloatWindowHelper.h1(iC1);
            if (expandMotionGeometryH12 == null) {
                t08.l(sportFloatWindowHelper, "expand[" + iC1 + "] aborted: geometry=null");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("expand_abort_");
                sb2.append(iC1);
                h(this, sportFloatWindowHelper, false, sb2.toString(), null, 4, null);
                return;
            }
            sportFloatWindowHelper.P1(expandMotionGeometryH12.getStrategy());
            sportFloatWindowHelper.O1(expandMotionGeometryH12.getReason());
            int i = a.$EnumSwitchMapping$0[expandMotionGeometryH12.getStrategy().ordinal()];
            if (i == 1) {
                str2 = "setExpanded[";
                sportFloatWindowHelper.s0().setValue(40);
                sportFloatWindowHelper.W0().setValue(Boolean.TRUE);
                sportFloatWindowHelper.t1("expand_top_" + expandMotionGeometryH12.getReason());
                t08.l(sportFloatWindowHelper, "phase[" + iC1 + "] TOP dataMotion+opFade PARALLEL reason=" + expandMotionGeometryH12.getReason() + ", safeTop=" + expandMotionGeometryH12.getSafeTop() + ", maxWmTop=" + expandMotionGeometryH12.getMaxWmTop() + ", wmTop=" + expandMotionGeometryH12.getStartLayoutY() + "(screen), topSpaceDp=" + expandMotionGeometryH12.getTopSpaceDp() + ", bottomRoomDp=" + expandMotionGeometryH12.getBottomRoomDp() + ", offset=0->36, layoutY unchanged=" + expandMotionGeometryH12.getStartLayoutY());
                String reason = expandMotionGeometryH12.getReason();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("expand_top_");
                sb3.append(reason);
                t08.d(sportFloatWindowHelper, sb3.toString(), iC1, new MotionSyncSpec(0.0f, 40.0f, expandMotionGeometryH12.getStartDataTopPx(), expandMotionGeometryH12.getEndDataTopPx(), expandMotionGeometryH12.getStartTranslationY(), expandMotionGeometryH12.getEndTranslationY(), null, null, 192, null), 0L, null, 24, null);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                sportFloatWindowHelper.s0().setValue(40);
                sportFloatWindowHelper.W0().setValue(Boolean.TRUE);
                sportFloatWindowHelper.t1("expand_bottom");
                float fA = w08Var.a(true);
                String str3 = "phase[" + iC1 + "] BOTTOM expand reason=" + expandMotionGeometryH12.getReason() + ", safeTop=" + expandMotionGeometryH12.getSafeTop() + ", maxWmTop=" + expandMotionGeometryH12.getMaxWmTop() + ", topSpaceDp=" + expandMotionGeometryH12.getTopSpaceDp() + ", bottomRoomDp=" + expandMotionGeometryH12.getBottomRoomDp() + ", layoutY=" + expandMotionGeometryH12.getStartLayoutY() + "->" + expandMotionGeometryH12.getEndLayoutY() + ", offset=0->36, wantDataNetShiftDp=" + fA + ", wantDataTop=" + expandMotionGeometryH12.getStartDataTopPx() + "->" + expandMotionGeometryH12.getEndDataTopPx();
                sportFloatWindowHelper = sportFloatWindowHelper;
                t08.l(sportFloatWindowHelper, str3);
                MotionSyncSpec motionSyncSpec = new MotionSyncSpec(0.0f, 40.0f, expandMotionGeometryH12.getStartDataTopPx(), expandMotionGeometryH12.getEndDataTopPx(), expandMotionGeometryH12.getStartTranslationY(), expandMotionGeometryH12.getEndTranslationY(), Integer.valueOf(expandMotionGeometryH12.getStartLayoutY()), Integer.valueOf(expandMotionGeometryH12.getEndLayoutY()));
                str2 = "setExpanded[";
                t08.f(sportFloatWindowHelper, "expand_bottom_lift", iC1, motionSyncSpec, 0L, null, 24, null);
            }
            str = str2;
        } else {
            sportFloatWindowHelper = sportFloatWindowHelper2;
            Float value = sportFloatWindowHelper.t0().getValue();
            float fFloatValue = value != null ? value.floatValue() : sportFloatWindowHelper.s0().getValue().intValue();
            sportFloatWindowHelper.t0().setValue(Float.valueOf(RangesKt.coerceAtLeast(fFloatValue, 0.0f)));
            sportFloatWindowHelper.W0().setValue(Boolean.FALSE);
            k.a(sportFloatWindowHelper, "collapse[" + iC1 + "] afterFlag", "holdOffset=" + fFloatValue + " lastStrategy=" + sportFloatWindowHelper.getLastExpandStrategy() + "/" + sportFloatWindowHelper.getLastExpandReason());
            int i2 = a.$EnumSwitchMapping$0[sportFloatWindowHelper.getLastExpandStrategy().ordinal()];
            if (i2 == 1) {
                str = "setExpanded[";
                t08.l(sportFloatWindowHelper, "phase[" + iC1 + "] TOP collapse reason=" + sportFloatWindowHelper.getLastExpandReason() + ", holdOffset=" + fFloatValue + ", layoutY unchanged");
                sportFloatWindowHelper.s(iC1);
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
                int expandEndLayoutY = layoutParams != null ? layoutParams.y : sportFloatWindowHelper.getExpandEndLayoutY();
                int expandStartLayoutY = sportFloatWindowHelper.getExpandStartLayoutY();
                int iP = n.p(sportFloatWindowHelper, null, 1, null);
                w08 w08Var2 = w08.a;
                float fA2 = w08Var2.a(false);
                FloatWindowMode floatWindowModeF2 = w08Var2.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue());
                WindowManager.LayoutParams layoutParams2 = sportFloatWindowHelper.getLayoutParams();
                int i3 = layoutParams2 != null ? layoutParams2.height : 0;
                Pair<Integer, Integer> pairJ02 = sportFloatWindowHelper.j0();
                if (pairJ02 != null) {
                    str = "setExpanded[";
                    iIntValue = pairJ02.getSecond().intValue();
                } else {
                    str = "setExpanded[";
                    iIntValue = 0;
                }
                boolean z = floatWindowModeF2 == FloatWindowMode.VIDEO_FG && w08Var2.i(expandStartLayoutY, i3, iIntValue);
                t08.l(sportFloatWindowHelper, "phase[" + iC1 + "] BOTTOM collapse reason=" + sportFloatWindowHelper.getLastExpandReason() + ", layoutY=" + expandEndLayoutY + "->" + expandStartLayoutY + ", offset=" + fFloatValue + "->0, wantDataNetShiftDp=" + fA2 + ", anchor=" + sportFloatWindowHelper.getExpandAnchorDataTopPx() + ", mustBakeThenShrink=" + z + " expandedH=" + i3 + " screenH=" + iIntValue);
                if (z) {
                    int iG = w08Var2.g(expandEndLayoutY, RangesKt.coerceAtLeast(iP - expandEndLayoutY, 0));
                    sportFloatWindowHelper.t0().setValue(Float.valueOf(0.0f));
                    sportFloatWindowHelper.s0().setValue(0);
                    ComposeView composeView = sportFloatWindowHelper.getComposeView();
                    if (composeView != null) {
                        composeView.setTranslationY(0.0f);
                    }
                    k.a(sportFloatWindowHelper, "collapse[" + iC1 + "] bakeBeforeShrink", "bakeY=" + iG + " dataTop=" + iP + " endLayout=" + expandStartLayoutY);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("collapse_bottom_bake_");
                    sb4.append(iC1);
                    g(sportFloatWindowHelper, false, sb4.toString(), Integer.valueOf(iG));
                    k.b(sportFloatWindowHelper, "collapse[" + iC1 + "] afterBakeShrink", null, 2, null);
                    t08.f(sportFloatWindowHelper, "collapse_bottom_lift", iC1, new MotionSyncSpec(0.0f, 0.0f, iG, sportFloatWindowHelper.getExpandAnchorDataTopPx(), 0.0f, 0.0f, Integer.valueOf(iG), Integer.valueOf(expandStartLayoutY)), 0L, new Function0() { // from class: com.oplus.aiunit.vision.vz7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.m.s(sportFloatWindowHelper);
                        }
                    }, 8, null);
                } else {
                    t08.f(sportFloatWindowHelper, "collapse_bottom_lift", iC1, new MotionSyncSpec(fFloatValue, 0.0f, iP, sportFloatWindowHelper.getExpandAnchorDataTopPx(), sportFloatWindowHelper.getExpandEndTranslationY(), sportFloatWindowHelper.getExpandStartTranslationY(), Integer.valueOf(expandEndLayoutY), Integer.valueOf(expandStartLayoutY)), 0L, new Function0() { // from class: com.oplus.aiunit.vision.wz7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.cast.floatwindow.m.t(sportFloatWindowHelper, this, iC1);
                        }
                    }, 8, null);
                    sportFloatWindowHelper.s0().setValue(0);
                }
            }
        }
        t08.l(sportFloatWindowHelper, str + iC1 + "] scheduled strategy=" + sportFloatWindowHelper.getLastExpandStrategy() + " reason=" + sportFloatWindowHelper.getLastExpandReason() + " target=" + expanded);
    }

    public final void u(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        sportFloatWindowHelper.A(reason);
        SportFloatWindowHelper.n2(sportFloatWindowHelper, true, reason, 0, false, 12, null);
        sportFloatWindowHelper.W0().setValue(Boolean.FALSE);
        sportFloatWindowHelper.t0().setValue(null);
        sportFloatWindowHelper.s0().setValue(0);
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        t08.l(sportFloatWindowHelper, "snap collapse for mode switch: reason=" + reason + ", layoutY=" + (layoutParams != null ? Integer.valueOf(layoutParams.y) : null));
        StringBuilder sb = new StringBuilder();
        sb.append("snap_");
        sb.append(reason);
        h(this, sportFloatWindowHelper, false, sb.toString(), null, 4, null);
    }

    public final void v(boolean restoreDataPanelTopAnimation, @NotNull String reason, int traceId, boolean clearScreenCompensation) {
        ComposeView composeView;
        Intrinsics.checkNotNullParameter(reason, "reason");
        SportFloatWindowHelper sportFloatWindowHelper = this.h;
        if (sportFloatWindowHelper.getLayoutOnlyAnimator() != null) {
            t08.l(sportFloatWindowHelper, "stopWindowYAnimation[" + traceId + "]: cancel layoutOnly animator, reason=" + reason);
        }
        ValueAnimator layoutOnlyAnimator = sportFloatWindowHelper.getLayoutOnlyAnimator();
        if (layoutOnlyAnimator != null) {
            layoutOnlyAnimator.removeAllListeners();
        }
        ValueAnimator layoutOnlyAnimator2 = sportFloatWindowHelper.getLayoutOnlyAnimator();
        if (layoutOnlyAnimator2 != null) {
            layoutOnlyAnimator2.cancel();
        }
        sportFloatWindowHelper.Q1(null);
        Runnable pendingMotionSettleRunnable = sportFloatWindowHelper.getPendingMotionSettleRunnable();
        if (pendingMotionSettleRunnable != null) {
            ComposeView composeView2 = sportFloatWindowHelper.getComposeView();
            if (composeView2 != null) {
                composeView2.removeCallbacks(pendingMotionSettleRunnable);
            }
            sportFloatWindowHelper.W1(null);
        }
        sportFloatWindowHelper.C("stopWindowYAnimation_" + reason);
        if (clearScreenCompensation && (composeView = sportFloatWindowHelper.getComposeView()) != null) {
            composeView.setTranslationY(0.0f);
        }
        sportFloatWindowHelper.t0().setValue(null);
        if (restoreDataPanelTopAnimation) {
            t08.m(sportFloatWindowHelper, true, reason, traceId);
        }
    }
}
