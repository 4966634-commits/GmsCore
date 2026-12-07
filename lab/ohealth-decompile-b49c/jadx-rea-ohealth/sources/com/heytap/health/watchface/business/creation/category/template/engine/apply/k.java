package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.oplus.aiunit.vision.TemplateSlotPackResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/k;", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;", Constants.EXTRA_PARAMS, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/i;", "Lcom/oplus/aiunit/vision/m1n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/i;)Lcom/oplus/aiunit/vision/m1n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface k {
    @NotNull
    TemplateSlotPackResult a(@NotNull TemplateSlotPackBuildParams params);

    @Nullable
    Object b(@NotNull TemplateSlotPackExportParams templateSlotPackExportParams, @NotNull Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation);
}
