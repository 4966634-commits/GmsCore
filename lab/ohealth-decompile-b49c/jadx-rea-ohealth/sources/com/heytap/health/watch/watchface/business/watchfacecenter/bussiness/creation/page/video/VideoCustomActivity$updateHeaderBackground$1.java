package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorFilter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoCustomActivity$updateHeaderBackground$1", f = "VideoCustomActivity.kt", i = {1}, l = {104, 111}, m = "invokeSuspend", n = {"cropBitmap"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class VideoCustomActivity$updateHeaderBackground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    Object L$0;
    int label;
    final /* synthetic */ VideoCustomActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoCustomActivity$updateHeaderBackground$1$1", f = "VideoCustomActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoCustomActivity$updateHeaderBackground$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $cropBitmap;
        int label;
        final /* synthetic */ VideoCustomActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(VideoCustomActivity videoCustomActivity, Bitmap bitmap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = videoCustomActivity;
            this.$cropBitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$cropBitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.n.setImageBitmap(this.$cropBitmap);
            this.this$0.n.setColorFilter(Color.parseColor("#4D000000"));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCustomActivity$updateHeaderBackground$1(Bitmap bitmap, VideoCustomActivity videoCustomActivity, Continuation<? super VideoCustomActivity$updateHeaderBackground$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = videoCustomActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCustomActivity$updateHeaderBackground$1(this.$bitmap, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r7) != r0) goto L19;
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
            if (this.$bitmap == null) {
                this.this$0.n.setImageBitmap(null);
                this.this$0.n.setColorFilter((ColorFilter) null);
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            VideoCustomActivity$updateHeaderBackground$1$cropBitmap$1 videoCustomActivity$updateHeaderBackground$1$cropBitmap$1 = new VideoCustomActivity$updateHeaderBackground$1$cropBitmap$1(this.$bitmap, this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, videoCustomActivity$updateHeaderBackground$1$cropBitmap$1, this);
            if (obj != coroutine_suspended) {
                Bitmap bitmap = (Bitmap) obj;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, bitmap, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
                this.label = 2;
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
        Bitmap bitmap2 = (Bitmap) obj;
        MainCoroutineDispatcher main2 = Dispatchers.getMain();
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(this.this$0, bitmap2, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(bitmap2);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoCustomActivity$updateHeaderBackground$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
