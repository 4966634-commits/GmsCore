package com.heytap.health.watchface.business.creation.category.template.editor.image.datasource;

import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.QueryStrokeCapabilityUseCase;
import com.oplus.aiunit.vision.yr6;
import com.oplus.gallery.openapi.stroke.ExtStrokeApi;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.GalleryStrokeDataSource$queryCapability$2", f = "GalleryStrokeDataSource.kt", i = {0}, l = {45}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class GalleryStrokeDataSource$queryCapability$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QueryStrokeCapabilityUseCase.Capability>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GalleryStrokeDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryStrokeDataSource$queryCapability$2(GalleryStrokeDataSource galleryStrokeDataSource, Continuation<? super GalleryStrokeDataSource$queryCapability$2> continuation) {
        super(2, continuation);
        this.this$0 = galleryStrokeDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GalleryStrokeDataSource$queryCapability$2 galleryStrokeDataSource$queryCapability$2 = new GalleryStrokeDataSource$queryCapability$2(this.this$0, continuation);
        galleryStrokeDataSource$queryCapability$2.L$0 = obj;
        return galleryStrokeDataSource$queryCapability$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM4889constructorimpl;
        List<Integer> listEmptyList;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            yr6.a.d("GalleryStrokeDataSource", "queryCapability begin");
            GalleryStrokeDataSource galleryStrokeDataSource = this.this$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = galleryStrokeDataSource.h(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService = (IExtGalleryStrokeOpenService) obj;
        if (iExtGalleryStrokeOpenService == null) {
            QueryStrokeCapabilityUseCase.Capability capability = new QueryStrokeCapabilityUseCase.Capability(false, false, CollectionsKt.emptyList(), 2, null);
            yr6.a.f("GalleryStrokeDataSource", "queryCapability service unavailable");
            return capability;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            List<String> supportedCapabilities = iExtGalleryStrokeOpenService.getSupportedCapabilities();
            List list = supportedCapabilities != null ? CollectionsKt.toList(supportedCapabilities) : null;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            boolean zContains = list.contains(ExtStrokeApi.CAPABILITY_EXTERNAL_STROKE);
            boolean zContains2 = list.contains(ExtStrokeApi.CAPABILITY_LIVE_CONTENT_EDIT);
            if (zContains) {
                int[] supportedStrokeStyles = iExtGalleryStrokeOpenService.getSupportedStrokeStyles();
                listEmptyList = supportedStrokeStyles != null ? ArraysKt.toList(supportedStrokeStyles) : null;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            yr6.a.d("GalleryStrokeDataSource", "queryCapability ok supported=" + zContains + " supportDynamic=" + zContains2 + " capabilities=" + list + " styles=" + listEmptyList);
            objM4889constructorimpl = Result.m4889constructorimpl(new QueryStrokeCapabilityUseCase.Capability(zContains, zContains2, listEmptyList));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        yr6.a.f("GalleryStrokeDataSource", "queryCapability remote failed: " + thM4892exceptionOrNullimpl.getMessage());
        return new QueryStrokeCapabilityUseCase.Capability(false, false, CollectionsKt.emptyList(), 2, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QueryStrokeCapabilityUseCase.Capability> continuation) {
        return ((GalleryStrokeDataSource$queryCapability$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
