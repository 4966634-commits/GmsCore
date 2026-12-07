package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J<\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/htm;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/x2n;", "state", "Lcom/oplus/aiunit/vision/cm0;", "env", "Lcom/oplus/aiunit/vision/o3e;", "packContext", "Lcom/oplus/aiunit/vision/dm0;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Lcom/oplus/aiunit/vision/cm0;Lcom/oplus/aiunit/vision/o3e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class htm {

    @NotNull
    public static final htm a = new htm();

    public static /* synthetic */ Object c(htm htmVar, Context context, qnm qnmVar, TemplateUiState templateUiState, ApplyEnv applyEnv, PackContext packContext, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            packContext = null;
        }
        return htmVar.b(context, qnmVar, templateUiState, applyEnv, packContext, continuation);
    }

    @Nullable
    public final Object a(@NotNull Context context, @NotNull qnm qnmVar, @NotNull TemplateUiState templateUiState, @NotNull ApplyEnv applyEnv, @Nullable PackContext packContext, @NotNull Continuation<? super ApplyExportResult> continuation) {
        TemplateApplyMapper templateApplyMapper = new TemplateApplyMapper(qnmVar, templateUiState, applyEnv);
        if (packContext == null) {
            packContext = templateApplyMapper.x();
        }
        return TemplateApplyMapper.j0(templateApplyMapper, context, packContext, null, continuation, 4, null);
    }

    @Nullable
    public final Object b(@NotNull Context context, @NotNull qnm qnmVar, @NotNull TemplateUiState templateUiState, @NotNull ApplyEnv applyEnv, @Nullable PackContext packContext, @NotNull Continuation<? super ApplyExportResult> continuation) {
        return a(context, qnmVar, templateUiState, applyEnv, packContext, continuation);
    }
}
