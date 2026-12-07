package com.heytap.sports.cast;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.PathInterpolator;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.FatMaxTrackWeights;
import com.oplus.aiunit.vision.fg7;
import com.oplus.aiunit.vision.xg2;
import com.oplus.aiunit.vision.yd2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 -2\u00020\u0001:\u0002\u001e\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ5\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0011\u0010,\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/heytap/sports/cast/c;", "", "Lcom/heytap/sports/cast/c$b;", "host", "<init>", "(Lcom/heytap/sports/cast/c$b;)V", "", "j", "()V", "g", "", "hr", "low", OvulationTestRecord.Result.HIGH, "", "optimal", "forceSnap", "f", "(FFFZZ)V", "targetS", "targetT", "k", "(FF)V", "startS", CmcdData.OBJECT_TYPE_MANIFEST, "(FFF)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/c$b;", "Lcom/heytap/sports/cast/b;", "value", "b", "Lcom/heytap/sports/cast/b;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/sports/cast/b;", TypedValues.AttributesType.S_FRAME, "c", "Z", "initialized", "Landroid/animation/ValueAnimator;", "d", "Landroid/animation/ValueAnimator;", "animator", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "isInitialized", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxType1MorphController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxType1MorphController.kt\ncom/heytap/sports/cast/FatMaxType1MorphController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
/* loaded from: classes7.dex */
public final class c {
    public static final int f = 8;

    @NotNull
    public static final xg2 g = new xg2(0.7d, 0.22d, 6.3d, 1.0f);

    @NotNull
    public static final yd2 h = new yd2();

    @NotNull
    public static final PathInterpolator i = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final b host;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public FatMaxType1Frame frame;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean initialized;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator animator;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/c$b;", "", "", "clearBackgroundCache", "", "b", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a();

        void b(boolean clearBackgroundCache);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/cast/c$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.c$c, reason: collision with other inner class name */
    public static final class C0471c extends AnimatorListenerAdapter {
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float l;

        public C0471c(float f, float f2, float f3) {
            this.j = f;
            this.k = f2;
            this.l = f3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (c.this.animator != animation) {
                return;
            }
            c.this.frame = new FatMaxType1Frame(this.j, this.k, this.l, null);
            c.this.host.a();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/cast/c$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends AnimatorListenerAdapter {
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;

        public d(float f, float f2) {
            this.j = f;
            this.k = f2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (c.this.animator != animation) {
                return;
            }
            c.this.frame = new FatMaxType1Frame(this.j, this.k, c.this.getFrame().getBloom(), null);
            c.this.host.a();
        }
    }

    public c(@NotNull b host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.frame = new FatMaxType1Frame(0.5f, 0.0f, 0.0f, null);
    }

    public static final void l(FatMaxTrackWeights fatMaxTrackWeights, FatMaxTrackWeights fatMaxTrackWeights2, float f2, float f3, c cVar, float f4, float f5, float f6, float f7, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float fCoerceIn = RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
        com.heytap.sports.cast.d dVar = com.heytap.sports.cast.d.a;
        float f8 = f3 - f2;
        float f9 = f4 + ((f5 - f4) * fCoerceIn);
        float f10 = f6 + ((f7 - f6) * fCoerceIn);
        cVar.frame = new FatMaxType1Frame(f9, f10, f2 + (f8 * h.getInterpolation(dVar.a(anim.getCurrentPlayTime()))), dVar.j(fatMaxTrackWeights, fatMaxTrackWeights2, fFloatValue));
        cVar.host.b(true);
    }

    public static final void n(c cVar, float f2, float f3, float f4, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        cVar.frame = new FatMaxType1Frame(f2 + ((f3 - f2) * ((Float) animatedValue).floatValue()), f4, cVar.frame.getBloom(), null);
        cVar.host.b(false);
    }

    public final void f(float hr, float low, float high, boolean optimal, boolean forceSnap) {
        fg7 fg7Var = fg7.a;
        float fE = fg7Var.e(optimal);
        FatMaxTrackWeights.Companion companion = FatMaxTrackWeights.INSTANCE;
        float f2 = fg7Var.f(hr, low, high, optimal, optimal ? companion.b() : companion.c());
        if (forceSnap || !this.initialized) {
            g();
            this.frame = FatMaxType1Frame.INSTANCE.a(optimal, f2, fE);
            this.initialized = true;
            this.host.a();
            return;
        }
        if (Math.abs(this.frame.getDisplayS() - f2) >= 5.0E-4f || Math.abs(this.frame.getDisplayT() - fE) >= 5.0E-4f || this.frame.getLiveWeights() != null) {
            k(f2, fE);
        }
    }

    public final void g() {
        ValueAnimator valueAnimator = this.animator;
        this.animator = null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final FatMaxType1Frame getFrame() {
        return this.frame;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getInitialized() {
        return this.initialized;
    }

    public final void j() {
        g();
        this.initialized = false;
        this.frame = new FatMaxType1Frame(0.5f, 0.0f, 0.0f, null);
    }

    public final void k(final float targetS, final float targetT) {
        g();
        final float displayS = this.frame.getDisplayS();
        final float displayT = this.frame.getDisplayT();
        if (Math.abs(targetT - displayT) <= 0.01f) {
            m(displayS, targetS, targetT);
            return;
        }
        boolean z = targetT < displayT;
        FatMaxTrackWeights liveWeights = this.frame.getLiveWeights();
        if (liveWeights == null) {
            liveWeights = FatMaxTrackWeights.INSTANCE.a(displayT);
        }
        final FatMaxTrackWeights fatMaxTrackWeights = liveWeights;
        FatMaxTrackWeights.Companion companion = FatMaxTrackWeights.INSTANCE;
        final FatMaxTrackWeights fatMaxTrackWeightsB = z ? companion.b() : companion.c();
        final float bloom = this.frame.getBloom();
        final float f2 = z ? 1.0f : 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1050L);
        valueAnimatorOfFloat.setInterpolator(g);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.ki7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.heytap.sports.cast.c.l(fatMaxTrackWeights, fatMaxTrackWeightsB, bloom, f2, this, displayS, targetS, displayT, targetT, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C0471c(targetS, targetT, f2));
        valueAnimatorOfFloat.start();
        this.animator = valueAnimatorOfFloat;
    }

    public final void m(final float startS, final float targetS, final float targetT) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(i);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.li7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.heytap.sports.cast.c.n(this.i, startS, targetS, targetT, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new d(targetS, targetT));
        valueAnimatorOfFloat.start();
        this.animator = valueAnimatorOfFloat;
    }
}
