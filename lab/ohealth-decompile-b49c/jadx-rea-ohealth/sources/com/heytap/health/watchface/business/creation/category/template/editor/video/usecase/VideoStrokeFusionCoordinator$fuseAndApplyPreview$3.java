package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import android.net.Uri;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoDepthFusion;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.jjo;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeFusionCoordinator$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeFusionCoordinator$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator$fuseAndApplyPreview$3", f = "VideoStrokeFusionCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {94}, m = "invokeSuspend", n = {"$this$withContext", "artifacts", "videoUri", "mode", "mattingMaskPath", "slotKey", "cachedFused", "outputFile", "outlineMaskPath", "targetFps"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0"})
@SourceDebugExtension({"SMAP\nVideoStrokeFusionCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoStrokeFusionCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeFusionCoordinator$fuseAndApplyPreview$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n1#2:279\n*E\n"})
/* loaded from: classes2.dex */
final class VideoStrokeFusionCoordinator$fuseAndApplyPreview$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoStrokeFusionCoordinator.FusionOutcome>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $dofEnabled;
    final /* synthetic */ Function1<Integer, Unit> $onFusionProgress;
    final /* synthetic */ String $strokeMaskVideoPath;
    final /* synthetic */ StrokeParams $strokeParams;
    final /* synthetic */ TemplateImageItem $template;
    final /* synthetic */ String $templateSaveDirPath;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoStrokeFusionCoordinator$fuseAndApplyPreview$3(String str, TemplateImageItem templateImageItem, boolean z, StrokeParams strokeParams, String str2, Context context, Function1<? super Integer, Unit> function1, Continuation<? super VideoStrokeFusionCoordinator$fuseAndApplyPreview$3> continuation) {
        super(2, continuation);
        this.$templateSaveDirPath = str;
        this.$template = templateImageItem;
        this.$dofEnabled = z;
        this.$strokeParams = strokeParams;
        this.$strokeMaskVideoPath = str2;
        this.$context = context;
        this.$onFusionProgress = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$suspendConversion9(Function1 function1, int i, Continuation continuation) {
        function1.invoke(Boxing.boxInt(i));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoStrokeFusionCoordinator$fuseAndApplyPreview$3 videoStrokeFusionCoordinator$fuseAndApplyPreview$3 = new VideoStrokeFusionCoordinator$fuseAndApplyPreview$3(this.$templateSaveDirPath, this.$template, this.$dofEnabled, this.$strokeParams, this.$strokeMaskVideoPath, this.$context, this.$onFusionProgress, continuation);
        videoStrokeFusionCoordinator$fuseAndApplyPreview$3.L$0 = obj;
        return videoStrokeFusionCoordinator$fuseAndApplyPreview$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iD;
        Object obj2;
        s98 s98Var;
        Uri uri;
        Uri uriFromFile;
        Object objA;
        String str;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            d dVarB = d.INSTANCE.b(this.$templateSaveDirPath);
            if (dVarB == null) {
                TemplateImageItem templateImageItem = this.$template;
                yr6.a.c("VideoStrokeFusionCoord", "fuse missing slot dir widgetId=" + templateImageItem.getWidgetId());
                return null;
            }
            String sourceUri = this.$template.getSourceUri();
            if (sourceUri != null) {
                if (StringsKt.isBlank(sourceUri)) {
                    sourceUri = null;
                }
                if (sourceUri != null) {
                    VideoStrokeFusionCoordinator videoStrokeFusionCoordinator = VideoStrokeFusionCoordinator.a;
                    s98 s98VarI = videoStrokeFusionCoordinator.i(this.$dofEnabled, this.$strokeParams.getEnabled(), this.$template.getCutoutEnabled());
                    if (s98VarI == null) {
                        TemplateImageItem templateImageItem2 = this.$template;
                        yr6.a.f("VideoStrokeFusionCoord", "fuse skip dual off widgetId=" + templateImageItem2.getWidgetId());
                        return null;
                    }
                    if (this.$strokeParams.getEnabled() && videoStrokeFusionCoordinator.k(this.$template, this.$strokeMaskVideoPath) == null) {
                        yr6.a.c("VideoStrokeFusionCoord", "fuse missing stroke mask widgetId=" + this.$template.getWidgetId());
                        return null;
                    }
                    String strJ = videoStrokeFusionCoordinator.j(this.$template, s98VarI);
                    if (!Intrinsics.areEqual(s98VarI, s98.d.c) && (strJ == null || StringsKt.isBlank(strJ))) {
                        yr6.a.c("VideoStrokeFusionCoord", "fuse missing matting mask widgetId=" + this.$template.getWidgetId() + " mode=" + s98VarI);
                        return null;
                    }
                    String widgetId = this.$template.getWidgetId();
                    if (widgetId == null && (widgetId = this.$template.getSourceUri()) == null) {
                        widgetId = "slot";
                    }
                    String str2 = widgetId;
                    iD = jjo.a.d(this.$context, sourceUri);
                    obj2 = null;
                    String strG = e3n.g(this.$template, this.$dofEnabled, this.$strokeParams.getEnabled());
                    if (strG != null) {
                        s98 s98VarN = e3n.n(this.$template);
                        if (s98VarN == null) {
                            s98VarN = s98VarI;
                        }
                        yr6.a.d("VideoStrokeFusionCoord", "fuseAndApplyPreview playback cache hit stored=" + s98VarN + " target=" + s98VarI + " slot=" + strG);
                        return new VideoStrokeFusionCoordinator.FusionOutcome(strG, strG, s98VarN);
                    }
                    File fileQ = dVarB.q(s98VarI);
                    String strK = videoStrokeFusionCoordinator.k(this.$template, this.$strokeMaskVideoPath);
                    try {
                        TemplateVideoDepthFusion templateVideoDepthFusion = TemplateVideoDepthFusion.a;
                        Context context = this.$context;
                        Uri uri2 = Uri.parse(sourceUri);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        Uri uriFromFile2 = strJ != null ? Uri.fromFile(new File(strJ)) : null;
                        if (strK != null) {
                            uri = uriFromFile2;
                            uriFromFile = Uri.fromFile(new File(strK));
                        } else {
                            uri = uriFromFile2;
                            uriFromFile = null;
                        }
                        VideoStrokeFusionCoordinator$fuseAndApplyPreview$3$fusedPath$3 videoStrokeFusionCoordinator$fuseAndApplyPreview$3$fusedPath$3 = new VideoStrokeFusionCoordinator$fuseAndApplyPreview$3$fusedPath$3(this.$onFusionProgress);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(dVarB);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(sourceUri);
                        this.L$3 = s98VarI;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(strJ);
                        this.L$5 = str2;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(strG);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(fileQ);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(strK);
                        this.I$0 = iD;
                        this.label = 1;
                        objA = templateVideoDepthFusion.a(context, uri2, uri, uriFromFile, s98VarI, fileQ, iD, videoStrokeFusionCoordinator$fuseAndApplyPreview$3$fusedPath$3, this);
                        if (objA == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        s98Var = s98VarI;
                        str = str2;
                        String str3 = (String) objA;
                        String strA = d.INSTANCE.a(str3, this.$templateSaveDirPath, str);
                        yr6.a.d("VideoStrokeFusionCoord", "fuseAndApplyPreview fused mode=" + s98Var + " slot=" + strA + " fps=" + iD);
                        return new VideoStrokeFusionCoordinator.FusionOutcome(strA, str3, s98Var);
                    } catch (Exception e) {
                        e = e;
                        s98Var = s98VarI;
                    }
                }
            }
            TemplateImageItem templateImageItem3 = this.$template;
            yr6.a.c("VideoStrokeFusionCoord", "fuse missing sourceUri widgetId=" + templateImageItem3.getWidgetId());
            return null;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = this.I$0;
        str = (String) this.L$5;
        s98Var = (s98) this.L$3;
        try {
            ResultKt.throwOnFailure(obj);
            iD = i2;
            obj2 = null;
            objA = obj;
            try {
                String str32 = (String) objA;
                String strA2 = d.INSTANCE.a(str32, this.$templateSaveDirPath, str);
                yr6.a.d("VideoStrokeFusionCoord", "fuseAndApplyPreview fused mode=" + s98Var + " slot=" + strA2 + " fps=" + iD);
                return new VideoStrokeFusionCoordinator.FusionOutcome(strA2, str32, s98Var);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            obj2 = null;
        }
        yr6.a.c("VideoStrokeFusionCoord", "fuse failed widgetId=" + this.$template.getWidgetId() + " mode=" + s98Var + ": " + e.getMessage());
        return obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoStrokeFusionCoordinator.FusionOutcome> continuation) {
        return ((VideoStrokeFusionCoordinator$fuseAndApplyPreview$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
