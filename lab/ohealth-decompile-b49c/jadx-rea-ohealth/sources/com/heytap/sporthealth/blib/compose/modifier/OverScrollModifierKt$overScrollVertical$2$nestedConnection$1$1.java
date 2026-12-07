package com.heytap.sporthealth.blib.compose.modifier;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationResult;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

@Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R.\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010(\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010'R*\u0010,\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010'¨\u0006-"}, d2 = {"com/heytap/sporthealth/blib/compose/modifier/OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/geometry/Offset;", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "getVisibilityThreshold", "()F", "visibilityThreshold", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "j", "Landroidx/compose/animation/core/Animatable;", "c", "()Landroidx/compose/animation/core/Animatable;", "f", "(Landroidx/compose/animation/core/Animatable;)V", "lastFlingAnimator", "value", "k", "getOffsetY", "g", "(F)V", "offsetY", CmcdData.STREAM_TYPE_LIVE, "getTotalOffsetY", CmcdData.STREAMING_FORMAT_HLS, "totalOffsetY", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 implements NestedScrollConnection {

    /* renamed from: i, reason: from kotlin metadata */
    public final float visibilityThreshold = 0.5f;

    /* renamed from: j, reason: from kotlin metadata */
    public Animatable<Float, AnimationVector1D> lastFlingAnimator;

    /* renamed from: k, reason: from kotlin metadata */
    public float offsetY;

    /* renamed from: l, reason: from kotlin metadata */
    public float totalOffsetY;
    public final /* synthetic */ MutableState<Float> m;
    public final /* synthetic */ Function1<Float, Unit> n;
    public final /* synthetic */ Function1<Float, Unit> o;
    public final /* synthetic */ NestedScrollDispatcher p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Function2<Float, Float, Float> r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float t;

    /* JADX WARN: Multi-variable type inference failed */
    public OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1(MutableState<Float> mutableState, Function1<? super Float, Unit> function1, Function1<? super Float, Unit> function12, NestedScrollDispatcher nestedScrollDispatcher, boolean z, Function2<? super Float, ? super Float, Float> function2, float f, float f2) {
        this.m = mutableState;
        this.n = function1;
        this.o = function12;
        this.p = nestedScrollDispatcher;
        this.q = z;
        this.r = function2;
        this.s = f;
        this.t = f2;
        this.offsetY = OverScrollModifierKt.j(mutableState);
    }

    public static final Unit d(OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1, Function2 function2, Animatable animateTo) {
        Intrinsics.checkNotNullParameter(animateTo, "$this$animateTo");
        overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.g(((Number) function2.invoke(Float.valueOf(overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.offsetY), Float.valueOf(((Number) animateTo.getValue()).floatValue() - overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.offsetY))).floatValue());
        return Unit.INSTANCE;
    }

    public static final Unit e(OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1, Function2 function2, Animatable animateTo) {
        Intrinsics.checkNotNullParameter(animateTo, "$this$animateTo");
        overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.g(((Number) function2.invoke(Float.valueOf(overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.offsetY), Float.valueOf(((Number) animateTo.getValue()).floatValue() - overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.offsetY))).floatValue());
        return Unit.INSTANCE;
    }

    public final Animatable<Float, AnimationVector1D> c() {
        Animatable<Float, AnimationVector1D> animatable = this.lastFlingAnimator;
        if (animatable != null) {
            return animatable;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lastFlingAnimator");
        return null;
    }

    public final void f(Animatable<Float, AnimationVector1D> animatable) {
        Intrinsics.checkNotNullParameter(animatable, "<set-?>");
        this.lastFlingAnimator = animatable;
    }

    public final void g(float f) {
        this.offsetY = f;
        OverScrollModifierKt.k(this.m, f);
        Function1<Float, Unit> function1 = this.n;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
    }

    public final void h(float f) {
        this.totalOffsetY = f;
        Function1<Float, Unit> function1 = this.o;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo391onPostFlingRZ2iAVY(long j, long j2, Continuation<? super Velocity> continuation) {
        OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1 overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1;
        long j3;
        long jM4608minusAH228Gc;
        long j4;
        long j5;
        long j6;
        if (continuation instanceof OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1) {
            overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1 = (OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1) continuation;
            int i = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1.label = i - Integer.MIN_VALUE;
            } else {
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1 = new OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1(this, continuation);
            }
        }
        OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1 overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$1;
        Object objM3079dispatchPostFlingRZ2iAVY = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM3079dispatchPostFlingRZ2iAVY);
            if (this.q) {
                NestedScrollDispatcher nestedScrollDispatcher = this.p;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$0 = j;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$1 = j2;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$2 = j2;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.label = 1;
                objM3079dispatchPostFlingRZ2iAVY = nestedScrollDispatcher.m3079dispatchPostFlingRZ2iAVY(j, j2, overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12);
                if (objM3079dispatchPostFlingRZ2iAVY != coroutine_suspended) {
                    j3 = j;
                    j5 = j2;
                    j4 = j5;
                }
                return coroutine_suspended;
            }
            j3 = j;
            jM4608minusAH228Gc = j2;
            j4 = jM4608minusAH228Gc;
            f(AnimatableKt.Animatable$default(this.offsetY, 0.0f, 2, null));
            Animatable<Float, AnimationVector1D> animatableC = c();
            Float fBoxFloat = Boxing.boxFloat(0.0f);
            SpringSpec springSpecSpring = AnimationSpecKt.spring(this.s, this.t, Boxing.boxFloat(this.visibilityThreshold));
            Float fBoxFloat2 = Boxing.boxFloat(Velocity.m4606getYimpl(jM4608minusAH228Gc) * 0.6f);
            final Function2<Float, Float, Float> function2 = this.r;
            Function1<? super Animatable<Float, V>, Unit> function1 = new Function1() { // from class: com.oplus.aiunit.vision.xxd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.d(this.i, function2, (Animatable) obj);
                }
            };
            overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$0 = j3;
            overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$1 = j4;
            overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$2 = jM4608minusAH228Gc;
            overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.label = 2;
            objM3079dispatchPostFlingRZ2iAVY = animatableC.animateTo(fBoxFloat, springSpecSpring, fBoxFloat2, function1, overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12);
            if (objM3079dispatchPostFlingRZ2iAVY != coroutine_suspended) {
                j6 = j4;
                float fFloatValue = ((Number) ((AnimationResult) objM3079dispatchPostFlingRZ2iAVY).getEndState().getVelocity()).floatValue();
                f2b.c("overScrollVertical", "onPostFling available=" + Velocity.m4612toStringimpl(j6) + "; offsetY=" + (Velocity.m4606getYimpl(j6) - fFloatValue));
                return Velocity.m4596boximpl(VelocityKt.Velocity(0.0f, Velocity.m4606getYimpl(j6) - fFloatValue));
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j6 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$1;
            ResultKt.throwOnFailure(objM3079dispatchPostFlingRZ2iAVY);
            float fFloatValue2 = ((Number) ((AnimationResult) objM3079dispatchPostFlingRZ2iAVY).getEndState().getVelocity()).floatValue();
            f2b.c("overScrollVertical", "onPostFling available=" + Velocity.m4612toStringimpl(j6) + "; offsetY=" + (Velocity.m4606getYimpl(j6) - fFloatValue2));
            return Velocity.m4596boximpl(VelocityKt.Velocity(0.0f, Velocity.m4606getYimpl(j6) - fFloatValue2));
        }
        j5 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$2;
        j4 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$1;
        j3 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$0;
        ResultKt.throwOnFailure(objM3079dispatchPostFlingRZ2iAVY);
        jM4608minusAH228Gc = Velocity.m4608minusAH228Gc(j5, ((Velocity) objM3079dispatchPostFlingRZ2iAVY).getPackedValue());
        f(AnimatableKt.Animatable$default(this.offsetY, 0.0f, 2, null));
        Animatable<Float, AnimationVector1D> animatableC2 = c();
        Float fBoxFloat3 = Boxing.boxFloat(0.0f);
        SpringSpec springSpecSpring2 = AnimationSpecKt.spring(this.s, this.t, Boxing.boxFloat(this.visibilityThreshold));
        Float fBoxFloat22 = Boxing.boxFloat(Velocity.m4606getYimpl(jM4608minusAH228Gc) * 0.6f);
        final Function2 function22 = this.r;
        Function1<? super Animatable<Float, V>, Unit> function12 = new Function1() { // from class: com.oplus.aiunit.vision.xxd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.d(this.i, function22, (Animatable) obj);
            }
        };
        overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$0 = j3;
        overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$1 = j4;
        overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.J$2 = jM4608minusAH228Gc;
        overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12.label = 2;
        objM3079dispatchPostFlingRZ2iAVY = animatableC2.animateTo(fBoxFloat3, springSpecSpring2, fBoxFloat22, function12, overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPostFling$12);
        if (objM3079dispatchPostFlingRZ2iAVY != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo392onPostScrollDzOQY0M(long consumed, long available, int source) {
        long j;
        long j2;
        int i;
        long jM1822minusMKHz9U;
        if (this.q) {
            j = consumed;
            j2 = available;
            i = source;
            jM1822minusMKHz9U = Offset.m1822minusMKHz9U(j2, this.p.m3080dispatchPostScrollDzOQY0M(j, j2, i));
        } else {
            j = consumed;
            j2 = available;
            i = source;
            jM1822minusMKHz9U = j2;
        }
        h(this.totalOffsetY + Offset.m1819getYimpl(j));
        NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
        if (NestedScrollSource.m3086equalsimpl0(i, companion.m3092getFlingWNlRxjI())) {
            g(this.offsetY + Offset.m1819getYimpl(jM1822minusMKHz9U));
        } else {
            g(this.r.invoke(Float.valueOf(this.offsetY), Float.valueOf(Offset.m1819getYimpl(jM1822minusMKHz9U))).floatValue());
        }
        float fM1819getYimpl = NestedScrollSource.m3086equalsimpl0(i, companion.m3092getFlingWNlRxjI()) ? Offset.m1819getYimpl(j2) / 5 : Offset.m1819getYimpl(j2);
        f2b.c("overScrollVertical", "onPostScroll consumed=" + Offset.m1826toStringimpl(j) + "; totalOffsetY=" + this.totalOffsetY + "; available=" + Offset.m1826toStringimpl(j2) + "; offsetY=" + Offset.m1819getYimpl(j2));
        return OffsetKt.Offset(0.0f, fM1819getYimpl);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r1 == r2) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo633onPreFlingQWom1Mo(long j, Continuation<? super Velocity> continuation) {
        OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1 overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1;
        long j2;
        long jM4616getZero9UxMQ8M;
        long jM4608minusAH228Gc;
        Ref.FloatRef floatRef;
        float f;
        Object objAnimateTo;
        Ref.FloatRef floatRef2;
        long j3;
        long j4;
        Ref.FloatRef floatRef3;
        if (continuation instanceof OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1) {
            overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1 = (OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1) continuation;
            int i = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1.label = i - Integer.MIN_VALUE;
            } else {
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1 = new OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1(this, continuation);
            }
        }
        OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1 overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$1;
        Object objM3081dispatchPreFlingQWom1Mo = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM3081dispatchPreFlingQWom1Mo);
            if (this.lastFlingAnimator != null && c().isRunning()) {
                Animatable<Float, AnimationVector1D> animatableC = c();
                j2 = j;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$0 = j2;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.label = 1;
                if (animatableC.stop(overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j4 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$1;
                    j3 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$0;
                    floatRef3 = (Ref.FloatRef) overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.L$1;
                    floatRef2 = (Ref.FloatRef) overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.L$0;
                    ResultKt.throwOnFailure(objM3081dispatchPreFlingQWom1Mo);
                    floatRef3.element = ((Number) ((AnimationResult) objM3081dispatchPreFlingQWom1Mo).getEndState().getVelocity()).floatValue();
                    jM4616getZero9UxMQ8M = j4;
                    j2 = j3;
                    floatRef = floatRef2;
                    f2b.c("overScrollVertical", "onPreFling available=" + Velocity.m4612toStringimpl(j2) + "; offsetY=" + (Velocity.m4606getYimpl(j2) - floatRef.element));
                    return Velocity.m4596boximpl(VelocityKt.Velocity(Velocity.m4605getXimpl(jM4616getZero9UxMQ8M), Velocity.m4606getYimpl(j2) - floatRef.element));
                }
                j2 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$0;
                ResultKt.throwOnFailure(objM3081dispatchPreFlingQWom1Mo);
                jM4616getZero9UxMQ8M = ((Velocity) objM3081dispatchPreFlingQWom1Mo).getPackedValue();
                jM4608minusAH228Gc = Velocity.m4608minusAH228Gc(j2, jM4616getZero9UxMQ8M);
                floatRef = new Ref.FloatRef();
                floatRef.element = Velocity.m4606getYimpl(jM4608minusAH228Gc);
                if (Math.abs(this.offsetY) >= this.visibilityThreshold && Math.signum(Velocity.m4606getYimpl(jM4608minusAH228Gc)) != Math.signum(this.offsetY)) {
                    Animatable<Float, AnimationVector1D> animatableAnimatable$default = AnimatableKt.Animatable$default(this.offsetY, 0.0f, 2, null);
                    f = floatRef.element;
                    if (f >= 0.0f) {
                        Animatable.updateBounds$default(animatableAnimatable$default, Boxing.boxFloat(0.0f), null, 2, null);
                    } else if (f > 0.0f) {
                        Animatable.updateBounds$default(animatableAnimatable$default, null, Boxing.boxFloat(0.0f), 1, null);
                    }
                    f(animatableAnimatable$default);
                    Animatable<Float, AnimationVector1D> animatableC2 = c();
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    SpringSpec springSpecSpring = AnimationSpecKt.spring(this.s, this.t, Boxing.boxFloat(this.visibilityThreshold));
                    Float fBoxFloat2 = Boxing.boxFloat(floatRef.element * 0.6f);
                    final Function2<Float, Float, Float> function2 = this.r;
                    Function1<? super Animatable<Float, V>, Unit> function1 = new Function1() { // from class: com.oplus.aiunit.vision.yxd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.e(this.i, function2, (Animatable) obj);
                        }
                    };
                    overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.L$0 = floatRef;
                    overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.L$1 = floatRef;
                    overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$0 = j2;
                    overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$1 = jM4616getZero9UxMQ8M;
                    overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$2 = jM4608minusAH228Gc;
                    overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.label = 3;
                    objAnimateTo = animatableC2.animateTo(fBoxFloat, springSpecSpring, fBoxFloat2, function1, overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12);
                    if (objAnimateTo != coroutine_suspended) {
                        floatRef2 = floatRef;
                        j3 = j2;
                        j4 = jM4616getZero9UxMQ8M;
                        objM3081dispatchPreFlingQWom1Mo = objAnimateTo;
                        floatRef3 = floatRef2;
                        floatRef3.element = ((Number) ((AnimationResult) objM3081dispatchPreFlingQWom1Mo).getEndState().getVelocity()).floatValue();
                        jM4616getZero9UxMQ8M = j4;
                        j2 = j3;
                        floatRef = floatRef2;
                    }
                    return coroutine_suspended;
                }
                f2b.c("overScrollVertical", "onPreFling available=" + Velocity.m4612toStringimpl(j2) + "; offsetY=" + (Velocity.m4606getYimpl(j2) - floatRef.element));
                return Velocity.m4596boximpl(VelocityKt.Velocity(Velocity.m4605getXimpl(jM4616getZero9UxMQ8M), Velocity.m4606getYimpl(j2) - floatRef.element));
            }
            j2 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$0;
            ResultKt.throwOnFailure(objM3081dispatchPreFlingQWom1Mo);
        }
        if (!this.q) {
            jM4616getZero9UxMQ8M = Velocity.INSTANCE.m4616getZero9UxMQ8M();
            jM4608minusAH228Gc = Velocity.m4608minusAH228Gc(j2, jM4616getZero9UxMQ8M);
            floatRef = new Ref.FloatRef();
            floatRef.element = Velocity.m4606getYimpl(jM4608minusAH228Gc);
            if (Math.abs(this.offsetY) >= this.visibilityThreshold) {
                Animatable<Float, AnimationVector1D> animatableAnimatable$default2 = AnimatableKt.Animatable$default(this.offsetY, 0.0f, 2, null);
                f = floatRef.element;
                if (f >= 0.0f) {
                }
                f(animatableAnimatable$default2);
                Animatable<Float, AnimationVector1D> animatableC22 = c();
                Float fBoxFloat3 = Boxing.boxFloat(0.0f);
                SpringSpec springSpecSpring2 = AnimationSpecKt.spring(this.s, this.t, Boxing.boxFloat(this.visibilityThreshold));
                Float fBoxFloat22 = Boxing.boxFloat(floatRef.element * 0.6f);
                final Function2 function22 = this.r;
                Function1<? super Animatable<Float, V>, Unit> function12 = new Function1() { // from class: com.oplus.aiunit.vision.yxd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1.e(this.i, function22, (Animatable) obj);
                    }
                };
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.L$0 = floatRef;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.L$1 = floatRef;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$0 = j2;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$1 = jM4616getZero9UxMQ8M;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$2 = jM4608minusAH228Gc;
                overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.label = 3;
                objAnimateTo = animatableC22.animateTo(fBoxFloat3, springSpecSpring2, fBoxFloat22, function12, overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12);
                if (objAnimateTo != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            f2b.c("overScrollVertical", "onPreFling available=" + Velocity.m4612toStringimpl(j2) + "; offsetY=" + (Velocity.m4606getYimpl(j2) - floatRef.element));
            return Velocity.m4596boximpl(VelocityKt.Velocity(Velocity.m4605getXimpl(jM4616getZero9UxMQ8M), Velocity.m4606getYimpl(j2) - floatRef.element));
        }
        NestedScrollDispatcher nestedScrollDispatcher = this.p;
        overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.J$0 = j2;
        overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12.label = 2;
        objM3081dispatchPreFlingQWom1Mo = nestedScrollDispatcher.m3081dispatchPreFlingQWom1Mo(j2, overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreFling$12);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo393onPreScrollOzD1aCk(long available, int source) {
        if (this.lastFlingAnimator != null && c().isRunning()) {
            BuildersKt__Builders_commonKt.launch$default(this.p.getCoroutineScope(), null, null, new OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreScroll$1(this, null), 3, null);
        }
        long jM1822minusMKHz9U = this.q ? Offset.m1822minusMKHz9U(available, this.p.m3082dispatchPreScrollOzD1aCk(available, source)) : available;
        boolean z = Math.signum(Offset.m1819getYimpl(jM1822minusMKHz9U)) == Math.signum(this.offsetY);
        if (Math.abs(this.offsetY) <= this.visibilityThreshold || z) {
            return Offset.m1822minusMKHz9U(available, jM1822minusMKHz9U);
        }
        float fM1819getYimpl = this.offsetY + Offset.m1819getYimpl(jM1822minusMKHz9U);
        if (Math.signum(this.offsetY) != Math.signum(fM1819getYimpl)) {
            g(0.0f);
            f2b.c("overScrollVertical", "onPreScroll available=" + Offset.m1826toStringimpl(available) + "; offsetY=" + fM1819getYimpl);
            return OffsetKt.Offset(0.0f, fM1819getYimpl);
        }
        g(this.r.invoke(Float.valueOf(this.offsetY), Float.valueOf(Offset.m1819getYimpl(jM1822minusMKHz9U))).floatValue());
        f2b.c("overScrollVertical", "onPreScroll available=" + Offset.m1826toStringimpl(available) + "; offsetY=" + Offset.m1819getYimpl(available));
        return OffsetKt.Offset(0.0f, Offset.m1819getYimpl(available));
    }
}
