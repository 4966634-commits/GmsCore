package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.graphics.Bitmap;
import android.graphics.Region;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.util.RegionCalcUtil;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Region;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$resolveFgOpaqueRegionForOverlap$2", f = "ImgTempEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class ImgTempEditViewModel$resolveFgOpaqueRegionForOverlap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Region>, Object> {
    int label;
    final /* synthetic */ ImgTempEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgTempEditViewModel$resolveFgOpaqueRegionForOverlap$2(ImgTempEditViewModel imgTempEditViewModel, Continuation<? super ImgTempEditViewModel$resolveFgOpaqueRegionForOverlap$2> continuation) {
        super(2, continuation);
        this.this$0 = imgTempEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImgTempEditViewModel$resolveFgOpaqueRegionForOverlap$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap dofBitmap = ((ImgTempEditViewModel.UIEditData) this.this$0._uiState.getValue()).getDofBitmap();
        if (dofBitmap == null || dofBitmap.isRecycled()) {
            return null;
        }
        Object obj2 = this.this$0.fgOpaqueRegionLock;
        ImgTempEditViewModel imgTempEditViewModel = this.this$0;
        synchronized (obj2) {
            if (dofBitmap == imgTempEditViewModel.fgOpaqueRegionCacheBitmap && imgTempEditViewModel.fgOpaqueRegionCache != null) {
                return imgTempEditViewModel.fgOpaqueRegionCache;
            }
            Unit unit = Unit.INSTANCE;
            Region regionA = RegionCalcUtil.a.a(dofBitmap, 128);
            Object obj3 = this.this$0.fgOpaqueRegionLock;
            ImgTempEditViewModel imgTempEditViewModel2 = this.this$0;
            synchronized (obj3) {
                imgTempEditViewModel2.fgOpaqueRegionCache = regionA;
                imgTempEditViewModel2.fgOpaqueRegionCacheBitmap = dofBitmap;
            }
            return regionA;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Region> continuation) {
        return ((ImgTempEditViewModel$resolveFgOpaqueRegionForOverlap$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
