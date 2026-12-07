package com.heytap.health.watchface.business.creation.category.template.debug;

import android.content.Context;
import android.net.Uri;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper;
import com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper;
import com.oplus.aiunit.vision.iin;
import java.io.File;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper$confirmImportAndLoadTemplate$1", f = "TemplateResDebugHelper.kt", i = {1, 1, 1}, l = {130, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE}, m = "invokeSuspend", n = {"importResult", "importedDir", "launchPlan"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class TemplateResDebugHelper$confirmImportAndLoadTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Proto.DeviceInfo $deviceInfo;
    final /* synthetic */ TemplateDebugResourceHelper.ImportPlan $plan;
    final /* synthetic */ String $stagingRootPath;
    final /* synthetic */ Uri $treeUri;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TemplateResDebugHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateResDebugHelper$confirmImportAndLoadTemplate$1(TemplateResDebugHelper templateResDebugHelper, Uri uri, String str, TemplateDebugResourceHelper.ImportPlan importPlan, Proto.DeviceInfo deviceInfo, Continuation<? super TemplateResDebugHelper$confirmImportAndLoadTemplate$1> continuation) {
        super(2, continuation);
        this.this$0 = templateResDebugHelper;
        this.$treeUri = uri;
        this.$stagingRootPath = str;
        this.$plan = importPlan;
        this.$deviceInfo = deviceInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateResDebugHelper$confirmImportAndLoadTemplate$1(this.this$0, this.$treeUri, this.$stagingRootPath, this.$plan, this.$deviceInfo, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00de, code lost:
    
        if (r11 == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateResDebugHelper$confirmImportAndLoadTemplate$1 templateResDebugHelper$confirmImportAndLoadTemplate$1;
        Object objG;
        Object objE;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateDebugResourceHelper templateDebugResourceHelper = TemplateDebugResourceHelper.a;
            Context contextI8 = this.this$0.host.I8();
            Uri uri = this.$treeUri;
            String str = this.$stagingRootPath;
            Intrinsics.checkNotNull(str);
            TemplateDebugResourceHelper.ImportPlan importPlan = this.$plan;
            this.label = 1;
            templateResDebugHelper$confirmImportAndLoadTemplate$1 = this;
            objG = templateDebugResourceHelper.g(contextI8, uri, str, importPlan, templateResDebugHelper$confirmImportAndLoadTemplate$1);
            if (objG != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objE = ((Result) obj).getValue();
            templateResDebugHelper$confirmImportAndLoadTemplate$1 = this;
            templateResDebugHelper$confirmImportAndLoadTemplate$1.this$0.host.h();
            TemplateResDebugHelper templateResDebugHelper = templateResDebugHelper$confirmImportAndLoadTemplate$1.this$0;
            TemplateDebugResourceHelper.ImportPlan importPlan2 = templateResDebugHelper$confirmImportAndLoadTemplate$1.$plan;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objE);
            if (thM4892exceptionOrNullimpl == null) {
                iin.e(templateResDebugHelper.host.I8().getString(R$string.watch_face_template_debug_import_success, importPlan2.getTemplateId()));
            } else {
                Context contextI82 = templateResDebugHelper.host.I8();
                int i2 = R$string.watch_face_template_debug_import_failed;
                String message = thM4892exceptionOrNullimpl.getMessage();
                iin.e(contextI82.getString(i2, message != null ? message : ""));
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objG = ((Result) obj).getValue();
        templateResDebugHelper$confirmImportAndLoadTemplate$1 = this;
        if (Result.m4895isFailureimpl(objG)) {
            templateResDebugHelper$confirmImportAndLoadTemplate$1.this$0.host.h();
            Context contextI83 = templateResDebugHelper$confirmImportAndLoadTemplate$1.this$0.host.I8();
            int i3 = R$string.watch_face_template_debug_import_failed;
            Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objG);
            String message2 = thM4892exceptionOrNullimpl2 != null ? thM4892exceptionOrNullimpl2.getMessage() : null;
            iin.e(contextI83.getString(i3, message2 != null ? message2 : ""));
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objG);
        File file = (File) objG;
        String templateId = templateResDebugHelper$confirmImportAndLoadTemplate$1.$plan.getTemplateId();
        String configFileName = templateResDebugHelper$confirmImportAndLoadTemplate$1.$plan.getConfigFileName();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        TemplateResLaunchHelper.LaunchPlan launchPlan = new TemplateResLaunchHelper.LaunchPlan(templateId, configFileName, absolutePath);
        TemplateResLaunchHelper templateResLaunchHelper = TemplateResLaunchHelper.a;
        Context contextI84 = templateResDebugHelper$confirmImportAndLoadTemplate$1.this$0.host.I8();
        Proto.DeviceInfo deviceInfo = templateResDebugHelper$confirmImportAndLoadTemplate$1.$deviceInfo;
        Intrinsics.checkNotNull(deviceInfo);
        templateResDebugHelper$confirmImportAndLoadTemplate$1.L$0 = SpillingKt.nullOutSpilledVariable(objG);
        templateResDebugHelper$confirmImportAndLoadTemplate$1.L$1 = SpillingKt.nullOutSpilledVariable(file);
        templateResDebugHelper$confirmImportAndLoadTemplate$1.L$2 = SpillingKt.nullOutSpilledVariable(launchPlan);
        templateResDebugHelper$confirmImportAndLoadTemplate$1.label = 2;
        objE = templateResLaunchHelper.e(contextI84, deviceInfo, launchPlan, false, templateResDebugHelper$confirmImportAndLoadTemplate$1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateResDebugHelper$confirmImportAndLoadTemplate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
