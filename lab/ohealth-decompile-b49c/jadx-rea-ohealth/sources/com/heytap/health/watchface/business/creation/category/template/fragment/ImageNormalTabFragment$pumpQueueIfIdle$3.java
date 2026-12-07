package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.c4n;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$pumpQueueIfIdle$3", f = "ImageNormalTabFragment.kt", i = {}, l = {694}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$pumpQueueIfIdle$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ ImageNormalTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$pumpQueueIfIdle$3(ImageNormalTabFragment imageNormalTabFragment, Uri uri, Continuation<? super ImageNormalTabFragment$pumpQueueIfIdle$3> continuation) {
        super(2, continuation);
        this.this$0 = imageNormalTabFragment;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageNormalTabFragment$pumpQueueIfIdle$3(this.this$0, this.$uri, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c4n c4nVar = c4n.a;
            Context contextRequireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Uri uri = this.$uri;
            Intrinsics.checkNotNull(uri);
            if (!c4nVar.e(contextRequireContext, uri)) {
                ImageNormalTabFragment imageNormalTabFragment = this.this$0;
                Uri uri2 = this.$uri;
                Intrinsics.checkNotNull(uri2);
                imageNormalTabFragment.Y1(uri2);
                return Unit.INSTANCE;
            }
            this.this$0.s2();
            ImageNormalTabFragment imageNormalTabFragment2 = this.this$0;
            Uri uri3 = this.$uri;
            Intrinsics.checkNotNull(uri3);
            this.label = 1;
            obj = imageNormalTabFragment2.B2(uri3, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            this.this$0.v3();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageNormalTabFragment$pumpQueueIfIdle$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
