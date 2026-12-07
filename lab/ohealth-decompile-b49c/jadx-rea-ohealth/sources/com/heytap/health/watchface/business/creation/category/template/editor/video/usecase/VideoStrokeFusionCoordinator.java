package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.xgo;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J0\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeFusionCoordinator;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "strokeParams", "Lcom/oplus/aiunit/vision/dxd;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;)Lcom/oplus/aiunit/vision/dxd;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "widgetId", "stage", "Lcom/oplus/aiunit/vision/q98;", "result", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/q98;)V", "Lcom/oplus/aiunit/vision/xgo;", "editor", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "", "dofEnabled", "f", "(Lcom/oplus/aiunit/vision/xgo;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "strokeEnabled", "cutoutEnabled", "Lcom/oplus/aiunit/vision/s98;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ZZZ)Lcom/oplus/aiunit/vision/s98;", "mode", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/s98;)Ljava/lang/String;", "strokeMaskVideoPath", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoStrokeFusionCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoStrokeFusionCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeFusionCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n1#2:279\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoStrokeFusionCoordinator {

    @NotNull
    public static final VideoStrokeFusionCoordinator a = new VideoStrokeFusionCoordinator();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeFusionCoordinator$a;", "", "", "videoFusedUri", "fusedCachePath", "Lcom/oplus/aiunit/vision/s98;", "fusionMode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/s98;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getVideoFusedUri", "b", "getFusedCachePath", "c", "Lcom/oplus/aiunit/vision/s98;", "getFusionMode", "()Lcom/oplus/aiunit/vision/s98;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator$a, reason: from toString */
    public static final /* data */ class FusionOutcome {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String videoFusedUri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fusedCachePath;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final s98 fusionMode;

        public FusionOutcome(@NotNull String videoFusedUri, @NotNull String fusedCachePath, @NotNull s98 fusionMode) {
            Intrinsics.checkNotNullParameter(videoFusedUri, "videoFusedUri");
            Intrinsics.checkNotNullParameter(fusedCachePath, "fusedCachePath");
            Intrinsics.checkNotNullParameter(fusionMode, "fusionMode");
            this.videoFusedUri = videoFusedUri;
            this.fusedCachePath = fusedCachePath;
            this.fusionMode = fusionMode;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FusionOutcome)) {
                return false;
            }
            FusionOutcome fusionOutcome = (FusionOutcome) other;
            return Intrinsics.areEqual(this.videoFusedUri, fusionOutcome.videoFusedUri) && Intrinsics.areEqual(this.fusedCachePath, fusionOutcome.fusedCachePath) && Intrinsics.areEqual(this.fusionMode, fusionOutcome.fusionMode);
        }

        public int hashCode() {
            return (((this.videoFusedUri.hashCode() * 31) + this.fusedCachePath.hashCode()) * 31) + this.fusionMode.hashCode();
        }

        @NotNull
        public String toString() {
            return "FusionOutcome(videoFusedUri=" + this.videoFusedUri + ", fusedCachePath=" + this.fusedCachePath + ", fusionMode=" + this.fusionMode + ")";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(xgo xgoVar, TemplateImageItem templateImageItem, TemplateStrokeParams templateStrokeParams, boolean z, Continuation<? super Unit> continuation) {
        VideoStrokeFusionCoordinator$applyFusedToEditor$1 videoStrokeFusionCoordinator$applyFusedToEditor$1;
        String str;
        Object obj;
        String str2;
        String str3;
        Object obj2;
        String str4;
        String str5;
        Object obj3;
        String str6;
        VideoStrokeFusionCoordinator videoStrokeFusionCoordinator = this;
        if (continuation instanceof VideoStrokeFusionCoordinator$applyFusedToEditor$1) {
            videoStrokeFusionCoordinator$applyFusedToEditor$1 = (VideoStrokeFusionCoordinator$applyFusedToEditor$1) continuation;
            int i = videoStrokeFusionCoordinator$applyFusedToEditor$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoStrokeFusionCoordinator$applyFusedToEditor$1.label = i - Integer.MIN_VALUE;
            } else {
                videoStrokeFusionCoordinator$applyFusedToEditor$1 = new VideoStrokeFusionCoordinator$applyFusedToEditor$1(videoStrokeFusionCoordinator, continuation);
            }
        }
        Object obj4 = videoStrokeFusionCoordinator$applyFusedToEditor$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoStrokeFusionCoordinator$applyFusedToEditor$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                String str7 = (String) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$6;
                str6 = (String) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$5;
                VideoStrokeFusionCoordinator videoStrokeFusionCoordinator2 = (VideoStrokeFusionCoordinator) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$4;
                ResultKt.throwOnFailure(obj4);
                str5 = str7;
                videoStrokeFusionCoordinator = videoStrokeFusionCoordinator2;
                obj3 = obj4;
                videoStrokeFusionCoordinator.h(str6, str5, (q98) obj3);
                return Unit.INSTANCE;
            }
            if (i2 == 2) {
                String str8 = (String) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$6;
                str4 = (String) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$5;
                VideoStrokeFusionCoordinator videoStrokeFusionCoordinator3 = (VideoStrokeFusionCoordinator) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$4;
                ResultKt.throwOnFailure(obj4);
                str3 = str8;
                videoStrokeFusionCoordinator = videoStrokeFusionCoordinator3;
                obj2 = obj4;
                videoStrokeFusionCoordinator.h(str4, str3, (q98) obj2);
                return Unit.INSTANCE;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str9 = (String) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$6;
            str2 = (String) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$5;
            VideoStrokeFusionCoordinator videoStrokeFusionCoordinator4 = (VideoStrokeFusionCoordinator) videoStrokeFusionCoordinator$applyFusedToEditor$1.L$4;
            ResultKt.throwOnFailure(obj4);
            str = str9;
            videoStrokeFusionCoordinator = videoStrokeFusionCoordinator4;
            obj = obj4;
            videoStrokeFusionCoordinator.h(str2, str, (q98) obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj4);
        String strH = e3n.h(templateImageItem);
        boolean enabled = templateStrokeParams.getEnabled();
        if (!enabled && !z) {
            String widgetId = templateImageItem.getWidgetId();
            FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(null, null, false, Boxing.boxBoolean(false), Boxing.boxBoolean(false), null, null, 103, null);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$0 = SpillingKt.nullOutSpilledVariable(xgoVar);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$2 = SpillingKt.nullOutSpilledVariable(templateStrokeParams);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$3 = SpillingKt.nullOutSpilledVariable(strH);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$4 = videoStrokeFusionCoordinator;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$5 = widgetId;
            str5 = "syncDualOff";
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$6 = "syncDualOff";
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$0 = z;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$1 = enabled;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$2 = z;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.label = 1;
            Object objE = xgoVar.e(fusedStageApplySpec, videoStrokeFusionCoordinator$applyFusedToEditor$1);
            if (objE != coroutine_suspended) {
                obj3 = objE;
                str6 = widgetId;
                videoStrokeFusionCoordinator.h(str6, str5, (q98) obj3);
                return Unit.INSTANCE;
            }
        } else if (strH == null && (enabled || z)) {
            yr6.a.f("VideoStrokeFusionCoord", "syncOutline skipped, no fused widgetId=" + templateImageItem.getWidgetId());
            String widgetId2 = templateImageItem.getWidgetId();
            FusedStageApplySpec fusedStageApplySpec2 = new FusedStageApplySpec(null, null, false, Boxing.boxBoolean(z), Boxing.boxBoolean(false), null, null, 103, null);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$0 = SpillingKt.nullOutSpilledVariable(xgoVar);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$2 = SpillingKt.nullOutSpilledVariable(templateStrokeParams);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$3 = SpillingKt.nullOutSpilledVariable(strH);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$4 = videoStrokeFusionCoordinator;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$5 = widgetId2;
            str3 = "syncMissingFused";
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$6 = "syncMissingFused";
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$0 = z;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$1 = enabled;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$2 = z;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.label = 2;
            Object objE2 = xgoVar.e(fusedStageApplySpec2, videoStrokeFusionCoordinator$applyFusedToEditor$1);
            if (objE2 != coroutine_suspended) {
                obj2 = objE2;
                str4 = widgetId2;
                videoStrokeFusionCoordinator.h(str4, str3, (q98) obj2);
                return Unit.INSTANCE;
            }
        } else {
            String widgetId3 = templateImageItem.getWidgetId();
            FusedStageApplySpec fusedStageApplySpec3 = new FusedStageApplySpec(null, strH != null ? Uri.fromFile(new File(strH)) : null, true, Boxing.boxBoolean(z), Boxing.boxBoolean(enabled), enabled ? videoStrokeFusionCoordinator.g(templateStrokeParams) : null, null, 65, null);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$0 = SpillingKt.nullOutSpilledVariable(xgoVar);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$2 = SpillingKt.nullOutSpilledVariable(templateStrokeParams);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$3 = SpillingKt.nullOutSpilledVariable(strH);
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$4 = videoStrokeFusionCoordinator;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$5 = widgetId3;
            str = "syncFusedOn";
            videoStrokeFusionCoordinator$applyFusedToEditor$1.L$6 = "syncFusedOn";
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$0 = z;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$1 = enabled;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.Z$2 = z;
            videoStrokeFusionCoordinator$applyFusedToEditor$1.label = 3;
            Object objE3 = xgoVar.e(fusedStageApplySpec3, videoStrokeFusionCoordinator$applyFusedToEditor$1);
            if (objE3 != coroutine_suspended) {
                obj = objE3;
                str2 = widgetId3;
                videoStrokeFusionCoordinator.h(str2, str, (q98) obj);
                return Unit.INSTANCE;
            }
        }
        return coroutine_suspended;
    }

    @NotNull
    public final OutlineMaskParams g(@NotNull TemplateStrokeParams strokeParams) {
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        return new OutlineMaskParams(strokeParams.getColor(), 0.0f, 0.0f, StrokeParams.INSTANCE.b(strokeParams.getStyle()) ? 0.0f : 0.2f, 4, null);
    }

    public final void h(String widgetId, String stage, q98 result) {
        if (result instanceof q98.Success) {
            return;
        }
        yr6.a.c("VideoStrokeFusionCoord", "fused apply failed stage=" + stage + " widgetId=" + widgetId + " result=" + result);
    }

    public final s98 i(boolean dofEnabled, boolean strokeEnabled, boolean cutoutEnabled) {
        return d.INSTANCE.d(dofEnabled, strokeEnabled, cutoutEnabled);
    }

    public final String j(TemplateImageItem template, s98 mode) {
        if (Intrinsics.areEqual(mode, s98.d.c)) {
            return null;
        }
        return e3n.i(template);
    }

    public final String k(TemplateImageItem template, String strokeMaskVideoPath) {
        String strK = e3n.k(template);
        if (strK != null) {
            return strK;
        }
        if (StringsKt.isBlank(strokeMaskVideoPath) || !new File(strokeMaskVideoPath).exists()) {
            return null;
        }
        return strokeMaskVideoPath;
    }

    @Nullable
    public final Object l(@NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, @NotNull TemplateStrokeParams templateStrokeParams, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new VideoStrokeFusionCoordinator$syncOutlineParamsOnly$2(templateStrokeParams, aVar, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
