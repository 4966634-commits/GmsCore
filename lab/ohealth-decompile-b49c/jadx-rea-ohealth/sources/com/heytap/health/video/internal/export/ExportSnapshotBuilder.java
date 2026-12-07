package com.heytap.health.video.internal.export;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.DepthCompositionMode;
import com.oplus.aiunit.vision.DepthSlotMasks;
import com.oplus.aiunit.vision.ExportEditorSnapshot;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.eb7;
import com.oplus.aiunit.vision.sre;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.xgo;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ,\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!RT\u0010&\u001aB\u0012\f\u0012\n #*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n #*\u0004\u0018\u00010\r0\r #* \u0012\f\u0012\n #*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n #*\u0004\u0018\u00010\r0\r\u0018\u00010$0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/health/video/internal/export/ExportSnapshotBuilder;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/xgo;", "editor", "", "timeoutMs", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xgo;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forceStaticSingleFrame", "readyTimeoutMs", "Lcom/oplus/aiunit/vision/w97;", "c", "(Lcom/oplus/aiunit/vision/xgo;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/eb7$a$b;", "request", "e", "(Lcom/oplus/aiunit/vision/eb7$a$b;)Lcom/oplus/aiunit/vision/w97;", "b", "(Lcom/oplus/aiunit/vision/xgo;Z)Lcom/oplus/aiunit/vision/w97;", "current", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/xgo;Lcom/oplus/aiunit/vision/w97;)Lcom/oplus/aiunit/vision/w97;", "Lcom/oplus/aiunit/vision/i9n;", "state", "g", "(Lcom/oplus/aiunit/vision/i9n;)Z", "", "threshold", "softness", "f", "(FF)Z", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Map;", "lastSnapshotByEditor", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "readyTimeoutMergedCount", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ExportSnapshotBuilder {

    @NotNull
    public static final ExportSnapshotBuilder a = new ExportSnapshotBuilder();

    /* renamed from: b, reason: from kotlin metadata */
    public static final Map<xgo, ExportEditorSnapshot> lastSnapshotByEditor = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger readyTimeoutMergedCount = new AtomicInteger(0);

    public static /* synthetic */ Object d(ExportSnapshotBuilder exportSnapshotBuilder, xgo xgoVar, boolean z, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            j = 2500;
        }
        return exportSnapshotBuilder.c(xgoVar, z2, j, continuation);
    }

    @Nullable
    public final Object a(@NotNull xgo xgoVar, long j, @NotNull Continuation<? super Boolean> continuation) {
        if (xgoVar == null) {
            xgoVar = null;
        }
        return xgoVar == null ? Boxing.boxBoolean(true) : xgoVar.Y(j, continuation);
    }

    @NotNull
    public final ExportEditorSnapshot b(@NotNull xgo editor, boolean forceStaticSingleFrame) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(editor.o0(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(editor.q0(), 1);
        DepthSlotMasks depthSlotMasksI0 = editor.I0();
        Pair<Float, Float> pairL0 = editor.l0();
        float fFloatValue = pairL0.component1().floatValue();
        float fFloatValue2 = pairL0.component2().floatValue();
        boolean z = forceStaticSingleFrame || editor.C();
        boolean zN = editor.N();
        boolean zU = editor.u();
        boolean z2 = editor.f() == DepthCompositionMode.STATIC_BG_FG_IMAGES;
        return new ExportEditorSnapshot(editor.m(), new ExportPresentationShape(editor.U(), iCoerceAtLeast, iCoerceAtLeast2), editor.B0(), editor.x0(), editor.M(), editor.D0(), depthSlotMasksI0 != null ? depthSlotMasksI0.getForegroundMask() : null, depthSlotMasksI0 != null ? depthSlotMasksI0.getBackgroundMask() : null, editor.x() || editor.C0(), editor.C0(), editor.G0(), editor.x(), zN, zU, editor.J0(), zN && !z2, zN && editor.h() && !z2, !z2 && editor.h(), fFloatValue, fFloatValue2, editor.isPlaying(), !z, editor.L());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(@NotNull xgo xgoVar, boolean z, long j, @NotNull Continuation<? super ExportEditorSnapshot> continuation) throws Throwable {
        ExportSnapshotBuilder$fromEditor$1 exportSnapshotBuilder$fromEditor$1;
        ExportEditorSnapshot exportEditorSnapshotM4889constructorimpl;
        if (continuation instanceof ExportSnapshotBuilder$fromEditor$1) {
            exportSnapshotBuilder$fromEditor$1 = (ExportSnapshotBuilder$fromEditor$1) continuation;
            int i = exportSnapshotBuilder$fromEditor$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exportSnapshotBuilder$fromEditor$1.label = i - Integer.MIN_VALUE;
            } else {
                exportSnapshotBuilder$fromEditor$1 = new ExportSnapshotBuilder$fromEditor$1(this, continuation);
            }
        }
        Object objA = exportSnapshotBuilder$fromEditor$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exportSnapshotBuilder$fromEditor$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            exportSnapshotBuilder$fromEditor$1.L$0 = xgoVar;
            exportSnapshotBuilder$fromEditor$1.Z$0 = z;
            exportSnapshotBuilder$fromEditor$1.J$0 = j;
            exportSnapshotBuilder$fromEditor$1.label = 1;
            objA = a(xgoVar, j, exportSnapshotBuilder$fromEditor$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = exportSnapshotBuilder$fromEditor$1.Z$0;
            xgoVar = (xgo) exportSnapshotBuilder$fromEditor$1.L$0;
            ResultKt.throwOnFailure(objA);
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        try {
            Result.Companion companion = Result.INSTANCE;
            exportEditorSnapshotM4889constructorimpl = Result.m4889constructorimpl(b(xgoVar, z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            exportEditorSnapshotM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(exportEditorSnapshotM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null && (exportEditorSnapshotM4889constructorimpl = lastSnapshotByEditor.get(xgoVar)) == null) {
            throw thM4892exceptionOrNullimpl;
        }
        ExportEditorSnapshot exportEditorSnapshotH = (ExportEditorSnapshot) exportEditorSnapshotM4889constructorimpl;
        if (!zBooleanValue) {
            tho.e("ExportSnapshotBuilder", "ready timeout -> mergedWithLast count=" + readyTimeoutMergedCount.incrementAndGet());
            exportEditorSnapshotH = h(xgoVar, exportEditorSnapshotH);
        }
        Map<xgo, ExportEditorSnapshot> lastSnapshotByEditor2 = lastSnapshotByEditor;
        Intrinsics.checkNotNullExpressionValue(lastSnapshotByEditor2, "lastSnapshotByEditor");
        lastSnapshotByEditor2.put(xgoVar, exportEditorSnapshotH);
        return exportEditorSnapshotH;
    }

    @NotNull
    public final ExportEditorSnapshot e(@NotNull eb7.a.b<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        boolean z = request.getDepthStaticLayerExportSource() != null;
        boolean zD = request.getDepthEffectEnabled();
        boolean z2 = request.getIsFusedStage() && !z;
        return new ExportEditorSnapshot(request.getTextureWindowState(), new ExportPresentationShape(request.getPresentationShape(), RangesKt.coerceAtLeast(request.getReferenceLayoutWidthPx(), 1), RangesKt.coerceAtLeast(request.getReferenceLayoutHeightPx(), 1)), request.getPortraitTopOverlayCompositor(), request.getDepthStaticLayerExportSource(), request.getDepthBackgroundExportSource(), request.getStaticBgPortraitVideoHybrid(), request.getSlotForegroundMask(), request.getSlotBackgroundMask(), request.getSlotMaskExportEnabled(), request.getCutoutEnabled(), request.getCutoutColor(), request.getUserMaskEffectEnabled(), zD, request.getOutlineEffectEnabled(), request.getOutlineParams(), zD && !z, zD && z2, z2, request.getMaskThreshold(), request.getMaskSoftness(), request.getWasMainPlaying(), request.getRequiresVideoTimelineForExport(), request.getVideoUri());
    }

    public final boolean f(float threshold, float softness) {
        return Math.abs(threshold - 0.5f) < 1.0E-4f && Math.abs(softness - 0.08f) < 1.0E-4f;
    }

    public final boolean g(TextureWindowState state) {
        return state.getVisibleWidth() >= 0.99f && state.getVisibleHeight() >= 0.99f && Math.abs(state.getPanX()) < 1.0E-4f && Math.abs(state.getPanY()) < 1.0E-4f;
    }

    public final ExportEditorSnapshot h(xgo editor, ExportEditorSnapshot current) {
        ExportEditorSnapshot exportEditorSnapshot = lastSnapshotByEditor.get(editor);
        if (exportEditorSnapshot == null) {
            return current;
        }
        TextureWindowState textureWindowState = g(current.getTextureWindowState()) ? exportEditorSnapshot.getTextureWindowState() : current.getTextureWindowState();
        sre portraitTopOverlayCompositor = current.getPortraitTopOverlayCompositor();
        if (portraitTopOverlayCompositor == null) {
            portraitTopOverlayCompositor = exportEditorSnapshot.getPortraitTopOverlayCompositor();
        }
        return ExportEditorSnapshot.b(current, textureWindowState, null, portraitTopOverlayCompositor, null, null, false, null, null, false, false, null, false, false, false, null, false, false, false, f(current.getMaskThreshold(), current.getMaskSoftness()) ? exportEditorSnapshot.getMaskThreshold() : current.getMaskThreshold(), f(current.getMaskThreshold(), current.getMaskSoftness()) ? exportEditorSnapshot.getMaskSoftness() : current.getMaskSoftness(), false, false, null, 7602170, null);
    }
}
