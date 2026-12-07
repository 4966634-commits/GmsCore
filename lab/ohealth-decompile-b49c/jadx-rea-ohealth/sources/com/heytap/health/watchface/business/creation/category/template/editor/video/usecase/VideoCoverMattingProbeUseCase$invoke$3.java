package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import android.net.Uri;
import com.heytap.health.watchface.business.creation.category.template.editor.action.CloudProbeResult;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache;
import com.oplus.aiunit.vision.yr6;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverMattingProbeUseCase$invoke$3", f = "VideoCoverMattingProbeUseCase.kt", i = {0, 0, 0, 0}, l = {59}, m = "invokeSuspend", n = {"$this$withContext", "artifacts", "videoUri", "videoKey"}, s = {"L$0", "L$1", "L$2", "L$3"})
@SourceDebugExtension({"SMAP\nVideoCoverMattingProbeUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCoverMattingProbeUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverMattingProbeUseCase$invoke$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoCoverMattingProbeUseCase$invoke$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CloudProbeResult>, Object> {
    final /* synthetic */ Function1<Integer, Unit> $onProgress;
    final /* synthetic */ String $saveDirPath;
    final /* synthetic */ TemplateImageItem $template;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ VideoCoverMattingProbeUseCase this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CloudProbeResult.values().length];
            try {
                iArr[CloudProbeResult.SUPPORTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudProbeResult.NOT_SUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudProbeResult.PHONE_NOT_SUPPORTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CloudProbeResult.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoCoverMattingProbeUseCase$invoke$3(String str, TemplateImageItem templateImageItem, VideoCoverMattingProbeUseCase videoCoverMattingProbeUseCase, Function1<? super Integer, Unit> function1, Continuation<? super VideoCoverMattingProbeUseCase$invoke$3> continuation) {
        super(2, continuation);
        this.$saveDirPath = str;
        this.$template = templateImageItem;
        this.this$0 = videoCoverMattingProbeUseCase;
        this.$onProgress = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoCoverMattingProbeUseCase$invoke$3 videoCoverMattingProbeUseCase$invoke$3 = new VideoCoverMattingProbeUseCase$invoke$3(this.$saveDirPath, this.$template, this.this$0, this.$onProgress, continuation);
        videoCoverMattingProbeUseCase$invoke$3.L$0 = obj;
        return videoCoverMattingProbeUseCase$invoke$3;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        String strF;
        VideoCoverMattingProbeUseCase$invoke$3 videoCoverMattingProbeUseCase$invoke$3;
        String str;
        d dVar;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            d dVarB = d.INSTANCE.b(this.$saveDirPath);
            if (dVarB == null) {
                TemplateImageItem templateImageItem = this.$template;
                yr6.a.f("VideoCoverMattingProbe", "probe missing slot dir widgetId=" + templateImageItem.getWidgetId());
                return CloudProbeResult.NOT_SUPPORTED;
            }
            if (dVarB.D() != null && !dVarB.x(this.$template.getSourceUri())) {
                yr6.a.d("VideoCoverMattingProbe", "probe cache hit widgetId=" + this.$template.getWidgetId());
                return CloudProbeResult.SUPPORTED;
            }
            if (dVarB.C() && !dVarB.x(this.$template.getSourceUri())) {
                yr6.a.d("VideoCoverMattingProbe", "probe cache hit (failed) widgetId=" + this.$template.getWidgetId());
                return CloudProbeResult.NOT_SUPPORTED;
            }
            String sourceUri = this.$template.getSourceUri();
            if (sourceUri != null) {
                String str2 = !StringsKt.isBlank(sourceUri) ? sourceUri : null;
                if (str2 != null) {
                    String videoContentKey = this.$template.getVideoContentKey();
                    if (videoContentKey == null) {
                        TemplateVideoMattingCache templateVideoMattingCacheF = TemplateVideoMattingCache.INSTANCE.f(this.this$0.context);
                        Uri uri = Uri.parse(str2);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        strF = templateVideoMattingCacheF.f(uri);
                        String str3 = strF;
                        Context applicationContext = this.this$0.context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        TemplateLivephotoVideoMatting templateLivephotoVideoMatting = new TemplateLivephotoVideoMatting(applicationContext);
                        Function1<Integer, Unit> function1 = this.$onProgress;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = dVarB;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$3 = str3;
                        this.label = 1;
                        videoCoverMattingProbeUseCase$invoke$3 = this;
                        obj = templateLivephotoVideoMatting.O(str2, str3, dVarB, function1, videoCoverMattingProbeUseCase$invoke$3);
                        if (obj != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = str3;
                        dVar = dVarB;
                    } else {
                        strF = StringsKt.isBlank(videoContentKey) ? null : videoContentKey;
                        if (strF == null) {
                        }
                        String str32 = strF;
                        Context applicationContext2 = this.this$0.context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                        TemplateLivephotoVideoMatting templateLivephotoVideoMatting2 = new TemplateLivephotoVideoMatting(applicationContext2);
                        Function1<Integer, Unit> function12 = this.$onProgress;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = dVarB;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$3 = str32;
                        this.label = 1;
                        videoCoverMattingProbeUseCase$invoke$3 = this;
                        obj = templateLivephotoVideoMatting2.O(str2, str32, dVarB, function12, videoCoverMattingProbeUseCase$invoke$3);
                        if (obj != coroutine_suspended) {
                        }
                    }
                }
            }
            TemplateImageItem templateImageItem2 = this.$template;
            yr6.a.f("VideoCoverMattingProbe", "probe missing sourceUri widgetId=" + templateImageItem2.getWidgetId());
            return CloudProbeResult.NOT_SUPPORTED;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) this.L$3;
        dVar = (d) this.L$1;
        ResultKt.throwOnFailure(obj);
        videoCoverMattingProbeUseCase$invoke$3 = this;
        CloudProbeResult cloudProbeResult = (CloudProbeResult) obj;
        int i2 = a.$EnumSwitchMapping$0[cloudProbeResult.ordinal()];
        if (i2 == 1) {
            dVar.G();
        } else if (i2 == 2 || i2 == 3) {
            dVar.s();
        } else if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        yr6.a.d("VideoCoverMattingProbe", "probe done widgetId=" + videoCoverMattingProbeUseCase$invoke$3.$template.getWidgetId() + " result=" + cloudProbeResult + " videoKey=" + str);
        return cloudProbeResult;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CloudProbeResult> continuation) {
        return ((VideoCoverMattingProbeUseCase$invoke$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
