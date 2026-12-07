package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.net.Uri;
import com.heytap.health.video.api.DualMaskVideoFusion;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.y6a;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoDepthFusion$fuse$5", f = "TemplateVideoDepthFusion.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVideoDepthFusion$fuse$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $mattingMaskUri;
    final /* synthetic */ s98 $mode;
    final /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $onProgress;
    final /* synthetic */ Uri $originalUri;
    final /* synthetic */ Uri $outlineMaskUri;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ int $targetFps;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateVideoDepthFusion$fuse$5(File file, Uri uri, Uri uri2, Uri uri3, s98 s98Var, Context context, int i, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super TemplateVideoDepthFusion$fuse$5> continuation) {
        super(2, continuation);
        this.$outputFile = file;
        this.$originalUri = uri;
        this.$mattingMaskUri = uri2;
        this.$outlineMaskUri = uri3;
        this.$mode = s98Var;
        this.$context = context;
        this.$targetFps = i;
        this.$onProgress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoDepthFusion$fuse$5(this.$outputFile, this.$originalUri, this.$mattingMaskUri, this.$outlineMaskUri, this.$mode, this.$context, this.$targetFps, this.$onProgress, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws TemplateVideoMattingException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            File parentFile = this.$outputFile.getParentFile();
            if (parentFile != null) {
                Boxing.boxBoolean(parentFile.mkdirs());
            }
            if (this.$outputFile.exists()) {
                this.$outputFile.delete();
            }
            hnp.d("TemplateVideoDepthFusion", "fuse start original=" + this.$originalUri + " matting=" + this.$mattingMaskUri + " outline=" + this.$outlineMaskUri + " mode=" + this.$mode + " out=" + this.$outputFile.getAbsolutePath());
            DualMaskVideoFusion dualMaskVideoFusion = DualMaskVideoFusion.a;
            Context applicationContext = this.$context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Uri uri = this.$originalUri;
            File file = this.$outputFile;
            s98 s98Var = this.$mode;
            Uri uri2 = this.$mattingMaskUri;
            Uri uri3 = this.$outlineMaskUri;
            int i2 = this.$targetFps;
            Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$onProgress;
            this.label = 1;
            if (DualMaskVideoFusion.b(dualMaskVideoFusion, applicationContext, uri, file, s98Var, uri2, uri3, null, i2, null, function2, this, y6a.PRIORITY_HIGH_20, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!this.$outputFile.isFile() || this.$outputFile.length() < 512) {
            throw new TemplateVideoMattingException("fused 产物无效: " + this.$outputFile.getAbsolutePath() + " len=" + this.$outputFile.length(), null, 2, null);
        }
        hnp.d("TemplateVideoDepthFusion", "fuse done out=" + this.$outputFile.getAbsolutePath() + " len=" + this.$outputFile.length());
        return this.$outputFile.getAbsolutePath();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((TemplateVideoDepthFusion$fuse$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
