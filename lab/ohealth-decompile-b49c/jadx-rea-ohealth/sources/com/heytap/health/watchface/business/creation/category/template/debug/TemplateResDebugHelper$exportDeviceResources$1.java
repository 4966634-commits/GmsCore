package com.heytap.health.watchface.business.creation.category.template.debug;

import android.content.Context;
import com.heytap.health.watch.watchface.R$string;
import com.oplus.aiunit.vision.iin;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper$exportDeviceResources$1", f = "TemplateResDebugHelper.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class TemplateResDebugHelper$exportDeviceResources$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $deviceFlag;
    final /* synthetic */ File $sourceDir;
    int label;
    final /* synthetic */ TemplateResDebugHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateResDebugHelper$exportDeviceResources$1(TemplateResDebugHelper templateResDebugHelper, File file, String str, Continuation<? super TemplateResDebugHelper$exportDeviceResources$1> continuation) {
        super(2, continuation);
        this.this$0 = templateResDebugHelper;
        this.$sourceDir = file;
        this.$deviceFlag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateResDebugHelper$exportDeviceResources$1(this.this$0, this.$sourceDir, this.$deviceFlag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateDebugResourceHelper templateDebugResourceHelper = TemplateDebugResourceHelper.a;
            Context contextI8 = this.this$0.host.I8();
            File file = this.$sourceDir;
            String str = this.$deviceFlag;
            Intrinsics.checkNotNull(str);
            this.label = 1;
            objD = templateDebugResourceHelper.d(contextI8, file, str, this);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objD = ((Result) obj).getValue();
        }
        this.this$0.host.h();
        TemplateResDebugHelper templateResDebugHelper = this.this$0;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objD);
        if (thM4892exceptionOrNullimpl == null) {
            iin.e(templateResDebugHelper.host.I8().getString(R$string.watch_face_template_debug_export_success, ((File) objD).getAbsolutePath()));
        } else {
            Context contextI82 = templateResDebugHelper.host.I8();
            int i2 = R$string.watch_face_template_debug_export_failed;
            String message = thM4892exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            iin.e(contextI82.getString(i2, message));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateResDebugHelper$exportDeviceResources$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
