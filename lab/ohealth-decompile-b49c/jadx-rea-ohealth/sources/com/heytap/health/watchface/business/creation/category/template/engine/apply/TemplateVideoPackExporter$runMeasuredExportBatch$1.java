package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter", f = "TemplateVideoPackExporter.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE}, m = "runMeasuredExportBatch$watchface_release", n = {"context", "imageItems", "block", "uris", "screenW", "screenH", "context", "imageItems", "block", "screenW", "screenH", "permits"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$runMeasuredExportBatch$1<T> extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVideoPackExporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$runMeasuredExportBatch$1(TemplateVideoPackExporter templateVideoPackExporter, Continuation<? super TemplateVideoPackExporter$runMeasuredExportBatch$1> continuation) {
        super(continuation);
        this.this$0 = templateVideoPackExporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e0(null, null, 0, 0, null, this);
    }
}
