package com.heytap.health.video.internal.editor;

import androidx.media3.exoplayer.offline.DownloadService;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DepthPreviewOrchestrator", f = "DepthPreviewOrchestrator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11}, l = {172, 175, 184, FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE, 189, 208, 212, 215, 217, 221, 224, ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE}, m = "applyStaticPreviewState", n = {"background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "depthNeedsToggle", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "depthNeedsToggle", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "depthNeedsToggle", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "depthNeedsToggle", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "depthNeedsToggle", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled", "background", DownloadService.KEY_FOREGROUND, "cutoutColorHex", "applySlotMasks", "onRestoreWindow", "isCancelled", "backgroundPlate", "dofOnly", "cutoutEnabled", "depthEnabled"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2"})
/* loaded from: classes10.dex */
public final class DepthPreviewOrchestrator$applyStaticPreviewState$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthPreviewOrchestrator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewOrchestrator$applyStaticPreviewState$1(DepthPreviewOrchestrator depthPreviewOrchestrator, Continuation<? super DepthPreviewOrchestrator$applyStaticPreviewState$1> continuation) {
        super(continuation);
        this.this$0 = depthPreviewOrchestrator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h(null, null, false, false, null, false, null, null, null, null, this);
    }
}
