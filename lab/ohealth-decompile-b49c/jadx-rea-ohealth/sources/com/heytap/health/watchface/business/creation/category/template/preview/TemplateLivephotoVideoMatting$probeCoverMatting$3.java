package com.heytap.health.watchface.business.creation.category.template.preview;

import android.net.Uri;
import com.heytap.health.watchface.business.creation.category.template.editor.action.CloudProbeResult;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jql;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting$probeCoverMatting$3", f = "TemplateLivephotoVideoMatting.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {150}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u241", "coverUri", "cover", "imageMaskWriteBack", "$i$a$-runCatching-TemplateLivephotoVideoMatting$probeCoverMatting$3$1", "coverWidth", "coverHeight"}, s = {"L$0", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class TemplateLivephotoVideoMatting$probeCoverMatting$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CloudProbeResult>, Object> {
    final /* synthetic */ jql $artifactStore;
    final /* synthetic */ Function1<Integer, Unit> $onProgress;
    final /* synthetic */ String $sourceVideoUri;
    final /* synthetic */ String $videoKey;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ TemplateLivephotoVideoMatting this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateLivephotoVideoMatting$probeCoverMatting$3(TemplateLivephotoVideoMatting templateLivephotoVideoMatting, String str, String str2, jql jqlVar, Function1<? super Integer, Unit> function1, Continuation<? super TemplateLivephotoVideoMatting$probeCoverMatting$3> continuation) {
        super(2, continuation);
        this.this$0 = templateLivephotoVideoMatting;
        this.$sourceVideoUri = str;
        this.$videoKey = str2;
        this.$artifactStore = jqlVar;
        this.$onProgress = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateLivephotoVideoMatting$probeCoverMatting$3 templateLivephotoVideoMatting$probeCoverMatting$3 = new TemplateLivephotoVideoMatting$probeCoverMatting$3(this.this$0, this.$sourceVideoUri, this.$videoKey, this.$artifactStore, this.$onProgress, continuation);
        templateLivephotoVideoMatting$probeCoverMatting$3.L$0 = obj;
        return templateLivephotoVideoMatting$probeCoverMatting$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        String str;
        Object objC;
        Uri uri;
        int i;
        TemplateLivephotoVideoMatting templateLivephotoVideoMatting;
        int i2;
        jql jqlVar;
        TemplateLivephotoVideoMatting.ImageMattingStep imageMattingStep;
        CloudProbeResult cloudProbeResultZ;
        CloudProbeResult cloudProbeResult;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                TemplateLivephotoVideoMatting templateLivephotoVideoMatting2 = this.this$0;
                String str2 = this.$sourceVideoUri;
                str = this.$videoKey;
                jql jqlVar2 = this.$artifactStore;
                final Function1<Integer, Unit> function1 = this.$onProgress;
                Result.Companion companion = Result.INSTANCE;
                TemplateLivephotoVideoMatting.CoverMattingInput coverMattingInputP = templateLivephotoVideoMatting2.P(str2);
                if (coverMattingInputP == null) {
                    return CloudProbeResult.NOT_SUPPORTED;
                }
                Uri uri2 = coverMattingInputP.getUri();
                int width = coverMattingInputP.getWidth();
                int height = coverMattingInputP.getHeight();
                Uri uriB = templateLivephotoVideoMatting2.B().b();
                templateLivephotoVideoMatting2.B().g(uriB);
                Function1 function12 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TemplateLivephotoVideoMatting$probeCoverMatting$3.invokeSuspend$lambda$1$lambda$0(function1, ((Integer) obj2).intValue());
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = templateLivephotoVideoMatting2;
                this.L$2 = str;
                this.L$3 = jqlVar2;
                this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$5 = uri2;
                this.L$6 = SpillingKt.nullOutSpilledVariable(coverMattingInputP);
                this.L$7 = SpillingKt.nullOutSpilledVariable(uriB);
                this.I$0 = 0;
                this.I$1 = width;
                this.I$2 = height;
                this.label = 1;
                objC = templateLivephotoVideoMatting2.C(uri2, width, height, uriB, function12, this);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
                uri = uri2;
                i = width;
                templateLivephotoVideoMatting = templateLivephotoVideoMatting2;
                i2 = height;
                jqlVar = jqlVar2;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.I$2;
                i = this.I$1;
                uri = (Uri) this.L$5;
                jqlVar = (jql) this.L$3;
                String str3 = (String) this.L$2;
                templateLivephotoVideoMatting = (TemplateLivephotoVideoMatting) this.L$1;
                ResultKt.throwOnFailure(obj);
                str = str3;
                objC = obj;
            }
            imageMattingStep = (TemplateLivephotoVideoMatting.ImageMattingStep) objC;
            cloudProbeResultZ = templateLivephotoVideoMatting.z(imageMattingStep, i, i2, str);
            cloudProbeResult = CloudProbeResult.SUPPORTED;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (cloudProbeResultZ != cloudProbeResult) {
            return cloudProbeResultZ;
        }
        List<Integer> listG = imageMattingStep.g();
        List<List<Integer>> listF = imageMattingStep.f();
        templateLivephotoVideoMatting.F(str, jqlVar, uri, imageMattingStep);
        hnp.d("TemplateLivephotoMatting", "probeCoverMatting valid=true size=" + i + "x" + i2 + " bbox=[" + (listG != null ? listG.get(0) : null) + Consistents.CONTACT_DOS + (listG != null ? listG.get(1) : null) + Consistents.CONTACT_DOS + (listG != null ? listG.get(2) : null) + Consistents.CONTACT_DOS + (listG != null ? listG.get(3) : null) + "] coords=" + (listF != null ? listF.size() : 0) + " key=" + str);
        objM4889constructorimpl = Result.m4889constructorimpl(cloudProbeResult);
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        hnp.g("TemplateLivephotoMatting", "probeCoverMatting failed: " + thM4892exceptionOrNullimpl.getMessage());
        TemplateLivephotoVideoMatting.Companion companion3 = TemplateLivephotoVideoMatting.INSTANCE;
        TemplateVideoMattingException templateVideoMattingException = thM4892exceptionOrNullimpl instanceof TemplateVideoMattingException ? (TemplateVideoMattingException) thM4892exceptionOrNullimpl : null;
        return companion3.c(templateVideoMattingException != null ? templateVideoMattingException.getErrorCode() : null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CloudProbeResult> continuation) {
        return ((TemplateLivephotoVideoMatting$probeCoverMatting$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
