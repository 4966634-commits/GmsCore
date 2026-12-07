package com.heytap.health.watchface.business.creation.category.template.preview;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jql;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting$start$1", f = "TemplateLivephotoVideoMatting.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateLivephotoVideoMatting$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ jql $artifactStore;
    final /* synthetic */ TemplateLivephotoVideoMatting.a $callback;
    final /* synthetic */ File $maskOutputFile;
    final /* synthetic */ String $sourceVideoUri;
    final /* synthetic */ String $videoKey;
    int label;
    final /* synthetic */ TemplateLivephotoVideoMatting this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateLivephotoVideoMatting$start$1(TemplateLivephotoVideoMatting templateLivephotoVideoMatting, String str, File file, String str2, jql jqlVar, TemplateLivephotoVideoMatting.a aVar, Continuation<? super TemplateLivephotoVideoMatting$start$1> continuation) {
        super(2, continuation);
        this.this$0 = templateLivephotoVideoMatting;
        this.$sourceVideoUri = str;
        this.$maskOutputFile = file;
        this.$videoKey = str2;
        this.$artifactStore = jqlVar;
        this.$callback = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateLivephotoVideoMatting$start$1(this.this$0, this.$sourceVideoUri, this.$maskOutputFile, this.$videoKey, this.$artifactStore, this.$callback, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateLivephotoVideoMatting$start$1 templateLivephotoVideoMatting$start$1;
        Exception exc;
        TemplateLivephotoVideoMatting templateLivephotoVideoMatting;
        String str;
        File file;
        String str2;
        jql jqlVar;
        TemplateLivephotoVideoMatting.a aVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                templateLivephotoVideoMatting = this.this$0;
                str = this.$sourceVideoUri;
                file = this.$maskOutputFile;
                str2 = this.$videoKey;
                jqlVar = this.$artifactStore;
                aVar = this.$callback;
                this.label = 1;
                templateLivephotoVideoMatting$start$1 = this;
            } catch (Exception e) {
                e = e;
                templateLivephotoVideoMatting$start$1 = this;
            }
            try {
                if (templateLivephotoVideoMatting.S(str, file, str2, jqlVar, aVar, templateLivephotoVideoMatting$start$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e2) {
                e = e2;
                exc = e;
                hnp.b("TemplateLivephotoMatting", "matting pipeline failed: " + exc.getMessage());
                if (!(exc instanceof TemplateVideoMattingException)) {
                }
                templateLivephotoVideoMatting$start$1.this$0.H(templateLivephotoVideoMatting$start$1.$callback, exc.getMessage(), templateVideoMattingException != null ? templateVideoMattingException.getErrorCode() : null);
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e3) {
                exc = e3;
                templateLivephotoVideoMatting$start$1 = this;
                hnp.b("TemplateLivephotoMatting", "matting pipeline failed: " + exc.getMessage());
                TemplateVideoMattingException templateVideoMattingException = !(exc instanceof TemplateVideoMattingException) ? (TemplateVideoMattingException) exc : null;
                templateLivephotoVideoMatting$start$1.this$0.H(templateLivephotoVideoMatting$start$1.$callback, exc.getMessage(), templateVideoMattingException != null ? templateVideoMattingException.getErrorCode() : null);
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateLivephotoVideoMatting$start$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
