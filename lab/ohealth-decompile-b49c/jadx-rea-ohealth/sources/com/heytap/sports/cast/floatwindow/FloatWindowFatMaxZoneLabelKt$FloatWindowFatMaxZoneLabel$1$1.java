package com.heytap.sports.cast.floatwindow;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.TextStyle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1", f = "FloatWindowFatMaxZoneLabel.kt", i = {}, l = {56, 57, 70, 71, 72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Easing $ease;
    final /* synthetic */ MutableState<Boolean> $hasShownInitial$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $incomingAlpha;
    final /* synthetic */ MutableState<TextStyle> $incomingStyle$delegate;
    final /* synthetic */ MutableState<String> $incomingText$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $outgoingAlpha;
    final /* synthetic */ MutableState<TextStyle> $outgoingStyle$delegate;
    final /* synthetic */ MutableState<String> $outgoingText$delegate;
    final /* synthetic */ TextStyle $style;
    final /* synthetic */ String $text;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1$1", f = "FloatWindowFatMaxZoneLabel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Easing $ease;
        final /* synthetic */ Animatable<Float, AnimationVector1D> $incomingAlpha;
        final /* synthetic */ Animatable<Float, AnimationVector1D> $outgoingAlpha;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1$1$1", f = "FloatWindowFatMaxZoneLabel.kt", i = {}, l = {74, 75}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C04731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Easing $ease;
            final /* synthetic */ Animatable<Float, AnimationVector1D> $outgoingAlpha;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04731(Animatable<Float, AnimationVector1D> animatable, Easing easing, Continuation<? super C04731> continuation) {
                super(2, continuation);
                this.$outgoingAlpha = animatable;
                this.$ease = easing;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04731(this.$outgoingAlpha, this.$ease, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
            
                if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, null, null, r12, 12, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(70L, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                Animatable<Float, AnimationVector1D> animatable = this.$outgoingAlpha;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(180, 0, this.$ease, 2, null);
                this.label = 2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C04731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1$1$2", f = "FloatWindowFatMaxZoneLabel.kt", i = {}, l = {84, 85}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.sports.cast.floatwindow.FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Easing $ease;
            final /* synthetic */ Animatable<Float, AnimationVector1D> $incomingAlpha;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Animatable<Float, AnimationVector1D> animatable, Easing easing, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$incomingAlpha = animatable;
                this.$ease = easing;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$incomingAlpha, this.$ease, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
            
                if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, null, null, r12, 12, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(130L, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                Animatable<Float, AnimationVector1D> animatable = this.$incomingAlpha;
                Float fBoxFloat = Boxing.boxFloat(1.0f);
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(350, 0, this.$ease, 2, null);
                this.label = 2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Animatable<Float, AnimationVector1D> animatable, Easing easing, Animatable<Float, AnimationVector1D> animatable2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$outgoingAlpha = animatable;
            this.$ease = easing;
            this.$incomingAlpha = animatable2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$outgoingAlpha, this.$ease, this.$incomingAlpha, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C04731(this.$outgoingAlpha, this.$ease, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$incomingAlpha, this.$ease, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1(String str, TextStyle textStyle, Animatable<Float, AnimationVector1D> animatable, Animatable<Float, AnimationVector1D> animatable2, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<TextStyle> mutableState4, MutableState<TextStyle> mutableState5, Easing easing, Continuation<? super FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1> continuation) {
        super(2, continuation);
        this.$text = str;
        this.$style = textStyle;
        this.$outgoingAlpha = animatable;
        this.$incomingAlpha = animatable2;
        this.$hasShownInitial$delegate = mutableState;
        this.$outgoingText$delegate = mutableState2;
        this.$incomingText$delegate = mutableState3;
        this.$outgoingStyle$delegate = mutableState4;
        this.$incomingStyle$delegate = mutableState5;
        this.$ease = easing;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1(this.$text, this.$style, this.$outgoingAlpha, this.$incomingAlpha, this.$hasShownInitial$delegate, this.$outgoingText$delegate, this.$incomingText$delegate, this.$outgoingStyle$delegate, this.$incomingStyle$delegate, this.$ease, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (r10.snapTo(r1, r9) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0107, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r10, r9) != r0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Animatable<Float, AnimationVector1D> animatable;
        Float fBoxFloat;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!FloatWindowFatMaxZoneLabelKt.h(this.$hasShownInitial$delegate)) {
                FloatWindowFatMaxZoneLabelKt.l(this.$outgoingText$delegate, this.$text);
                FloatWindowFatMaxZoneLabelKt.n(this.$incomingText$delegate, this.$text);
                FloatWindowFatMaxZoneLabelKt.e(this.$outgoingStyle$delegate, this.$style);
                FloatWindowFatMaxZoneLabelKt.g(this.$incomingStyle$delegate, this.$style);
                Animatable<Float, AnimationVector1D> animatable2 = this.$outgoingAlpha;
                Float fBoxFloat2 = Boxing.boxFloat(0.0f);
                this.label = 1;
                if (animatable2.snapTo(fBoxFloat2, this) != coroutine_suspended) {
                    Animatable<Float, AnimationVector1D> animatable3 = this.$incomingAlpha;
                    Float fBoxFloat3 = Boxing.boxFloat(1.0f);
                    this.label = 2;
                }
            } else {
                if (Intrinsics.areEqual(this.$text, FloatWindowFatMaxZoneLabelKt.m(this.$incomingText$delegate)) && this.$incomingAlpha.getValue().floatValue() >= 0.99f) {
                    FloatWindowFatMaxZoneLabelKt.g(this.$incomingStyle$delegate, this.$style);
                    return Unit.INSTANCE;
                }
                FloatWindowFatMaxZoneLabelKt.l(this.$outgoingText$delegate, FloatWindowFatMaxZoneLabelKt.m(this.$incomingText$delegate));
                FloatWindowFatMaxZoneLabelKt.e(this.$outgoingStyle$delegate, FloatWindowFatMaxZoneLabelKt.f(this.$incomingStyle$delegate));
                FloatWindowFatMaxZoneLabelKt.n(this.$incomingText$delegate, this.$text);
                FloatWindowFatMaxZoneLabelKt.g(this.$incomingStyle$delegate, this.$style);
                Animatable<Float, AnimationVector1D> animatable4 = this.$outgoingAlpha;
                Float fBoxFloat4 = Boxing.boxFloat(1.0f);
                this.label = 3;
                if (animatable4.snapTo(fBoxFloat4, this) != coroutine_suspended) {
                    animatable = this.$incomingAlpha;
                    fBoxFloat = Boxing.boxFloat(0.0f);
                    this.label = 4;
                    if (animatable.snapTo(fBoxFloat, this) != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            Animatable<Float, AnimationVector1D> animatable32 = this.$incomingAlpha;
            Float fBoxFloat32 = Boxing.boxFloat(1.0f);
            this.label = 2;
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                FloatWindowFatMaxZoneLabelKt.i(this.$hasShownInitial$delegate, true);
                return Unit.INSTANCE;
            }
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                animatable = this.$incomingAlpha;
                fBoxFloat = Boxing.boxFloat(0.0f);
                this.label = 4;
                if (animatable.snapTo(fBoxFloat, this) != coroutine_suspended) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$outgoingAlpha, this.$ease, this.$incomingAlpha, null);
                    this.label = 5;
                }
                return coroutine_suspended;
            }
            if (i != 4) {
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(this.$outgoingAlpha, this.$ease, this.$incomingAlpha, null);
            this.label = 5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatWindowFatMaxZoneLabelKt$FloatWindowFatMaxZoneLabel$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
