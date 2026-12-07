package com.heytap.health.watch.watchface.business.mine.sharecode.create.template;

import androidx.appcompat.app.AppCompatActivity;
import androidx.work.Data;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateExportMode;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateShareExportHelper;
import com.oplus.aiunit.vision.ApplyExportResult;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.kym;
import com.oplus.aiunit.vision.qnm;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/dm0;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/dm0;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.mine.sharecode.create.template.TemplateSharePackager$packageShare$exportResult$1", f = "TemplateSharePackager.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateSharePackager$packageShare$exportResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApplyExportResult>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ String $configFileName;
    final /* synthetic */ Proto.DeviceInfo $deviceInfo;
    final /* synthetic */ String $packageName;
    final /* synthetic */ List<TemplatePreviewFrame> $previewFrames;
    final /* synthetic */ TemplateUiState $state;
    final /* synthetic */ qnm $template;
    final /* synthetic */ String $templateRootDirPath;
    final /* synthetic */ String $templateShareDirPath;
    final /* synthetic */ String $templateTempDirPath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateSharePackager$packageShare$exportResult$1(AppCompatActivity appCompatActivity, qnm qnmVar, TemplateUiState templateUiState, String str, String str2, String str3, String str4, String str5, List<TemplatePreviewFrame> list, Proto.DeviceInfo deviceInfo, Continuation<? super TemplateSharePackager$packageShare$exportResult$1> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
        this.$template = qnmVar;
        this.$state = templateUiState;
        this.$packageName = str;
        this.$templateShareDirPath = str2;
        this.$templateRootDirPath = str3;
        this.$templateTempDirPath = str4;
        this.$configFileName = str5;
        this.$previewFrames = list;
        this.$deviceInfo = deviceInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateSharePackager$packageShare$exportResult$1(this.$activity, this.$template, this.$state, this.$packageName, this.$templateShareDirPath, this.$templateRootDirPath, this.$templateTempDirPath, this.$configFileName, this.$previewFrames, this.$deviceInfo, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        TemplateShareExportHelper templateShareExportHelper = TemplateShareExportHelper.a;
        AppCompatActivity appCompatActivity = this.$activity;
        qnm qnmVar = this.$template;
        TemplateUiState templateUiState = this.$state;
        String str = this.$packageName;
        String str2 = this.$templateShareDirPath;
        String str3 = this.$templateRootDirPath;
        String str4 = this.$templateTempDirPath;
        String str5 = this.$configFileName;
        kym kymVar = appCompatActivity instanceof kym ? (kym) appCompatActivity : null;
        List<TemplatePreviewFrame> list = this.$previewFrames;
        kym kymVar2 = kymVar;
        Proto.DeviceInfo deviceInfo = this.$deviceInfo;
        TemplateExportMode templateExportMode = TemplateExportMode.SHARE;
        this.label = 1;
        Object objB = templateShareExportHelper.b(appCompatActivity, qnmVar, templateUiState, str, str2, str3, str4, str5, kymVar2, list, deviceInfo, (Data.MAX_DATA_BYTES & 2048) != 0, (Data.MAX_DATA_BYTES & 4096) != 0 ? false : false, (Data.MAX_DATA_BYTES & 8192) != 0 ? TemplateExportMode.APPLY : templateExportMode, this);
        return objB == coroutine_suspended ? coroutine_suspended : objB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApplyExportResult> continuation) {
        return ((TemplateSharePackager$packageShare$exportResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
