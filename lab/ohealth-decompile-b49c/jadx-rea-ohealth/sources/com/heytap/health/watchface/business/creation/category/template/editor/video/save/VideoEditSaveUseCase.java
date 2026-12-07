package com.heytap.health.watchface.business.creation.category.template.editor.video.save;

import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.session.a;
import com.oplus.aiunit.vision.VideoEditSaveParams;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/save/VideoEditSaveUseCase;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/sgo;", Constants.EXTRA_PARAMS, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/sgo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditSaveUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditSaveUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/save/VideoEditSaveUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditSaveUseCase {

    @NotNull
    public static final VideoEditSaveUseCase a = new VideoEditSaveUseCase();

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull VideoEditSaveParams videoEditSaveParams, @NotNull Continuation<? super TemplateImageItem> continuation) {
        VideoEditSaveUseCase$saveAndBuildResult$1 videoEditSaveUseCase$saveAndBuildResult$1;
        a previewSession;
        String str;
        int iCoerceAtLeast;
        int iIntValue;
        ic4 ic4Var;
        TemplateImageItem templateImageItemCopy$default;
        TemplateImageItem templateImageItem;
        Object obj;
        long j;
        int i;
        VideoEditSaveParams videoEditSaveParams2;
        int i2;
        int i3;
        long j2;
        long j3;
        ic4 ic4Var2;
        String str2;
        Object objWithContext;
        VideoEditSaveParams videoEditSaveParams3;
        int i4;
        int i5;
        TemplateImageItem templateImageItem2;
        TemplateImageItem templateImageItem3;
        if (continuation instanceof VideoEditSaveUseCase$saveAndBuildResult$1) {
            videoEditSaveUseCase$saveAndBuildResult$1 = (VideoEditSaveUseCase$saveAndBuildResult$1) continuation;
            int i6 = videoEditSaveUseCase$saveAndBuildResult$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                videoEditSaveUseCase$saveAndBuildResult$1.label = i6 - Integer.MIN_VALUE;
            } else {
                videoEditSaveUseCase$saveAndBuildResult$1 = new VideoEditSaveUseCase$saveAndBuildResult$1(this, continuation);
            }
        }
        Object obj2 = videoEditSaveUseCase$saveAndBuildResult$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = videoEditSaveUseCase$saveAndBuildResult$1.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj2);
            previewSession = videoEditSaveParams.getPreviewSession();
            String widgetId = videoEditSaveParams.getTemplate().getWidgetId();
            if (widgetId != null) {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId == null) {
                }
                str = widgetId;
                TemplateImageItem template = videoEditSaveParams.getTemplate();
                iCoerceAtLeast = RangesKt.coerceAtLeast(template.getWidthPx(), 1);
                int iCoerceAtLeast2 = RangesKt.coerceAtLeast(template.getHeightPx(), 1);
                Pair<Integer, Integer> pairA = erm.a.A(template, videoEditSaveParams.getPreviewW(), videoEditSaveParams.getPreviewH());
                iIntValue = pairA.component1().intValue();
                int iIntValue2 = pairA.component2().intValue();
                if (videoEditSaveParams.getReadLiveCrop()) {
                    yr6.a.d("VideoEditSaveUseCase", "saveAndBuildResult keep stored window widgetId=" + template.getWidgetId() + " promote=" + videoEditSaveParams.getPromoteArtifacts());
                    ic4Var = null;
                } else {
                    ic4 pendingVideoCrop = videoEditSaveParams.getPendingVideoCrop();
                    if (pendingVideoCrop != null) {
                        videoEditSaveParams.j().invoke(pendingVideoCrop);
                    }
                    ic4 ic4VarX = previewSession.x();
                    videoEditSaveParams.j().invoke(ic4VarX);
                    ic4Var = ic4VarX;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                yr6.a.d("VideoEditSaveUseCase", "saveAndBuildResult start widgetId=" + template.getWidgetId() + " video=true skipFgExport=true promote=" + videoEditSaveParams.getPromoteArtifacts());
                templateImageItemCopy$default = TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, videoEditSaveParams.getDofEnabled(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, TemplateStrokeParams.copy$default(template.getStrokeParams(), videoEditSaveParams.getStrokeEnabled(), 0, 0.0f, 0.0f, 0, 0, 62, null), null, null, null, null, null, -268435459, -268435457, 3, null);
                templateImageItem = template;
                videoEditSaveParams.getOutRoot().mkdirs();
                if (!videoEditSaveParams.getPromoteArtifacts()) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    VideoEditSaveUseCase$saveAndBuildResult$2 videoEditSaveUseCase$saveAndBuildResult$2 = new VideoEditSaveUseCase$saveAndBuildResult$2(videoEditSaveParams, previewSession, null);
                    videoEditSaveUseCase$saveAndBuildResult$1.L$0 = videoEditSaveParams;
                    videoEditSaveUseCase$saveAndBuildResult$1.L$1 = SpillingKt.nullOutSpilledVariable(previewSession);
                    videoEditSaveUseCase$saveAndBuildResult$1.L$2 = str;
                    videoEditSaveUseCase$saveAndBuildResult$1.L$3 = templateImageItem;
                    videoEditSaveUseCase$saveAndBuildResult$1.L$4 = ic4Var;
                    videoEditSaveUseCase$saveAndBuildResult$1.L$5 = templateImageItemCopy$default;
                    videoEditSaveUseCase$saveAndBuildResult$1.I$0 = iCoerceAtLeast;
                    videoEditSaveUseCase$saveAndBuildResult$1.I$1 = iCoerceAtLeast2;
                    videoEditSaveUseCase$saveAndBuildResult$1.I$2 = iIntValue;
                    videoEditSaveUseCase$saveAndBuildResult$1.I$3 = iIntValue2;
                    videoEditSaveUseCase$saveAndBuildResult$1.J$0 = jElapsedRealtime;
                    videoEditSaveUseCase$saveAndBuildResult$1.label = 1;
                    Object objWithContext2 = BuildersKt.withContext(main, videoEditSaveUseCase$saveAndBuildResult$2, videoEditSaveUseCase$saveAndBuildResult$1);
                    obj = coroutine_suspended;
                    if (objWithContext2 != obj) {
                        i2 = iIntValue2;
                        videoEditSaveParams2 = videoEditSaveParams;
                        i = iCoerceAtLeast2;
                        i3 = iIntValue;
                        j2 = jElapsedRealtime;
                    }
                    return obj;
                }
                obj = coroutine_suspended;
                j = jElapsedRealtime;
                i = iCoerceAtLeast2;
                videoEditSaveParams2 = videoEditSaveParams;
                i2 = iIntValue2;
                j3 = j;
                ic4Var2 = ic4Var;
                videoEditSaveParams2.i().invoke();
                CoroutineDispatcher io2 = Dispatchers.getIO();
                a aVar = previewSession;
                str2 = "VideoEditSaveUseCase";
                VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1 videoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1 = new VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1(templateImageItemCopy$default, videoEditSaveParams2, str, null);
                videoEditSaveUseCase$saveAndBuildResult$1.L$0 = videoEditSaveParams2;
                videoEditSaveUseCase$saveAndBuildResult$1.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                videoEditSaveUseCase$saveAndBuildResult$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
                videoEditSaveUseCase$saveAndBuildResult$1.L$3 = templateImageItem;
                videoEditSaveUseCase$saveAndBuildResult$1.L$4 = ic4Var2;
                videoEditSaveUseCase$saveAndBuildResult$1.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
                videoEditSaveUseCase$saveAndBuildResult$1.I$0 = iCoerceAtLeast;
                videoEditSaveUseCase$saveAndBuildResult$1.I$1 = i;
                videoEditSaveUseCase$saveAndBuildResult$1.I$2 = iIntValue;
                videoEditSaveUseCase$saveAndBuildResult$1.I$3 = i2;
                videoEditSaveUseCase$saveAndBuildResult$1.J$0 = j3;
                videoEditSaveUseCase$saveAndBuildResult$1.label = 2;
                objWithContext = BuildersKt.withContext(io2, videoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1, videoEditSaveUseCase$saveAndBuildResult$1);
                if (objWithContext != obj) {
                    obj2 = objWithContext;
                    videoEditSaveParams3 = videoEditSaveParams2;
                    i4 = iIntValue;
                    i5 = iCoerceAtLeast;
                    templateImageItem2 = templateImageItem;
                    int i8 = i2;
                    int i9 = i;
                    ic4 ic4Var3 = ic4Var2;
                    templateImageItem3 = (TemplateImageItem) obj2;
                    if (templateImageItem3 != null) {
                    }
                }
                return obj;
            }
            widgetId = "idx_no";
            str = widgetId;
            TemplateImageItem template2 = videoEditSaveParams.getTemplate();
            iCoerceAtLeast = RangesKt.coerceAtLeast(template2.getWidthPx(), 1);
            int iCoerceAtLeast22 = RangesKt.coerceAtLeast(template2.getHeightPx(), 1);
            Pair<Integer, Integer> pairA2 = erm.a.A(template2, videoEditSaveParams.getPreviewW(), videoEditSaveParams.getPreviewH());
            iIntValue = pairA2.component1().intValue();
            int iIntValue22 = pairA2.component2().intValue();
            if (videoEditSaveParams.getReadLiveCrop()) {
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            yr6.a.d("VideoEditSaveUseCase", "saveAndBuildResult start widgetId=" + template2.getWidgetId() + " video=true skipFgExport=true promote=" + videoEditSaveParams.getPromoteArtifacts());
            templateImageItemCopy$default = TemplateImageItem.copy$default(template2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, videoEditSaveParams.getDofEnabled(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, TemplateStrokeParams.copy$default(template2.getStrokeParams(), videoEditSaveParams.getStrokeEnabled(), 0, 0.0f, 0.0f, 0, 0, 62, null), null, null, null, null, null, -268435459, -268435457, 3, null);
            templateImageItem = template2;
            videoEditSaveParams.getOutRoot().mkdirs();
            if (!videoEditSaveParams.getPromoteArtifacts()) {
            }
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = videoEditSaveUseCase$saveAndBuildResult$1.J$0;
                i2 = videoEditSaveUseCase$saveAndBuildResult$1.I$3;
                int i10 = videoEditSaveUseCase$saveAndBuildResult$1.I$2;
                i = videoEditSaveUseCase$saveAndBuildResult$1.I$1;
                int i11 = videoEditSaveUseCase$saveAndBuildResult$1.I$0;
                ic4Var2 = (ic4) videoEditSaveUseCase$saveAndBuildResult$1.L$4;
                templateImageItem2 = (TemplateImageItem) videoEditSaveUseCase$saveAndBuildResult$1.L$3;
                videoEditSaveParams3 = (VideoEditSaveParams) videoEditSaveUseCase$saveAndBuildResult$1.L$0;
                ResultKt.throwOnFailure(obj2);
                i4 = i10;
                str2 = "VideoEditSaveUseCase";
                i5 = i11;
                int i82 = i2;
                int i92 = i;
                ic4 ic4Var32 = ic4Var2;
                templateImageItem3 = (TemplateImageItem) obj2;
                if (templateImageItem3 != null) {
                    return null;
                }
                TemplateImageItem templateImageItemD = VideoEditSessionHelper.a.d(videoEditSaveParams3.getContext(), videoEditSaveParams3.getGate(), templateImageItem3, videoEditSaveParams3.getDofEnabled(), null, null, ic4Var32, videoEditSaveParams3.getPromoteArtifacts() ? videoEditSaveParams3.getFileStore().getRoot().getAbsolutePath() : VideoEditDraftIo.a.c(videoEditSaveParams3.getFileStore()), i4, i82, i5, i92, videoEditSaveParams3.getPromoteArtifacts());
                yr6 yr6Var = yr6.a;
                String widgetId2 = templateImageItem2.getWidgetId();
                String fgPath = templateImageItemD != null ? templateImageItemD.getFgPath() : null;
                String bgPath = templateImageItemD != null ? templateImageItemD.getBgPath() : null;
                Float fBoxFloat = templateImageItemD != null ? Boxing.boxFloat(templateImageItemD.getContentScale()) : null;
                Float fBoxFloat2 = templateImageItemD != null ? Boxing.boxFloat(templateImageItemD.getContentTranslateX()) : null;
                Float fBoxFloat3 = templateImageItemD != null ? Boxing.boxFloat(templateImageItemD.getContentTranslateY()) : null;
                Float fBoxFloat4 = templateImageItemD != null ? Boxing.boxFloat(templateImageItemD.getTextureWindowVisibleW()) : null;
                yr6Var.d(str2, "saveAndBuildResult done widgetId=" + widgetId2 + " fgPath=" + fgPath + " bgPath=" + bgPath + " scale=" + fBoxFloat + " tx=" + fBoxFloat2 + " ty=" + fBoxFloat3 + " tw=" + fBoxFloat4 + " cost=" + (SystemClock.elapsedRealtime() - j3) + "ms");
                return templateImageItemD;
            }
            j2 = videoEditSaveUseCase$saveAndBuildResult$1.J$0;
            i2 = videoEditSaveUseCase$saveAndBuildResult$1.I$3;
            i3 = videoEditSaveUseCase$saveAndBuildResult$1.I$2;
            i = videoEditSaveUseCase$saveAndBuildResult$1.I$1;
            iCoerceAtLeast = videoEditSaveUseCase$saveAndBuildResult$1.I$0;
            templateImageItemCopy$default = (TemplateImageItem) videoEditSaveUseCase$saveAndBuildResult$1.L$5;
            ic4Var = (ic4) videoEditSaveUseCase$saveAndBuildResult$1.L$4;
            templateImageItem = (TemplateImageItem) videoEditSaveUseCase$saveAndBuildResult$1.L$3;
            str = (String) videoEditSaveUseCase$saveAndBuildResult$1.L$2;
            previewSession = (a) videoEditSaveUseCase$saveAndBuildResult$1.L$1;
            videoEditSaveParams2 = (VideoEditSaveParams) videoEditSaveUseCase$saveAndBuildResult$1.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = coroutine_suspended;
        }
        j = j2;
        iIntValue = i3;
        j3 = j;
        ic4Var2 = ic4Var;
        videoEditSaveParams2.i().invoke();
        CoroutineDispatcher io22 = Dispatchers.getIO();
        a aVar2 = previewSession;
        str2 = "VideoEditSaveUseCase";
        VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1 videoEditSaveUseCase$saveAndBuildResult$draftedTemplate$12 = new VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1(templateImageItemCopy$default, videoEditSaveParams2, str, null);
        videoEditSaveUseCase$saveAndBuildResult$1.L$0 = videoEditSaveParams2;
        videoEditSaveUseCase$saveAndBuildResult$1.L$1 = SpillingKt.nullOutSpilledVariable(aVar2);
        videoEditSaveUseCase$saveAndBuildResult$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
        videoEditSaveUseCase$saveAndBuildResult$1.L$3 = templateImageItem;
        videoEditSaveUseCase$saveAndBuildResult$1.L$4 = ic4Var2;
        videoEditSaveUseCase$saveAndBuildResult$1.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
        videoEditSaveUseCase$saveAndBuildResult$1.I$0 = iCoerceAtLeast;
        videoEditSaveUseCase$saveAndBuildResult$1.I$1 = i;
        videoEditSaveUseCase$saveAndBuildResult$1.I$2 = iIntValue;
        videoEditSaveUseCase$saveAndBuildResult$1.I$3 = i2;
        videoEditSaveUseCase$saveAndBuildResult$1.J$0 = j3;
        videoEditSaveUseCase$saveAndBuildResult$1.label = 2;
        objWithContext = BuildersKt.withContext(io22, videoEditSaveUseCase$saveAndBuildResult$draftedTemplate$12, videoEditSaveUseCase$saveAndBuildResult$1);
        if (objWithContext != obj) {
        }
        return obj;
    }
}
