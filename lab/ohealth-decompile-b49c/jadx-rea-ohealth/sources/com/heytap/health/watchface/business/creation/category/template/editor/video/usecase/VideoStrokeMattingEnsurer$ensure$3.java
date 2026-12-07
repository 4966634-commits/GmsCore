package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingException;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.jql;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeMattingEnsurer$ensure$3", f = "VideoStrokeMattingEnsurer.kt", i = {0, 0, 0, 0}, l = {92}, m = "invokeSuspend", n = {"$this$coroutineScope", "maskFile", "slotHasMask", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "L$1", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nVideoStrokeMattingEnsurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoStrokeMattingEnsurer.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeMattingEnsurer$ensure$3\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,91:1\n351#2,11:92\n*S KotlinDebug\n*F\n+ 1 VideoStrokeMattingEnsurer.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeMattingEnsurer$ensure$3\n*L\n46#1:92,11\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoStrokeMattingEnsurer$ensure$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ jql $artifacts;
    final /* synthetic */ Context $context;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ Function2<TemplateLivephotoVideoMatting.Stage, Integer, Unit> $onProgress;
    final /* synthetic */ String $videoKey;
    final /* synthetic */ String $videoUri;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeMattingEnsurer$ensure$3$a", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$a;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$Stage;", "stage", "", "percent", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$Stage;I)V", "", "maskPath", "onSuccess", "(Ljava/lang/String;)V", "reason", "errorCode", "b", "(Ljava/lang/String;Ljava/lang/Integer;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements TemplateLivephotoVideoMatting.a {
        public final /* synthetic */ Function2<TemplateLivephotoVideoMatting.Stage, Integer, Unit> a;
        public final /* synthetic */ jql b;
        public final /* synthetic */ CancellableContinuation<Unit> c;
        public final /* synthetic */ String d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super TemplateLivephotoVideoMatting.Stage, ? super Integer, Unit> function2, jql jqlVar, CancellableContinuation<? super Unit> cancellableContinuation, String str) {
            this.a = function2;
            this.b = jqlVar;
            this.c = cancellableContinuation;
            this.d = str;
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting.a
        public void a(TemplateLivephotoVideoMatting.Stage stage, int percent) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            this.a.invoke(stage, Integer.valueOf(percent));
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting.a
        public void b(String reason, Integer errorCode) {
            if (this.c.isActive()) {
                CancellableContinuation<Unit> cancellableContinuation = this.c;
                Result.Companion companion = Result.INSTANCE;
                if (reason == null) {
                    reason = "video matting failed";
                }
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new TemplateVideoMattingException(reason, errorCode))));
            }
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting.a
        public void onSuccess(String maskPath) {
            Intrinsics.checkNotNullParameter(maskPath, "maskPath");
            this.b.f(new File(maskPath));
            if (this.b.d()) {
                if (this.c.isActive()) {
                    CancellableContinuation<Unit> cancellableContinuation = this.c;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
                    return;
                }
                return;
            }
            CancellableContinuation<Unit> cancellableContinuation2 = this.c;
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new TemplateVideoMattingException("matting artifacts incomplete key=" + this.d, null, 2, null))));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<Throwable, Unit> {
        public final /* synthetic */ TemplateLivephotoVideoMatting i;

        public b(TemplateLivephotoVideoMatting templateLivephotoVideoMatting) {
            this.i = templateLivephotoVideoMatting;
        }

        public final void a(Throwable th) {
            this.i.w();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoStrokeMattingEnsurer$ensure$3(jql jqlVar, String str, TemplateImageItem templateImageItem, Context context, String str2, Function2<? super TemplateLivephotoVideoMatting.Stage, ? super Integer, Unit> function2, Continuation<? super VideoStrokeMattingEnsurer$ensure$3> continuation) {
        super(2, continuation);
        this.$artifacts = jqlVar;
        this.$videoKey = str;
        this.$item = templateImageItem;
        this.$context = context;
        this.$videoUri = str2;
        this.$onProgress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoStrokeMattingEnsurer$ensure$3 videoStrokeMattingEnsurer$ensure$3 = new VideoStrokeMattingEnsurer$ensure$3(this.$artifacts, this.$videoKey, this.$item, this.$context, this.$videoUri, this.$onProgress, continuation);
        videoStrokeMattingEnsurer$ensure$3.L$0 = obj;
        return videoStrokeMattingEnsurer$ensure$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$artifacts.d()) {
                yr6.a.d("VideoStrokeMattingEnsurer", "ensure full cache hit key=" + this.$videoKey);
                return Unit.INSTANCE;
            }
            jql jqlVar = this.$artifacts;
            d dVar = jqlVar instanceof d ? (d) jqlVar : null;
            int i2 = (dVar == null || !dVar.r()) ? 0 : 1;
            if (e3n.b(this.$item) || i2 != 0) {
                yr6.a.d("VideoStrokeMattingEnsurer", "ensure mask hit but stroke artifacts incomplete key=" + this.$videoKey + ", run cloud matting");
            } else {
                yr6.a.d("VideoStrokeMattingEnsurer", "ensure start cloud matting key=" + this.$videoKey);
            }
            File fileJ = this.$artifacts.j();
            Context context = this.$context;
            String str = this.$videoUri;
            String str2 = this.$videoKey;
            jql jqlVar2 = this.$artifacts;
            Function2<TemplateLivephotoVideoMatting.Stage, Integer, Unit> function2 = this.$onProgress;
            this.L$0 = coroutineScope;
            this.L$1 = fileJ;
            this.L$2 = context;
            this.L$3 = str;
            this.L$4 = str2;
            this.L$5 = jqlVar2;
            this.L$6 = function2;
            this.I$0 = i2;
            this.I$1 = 0;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            TemplateLivephotoVideoMatting templateLivephotoVideoMatting = new TemplateLivephotoVideoMatting(applicationContext);
            templateLivephotoVideoMatting.W(coroutineScope, str, fileJ, new a(function2, jqlVar2, cancellableContinuationImpl, str2), str2, jqlVar2);
            cancellableContinuationImpl.invokeOnCancellation(new b(templateLivephotoVideoMatting));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoStrokeMattingEnsurer$ensure$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
