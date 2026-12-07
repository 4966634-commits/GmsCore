package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.heytap.health.watch.watchface.R$drawable;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3", f = "TemplateVpVideoTrackHolder.kt", i = {0, 0}, l = {632}, m = "invokeSuspend", n = {"$this$launch", "bitmap"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nTemplateVpVideoTrackHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpVideoTrackHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,930:1\n1#2:931\n*E\n"})
/* loaded from: classes2.dex */
final class TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $coverPath;
    final /* synthetic */ int $generation;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TemplateVpVideoTrackHolder this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3$1", f = "TemplateVpVideoTrackHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTemplateVpVideoTrackHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpVideoTrackHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,930:1\n1#2:931\n256#3,2:932\n256#3,2:934\n*S KotlinDebug\n*F\n+ 1 TemplateVpVideoTrackHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3$1\n*L\n644#1:932,2\n655#1:934,2\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $coverPath;
        final /* synthetic */ int $generation;
        int label;
        final /* synthetic */ TemplateVpVideoTrackHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Bitmap bitmap, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$generation = i;
            this.this$0 = templateVpVideoTrackHolder;
            this.$bitmap = bitmap;
            this.$coverPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$generation, this.this$0, this.$bitmap, this.$coverPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$generation != this.this$0.videoSavePlaceholderGeneration || !this.this$0.packExportCoverActive) {
                Bitmap bitmap = this.$bitmap;
                if (bitmap != null) {
                    Bitmap bitmap2 = bitmap.isRecycled() ? null : bitmap;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                }
                return Unit.INSTANCE;
            }
            if (this.$bitmap != null) {
                this.this$0.chromeHost.getPreviewImage().setImageDrawable(null);
                this.this$0.Y();
                this.this$0.packExportCoverBitmap = this.$bitmap;
                this.this$0.chromeHost.getPreviewImage().setImageBitmap(this.$bitmap);
                this.this$0.chromeHost.getPreviewImage().setVisibility(0);
                return Unit.INSTANCE;
            }
            this.this$0.chromeHost.getPreviewImage().setImageResource(R$drawable.watch_face_album_error_photo);
            this.this$0.chromeHost.getPreviewImage().setVisibility(0);
            hnp.b("TemplateEditActivity", "packExport cover decode failed path=" + this.$coverPath);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3(String str, int i, TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Continuation<? super TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3> continuation) {
        super(2, continuation);
        this.$coverPath = str;
        this.$generation = i;
        this.this$0 = templateVpVideoTrackHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3 templateVpVideoTrackHolder$showPackExportCoverPlaceholder$3 = new TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3(this.$coverPath, this.$generation, this.this$0, continuation);
        templateVpVideoTrackHolder$showPackExportCoverPlaceholder$3.L$0 = obj;
        return templateVpVideoTrackHolder$showPackExportCoverPlaceholder$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$coverPath;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            Bitmap bitmap = (Bitmap) objM4889constructorimpl;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$generation, this.this$0, bitmap, this.$coverPath, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(bitmap);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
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
        return ((TemplateVpVideoTrackHolder$showPackExportCoverPlaceholder$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
