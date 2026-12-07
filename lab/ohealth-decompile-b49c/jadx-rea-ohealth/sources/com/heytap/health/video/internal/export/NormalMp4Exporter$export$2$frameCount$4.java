package com.heytap.health.video.internal.export;

import android.opengl.EGLSurface;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.va7;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "frameIndex", "", "exportPtsUs", "", "skipAwait"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.NormalMp4Exporter$export$2$frameCount$4", f = "NormalMp4Exporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNormalMp4Exporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalMp4Exporter.kt\ncom/heytap/health/video/internal/export/NormalMp4Exporter$export$2$frameCount$4\n+ 2 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n*L\n1#1,204:1\n20#2,6:205\n20#2,6:211\n*S KotlinDebug\n*F\n+ 1 NormalMp4Exporter.kt\ncom/heytap/health/video/internal/export/NormalMp4Exporter$export$2$frameCount$4\n*L\n160#1:205,6\n170#1:211,6\n*E\n"})
/* loaded from: classes10.dex */
public final class NormalMp4Exporter$export$2$frameCount$4 extends SuspendLambda implements Function4<Integer, Long, Boolean, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Ref.ObjectRef<EGLSurface> $eglSurface;
    final /* synthetic */ iyl $localEncoder;
    final /* synthetic */ qc3 $localPipeline;
    final /* synthetic */ ExportSession $session;
    final /* synthetic */ va7 $timing;
    /* synthetic */ int I$0;
    /* synthetic */ long J$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalMp4Exporter$export$2$frameCount$4(va7 va7Var, iyl iylVar, ExportSession exportSession, qc3 qc3Var, Ref.ObjectRef<EGLSurface> objectRef, Continuation<? super NormalMp4Exporter$export$2$frameCount$4> continuation) {
        super(4, continuation);
        this.$timing = va7Var;
        this.$localEncoder = iylVar;
        this.$session = exportSession;
        this.$localPipeline = qc3Var;
        this.$eglSurface = objectRef;
    }

    public final Object invoke(int i, long j, boolean z, Continuation<? super Boolean> continuation) {
        NormalMp4Exporter$export$2$frameCount$4 normalMp4Exporter$export$2$frameCount$4 = new NormalMp4Exporter$export$2$frameCount$4(this.$timing, this.$localEncoder, this.$session, this.$localPipeline, this.$eglSurface, continuation);
        normalMp4Exporter$export$2$frameCount$4.I$0 = i;
        normalMp4Exporter$export$2$frameCount$4.J$0 = j;
        normalMp4Exporter$export$2$frameCount$4.Z$0 = z;
        return normalMp4Exporter$export$2$frameCount$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        long j = this.J$0;
        boolean z = this.Z$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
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
        this.$localEncoder.b(this.$session.s(i));
        this.$localPipeline.d1(this.$eglSurface.element, j);
        va7 va7Var2 = this.$timing;
        iyl iylVar = this.$localEncoder;
        long jNanoTime2 = System.nanoTime();
        try {
            iylVar.a(false);
            Unit unit = Unit.INSTANCE;
            va7Var2.a("encoderDrain", System.nanoTime() - jNanoTime2);
            this.$localPipeline.T();
            this.$timing.d();
            return Boxing.boxBoolean(true);
        } catch (Throwable th) {
            va7Var2.a("encoderDrain", System.nanoTime() - jNanoTime2);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(num.intValue(), l.longValue(), bool.booleanValue(), continuation);
    }
}
