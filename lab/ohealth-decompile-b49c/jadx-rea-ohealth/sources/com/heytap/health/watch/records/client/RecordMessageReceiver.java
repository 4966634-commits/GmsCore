package com.heytap.health.watch.records.client;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.watch.records.db.a;
import com.heytap.health.watch.records.manager.BackgroundSyncHelper;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordCheckRequest;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordDeleteRequest;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordInfo;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordSwitchAutoSyncResponse;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordWatchSyncRequest;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.a6c;
import com.oplus.aiunit.vision.emg;
import com.oplus.aiunit.vision.jhm;
import com.oplus.aiunit.vision.rfl;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Route(path = "/records/RecordMessageReceiver")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watch/records/client/RecordMessageReceiver;", "Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "<init>", "()V", "", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "msgEvent", "", "e4", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "i4", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordMessageReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordMessageReceiver.kt\ncom/heytap/health/watch/records/client/RecordMessageReceiver\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,132:1\n29#2:133\n*S KotlinDebug\n*F\n+ 1 RecordMessageReceiver.kt\ncom/heytap/health/watch/records/client/RecordMessageReceiver\n*L\n107#1:133\n*E\n"})
/* loaded from: classes2.dex */
public final class RecordMessageReceiver extends DMIMessageHandler {
    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(@NotNull String nodeId, @NotNull MessageEvent msgEvent) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(msgEvent, "msgEvent");
        a4h.a("RecordMessageReceiver", "onMessageReceived nodeId " + nodeId + " messageEvent " + msgEvent);
        try {
            i4(nodeId, msgEvent);
        } catch (Exception e) {
            a4h.e("RecordMessageReceiver", "onMessageReceived exception " + e);
        }
    }

    public final void i4(String nodeId, MessageEvent msgEvent) throws InvalidProtocolBufferException {
        String strH;
        int commandId = msgEvent.getCommandId();
        boolean z = true;
        int i = 0;
        zEquals = false;
        boolean zEquals = false;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        long fileId = 0;
        if (commandId == 3) {
            SoundRecord$RecordDeleteRequest from = SoundRecord$RecordDeleteRequest.parseFrom(msgEvent.getData());
            BackgroundSyncHelper backgroundSyncHelper = BackgroundSyncHelper.a;
            String fileName = from.getFileName();
            Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
            backgroundSyncHelper.f(nodeId, fileName, from.getFileId());
        } else if (commandId == 4) {
            SoundRecord$RecordInfo info = SoundRecord$RecordWatchSyncRequest.parseFrom(msgEvent.getData()).getInfo();
            if (rfl.a.c()) {
                i = 2;
            } else {
                BackgroundSyncHelper backgroundSyncHelper2 = BackgroundSyncHelper.a;
                Intrinsics.checkNotNull(info);
                backgroundSyncHelper2.h(nodeId, info);
            }
            fileId = info.getFileId();
        } else if (commandId != 5) {
            if (commandId != 6) {
                if (commandId == 7) {
                    SoundRecord$RecordCheckRequest from2 = SoundRecord$RecordCheckRequest.parseFrom(msgEvent.getData());
                    a4h.a("RecordMessageReceiver", "onMessageReceived watchRequest fileId " + from2.getFileId() + " fileName " + from2.getFileName() + " ");
                    RecordFileDbBean gjgVarC = a.a.c(nodeId, from2.getFileId());
                    if (gjgVarC != null && (strH = gjgVarC.getUri()) != null) {
                        String strE = emg.a.e(Uri.parse(strH));
                        a4h.a("RecordMessageReceiver", "check file exist local " + gjgVarC.getFileMd5() + " fact " + strE);
                        zEquals = TextUtils.equals(gjgVarC.getFileMd5(), strE);
                    }
                    a6c.a.d(zEquals);
                    return;
                }
            } else if (jhm.a.b()) {
                if (SoundRecord$RecordSwitchAutoSyncResponse.parseFrom(msgEvent.getData()).getSwitch() == 1) {
                    BackgroundSyncHelper.a.i(nodeId);
                } else {
                    BackgroundSyncHelper.a.l(nodeId);
                }
            }
            z = false;
        } else if (jhm.a.b()) {
            BackgroundSyncHelper.a.i(nodeId);
        }
        if (z) {
            a6c.a.k(msgEvent.getCommandId(), i, fileId);
        }
    }
}
