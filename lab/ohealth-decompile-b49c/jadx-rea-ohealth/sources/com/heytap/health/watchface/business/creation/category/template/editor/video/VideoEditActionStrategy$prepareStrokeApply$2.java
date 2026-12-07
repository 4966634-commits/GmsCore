package com.heytap.health.watchface.business.creation.category.template.editor.video;

import android.content.Context;
import android.net.Uri;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeMattingEnsurer;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingException;
import com.oplus.aiunit.vision.hi5;
import com.oplus.aiunit.vision.q83;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "", "", "onProgress", "Lcom/oplus/aiunit/vision/q83$b;", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/q83$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy$prepareStrokeApply$2", f = "VideoEditActionStrategy.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {353, 376}, m = "invokeSuspend", n = {"onProgress", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-VideoEditActionStrategy$prepareStrokeApply$2$1", "onProgress", "$this$invokeSuspend_u24lambda_u241", "videoKey", "$i$a$-runCatching-VideoEditActionStrategy$prepareStrokeApply$2$1"}, s = {"L$0", "L$4", "I$0", "L$0", "L$3", "L$4", "I$0"})
/* loaded from: classes2.dex */
public final class VideoEditActionStrategy$prepareStrokeApply$2 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super q83.Cached>, Object> {
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d $artifacts;
    final /* synthetic */ String $existingKey;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ String $videoUri;
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ VideoEditActionStrategy this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplateLivephotoVideoMatting.Stage.values().length];
            try {
                iArr[TemplateLivephotoVideoMatting.Stage.COVER_MATTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplateLivephotoVideoMatting.Stage.PRE_UPLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemplateLivephotoVideoMatting.Stage.VIDEO_MATTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditActionStrategy$prepareStrokeApply$2(VideoEditActionStrategy videoEditActionStrategy, String str, String str2, TemplateImageItem templateImageItem, com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVar, Continuation<? super VideoEditActionStrategy$prepareStrokeApply$2> continuation) {
        super(2, continuation);
        this.this$0 = videoEditActionStrategy;
        this.$existingKey = str;
        this.$videoUri = str2;
        this.$item = templateImageItem;
        this.$artifacts = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(Function1 function1, TemplateLivephotoVideoMatting.Stage stage, int i) {
        int i2;
        int i3 = a.$EnumSwitchMapping$0[stage.ordinal()];
        if (i3 == 1) {
            i2 = (i * 40) / 100;
        } else if (i3 == 2) {
            i2 = ((i * 20) / 100) + 40;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = ((i * 40) / 100) + 60;
        }
        function1.invoke(Integer.valueOf(RangesKt.coerceIn(i2, 0, 100)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoEditActionStrategy$prepareStrokeApply$2 videoEditActionStrategy$prepareStrokeApply$2 = new VideoEditActionStrategy$prepareStrokeApply$2(this.this$0, this.$existingKey, this.$videoUri, this.$item, this.$artifacts, continuation);
        videoEditActionStrategy$prepareStrokeApply$2.L$0 = obj;
        return videoEditActionStrategy$prepareStrokeApply$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Function1<? super Integer, ? extends Unit> function1, Continuation<? super q83.Cached> continuation) {
        return invoke2((Function1<? super Integer, Unit>) function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010e A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:7:0x0028, B:37:0x0108, B:39:0x010e, B:41:0x011a, B:47:0x01c6, B:42:0x0152, B:43:0x0188, B:44:0x0189, B:45:0x019f, B:14:0x004a, B:23:0x008e, B:27:0x009e, B:30:0x00a8, B:32:0x00ae, B:33:0x00da, B:46:0x01a0, B:17:0x005f, B:19:0x0063), top: B:64:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0189 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:7:0x0028, B:37:0x0108, B:39:0x010e, B:41:0x011a, B:47:0x01c6, B:42:0x0152, B:43:0x0188, B:44:0x0189, B:45:0x019f, B:14:0x004a, B:23:0x008e, B:27:0x009e, B:30:0x00a8, B:32:0x00ae, B:33:0x00da, B:46:0x01a0, B:17:0x005f, B:19:0x0063), top: B:64:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        String str;
        TemplateImageItem templateImageItem;
        com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVar;
        VideoEditActionStrategy videoEditActionStrategy;
        TemplateImageItem templateImageItem2;
        int i;
        String str2;
        Object objE;
        VideoEditActionStrategy videoEditActionStrategy2;
        q83.Cached cached;
        String str3;
        com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVar2;
        VideoEditActionStrategy videoEditActionStrategy3;
        TemplateImageItem templateImageItem3;
        final Function1 function1 = (Function1) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            VideoEditActionStrategy videoEditActionStrategy4 = this.this$0;
            String str4 = this.$existingKey;
            str = this.$videoUri;
            templateImageItem = this.$item;
            dVar = this.$artifacts;
            Result.Companion companion2 = Result.INSTANCE;
            if (str4 == null) {
                TemplateVideoMattingCache templateVideoMattingCacheF = TemplateVideoMattingCache.INSTANCE.f(videoEditActionStrategy4.context);
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                this.L$0 = function1;
                this.L$1 = str;
                this.L$2 = templateImageItem;
                this.L$3 = dVar;
                this.L$4 = videoEditActionStrategy4;
                this.I$0 = 0;
                this.label = 1;
                objE = templateVideoMattingCacheF.e(uri, this);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                videoEditActionStrategy2 = videoEditActionStrategy4;
                i = 0;
            } else {
                videoEditActionStrategy = videoEditActionStrategy4;
                templateImageItem2 = templateImageItem;
                i = 0;
                str2 = str4;
                String str5 = str;
                com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVar3 = dVar;
                if (str2 != null || StringsKt.isBlank(str2)) {
                    TemplateImageItem templateImageItem4 = templateImageItem2;
                    yr6.a.f("VideoEditActionStrategy", "prepareStrokeApply missing videoKey widgetId=" + templateImageItem4.getWidgetId());
                    cached = new q83.Cached(false, templateImageItem4, null, 4, null);
                } else {
                    if (!dVar3.d()) {
                        VideoStrokeMattingEnsurer videoStrokeMattingEnsurer = VideoStrokeMattingEnsurer.a;
                        Context context = videoEditActionStrategy.context;
                        Function2<? super TemplateLivephotoVideoMatting.Stage, ? super Integer, Unit> function2 = new Function2() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.video.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return VideoEditActionStrategy$prepareStrokeApply$2.invokeSuspend$lambda$1$lambda$0(function1, (TemplateLivephotoVideoMatting.Stage) obj2, ((Integer) obj3).intValue());
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                        this.L$1 = templateImageItem2;
                        this.L$2 = dVar3;
                        this.L$3 = videoEditActionStrategy;
                        this.L$4 = str2;
                        this.I$0 = i;
                        this.label = 2;
                        TemplateImageItem templateImageItem5 = templateImageItem2;
                        if (videoStrokeMattingEnsurer.a(context, templateImageItem2, str5, str2, dVar3, function2, this) != coroutine_suspended) {
                            str3 = str2;
                            dVar2 = dVar3;
                            videoEditActionStrategy3 = videoEditActionStrategy;
                            templateImageItem3 = templateImageItem5;
                            if (dVar2.d()) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    TemplateImageItem templateImageItemW = videoEditActionStrategy.w(templateImageItem2, dVar3, str2);
                    yr6.a.d("VideoEditActionStrategy", "prepareStrokeApply async cache hit widgetId=" + templateImageItem2.getWidgetId());
                    cached = new q83.Cached(true, templateImageItemW, null, 4, null);
                }
                objM4889constructorimpl = Result.m4889constructorimpl(cached);
                TemplateImageItem templateImageItem6 = this.$item;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl == null) {
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) this.L$4;
                videoEditActionStrategy3 = (VideoEditActionStrategy) this.L$3;
                dVar2 = (com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d) this.L$2;
                templateImageItem3 = (TemplateImageItem) this.L$1;
                ResultKt.throwOnFailure(obj);
                if (dVar2.d()) {
                    throw new TemplateVideoMattingException("matting artifacts incomplete key=" + str3, null, 2, null);
                }
                if (!hi5.a.b(dVar2.g())) {
                    yr6.a.f("VideoEditActionStrategy", "prepareStrokeApply contours unusable widgetId=" + templateImageItem3.getWidgetId());
                    throw new TemplateVideoMattingException("unusable contours key=" + str3, Boxing.boxInt(-1001));
                }
                TemplateImageItem templateImageItemW2 = videoEditActionStrategy3.w(templateImageItem3, dVar2, str3);
                yr6.a.d("VideoEditActionStrategy", "prepareStrokeApply done widgetId=" + templateImageItem3.getWidgetId() + " mask=" + templateImageItemW2.getVideoMaskUri());
                cached = new q83.Cached(true, templateImageItemW2, null, 4, null);
                objM4889constructorimpl = Result.m4889constructorimpl(cached);
                TemplateImageItem templateImageItem62 = this.$item;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl == null) {
                    return objM4889constructorimpl;
                }
                TemplateVideoMattingException templateVideoMattingException = thM4892exceptionOrNullimpl instanceof TemplateVideoMattingException ? (TemplateVideoMattingException) thM4892exceptionOrNullimpl : null;
                Integer errorCode = templateVideoMattingException != null ? templateVideoMattingException.getErrorCode() : null;
                yr6.a.d("VideoEditActionStrategy", "prepareStrokeApply failed widgetId=" + templateImageItem62.getWidgetId() + " code=" + errorCode);
                TemplateLivephotoVideoMatting.Companion companion3 = TemplateLivephotoVideoMatting.INSTANCE;
                if (companion3.b(errorCode)) {
                    return new q83.Cached(false, templateImageItem62, Boxing.boxInt(companion3.d(errorCode)));
                }
                throw thM4892exceptionOrNullimpl;
            }
            i = this.I$0;
            VideoEditActionStrategy videoEditActionStrategy5 = (VideoEditActionStrategy) this.L$4;
            com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVar4 = (com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d) this.L$3;
            templateImageItem = (TemplateImageItem) this.L$2;
            str = (String) this.L$1;
            ResultKt.throwOnFailure(obj);
            dVar = dVar4;
            videoEditActionStrategy2 = videoEditActionStrategy5;
            objE = obj;
        }
        TemplateImageItem templateImageItem7 = templateImageItem;
        str2 = (String) objE;
        templateImageItem2 = templateImageItem7;
        videoEditActionStrategy = videoEditActionStrategy2;
        String str52 = str;
        com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVar32 = dVar;
        if (str2 != null) {
            TemplateImageItem templateImageItem42 = templateImageItem2;
            yr6.a.f("VideoEditActionStrategy", "prepareStrokeApply missing videoKey widgetId=" + templateImageItem42.getWidgetId());
            cached = new q83.Cached(false, templateImageItem42, null, 4, null);
            objM4889constructorimpl = Result.m4889constructorimpl(cached);
        }
        TemplateImageItem templateImageItem622 = this.$item;
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
        }
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Function1<? super Integer, Unit> function1, Continuation<? super q83.Cached> continuation) {
        return ((VideoEditActionStrategy$prepareStrokeApply$2) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
