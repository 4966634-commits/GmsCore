package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.s98;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jr\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2$\b\u0002\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoDepthFusion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "originalUri", "mattingMaskUri", "outlineMaskUri", "Lcom/oplus/aiunit/vision/s98;", "mode", "Ljava/io/File;", "outputFile", "", "targetFps", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;Landroid/net/Uri;Landroid/net/Uri;Lcom/oplus/aiunit/vision/s98;Ljava/io/File;ILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateVideoDepthFusion {

    @NotNull
    public static final TemplateVideoDepthFusion a = new TemplateVideoDepthFusion();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull Context context, @NotNull Uri uri, @Nullable Uri uri2, @Nullable Uri uri3, @NotNull s98 s98Var, @NotNull File file, int i, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super String> continuation) {
        TemplateVideoDepthFusion$fuse$3 templateVideoDepthFusion$fuse$3;
        if (continuation instanceof TemplateVideoDepthFusion$fuse$3) {
            templateVideoDepthFusion$fuse$3 = (TemplateVideoDepthFusion$fuse$3) continuation;
            int i2 = templateVideoDepthFusion$fuse$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateVideoDepthFusion$fuse$3.label = i2 - Integer.MIN_VALUE;
            } else {
                templateVideoDepthFusion$fuse$3 = new TemplateVideoDepthFusion$fuse$3(this, continuation);
            }
        }
        Object objWithContext = templateVideoDepthFusion$fuse$3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateVideoDepthFusion$fuse$3.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TemplateVideoDepthFusion$fuse$5 templateVideoDepthFusion$fuse$5 = new TemplateVideoDepthFusion$fuse$5(file, uri, uri2, uri3, s98Var, context, i, function2, null);
            templateVideoDepthFusion$fuse$3.L$0 = SpillingKt.nullOutSpilledVariable(context);
            templateVideoDepthFusion$fuse$3.L$1 = SpillingKt.nullOutSpilledVariable(uri);
            templateVideoDepthFusion$fuse$3.L$2 = SpillingKt.nullOutSpilledVariable(uri2);
            templateVideoDepthFusion$fuse$3.L$3 = SpillingKt.nullOutSpilledVariable(uri3);
            templateVideoDepthFusion$fuse$3.L$4 = SpillingKt.nullOutSpilledVariable(s98Var);
            templateVideoDepthFusion$fuse$3.L$5 = SpillingKt.nullOutSpilledVariable(file);
            templateVideoDepthFusion$fuse$3.L$6 = SpillingKt.nullOutSpilledVariable(function2);
            templateVideoDepthFusion$fuse$3.I$0 = i;
            templateVideoDepthFusion$fuse$3.label = 1;
            objWithContext = BuildersKt.withContext(io2, templateVideoDepthFusion$fuse$5, templateVideoDepthFusion$fuse$3);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }
}
