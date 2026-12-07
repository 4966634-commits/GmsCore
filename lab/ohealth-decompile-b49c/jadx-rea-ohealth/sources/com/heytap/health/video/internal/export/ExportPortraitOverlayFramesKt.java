package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.sre;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a@\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/sre;", "", "exportWidth", "exportHeight", "", "presentationTimeUs", "", "depthEffectEnabled", "includeBackgroundTrack", "Lcom/oplus/aiunit/vision/rre;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/sre;IIJZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ExportPortraitOverlayFramesKt {
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@Nullable sre sreVar, int i, int i2, long j, boolean z, boolean z2, @NotNull Continuation<? super PortraitOverlayFrames> continuation) {
        ExportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1 exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1;
        boolean z3;
        long j2;
        Bitmap bitmap;
        boolean z4;
        int i3;
        Object obj;
        Object objB;
        sre sreVar2;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        Object objD;
        Bitmap bitmap2;
        Bitmap bitmap3;
        if (continuation instanceof ExportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1) {
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1 = (ExportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1) continuation;
            int i6 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1.label = i6 - Integer.MIN_VALUE;
            } else {
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1 = new ExportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1(continuation);
            }
        }
        ExportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1 exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1;
        Object obj2 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (sreVar == null) {
                return new PortraitOverlayFrames(null, null, null);
            }
            if (z2) {
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$0 = sreVar;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$0 = i;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$1 = i2;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.J$0 = j;
                z3 = z;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$0 = z3;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$1 = z2;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.label = 1;
                Object objE = sreVar.e(i, i2, j, exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12);
                if (objE != coroutine_suspended) {
                    j2 = j;
                    obj = objE;
                    z4 = z2;
                    i3 = i2;
                }
                return coroutine_suspended;
            }
            z3 = z;
            j2 = j;
            bitmap = null;
            z4 = z2;
            i3 = i2;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$0 = sreVar;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$1 = bitmap;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$0 = i;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$1 = i3;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.J$0 = j2;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$0 = z3;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$1 = z4;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.label = 2;
            int i8 = i3;
            objB = sreVar.b(i, i8, j2, exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12);
            sreVar2 = sreVar;
            if (objB != coroutine_suspended) {
                i4 = i8;
                z5 = z4;
                obj2 = objB;
                i5 = i;
                z6 = z3;
                Bitmap bitmap4 = (Bitmap) obj2;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$0 = SpillingKt.nullOutSpilledVariable(sreVar2);
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$1 = bitmap;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$2 = bitmap4;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$0 = i5;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$1 = i4;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.J$0 = j2;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$0 = z6;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$1 = z5;
                exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.label = 3;
                objD = sreVar2.d(i5, i4, j2, exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12);
                if (objD != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bitmap2 = (Bitmap) exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$2;
                bitmap3 = (Bitmap) exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$1;
                ResultKt.throwOnFailure(obj2);
                return new PortraitOverlayFrames(bitmap3, bitmap2, (Bitmap) obj2);
            }
            z5 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$1;
            z6 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$0;
            j2 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.J$0;
            i4 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$1;
            int i9 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$0;
            Bitmap bitmap5 = (Bitmap) exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$1;
            sreVar2 = (sre) exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$0;
            ResultKt.throwOnFailure(obj2);
            i5 = i9;
            bitmap = bitmap5;
            Bitmap bitmap42 = (Bitmap) obj2;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$0 = SpillingKt.nullOutSpilledVariable(sreVar2);
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$1 = bitmap;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$2 = bitmap42;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$0 = i5;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$1 = i4;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.J$0 = j2;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$0 = z6;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$1 = z5;
            exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.label = 3;
            objD = sreVar2.d(i5, i4, j2, exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12);
            if (objD != coroutine_suspended) {
                obj2 = objD;
                bitmap2 = bitmap42;
                bitmap3 = bitmap;
                return new PortraitOverlayFrames(bitmap3, bitmap2, (Bitmap) obj2);
            }
            return coroutine_suspended;
        }
        boolean z7 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$1;
        boolean z8 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$0;
        j2 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.J$0;
        i3 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$1;
        int i10 = exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$0;
        sre sreVar3 = (sre) exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$0;
        ResultKt.throwOnFailure(obj2);
        z3 = z8;
        i = i10;
        obj = obj2;
        z4 = z7;
        sreVar = sreVar3;
        bitmap = (Bitmap) obj;
        exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$0 = sreVar;
        exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.L$1 = bitmap;
        exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$0 = i;
        exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.I$1 = i3;
        exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.J$0 = j2;
        exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$0 = z3;
        exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.Z$1 = z4;
        exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12.label = 2;
        int i82 = i3;
        objB = sreVar.b(i, i82, j2, exportPortraitOverlayFramesKt$capturePortraitOverlayLayers$12);
        sreVar2 = sreVar;
        if (objB != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    public static /* synthetic */ Object b(sre sreVar, int i, int i2, long j, boolean z, boolean z2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = true;
        }
        return a(sreVar, i, i2, j, z, z2, continuation);
    }
}
