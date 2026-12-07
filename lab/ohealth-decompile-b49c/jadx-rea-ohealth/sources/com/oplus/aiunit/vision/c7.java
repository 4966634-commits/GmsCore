package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010\t\u001a\u00028\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\fR \u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010(R \u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010(¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/c7;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/ru9;", "Lcom/oplus/aiunit/vision/n7e;", "param", "Lcom/oplus/aiunit/vision/rx9;", "update", "<init>", "(Lcom/oplus/aiunit/vision/n7e;Lcom/oplus/aiunit/vision/rx9;)V", "value", "", "j", "(Ljava/lang/Object;)V", "f", "()V", "Lkotlin/Function0;", "cb", "b", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/animation/ObjectAnimator;", "g", "()Landroid/animation/ObjectAnimator;", "endValue", "e", "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/c7;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/n7e;", "getParam", "()Lcom/oplus/aiunit/vision/n7e;", "Lcom/oplus/aiunit/vision/rx9;", "getUpdate", "()Lcom/oplus/aiunit/vision/rx9;", "c", "Landroid/animation/ObjectAnimator;", "objectAnimator", "d", "Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/Object;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function0;", "startCb", "endCb", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public abstract class c7<T> implements ru9<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Param<T> param;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final rx9 update;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public ObjectAnimator objectAnimator;

    /* renamed from: d, reason: from kotlin metadata */
    public T value;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> startCb;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> endCb;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/c7$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends AnimatorListenerAdapter {
        public final /* synthetic */ c7<T> i;

        public a(c7<T> c7Var) {
            this.i = c7Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Function0 function0 = this.i.endCb;
            if (function0 != null) {
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Function0 function0 = this.i.startCb;
            if (function0 != null) {
            }
        }
    }

    public c7(@NotNull Param<T> param, @NotNull rx9 update) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(update, "update");
        this.param = param;
        this.update = update;
        this.value = param.a();
    }

    @Override // com.oplus.aiunit.vision.ru9
    public void b(@NotNull Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.endCb = cb;
    }

    @NotNull
    public c7<T> e(T endValue) {
        if (this.objectAnimator != null) {
            f();
        }
        ObjectAnimator objectAnimatorA = a(endValue);
        this.objectAnimator = objectAnimatorA;
        if (objectAnimatorA != null) {
            objectAnimatorA.addListener(new a(this));
        }
        return this;
    }

    public void f() {
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.objectAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.objectAnimator = null;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public ObjectAnimator getObjectAnimator() {
        return this.objectAnimator;
    }

    public T h() {
        return this.value;
    }

    public void i(T t) {
        this.value = t;
    }

    public void j(T value) {
        if (Intrinsics.areEqual(h(), value)) {
            return;
        }
        i(value);
        rx9 rx9Var = this.update;
        String name = this.param.getName();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
        rx9Var.a(name, value);
    }
}
