package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.djo;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.yr6;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$applyStroke$updated$1", f = "VideoStrokeApplyCoordinator.kt", i = {0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_FALL_DOWN_VALUE}, m = "invokeSuspend", n = {"baseItem"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStroke$updated$1 extends SuspendLambda implements Function1<Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ Ref.IntRef $applyGeneration;
    final /* synthetic */ d $artifacts;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ boolean $dofEnabled;
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ StrokeParams $params;
    final /* synthetic */ StrokeParams $previousParams;
    final /* synthetic */ String $saveDirPath;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ boolean $strokeMaskChanged;
    Object L$0;
    int label;
    final /* synthetic */ VideoStrokeApplyCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStroke$updated$1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, Ref.IntRef intRef, TemplateImageItem templateImageItem, boolean z, VideoStrokeApplyCoordinator videoStrokeApplyCoordinator, d dVar, Context context, boolean z2, String str, nsh nshVar, StrokeParams strokeParams, StrokeParams strokeParams2, Continuation<? super VideoStrokeApplyCoordinator$applyStroke$updated$1> continuation) {
        super(1, continuation);
        this.$session = aVar;
        this.$applyGeneration = intRef;
        this.$item = templateImageItem;
        this.$strokeMaskChanged = z;
        this.this$0 = videoStrokeApplyCoordinator;
        this.$artifacts = dVar;
        this.$ctx = context;
        this.$dofEnabled = z2;
        this.$saveDirPath = str;
        this.$fileStore = nshVar;
        this.$params = strokeParams;
        this.$previousParams = strokeParams2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new VideoStrokeApplyCoordinator$applyStroke$updated$1(this.$session, this.$applyGeneration, this.$item, this.$strokeMaskChanged, this.this$0, this.$artifacts, this.$ctx, this.$dofEnabled, this.$saveDirPath, this.$fileStore, this.$params, this.$previousParams, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TemplateImageItem templateImageItem;
        Object objF;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$session.X(this.$applyGeneration.element)) {
                    yr6.a.f("VideoStrokeApplyCoord", "applyStroke prepare skipped stale generation widgetId=" + this.$item.getWidgetId());
                    return null;
                }
                TemplateImageItem templateImageItemJ = this.$strokeMaskChanged ? this.this$0.j(this.$item, this.$artifacts) : this.$item;
                try {
                    VideoEffectPipeline videoEffectPipeline = VideoEffectPipeline.a;
                    Context context = this.$ctx;
                    boolean z = this.$dofEnabled;
                    String str = this.$saveDirPath;
                    nsh nshVar = this.$fileStore;
                    StrokeParams strokeParams = this.$params;
                    this.L$0 = templateImageItemJ;
                    this.label = 1;
                    objF = videoEffectPipeline.f(context, templateImageItemJ, z, true, str, (64 & 32) != 0 ? null : nshVar, (64 & 64) != 0 ? StrokeParams.copy$default(kql.a(templateImageItemJ.getStrokeParams()), true, false, 0, 0.0f, 0.0f, 0, 0, 126, null) : strokeParams, (64 & 128) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.fho
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VideoEffectPipeline.h(((Integer) obj2).intValue());
                        }
                    } : null, this);
                    if (objF == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    templateImageItem = templateImageItemJ;
                } catch (Exception e) {
                    e = e;
                    templateImageItem = templateImageItemJ;
                    yr6.a.c("VideoStrokeApplyCoord", "applyStroke pipeline failed widgetId=" + templateImageItem.getWidgetId() + " " + e.getClass().getSimpleName() + ": " + e.getMessage());
                    return null;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                templateImageItem = (TemplateImageItem) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objF = obj;
                } catch (Exception e2) {
                    e = e2;
                    yr6.a.c("VideoStrokeApplyCoord", "applyStroke pipeline failed widgetId=" + templateImageItem.getWidgetId() + " " + e.getClass().getSimpleName() + ": " + e.getMessage());
                    return null;
                }
            }
            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default((TemplateImageItem) objF, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, kql.b(this.$params), null, null, null, null, null, -1, -268435457, 3, null);
            if (!this.$session.X(this.$applyGeneration.element)) {
                return null;
            }
            TemplateImageItem templateImageItemM = this.this$0.m(templateImageItemCopy$default, this.$previousParams, this.$params, this.$artifacts, this.$fileStore);
            return templateImageItemM == null ? djo.a.e(this.$ctx, templateImageItemCopy$default, this.$fileStore) : templateImageItemM;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TemplateImageItem> continuation) {
        return ((VideoStrokeApplyCoordinator$applyStroke$updated$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
