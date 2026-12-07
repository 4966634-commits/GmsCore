package com.heytap.health.watchface.provider.nfc;

import android.content.Context;
import androidx.media3.extractor.ts.TsExtractor;
import com.oplus.aiunit.vision.NfcPackEnv;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.qnm;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.provider.nfc.TemplateNfcShareAction$packWatchFace$coverTempPath$1", f = "TemplateNfcShareAction.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DTS_HD}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateNfcShareAction$packWatchFace$coverTempPath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ NfcPackEnv $env;
    final /* synthetic */ File $scopedRoot;
    final /* synthetic */ Ref.ObjectRef<TemplateUiState> $state;
    final /* synthetic */ qnm $template;
    int label;
    final /* synthetic */ TemplateNfcShareAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateNfcShareAction$packWatchFace$coverTempPath$1(Context context, qnm qnmVar, Ref.ObjectRef<TemplateUiState> objectRef, File file, TemplateNfcShareAction templateNfcShareAction, NfcPackEnv nfcPackEnv, Continuation<? super TemplateNfcShareAction$packWatchFace$coverTempPath$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$template = qnmVar;
        this.$state = objectRef;
        this.$scopedRoot = file;
        this.this$0 = templateNfcShareAction;
        this.$env = nfcPackEnv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateNfcShareAction$packWatchFace$coverTempPath$1(this.$context, this.$template, this.$state, this.$scopedRoot, this.this$0, this.$env, continuation);
    }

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
        NfcTemplatePreviewCoverHelper nfcTemplatePreviewCoverHelper = NfcTemplatePreviewCoverHelper.a;
        Context context = this.$context;
        Intrinsics.checkNotNull(context);
        qnm qnmVar = this.$template;
        TemplateUiState templateUiState = this.$state.element;
        File file = this.$scopedRoot;
        String mNfcPackageName = this.this$0.getMNfcPackageName();
        String strK = this.$env.getStoreHelper().K();
        Intrinsics.checkNotNullExpressionValue(strK, "getTemplateTempDirPath(...)");
        String strG = this.$env.getStoreHelper().G();
        Intrinsics.checkNotNullExpressionValue(strG, "getTemplateRootDir(...)");
        int screenWidth = this.$env.getScreenWidth();
        int screenHeight = this.$env.getScreenHeight();
        this.label = 1;
        Object objA = nfcTemplatePreviewCoverHelper.a(context, qnmVar, templateUiState, file, mNfcPackageName, strK, strG, screenWidth, screenHeight, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((TemplateNfcShareAction$packWatchFace$coverTempPath$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
