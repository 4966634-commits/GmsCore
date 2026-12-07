package com.heytap.health.watchface.business.creation.category.template.debug;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper;
import com.oplus.aiunit.vision.ep7;
import com.oplus.aiunit.vision.hnp;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper$importExternalTemplate$2", f = "TemplateDebugResourceHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateDebugResourceHelper$importExternalTemplate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends File>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TemplateDebugResourceHelper.ImportPlan $plan;
    final /* synthetic */ String $stagingRootPath;
    final /* synthetic */ Uri $treeUri;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDebugResourceHelper$importExternalTemplate$2(Context context, Uri uri, TemplateDebugResourceHelper.ImportPlan importPlan, String str, Continuation<? super TemplateDebugResourceHelper$importExternalTemplate$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$treeUri = uri;
        this.$plan = importPlan;
        this.$stagingRootPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateDebugResourceHelper$importExternalTemplate$2 templateDebugResourceHelper$importExternalTemplate$2 = new TemplateDebugResourceHelper$importExternalTemplate$2(this.$context, this.$treeUri, this.$plan, this.$stagingRootPath, continuation);
        templateDebugResourceHelper$importExternalTemplate$2.L$0 = obj;
        return templateDebugResourceHelper$importExternalTemplate$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        File fileJ;
        File file;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Context context = this.$context;
        Uri uri = this.$treeUri;
        TemplateDebugResourceHelper.ImportPlan importPlan = this.$plan;
        String str = this.$stagingRootPath;
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = context.getContentResolver();
            String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
            TemplateDebugResourceHelper templateDebugResourceHelper = TemplateDebugResourceHelper.a;
            Intrinsics.checkNotNull(contentResolver);
            Intrinsics.checkNotNull(treeDocumentId);
            String strL = templateDebugResourceHelper.l(contentResolver, uri, treeDocumentId, importPlan);
            fileJ = templateDebugResourceHelper.j(str, importPlan.getTemplateId());
            if (fileJ.exists()) {
                ep7.a.h(fileJ);
            }
            fileJ.mkdirs();
            templateDebugResourceHelper.c(contentResolver, uri, strL, fileJ);
            file = new File(fileJ, importPlan.getConfigFileName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (!file.exists() || file.length() == 0) {
            throw new IllegalStateException((importPlan.getConfigFileName() + " missing after import").toString());
        }
        hnp.d("TemplateDebugResource", "import ok templateId=" + importPlan.getTemplateId() + " dest=" + fileJ.getAbsolutePath());
        objM4889constructorimpl = Result.m4889constructorimpl(fileJ);
        return Result.m4888boximpl(objM4889constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends File>> continuation) {
        return ((TemplateDebugResourceHelper$importExternalTemplate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
