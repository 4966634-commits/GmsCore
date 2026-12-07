package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.sports.cast.floatwindow.FloatWindowMode;
import com.heytap.sports.cast.floatwindow.SportFloatWindowHelper;
import com.oplus.aiunit.vision.t08;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a3\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aG\u0010\u0017\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aG\u0010\u0019\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0019\u0010\u0018\u001a+\u0010\u001c\u001a\u00020\b*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "", "offsetDp", "translationY", "", "reason", "", "traceId", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;FFLjava/lang/String;I)V", "layoutY", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;ILjava/lang/Float;Ljava/lang/String;I)V", "message", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/wec;", "syncSpec", "", "durationMs", "Lkotlin/Function0;", "onSettled", "c", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Ljava/lang/String;ILcom/oplus/aiunit/vision/wec;JLkotlin/jvm/functions/Function0;)V", "e", "", XmlReader.VALUE_ENABLE, CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;ZLjava/lang/String;I)V", "j", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;I)V", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class t08 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/oplus/aiunit/vision/t08$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Animator.AnimatorListener {
        public final /* synthetic */ SportFloatWindowHelper i;
        public final /* synthetic */ int j;
        public final /* synthetic */ String k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ MotionSyncSpec m;
        public final /* synthetic */ Function0<Unit> n;

        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/t08$a$a", "Ljava/lang/Runnable;", "", "run", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "attempts", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.t08$a$a, reason: collision with other inner class name */
        public static final class RunnableC0562a implements Runnable {

            /* renamed from: i, reason: from kotlin metadata */
            public int attempts;
            public final /* synthetic */ SportFloatWindowHelper j;
            public final /* synthetic */ int k;
            public final /* synthetic */ MotionSyncSpec l;
            public final /* synthetic */ int m;
            public final /* synthetic */ String n;
            public final /* synthetic */ int o;
            public final /* synthetic */ Function0<Unit> p;
            public final /* synthetic */ ComposeView q;

            public RunnableC0562a(SportFloatWindowHelper sportFloatWindowHelper, int i, MotionSyncSpec motionSyncSpec, int i2, String str, int i3, Function0<Unit> function0, ComposeView composeView) {
                this.j = sportFloatWindowHelper;
                this.k = i;
                this.l = motionSyncSpec;
                this.m = i2;
                this.n = str;
                this.o = i3;
                this.p = function0;
                this.q = composeView;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.j.getMotionTraceSeq() != this.k || this.j.getLayoutOnlyAnimator() != null) {
                    if (this.j.getPendingMotionSettleRunnable() == this) {
                        this.j.W1(null);
                        return;
                    }
                    return;
                }
                int iT = com.heytap.sports.cast.floatwindow.n.T(this.j);
                float fD = w08.a.d(this.l.getEndDataTopPx(), iT, this.m);
                t08.h(this.j, this.l.getEndTopDp(), fD, this.n + "_settle_lock", this.k);
                this.attempts = this.attempts + 1;
                boolean z = Math.abs(fD - this.l.getEndTranslationY()) <= 0.5f;
                if (Math.abs(iT - this.o) > 1 && !z && this.attempts < 4) {
                    ComposeView composeView = this.q;
                    if (composeView != null) {
                        composeView.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                if (Math.abs(iT - this.o) > 1) {
                    t08.l(this.j, "layoutOffset[" + this.k + "] settle timeout: reason=" + this.n + ", expectedWmTop=" + this.o + ", actualWmTop=" + iT + ", lockedTy=" + fD + ", tyAlreadyAtEnd=" + z);
                }
                if (this.j.getPendingMotionSettleRunnable() == this) {
                    this.j.W1(null);
                }
                this.p.invoke();
            }
        }

        public a(SportFloatWindowHelper sportFloatWindowHelper, int i, String str, boolean z, MotionSyncSpec motionSyncSpec, Function0<Unit> function0) {
            this.i = sportFloatWindowHelper;
            this.j = i;
            this.k = str;
            this.l = z;
            this.m = motionSyncSpec;
            this.n = function0;
        }

        public static final Unit b(SportFloatWindowHelper sportFloatWindowHelper, int i, MotionSyncSpec motionSyncSpec, String str, Function0 function0) {
            if (sportFloatWindowHelper.getMotionTraceSeq() == i && sportFloatWindowHelper.getLayoutOnlyAnimator() == null) {
                t08.h(sportFloatWindowHelper, motionSyncSpec.getEndTopDp(), motionSyncSpec.getEndTranslationY(), str + "_end", i);
                int iP = com.heytap.sports.cast.floatwindow.n.p(sportFloatWindowHelper, null, 1, null);
                int endDataTopPx = iP - motionSyncSpec.getEndDataTopPx();
                int endDataTopPx2 = motionSyncSpec.getEndDataTopPx();
                WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
                Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.y) : null;
                t08.l(sportFloatWindowHelper, "layoutOffset[" + i + "] onEnd: reason=" + str + ", wantDataTop=" + endDataTopPx2 + ", actual=" + iP + ", err=" + endDataTopPx + ", layoutY=" + numValueOf + ", ty=" + motionSyncSpec.getEndTranslationY());
                if (function0 != null) {
                    function0.invoke();
                }
                sportFloatWindowHelper.t0().setValue(null);
                t08.m(sportFloatWindowHelper, true, "layoutOffset onEnd", i);
                if (sportFloatWindowHelper.W0().getValue().booleanValue()) {
                    WindowManager.LayoutParams layoutParams2 = sportFloatWindowHelper.getLayoutParams();
                    t08.l(sportFloatWindowHelper, "persistRatioOnly skipped on expand end: reason=" + str + ", layoutY=" + (layoutParams2 != null ? Integer.valueOf(layoutParams2.y) : null) + ", dataTop=" + iP);
                    com.heytap.sports.cast.floatwindow.t.c(sportFloatWindowHelper, "expand_end_skip_persist", "traceId=" + i + ", reason=" + str + ", wantDataTop=" + motionSyncSpec.getEndDataTopPx() + ", actualDataTop=" + iP + ", err=" + endDataTopPx);
                } else {
                    sportFloatWindowHelper.g1();
                    com.heytap.sports.cast.floatwindow.t.c(sportFloatWindowHelper, "expand_or_collapse_end_persist", "traceId=" + i + ", reason=" + str);
                }
                t08.j(sportFloatWindowHelper, i);
            }
            return Unit.INSTANCE;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.i.Q1(null);
            t08.l(this.i, "layoutOffset[" + this.j + "] onCancel: reason=" + this.k);
            t08.m(this.i, true, "layoutOffset onCancel", this.j);
            t08.j(this.i, this.j);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.i.Q1(null);
            if (this.l) {
                WindowManager.LayoutParams layoutParams = this.i.getLayoutParams();
                if (!Intrinsics.areEqual(layoutParams != null ? Integer.valueOf(layoutParams.y) : null, this.m.getEndLayoutY())) {
                    SportFloatWindowHelper sportFloatWindowHelper = this.i;
                    Integer endLayoutY = this.m.getEndLayoutY();
                    Intrinsics.checkNotNull(endLayoutY);
                    t08.i(sportFloatWindowHelper, endLayoutY.intValue(), null, this.k + "_end_layout", this.j);
                }
                t08.h(this.i, this.m.getEndTopDp(), this.m.getEndTranslationY(), this.k + "_end_ty", this.j);
            }
            final SportFloatWindowHelper sportFloatWindowHelper2 = this.i;
            final int i = this.j;
            final MotionSyncSpec motionSyncSpec = this.m;
            final String str = this.k;
            final Function0<Unit> function0 = this.n;
            Function0 function02 = new Function0() { // from class: com.oplus.aiunit.vision.s08
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return t08.a.b(sportFloatWindowHelper2, i, motionSyncSpec, str, function0);
                }
            };
            if (!this.l || this.i.getComposeView() == null) {
                function02.invoke();
                return;
            }
            int iRoundToInt = MathKt.roundToInt(this.m.getEndTopDp() * this.i.getWindowContext().getResources().getDisplayMetrics().density * this.i.M());
            int endDataTopPx = (this.m.getEndDataTopPx() - iRoundToInt) - MathKt.roundToInt(this.m.getEndTranslationY());
            ComposeView composeView = this.i.getComposeView();
            RunnableC0562a runnableC0562a = new RunnableC0562a(this.i, this.j, this.m, iRoundToInt, this.k, endDataTopPx, function02, composeView);
            this.i.W1(runnableC0562a);
            if (composeView != null) {
                composeView.postOnAnimation(runnableC0562a);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            t08.l(this.i, "layoutOffset[" + this.j + "] onStart: reason=" + this.k);
        }
    }

    public static final void c(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull String reason, int i, @NotNull MotionSyncSpec syncSpec, long j, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(syncSpec, "syncSpec");
        e(sportFloatWindowHelper, reason, i, MotionSyncSpec.b(syncSpec, 0.0f, 0.0f, 0, 0, 0.0f, 0.0f, null, null, 63, null), j, function0);
    }

    public static /* synthetic */ void d(SportFloatWindowHelper sportFloatWindowHelper, String str, int i, MotionSyncSpec motionSyncSpec, long j, Function0 function0, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            j = 320;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            function0 = null;
        }
        c(sportFloatWindowHelper, str, i, motionSyncSpec, j2, function0);
    }

    public static final void e(@NotNull final SportFloatWindowHelper sportFloatWindowHelper, @NotNull final String reason, final int i, @NotNull final MotionSyncSpec syncSpec, long j, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(syncSpec, "syncSpec");
        boolean z = false;
        sportFloatWindowHelper.m2(false, "replaceLayoutOffsetAnimator", i, false);
        m(sportFloatWindowHelper, false, reason + " use forced layout values", i);
        if (syncSpec.getStartLayoutY() != null && syncSpec.getEndLayoutY() != null) {
            z = true;
        }
        if (z) {
            Integer startLayoutY = syncSpec.getStartLayoutY();
            Intrinsics.checkNotNull(startLayoutY);
            i(sportFloatWindowHelper, startLayoutY.intValue(), Float.valueOf(syncSpec.getStartTranslationY()), reason + "_start", i);
        }
        h(sportFloatWindowHelper, syncSpec.getStartTopDp(), syncSpec.getStartTranslationY(), reason + "_start", i);
        float startTopDp = syncSpec.getStartTopDp();
        float endTopDp = syncSpec.getEndTopDp();
        Integer startLayoutY2 = syncSpec.getStartLayoutY();
        Integer endLayoutY = syncSpec.getEndLayoutY();
        float startTranslationY = syncSpec.getStartTranslationY();
        float endTranslationY = syncSpec.getEndTranslationY();
        int startDataTopPx = syncSpec.getStartDataTopPx();
        int endDataTopPx = syncSpec.getEndDataTopPx();
        int iT = com.heytap.sports.cast.floatwindow.n.T(sportFloatWindowHelper);
        Boolean value = sportFloatWindowHelper.W0().getValue();
        StringBuilder sb = new StringBuilder();
        final boolean z2 = z;
        sb.append("layoutOffset[");
        sb.append(i);
        sb.append("] start: reason=");
        sb.append(reason);
        sb.append(", offset=");
        sb.append(startTopDp);
        sb.append("->");
        sb.append(endTopDp);
        sb.append(", layoutY=");
        sb.append(startLayoutY2);
        sb.append("->");
        sb.append(endLayoutY);
        sb.append(", ty=");
        sb.append(startTranslationY);
        sb.append("->");
        sb.append(endTranslationY);
        sb.append(", wantDataTop=");
        sb.append(startDataTopPx);
        sb.append("->");
        sb.append(endDataTopPx);
        sb.append(", screenY=");
        sb.append(iT);
        sb.append(", expanded=");
        sb.append(value);
        l(sportFloatWindowHelper, sb.toString());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.4f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.q08
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                t08.g(sportFloatWindowHelper, syncSpec, z2, reason, i, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a(sportFloatWindowHelper, i, reason, z2, syncSpec, function0));
        valueAnimatorOfFloat.start();
        sportFloatWindowHelper.Q1(valueAnimatorOfFloat);
    }

    public static /* synthetic */ void f(SportFloatWindowHelper sportFloatWindowHelper, String str, int i, MotionSyncSpec motionSyncSpec, long j, Function0 function0, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            j = 320;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            function0 = null;
        }
        e(sportFloatWindowHelper, str, i, motionSyncSpec, j2, function0);
    }

    public static final void g(SportFloatWindowHelper sportFloatWindowHelper, MotionSyncSpec motionSyncSpec, boolean z, String str, int i, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        float animatedFraction = animator.getAnimatedFraction();
        float fZ = com.heytap.sports.cast.floatwindow.n.z(sportFloatWindowHelper, motionSyncSpec.getStartTopDp(), motionSyncSpec.getEndTopDp(), animatedFraction);
        int iA = com.heytap.sports.cast.floatwindow.n.A(sportFloatWindowHelper, motionSyncSpec.getStartDataTopPx(), motionSyncSpec.getEndDataTopPx(), animatedFraction);
        if (z) {
            Integer startLayoutY = motionSyncSpec.getStartLayoutY();
            Intrinsics.checkNotNull(startLayoutY);
            int iIntValue = startLayoutY.intValue();
            Integer endLayoutY = motionSyncSpec.getEndLayoutY();
            Intrinsics.checkNotNull(endLayoutY);
            i(sportFloatWindowHelper, com.heytap.sports.cast.floatwindow.n.A(sportFloatWindowHelper, iIntValue, endLayoutY.intValue(), animatedFraction), null, str + "_tick", i);
        }
        float fZ2 = com.heytap.sports.cast.floatwindow.n.z(sportFloatWindowHelper, motionSyncSpec.getStartTranslationY(), motionSyncSpec.getEndTranslationY(), animatedFraction);
        h(sportFloatWindowHelper, fZ, fZ2, str + "_tick", i);
        if (animatedFraction != 0.0f && ((animatedFraction < 0.49f || animatedFraction > 0.51f) && animatedFraction < 0.99f)) {
            return;
        }
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.y) : null;
        l(sportFloatWindowHelper, "layoutOffset[" + i + "] tick: reason=" + str + ", fraction=" + animatedFraction + ", offset=" + fZ + ", layoutY=" + numValueOf + ", desiredDataTop=" + iA + ", dataTop=" + com.heytap.sports.cast.floatwindow.n.p(sportFloatWindowHelper, null, 1, null) + ", ty=" + fZ2);
        if (w08.a.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue()) == FloatWindowMode.VIDEO_FG) {
            com.heytap.sports.cast.floatwindow.k.a(sportFloatWindowHelper, "anim[" + i + "] tick", "reason=" + str + " fraction=" + animatedFraction + " offset=" + fZ + " desiredDataTop=" + iA + " ty=" + fZ2);
        }
    }

    public static final void h(@NotNull SportFloatWindowHelper sportFloatWindowHelper, float f, float f2, @NotNull String reason, int i) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        sportFloatWindowHelper.t0().setValue(Float.valueOf(f));
        ComposeView composeView = sportFloatWindowHelper.getComposeView();
        if (composeView != null && Math.abs(composeView.getTranslationY() - f2) > 0.5f) {
            composeView.setTranslationY(f2);
        }
        if (StringsKt.contains$default((CharSequence) reason, (CharSequence) "_tick", false, 2, (Object) null)) {
            return;
        }
        l(sportFloatWindowHelper, "applyDataOffset[" + i + "]/" + reason + ": offsetDp=" + f + ", trans=" + f2);
    }

    public static final void i(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, @Nullable Float f, @NotNull String reason, int i2) {
        ComposeView composeView;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        if (layoutParams == null || (composeView = sportFloatWindowHelper.getComposeView()) == null) {
            return;
        }
        int iT = com.heytap.sports.cast.floatwindow.n.T(sportFloatWindowHelper);
        int i3 = layoutParams.y;
        layoutParams.y = i;
        if (f != null) {
            composeView.setTranslationY(f.floatValue());
        }
        try {
            sportFloatWindowHelper.P(layoutParams);
            sportFloatWindowHelper.getWindowManager().updateViewLayout(composeView, layoutParams);
        } catch (Exception e) {
            f2b.g("SportFloatWindowHelper", "applyWindowLayoutYOnce failed: " + e.getMessage());
        }
        int iT2 = com.heytap.sports.cast.floatwindow.n.T(sportFloatWindowHelper);
        sportFloatWindowHelper.u1(Integer.valueOf(layoutParams.y - iT2));
        if (StringsKt.contains$default((CharSequence) reason, (CharSequence) "_tick", false, 2, (Object) null)) {
            return;
        }
        l(sportFloatWindowHelper, "wmOneShot[" + i2 + "]/" + reason + ": layoutY=" + i3 + "->" + i + ", screenY=" + iT + "->" + iT2 + ", translationY=" + composeView.getTranslationY() + ", screenDelta=" + (iT2 - iT));
    }

    public static final void j(@NotNull final SportFloatWindowHelper sportFloatWindowHelper, int i) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        if (sportFloatWindowHelper.getPendingReapplyFromDisplayChange()) {
            sportFloatWindowHelper.Y1(false);
            l(sportFloatWindowHelper, "consumePendingReapplyAfterWindowAnimation[" + i + "]: trigger deferred reapply");
            MutableState<Integer> mutableStateI0 = sportFloatWindowHelper.i0();
            mutableStateI0.setValue(Integer.valueOf(mutableStateI0.getValue().intValue() + 1));
            sportFloatWindowHelper.getMainScope().c(new Function0() { // from class: com.oplus.aiunit.vision.r08
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return t08.k(sportFloatWindowHelper);
                }
            });
        }
    }

    public static final Unit k(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.j1(true);
        return Unit.INSTANCE;
    }

    public static final void l(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull String message) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        qz7.a.g(message);
    }

    public static final void m(@NotNull SportFloatWindowHelper sportFloatWindowHelper, boolean z, @NotNull String reason, int i) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        boolean zBooleanValue = sportFloatWindowHelper.k0().getValue().booleanValue();
        sportFloatWindowHelper.k0().setValue(Boolean.valueOf(z));
        if (zBooleanValue != z) {
            l(sportFloatWindowHelper, "setDataPanelTopAnimation[" + i + "] " + zBooleanValue + " -> " + z + ", reason=" + reason);
        }
    }
}
