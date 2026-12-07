package com.heytap.sports.recommend.util;

import android.view.View;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.h92;
import com.oplus.aiunit.vision.w0h;
import com.oplus.vfxsdk.common.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.util.AIBackgroundKt$showAIDrawable$1", f = "AIBackground.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class AIBackgroundKt$showAIDrawable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ h92 $drawable;
    final /* synthetic */ boolean $needLateShow;
    final /* synthetic */ View $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIBackgroundKt$showAIDrawable$1(boolean z, View view, h92 h92Var, Continuation<? super AIBackgroundKt$showAIDrawable$1> continuation) {
        super(2, continuation);
        this.$needLateShow = z;
        this.$view = view;
        this.$drawable = h92Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(View view, h92 h92Var) {
        h92Var.l(view).j(-150, -150);
        view.setBackground(h92Var);
        a.C0600a.d(h92Var, "view", false, null, 4, null);
        h92Var.k("contentAlpha", Float.valueOf(0.0f));
        h92Var.k("rectCorner", Float.valueOf(bc6.a(w0h.d(), 16.0f)));
        h92Var.k("isSquircle", 0);
        h92Var.f("fadeIn");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIBackgroundKt$showAIDrawable$1(this.$needLateShow, this.$view, this.$drawable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$needLateShow) {
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final View view = this.$view;
        final h92 h92Var = this.$drawable;
        view.post(new Runnable() { // from class: com.heytap.sports.recommend.util.a
            @Override // java.lang.Runnable
            public final void run() {
                AIBackgroundKt$showAIDrawable$1.invokeSuspend$lambda$1(view, h92Var);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AIBackgroundKt$showAIDrawable$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
