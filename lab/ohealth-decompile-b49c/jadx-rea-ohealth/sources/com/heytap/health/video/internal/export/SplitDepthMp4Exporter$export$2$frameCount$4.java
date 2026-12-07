package com.heytap.health.video.internal.export;

import android.opengl.EGLSurface;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.MainContentExportTrack;
import com.oplus.aiunit.vision.ExportSession;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.mzd;
import com.oplus.aiunit.vision.o97;
import com.oplus.aiunit.vision.p97;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.sre;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "frameIndex", "", "exportPtsUs", "", "skipAwait"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthMp4Exporter$export$2$frameCount$4", f = "SplitDepthMp4Exporter.kt", i = {0, 0, 0}, l = {286}, m = "invokeSuspend", n = {"frameIndex", "exportPtsUs", "skipAwait"}, s = {"I$0", "J$0", "Z$0"})
/* loaded from: classes10.dex */
public final class SplitDepthMp4Exporter$export$2$frameCount$4 extends SuspendLambda implements Function4<Integer, Long, Boolean, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Ref.ObjectRef<EGLSurface> $bgEglSurface;
    final /* synthetic */ boolean $depthEffectEnabled;
    final /* synthetic */ iyl $localBgEncoder;
    final /* synthetic */ qc3 $localPipeline;
    final /* synthetic */ iyl $localPortraitEncoder;
    final /* synthetic */ MainContentExportTrack $mainContentExportTrack;
    final /* synthetic */ boolean $outlineEffectEnabled;
    final /* synthetic */ Ref.ObjectRef<EGLSurface> $portraitEglSurface;
    final /* synthetic */ sre $portraitTopOverlayCompositor;
    final /* synthetic */ List<SegmentRequest> $segments;
    final /* synthetic */ ExportSession $session;
    final /* synthetic */ boolean $slotMaskExportEnabled;
    final /* synthetic */ boolean $staticBgPortraitVideoHybrid;
    final /* synthetic */ Ref.ObjectRef<mzd> $textureSession;
    final /* synthetic */ boolean $useSegments;
    /* synthetic */ int I$0;
    /* synthetic */ long J$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportFrameTrack.values().length];
            try {
                iArr[ExportFrameTrack.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportFrameTrack.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDepthMp4Exporter$export$2$frameCount$4(qc3 qc3Var, boolean z, Ref.ObjectRef<mzd> objectRef, boolean z2, boolean z3, List<SegmentRequest> list, Ref.ObjectRef<EGLSurface> objectRef2, Ref.ObjectRef<EGLSurface> objectRef3, boolean z4, sre sreVar, ExportSession exportSession, boolean z5, MainContentExportTrack mainContentExportTrack, iyl iylVar, iyl iylVar2, Continuation<? super SplitDepthMp4Exporter$export$2$frameCount$4> continuation) {
        super(4, continuation);
        this.$localPipeline = qc3Var;
        this.$useSegments = z;
        this.$textureSession = objectRef;
        this.$depthEffectEnabled = z2;
        this.$slotMaskExportEnabled = z3;
        this.$segments = list;
        this.$bgEglSurface = objectRef2;
        this.$portraitEglSurface = objectRef3;
        this.$outlineEffectEnabled = z4;
        this.$portraitTopOverlayCompositor = sreVar;
        this.$session = exportSession;
        this.$staticBgPortraitVideoHybrid = z5;
        this.$mainContentExportTrack = mainContentExportTrack;
        this.$localBgEncoder = iylVar;
        this.$localPortraitEncoder = iylVar2;
    }

    public final Object invoke(int i, long j, boolean z, Continuation<? super Boolean> continuation) {
        SplitDepthMp4Exporter$export$2$frameCount$4 splitDepthMp4Exporter$export$2$frameCount$4 = new SplitDepthMp4Exporter$export$2$frameCount$4(this.$localPipeline, this.$useSegments, this.$textureSession, this.$depthEffectEnabled, this.$slotMaskExportEnabled, this.$segments, this.$bgEglSurface, this.$portraitEglSurface, this.$outlineEffectEnabled, this.$portraitTopOverlayCompositor, this.$session, this.$staticBgPortraitVideoHybrid, this.$mainContentExportTrack, this.$localBgEncoder, this.$localPortraitEncoder, continuation);
        splitDepthMp4Exporter$export$2$frameCount$4.I$0 = i;
        splitDepthMp4Exporter$export$2$frameCount$4.J$0 = j;
        splitDepthMp4Exporter$export$2$frameCount$4.Z$0 = z;
        return splitDepthMp4Exporter$export$2$frameCount$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0168  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException {
        PortraitOverlayFrames portraitOverlayFrames;
        boolean z;
        boolean z2;
        SplitDepthMp4Exporter$export$2$frameCount$4 splitDepthMp4Exporter$export$2$frameCount$4;
        Object objB;
        EGLSurface eGLSurface;
        iyl iylVar;
        iyl iylVar2;
        iyl iylVar3;
        iyl iylVar4;
        PortraitOverlayFrames portraitOverlayFrames2;
        int i = this.I$0;
        long j = this.J$0;
        boolean z3 = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            portraitOverlayFrames = null;
            if (!this.$localPipeline.getUseStaticLayerExport() && !z3 && !qc3.x(this.$localPipeline, 0L, 1, null)) {
                return Boxing.boxBoolean(false);
            }
            if (this.$useSegments) {
                mzd mzdVar = this.$textureSession.element;
                if (mzdVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                mzd mzdVar2 = mzdVar;
                mzdVar2.y(j / 1000);
                boolean z4 = this.$depthEffectEnabled && this.$slotMaskExportEnabled;
                for (SegmentRequest segmentRequest : this.$segments) {
                    int i3 = a.$EnumSwitchMapping$0[segmentRequest.getTrack().ordinal()];
                    if (i3 == 1) {
                        eGLSurface = this.$bgEglSurface.element;
                    } else {
                        if (i3 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        eGLSurface = this.$portraitEglSurface.element;
                    }
                    EGLSurface eGLSurface2 = eGLSurface;
                    if (eGLSurface2 != null) {
                        mzd mzdVar3 = mzdVar2;
                        long j2 = j;
                        this.$localPipeline.K0(eGLSurface2, j2, segmentRequest.getTrack(), segmentRequest.getBase(), segmentRequest.d(), mzdVar3, z4, this.$outlineEffectEnabled && (segmentRequest.getBase() == DepthSegment.PORTRAIT_SUBJECT || !this.$depthEffectEnabled));
                        j = j2;
                        mzdVar2 = mzdVar3;
                    }
                }
                z = false;
                z2 = true;
                splitDepthMp4Exporter$export$2$frameCount$4 = this;
                iylVar = splitDepthMp4Exporter$export$2$frameCount$4.$localBgEncoder;
                if (iylVar != null) {
                    iylVar.b(splitDepthMp4Exporter$export$2$frameCount$4.$session.s(i));
                }
                iylVar2 = splitDepthMp4Exporter$export$2$frameCount$4.$localPortraitEncoder;
                if (iylVar2 != null) {
                    iylVar2.b(splitDepthMp4Exporter$export$2$frameCount$4.$session.s(i));
                }
                iylVar3 = splitDepthMp4Exporter$export$2$frameCount$4.$localBgEncoder;
                if (iylVar3 != null) {
                    iylVar3.a(z);
                }
                iylVar4 = splitDepthMp4Exporter$export$2$frameCount$4.$localPortraitEncoder;
                if (iylVar4 != null) {
                    iylVar4.a(z);
                }
                splitDepthMp4Exporter$export$2$frameCount$4.$localPipeline.T();
                return Boxing.boxBoolean(z2);
            }
            sre sreVar = this.$portraitTopOverlayCompositor;
            if (sreVar == null) {
                z = false;
                z2 = true;
                splitDepthMp4Exporter$export$2$frameCount$4 = this;
                portraitOverlayFrames2 = portraitOverlayFrames;
                o97.a.b(splitDepthMp4Exporter$export$2$frameCount$4.$localPipeline, p97.f(splitDepthMp4Exporter$export$2$frameCount$4.$depthEffectEnabled, splitDepthMp4Exporter$export$2$frameCount$4.$slotMaskExportEnabled, splitDepthMp4Exporter$export$2$frameCount$4.$staticBgPortraitVideoHybrid, false, 8, null), splitDepthMp4Exporter$export$2$frameCount$4.$bgEglSurface.element, splitDepthMp4Exporter$export$2$frameCount$4.$portraitEglSurface.element, j, portraitOverlayFrames2, splitDepthMp4Exporter$export$2$frameCount$4.$outlineEffectEnabled, splitDepthMp4Exporter$export$2$frameCount$4.$mainContentExportTrack);
                if (portraitOverlayFrames2 != null) {
                    portraitOverlayFrames2.d();
                }
                iylVar = splitDepthMp4Exporter$export$2$frameCount$4.$localBgEncoder;
                if (iylVar != null) {
                }
                iylVar2 = splitDepthMp4Exporter$export$2$frameCount$4.$localPortraitEncoder;
                if (iylVar2 != null) {
                }
                iylVar3 = splitDepthMp4Exporter$export$2$frameCount$4.$localBgEncoder;
                if (iylVar3 != null) {
                }
                iylVar4 = splitDepthMp4Exporter$export$2$frameCount$4.$localPortraitEncoder;
                if (iylVar4 != null) {
                }
                splitDepthMp4Exporter$export$2$frameCount$4.$localPipeline.T();
                return Boxing.boxBoolean(z2);
            }
            int outWidth = this.$session.getOutWidth();
            int outHeight = this.$session.getOutHeight();
            boolean z5 = this.$depthEffectEnabled;
            this.I$0 = i;
            this.J$0 = j;
            this.Z$0 = z3;
            this.label = 1;
            z = false;
            z2 = true;
            objB = ExportPortraitOverlayFramesKt.b(sreVar, outWidth, outHeight, j, z5, false, this, 16, null);
            splitDepthMp4Exporter$export$2$frameCount$4 = this;
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
            z = false;
            z2 = true;
            splitDepthMp4Exporter$export$2$frameCount$4 = this;
        }
        portraitOverlayFrames = (PortraitOverlayFrames) objB;
        portraitOverlayFrames2 = portraitOverlayFrames;
        o97.a.b(splitDepthMp4Exporter$export$2$frameCount$4.$localPipeline, p97.f(splitDepthMp4Exporter$export$2$frameCount$4.$depthEffectEnabled, splitDepthMp4Exporter$export$2$frameCount$4.$slotMaskExportEnabled, splitDepthMp4Exporter$export$2$frameCount$4.$staticBgPortraitVideoHybrid, false, 8, null), splitDepthMp4Exporter$export$2$frameCount$4.$bgEglSurface.element, splitDepthMp4Exporter$export$2$frameCount$4.$portraitEglSurface.element, j, portraitOverlayFrames2, splitDepthMp4Exporter$export$2$frameCount$4.$outlineEffectEnabled, splitDepthMp4Exporter$export$2$frameCount$4.$mainContentExportTrack);
        if (portraitOverlayFrames2 != null) {
        }
        iylVar = splitDepthMp4Exporter$export$2$frameCount$4.$localBgEncoder;
        if (iylVar != null) {
        }
        iylVar2 = splitDepthMp4Exporter$export$2$frameCount$4.$localPortraitEncoder;
        if (iylVar2 != null) {
        }
        iylVar3 = splitDepthMp4Exporter$export$2$frameCount$4.$localBgEncoder;
        if (iylVar3 != null) {
        }
        iylVar4 = splitDepthMp4Exporter$export$2$frameCount$4.$localPortraitEncoder;
        if (iylVar4 != null) {
        }
        splitDepthMp4Exporter$export$2$frameCount$4.$localPipeline.T();
        return Boxing.boxBoolean(z2);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(num.intValue(), l.longValue(), bool.booleanValue(), continuation);
    }
}
