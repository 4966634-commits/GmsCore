package com.heytap.health.watchface.business.creation.category.template.editor.video.preview;

import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditChromeOverlayController$clearTimeChrome$1", f = "VideoEditChromeOverlayController.kt", i = {0, 0, 1, 1, 1}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE, 73, 77}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-VideoEditChromeOverlayController$clearTimeChrome$1$1"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nVideoEditChromeOverlayController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditChromeOverlayController.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditChromeOverlayController$clearTimeChrome$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,225:1\n116#2,11:226\n*S KotlinDebug\n*F\n+ 1 VideoEditChromeOverlayController.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditChromeOverlayController$clearTimeChrome$1\n*L\n72#1:226,11\n*E\n"})
/* loaded from: classes2.dex */
final class VideoEditChromeOverlayController$clearTimeChrome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VideoEditChromeOverlayController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditChromeOverlayController$clearTimeChrome$1(VideoEditChromeOverlayController videoEditChromeOverlayController, Continuation<? super VideoEditChromeOverlayController$clearTimeChrome$1> continuation) {
        super(2, continuation);
        this.this$0 = videoEditChromeOverlayController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoEditChromeOverlayController$clearTimeChrome$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        if (r10.j1(r9) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        VideoEditChromeOverlayController videoEditChromeOverlayController;
        Mutex mutex;
        int i;
        TemplateEditPreviewController templateEditPreviewController;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            if (r1 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = this.this$0.resolveMutex;
                VideoEditChromeOverlayController videoEditChromeOverlayController2 = this.this$0;
                this.L$0 = mutex2;
                this.L$1 = videoEditChromeOverlayController2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex2.lock(null, this) != coroutine_suspended) {
                    videoEditChromeOverlayController = videoEditChromeOverlayController2;
                    mutex = mutex2;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (r1 != 1) {
                if (r1 != 2) {
                    if (r1 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                Mutex mutex3 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                r1 = mutex3;
                Unit unit = Unit.INSTANCE;
                r1.unlock(null);
                templateEditPreviewController = (TemplateEditPreviewController) this.this$0.previewControllerProvider.invoke();
                if (templateEditPreviewController != null) {
                    this.L$0 = null;
                    this.label = 3;
                }
                return Unit.INSTANCE;
            }
            int i2 = this.I$0;
            videoEditChromeOverlayController = (VideoEditChromeOverlayController) this.L$1;
            Mutex mutex4 = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
            i = i2;
            mutex = mutex4;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            VideoEditChromeOverlayController$clearTimeChrome$1$1$1 videoEditChromeOverlayController$clearTimeChrome$1$1$1 = new VideoEditChromeOverlayController$clearTimeChrome$1$1$1(videoEditChromeOverlayController, null);
            this.L$0 = mutex;
            this.L$1 = null;
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 2;
            r1 = mutex;
            if (BuildersKt.withContext(main, videoEditChromeOverlayController$clearTimeChrome$1$1$1, this) != coroutine_suspended) {
                Unit unit2 = Unit.INSTANCE;
                r1.unlock(null);
                templateEditPreviewController = (TemplateEditPreviewController) this.this$0.previewControllerProvider.invoke();
                if (templateEditPreviewController != null) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            r1.unlock(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoEditChromeOverlayController$clearTimeChrome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
