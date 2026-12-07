package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatApi$saveCombinedPhotos$1", f = "PhotoFormatApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoFormatApi$saveCombinedPhotos$1 extends SuspendLambda implements Function2<SuccessOrFailure, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onSuccess;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoFormatApi$saveCombinedPhotos$1(Function0<Unit> function0, Continuation<? super PhotoFormatApi$saveCombinedPhotos$1> continuation) {
        super(2, continuation);
        this.$onSuccess = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoFormatApi$saveCombinedPhotos$1 photoFormatApi$saveCombinedPhotos$1 = new PhotoFormatApi$saveCombinedPhotos$1(this.$onSuccess, continuation);
        photoFormatApi$saveCombinedPhotos$1.L$0 = obj;
        return photoFormatApi$saveCombinedPhotos$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SuccessOrFailure successOrFailure, Continuation<? super Unit> continuation) {
        return ((PhotoFormatApi$saveCombinedPhotos$1) create(successOrFailure, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SuccessOrFailure successOrFailure = (SuccessOrFailure) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        hnp.a("PhotoOnFormatApi", "[saveCombinedPhotos] saveCombinedPhotos status " + successOrFailure);
        if (successOrFailure.isSuccess()) {
            this.$onSuccess.invoke();
        }
        return Unit.INSTANCE;
    }
}
