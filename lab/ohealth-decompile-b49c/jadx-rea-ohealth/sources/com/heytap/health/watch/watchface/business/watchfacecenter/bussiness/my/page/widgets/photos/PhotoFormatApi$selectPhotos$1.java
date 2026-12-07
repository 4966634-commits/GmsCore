package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos;

import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.oplus.aiunit.vision.hnp;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "status", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatApi$selectPhotos$1", f = "PhotoFormatApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoFormatApi$selectPhotos$1 extends SuspendLambda implements Function2<WatchFacesModel.PhotosStatus, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $isResult;
    final /* synthetic */ Function1<List<WatchFacesModel.PhotoInfo>, Unit> $onSuccess;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotoFormatApi$selectPhotos$1(Ref.BooleanRef booleanRef, Function1<? super List<WatchFacesModel.PhotoInfo>, Unit> function1, Continuation<? super PhotoFormatApi$selectPhotos$1> continuation) {
        super(2, continuation);
        this.$isResult = booleanRef;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoFormatApi$selectPhotos$1 photoFormatApi$selectPhotos$1 = new PhotoFormatApi$selectPhotos$1(this.$isResult, this.$onSuccess, continuation);
        photoFormatApi$selectPhotos$1.L$0 = obj;
        return photoFormatApi$selectPhotos$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WatchFacesModel.PhotosStatus photosStatus, Continuation<? super Unit> continuation) {
        return ((PhotoFormatApi$selectPhotos$1) create(photosStatus, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WatchFacesModel.PhotosStatus photosStatus = (WatchFacesModel.PhotosStatus) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (photosStatus instanceof WatchFacesModel.PhotosStatus.InProgress) {
            hnp.g("PhotoOnFormatApi", "[selectPhotos] status PhotosStatus.InProgress ");
        } else if (photosStatus instanceof WatchFacesModel.PhotosStatus.PhotosResult) {
            Ref.BooleanRef booleanRef = this.$isResult;
            if (booleanRef.element) {
                hnp.g("PhotoOnFormatApi", "[selectPhotos] PhotosResult twice ignore " + ((WatchFacesModel.PhotosStatus.PhotosResult) photosStatus).getPhotos());
            } else {
                booleanRef.element = true;
                this.$onSuccess.invoke(((WatchFacesModel.PhotosStatus.PhotosResult) photosStatus).getPhotos());
            }
        } else if (photosStatus instanceof WatchFacesModel.PhotosStatus.Failure) {
            hnp.g("PhotoOnFormatApi", "[selectPhotos] status PhotosStatus.Failure " + ((WatchFacesModel.PhotosStatus.Failure) photosStatus).getFailureReason());
        }
        return Unit.INSTANCE;
    }
}
