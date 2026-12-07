package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.ha7;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.va7;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "frameIndex", "", "<unused var>", "", "skipAwait"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.NormalPngExporter$export$2$frameCount$4", f = "NormalPngExporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNormalPngExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalPngExporter.kt\ncom/heytap/health/video/internal/export/NormalPngExporter$export$2$frameCount$4\n+ 2 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n*L\n1#1,204:1\n20#2,6:205\n20#2,6:211\n*S KotlinDebug\n*F\n+ 1 NormalPngExporter.kt\ncom/heytap/health/video/internal/export/NormalPngExporter$export$2$frameCount$4\n*L\n150#1:205,6\n161#1:211,6\n*E\n"})
/* loaded from: classes10.dex */
public final class NormalPngExporter$export$2$frameCount$4 extends SuspendLambda implements Function4<Integer, Long, Boolean, Continuation<? super Boolean>, Object> {
    final /* synthetic */ File $framesDir;
    final /* synthetic */ ExportImageFormat $imageFormat;
    final /* synthetic */ qc3 $localPipeline;
    final /* synthetic */ int $maxImageBytes;
    final /* synthetic */ sa7.b.a $outputSpec;
    final /* synthetic */ va7 $timing;
    final /* synthetic */ ha7 $writePool;
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ NormalPngExporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalPngExporter$export$2$frameCount$4(NormalPngExporter normalPngExporter, va7 va7Var, qc3 qc3Var, sa7.b.a aVar, ExportImageFormat exportImageFormat, ha7 ha7Var, File file, int i, Continuation<? super NormalPngExporter$export$2$frameCount$4> continuation) {
        super(4, continuation);
        this.this$0 = normalPngExporter;
        this.$timing = va7Var;
        this.$localPipeline = qc3Var;
        this.$imageFormat = exportImageFormat;
        this.$writePool = ha7Var;
        this.$framesDir = file;
        this.$maxImageBytes = i;
    }

    public final Object invoke(int i, long j, boolean z, Continuation<? super Boolean> continuation) {
        NormalPngExporter$export$2$frameCount$4 normalPngExporter$export$2$frameCount$4 = new NormalPngExporter$export$2$frameCount$4(this.this$0, this.$timing, this.$localPipeline, null, this.$imageFormat, this.$writePool, this.$framesDir, this.$maxImageBytes, continuation);
        normalPngExporter$export$2$frameCount$4.I$0 = i;
        normalPngExporter$export$2$frameCount$4.Z$0 = z;
        return normalPngExporter$export$2$frameCount$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.exportRun.b()) {
            return Boxing.boxBoolean(false);
        }
        if (!z) {
            va7 va7Var = this.$timing;
            qc3 qc3Var = this.$localPipeline;
            long jNanoTime = System.nanoTime();
            try {
                if (!qc3.x(qc3Var, 0L, 1, null)) {
                    return Boxing.boxBoolean(false);
                }
            } finally {
                va7Var.a("await", System.nanoTime() - jNanoTime);
            }
        }
        Bitmap bitmapN0 = this.$localPipeline.N0();
        if (!this.this$0.exportRun.b()) {
            throw null;
        }
        bitmapN0.recycle();
        return Boxing.boxBoolean(false);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(num.intValue(), l.longValue(), bool.booleanValue(), continuation);
    }
}
