package com.heytap.health.watchface.business.creation.category.template.editor.image.datasource;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.yr6;
import com.oplus.gallery.openapi.stroke.ExtStaticStrokeRequest;
import com.oplus.gallery.openapi.stroke.ExtStrokeAcceptResult;
import com.oplus.gallery.openapi.stroke.ExtStrokeParams;
import com.oplus.gallery.openapi.stroke.ExtStrokeResult;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/oplus/gallery/openapi/stroke/ExtStrokeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.GalleryStrokeDataSource$renderStaticStroke$2", f = "GalleryStrokeDataSource.kt", i = {0, 1, 1, 1, 1}, l = {86, 331}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", NotificationCompat.CATEGORY_SERVICE, "startMs", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "L$0", "L$1", "J$0", "I$0"})
@SourceDebugExtension({"SMAP\nGalleryStrokeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$renderStaticStroke$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,330:1\n351#2,11:331\n*S KotlinDebug\n*F\n+ 1 GalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$renderStaticStroke$2\n*L\n91#1:331,11\n*E\n"})
/* loaded from: classes2.dex */
public final class GalleryStrokeDataSource$renderStaticStroke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExtStrokeResult>, Object> {
    final /* synthetic */ ExtStaticStrokeRequest $request;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ GalleryStrokeDataSource this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGalleryStrokeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$renderStaticStroke$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,330:1\n1#2:331\n*E\n"})
    public static final class a implements Function1<Throwable, Unit> {
        public final /* synthetic */ ExtStrokeAcceptResult i;
        public final /* synthetic */ CoroutineScope j;
        public final /* synthetic */ IExtGalleryStrokeOpenService k;

        public a(ExtStrokeAcceptResult extStrokeAcceptResult, CoroutineScope coroutineScope, IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService) {
            this.i = extStrokeAcceptResult;
            this.j = coroutineScope;
            this.k = iExtGalleryStrokeOpenService;
        }

        public final void a(Throwable th) {
            String taskId = this.i.getTaskId();
            if (taskId != null) {
                IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService = this.k;
                yr6.a.d("GalleryStrokeDataSource", "stroke cancel taskId=" + taskId);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m4889constructorimpl(iExtGalleryStrokeOpenService.cancelStrokeTask(taskId));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryStrokeDataSource$renderStaticStroke$2(ExtStaticStrokeRequest extStaticStrokeRequest, GalleryStrokeDataSource galleryStrokeDataSource, Continuation<? super GalleryStrokeDataSource$renderStaticStroke$2> continuation) {
        super(2, continuation);
        this.$request = extStaticStrokeRequest;
        this.this$0 = galleryStrokeDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GalleryStrokeDataSource$renderStaticStroke$2 galleryStrokeDataSource$renderStaticStroke$2 = new GalleryStrokeDataSource$renderStaticStroke$2(this.$request, this.this$0, continuation);
        galleryStrokeDataSource$renderStaticStroke$2.L$0 = obj;
        return galleryStrokeDataSource$renderStaticStroke$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM4889constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            yr6 yr6Var = yr6.a;
            String requestId = this.$request.getRequestId();
            String mattedImageUri = this.$request.getMattedImageUri();
            int sourceImageWidth = this.$request.getSourceImageWidth();
            int sourceImageHeight = this.$request.getSourceImageHeight();
            ExtStrokeParams strokeParams = this.$request.getStrokeParams();
            yr6Var.d("GalleryStrokeDataSource", "renderStaticStroke begin requestId=" + requestId + " matted=" + mattedImageUri + " size=" + sourceImageWidth + "x" + sourceImageHeight + " style=" + (strokeParams != null ? Boxing.boxInt(strokeParams.getStyle()) : null));
            GalleryStrokeDataSource galleryStrokeDataSource = this.this$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = galleryStrokeDataSource.h(this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService = (IExtGalleryStrokeOpenService) obj;
        if (iExtGalleryStrokeOpenService == null) {
            yr6.a.f("GalleryStrokeDataSource", "renderStaticStroke service unavailable");
            return null;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ExtStaticStrokeRequest extStaticStrokeRequest = this.$request;
        this.L$0 = coroutineScope;
        this.L$1 = iExtGalleryStrokeOpenService;
        this.L$2 = extStaticStrokeRequest;
        this.J$0 = jCurrentTimeMillis;
        this.I$0 = 0;
        this.label = 2;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        IExtGalleryStrokeCallback.Stub stub = new IExtGalleryStrokeCallback.Stub() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.GalleryStrokeDataSource$renderStaticStroke$2$1$callback$1
            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback
            public void onAccepted(String taskId) {
                yr6.a.d("GalleryStrokeDataSource", "stroke onAccepted taskId=" + taskId);
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback
            public void onCancelled(String taskId) {
                yr6.a.d("GalleryStrokeDataSource", "stroke onCancelled taskId=" + taskId + " elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback
            public void onCompleted(ExtStrokeResult result) {
                if (cancellableContinuationImpl.isActive()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (result != null && result.getErrorCode() == 0) {
                        yr6.a.d("GalleryStrokeDataSource", "stroke onCompleted ok output=" + result.getOutputImageUri() + " elapsed=" + jCurrentTimeMillis2 + "ms");
                        cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(result));
                        return;
                    }
                    yr6.a.f("GalleryStrokeDataSource", "stroke onCompleted invalid code=" + (result != null ? Integer.valueOf(result.getErrorCode()) : null) + " output=" + (result != null ? result.getOutputImageUri() : null) + " elapsed=" + jCurrentTimeMillis2 + "ms");
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback
            public void onFailed(int errorCode, String errorMsg) {
                yr6.a.f("GalleryStrokeDataSource", "stroke onFailed code=" + errorCode + " msg=" + errorMsg + " elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }
        };
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(iExtGalleryStrokeOpenService.startStaticStrokeTask(extStaticStrokeRequest, stub));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            yr6.a.f("GalleryStrokeDataSource", "startStaticStrokeTask remote failed: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = null;
        }
        ExtStrokeAcceptResult extStrokeAcceptResult = (ExtStrokeAcceptResult) objM4889constructorimpl;
        if (extStrokeAcceptResult == null || extStrokeAcceptResult.getErrorCode() != 0) {
            yr6.a.f("GalleryStrokeDataSource", "startStaticStrokeTask accept fail code=" + (extStrokeAcceptResult != null ? Boxing.boxInt(extStrokeAcceptResult.getErrorCode()) : null) + " taskId=" + (extStrokeAcceptResult != null ? extStrokeAcceptResult.getTaskId() : null));
            if (cancellableContinuationImpl.isActive()) {
                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
            }
        } else {
            yr6.a.d("GalleryStrokeDataSource", "startStaticStrokeTask accepted taskId=" + extStrokeAcceptResult.getTaskId());
            cancellableContinuationImpl.invokeOnCancellation(new a(extStrokeAcceptResult, coroutineScope, iExtGalleryStrokeOpenService));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExtStrokeResult> continuation) {
        return ((GalleryStrokeDataSource$renderStaticStroke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
