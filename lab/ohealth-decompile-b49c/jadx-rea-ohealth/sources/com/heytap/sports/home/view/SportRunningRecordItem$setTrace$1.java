package com.heytap.sports.home.view;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.heytap.sports.home.util.RecordDataRepository;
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
@DebugMetadata(c = "com.heytap.sports.home.view.SportRunningRecordItem$setTrace$1", f = "SportRunningRecordItem.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRunningRecordItem$setTrace$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $clientId;
    final /* synthetic */ boolean $isFatMode;
    int label;
    final /* synthetic */ SportRunningRecordItem this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRunningRecordItem$setTrace$1(String str, boolean z, SportRunningRecordItem sportRunningRecordItem, Continuation<? super SportRunningRecordItem$setTrace$1> continuation) {
        super(2, continuation);
        this.$clientId = str;
        this.$isFatMode = z;
        this.this$0 = sportRunningRecordItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRunningRecordItem$setTrace$1(this.$clientId, this.$isFatMode, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecordDataRepository recordDataRepository = new RecordDataRepository();
            String str = this.$clientId;
            boolean z = this.$isFatMode;
            this.label = 1;
            obj = recordDataRepository.a(str, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        ImageView imageView = null;
        if (bitmap != null) {
            ImageView imageView2 = this.this$0.recordImg;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordImg");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            ImageView imageView3 = this.this$0.traceView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("traceView");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            ImageView imageView4 = this.this$0.traceView;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("traceView");
            } else {
                imageView = imageView4;
            }
            imageView.setImageBitmap(bitmap);
        } else {
            ImageView imageView5 = this.this$0.traceView;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("traceView");
                imageView5 = null;
            }
            imageView5.setVisibility(8);
            ImageView imageView6 = this.this$0.recordImg;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordImg");
            } else {
                imageView = imageView6;
            }
            imageView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRunningRecordItem$setTrace$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
