package com.heytap.health.watchface.business.creation.category.template.debug;

import android.content.Context;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper$exportDeviceResources$2", f = "TemplateDebugResourceHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateDebugResourceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateDebugResourceHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$exportDeviceResources$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n1#2:259\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateDebugResourceHelper$exportDeviceResources$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends File>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $deviceFlag;
    final /* synthetic */ File $sourceDir;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDebugResourceHelper$exportDeviceResources$2(String str, File file, Context context, Continuation<? super TemplateDebugResourceHelper$exportDeviceResources$2> continuation) {
        super(2, continuation);
        this.$deviceFlag = str;
        this.$sourceDir = file;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateDebugResourceHelper$exportDeviceResources$2 templateDebugResourceHelper$exportDeviceResources$2 = new TemplateDebugResourceHelper$exportDeviceResources$2(this.$deviceFlag, this.$sourceDir, this.$context, continuation);
        templateDebugResourceHelper$exportDeviceResources$2.L$0 = obj;
        return templateDebugResourceHelper$exportDeviceResources$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$deviceFlag;
        File file = this.$sourceDir;
        Context context = this.$context;
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("deviceFlag is blank");
        }
        if (!file.exists() || !file.isDirectory()) {
            throw new IllegalArgumentException(("source dir missing: " + file.getAbsolutePath()).toString());
        }
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            throw new IllegalStateException("external files dir unavailable");
        }
        File file2 = new File(externalFilesDir, "WatchFace/" + str);
        if (file2.exists()) {
            ep7.a.h(file2);
        }
        file2.mkdirs();
        ep7 ep7Var = ep7.a;
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        if (ep7Var.f(absolutePath, absolutePath2, false)) {
            hnp.d("TemplateDebugResource", "export ok dest=" + file2.getAbsolutePath());
            objM4889constructorimpl = Result.m4889constructorimpl(file2);
            return Result.m4888boximpl(objM4889constructorimpl);
        }
        throw new IllegalStateException(("copy failed: " + file.getAbsolutePath() + " -> " + file2.getAbsolutePath()).toString());
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends File>> continuation) {
        return ((TemplateDebugResourceHelper$exportDeviceResources$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
