package com.heytap.health.watchface.business.creation.category.template.editor.video.datasource;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.yr6;
import com.oplus.gallery.openapi.stroke.ExtAnimatedStrokeAcceptResult;
import com.oplus.gallery.openapi.stroke.ExtAnimatedStrokeRequest;
import com.oplus.gallery.openapi.stroke.ExtAnimatedStrokeResult;
import com.oplus.gallery.openapi.stroke.ExtStrokeParams;
import com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/oplus/gallery/openapi/stroke/ExtAnimatedStrokeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource$renderAnimatedStroke$2", f = "VideoGalleryStrokeDataSource.kt", i = {0, 1, 1, 1, 1}, l = {92, 348}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", NotificationCompat.CATEGORY_SERVICE, "startMs", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "L$0", "L$1", "J$0", "I$0"})
@SourceDebugExtension({"SMAP\nVideoGalleryStrokeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoGalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource$renderAnimatedStroke$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,347:1\n351#2,11:348\n*S KotlinDebug\n*F\n+ 1 VideoGalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource$renderAnimatedStroke$2\n*L\n97#1:348,11\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoGalleryStrokeDataSource$renderAnimatedStroke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExtAnimatedStrokeResult>, Object> {
    final /* synthetic */ ExtAnimatedStrokeRequest $request;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ VideoGalleryStrokeDataSource this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nVideoGalleryStrokeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoGalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource$renderAnimatedStroke$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n1#2:348\n*E\n"})
    public static final class a implements Function1<Throwable, Unit> {
        public final /* synthetic */ ExtAnimatedStrokeAcceptResult i;
        public final /* synthetic */ CoroutineScope j;
        public final /* synthetic */ IExtGalleryStrokeOpenService k;

        public a(ExtAnimatedStrokeAcceptResult extAnimatedStrokeAcceptResult, CoroutineScope coroutineScope, IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService) {
            this.i = extAnimatedStrokeAcceptResult;
            this.j = coroutineScope;
            this.k = iExtGalleryStrokeOpenService;
        }

        public final void a(Throwable th) {
            String taskId = this.i.getTaskId();
            if (taskId != null) {
                IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService = this.k;
                yr6.a.d("VideoGalleryStrokeDS", "animatedStroke cancel taskId=" + taskId);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m4889constructorimpl(iExtGalleryStrokeOpenService.cancelAnimatedStrokeTask(taskId));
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
    public VideoGalleryStrokeDataSource$renderAnimatedStroke$2(ExtAnimatedStrokeRequest extAnimatedStrokeRequest, VideoGalleryStrokeDataSource videoGalleryStrokeDataSource, Continuation<? super VideoGalleryStrokeDataSource$renderAnimatedStroke$2> continuation) {
        super(2, continuation);
        this.$request = extAnimatedStrokeRequest;
        this.this$0 = videoGalleryStrokeDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoGalleryStrokeDataSource$renderAnimatedStroke$2 videoGalleryStrokeDataSource$renderAnimatedStroke$2 = new VideoGalleryStrokeDataSource$renderAnimatedStroke$2(this.$request, this.this$0, continuation);
        videoGalleryStrokeDataSource$renderAnimatedStroke$2.L$0 = obj;
        return videoGalleryStrokeDataSource$renderAnimatedStroke$2;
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
            String sourceVideoUri = this.$request.getSourceVideoUri();
            ExtStrokeParams strokeParams = this.$request.getStrokeParams();
            yr6Var.d("VideoGalleryStrokeDS", "renderAnimatedStroke begin requestId=" + requestId + " source=" + sourceVideoUri + " style=" + (strokeParams != null ? Boxing.boxInt(strokeParams.getStyle()) : null));
            VideoGalleryStrokeDataSource videoGalleryStrokeDataSource = this.this$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = videoGalleryStrokeDataSource.h(this);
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
            yr6.a.f("VideoGalleryStrokeDS", "renderAnimatedStroke service unavailable");
            return null;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ExtAnimatedStrokeRequest extAnimatedStrokeRequest = this.$request;
        this.L$0 = coroutineScope;
        this.L$1 = iExtGalleryStrokeOpenService;
        this.L$2 = extAnimatedStrokeRequest;
        this.J$0 = jCurrentTimeMillis;
        this.I$0 = 0;
        this.label = 2;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        IExtGalleryAnimatedStrokeCallback.Stub stub = new IExtGalleryAnimatedStrokeCallback.Stub() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource$renderAnimatedStroke$2$1$callback$1
            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
            public void onAccepted(String taskId) {
                yr6.a.d("VideoGalleryStrokeDS", "animatedStroke onAccepted taskId=" + taskId);
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
            public void onCancelled(String taskId) {
                yr6.a.d("VideoGalleryStrokeDS", "animatedStroke onCancelled taskId=" + taskId);
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
            public void onCompleted(ExtAnimatedStrokeResult result) {
                if (cancellableContinuationImpl.isActive()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (result == null || result.getErrorCode() != 0) {
                        yr6.a.f("VideoGalleryStrokeDS", "animatedStroke onCompleted invalid code=" + (result != null ? Integer.valueOf(result.getErrorCode()) : null) + " msg=" + (result != null ? result.getErrorMsg() : null) + " elapsed=" + jCurrentTimeMillis2 + "ms");
                        cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                        return;
                    }
                    String errorMsg = result.getErrorMsg();
                    if (errorMsg == null || StringsKt.isBlank(errorMsg)) {
                        yr6.a.d("VideoGalleryStrokeDS", "animatedStroke onCompleted ok mask=" + result.getOutputVideoMaskUri() + " elapsed=" + jCurrentTimeMillis2 + "ms");
                        cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(result));
                        return;
                    }
                    yr6.a.f("VideoGalleryStrokeDS", "animatedStroke incomplete msg=" + result.getErrorMsg() + " elapsed=" + jCurrentTimeMillis2 + "ms");
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
            public void onFailed(int errorCode, String errorMsg) {
                yr6.a.f("VideoGalleryStrokeDS", "animatedStroke onFailed code=" + errorCode + " msg=" + errorMsg + " elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }
        };
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(iExtGalleryStrokeOpenService.startAnimatedStrokeTask(extAnimatedStrokeRequest, stub));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            yr6.a.f("VideoGalleryStrokeDS", "startAnimatedStrokeTask remote failed: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = null;
        }
        ExtAnimatedStrokeAcceptResult extAnimatedStrokeAcceptResult = (ExtAnimatedStrokeAcceptResult) objM4889constructorimpl;
        if (extAnimatedStrokeAcceptResult == null || extAnimatedStrokeAcceptResult.getErrorCode() != 0) {
            yr6.a.f("VideoGalleryStrokeDS", "startAnimatedStrokeTask accept fail code=" + (extAnimatedStrokeAcceptResult != null ? Boxing.boxInt(extAnimatedStrokeAcceptResult.getErrorCode()) : null) + " taskId=" + (extAnimatedStrokeAcceptResult != null ? extAnimatedStrokeAcceptResult.getTaskId() : null));
            if (cancellableContinuationImpl.isActive()) {
                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
            }
        } else {
            yr6.a.d("VideoGalleryStrokeDS", "startAnimatedStrokeTask accepted taskId=" + extAnimatedStrokeAcceptResult.getTaskId());
            cancellableContinuationImpl.invokeOnCancellation(new a(extAnimatedStrokeAcceptResult, coroutineScope, iExtGalleryStrokeOpenService));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExtAnimatedStrokeResult> continuation) {
        return ((VideoGalleryStrokeDataSource$renderAnimatedStroke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
