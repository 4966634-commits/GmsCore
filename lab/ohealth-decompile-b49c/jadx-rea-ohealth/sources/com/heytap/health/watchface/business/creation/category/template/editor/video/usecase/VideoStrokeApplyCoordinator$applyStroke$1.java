package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator", f = "VideoStrokeApplyCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE, NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, 168, 211, 211, 220}, m = "applyStroke", n = {"sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", HttpHeaders.CTX, "session", "saveDirPath", "artifacts", "previousParams", "dofEnabled", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", HttpHeaders.CTX, "session", "saveDirPath", "artifacts", "previousParams", "applyGeneration", "dofEnabled", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", HttpHeaders.CTX, "session", "saveDirPath", "artifacts", "previousParams", "applyGeneration", "dofEnabled", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", HttpHeaders.CTX, "session", "saveDirPath", "artifacts", "previousParams", "applyGeneration", "drafted", "dofEnabled", "strokeMaskChanged", "coverStale", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", HttpHeaders.CTX, "session", "saveDirPath", "artifacts", "previousParams", "applyGeneration", "drafted", "dofEnabled", "strokeMaskChanged", "coverStale", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", HttpHeaders.CTX, "session", "saveDirPath", "artifacts", "previousParams", "applyGeneration", "drafted", "dofEnabled", "strokeMaskChanged", "coverStale", "sessionContext", "item", Constants.EXTRA_PARAMS, "fileStore", HttpHeaders.CTX, "session", "saveDirPath", "artifacts", "previousParams", "applyGeneration", "drafted", "updated", "strokeTemplateParams", "dofEnabled", "strokeMaskChanged", "coverStale"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "Z$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStroke$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoStrokeApplyCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStroke$1(VideoStrokeApplyCoordinator videoStrokeApplyCoordinator, Continuation<? super VideoStrokeApplyCoordinator$applyStroke$1> continuation) {
        super(continuation);
        this.this$0 = videoStrokeApplyCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, null, null, null, this);
    }
}
