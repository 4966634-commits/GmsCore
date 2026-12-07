package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.watchface.provider.nfc.BaseNfcShareAction;
import com.heytap.health.watchface.provider.nfc.CheckNfcReq;
import com.heytap.health.watchface.provider.nfc.ShareDataReq;
import com.oplus.aiunit.vision.dtc;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/atc;", "", "<init>", "()V", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "d", "(Lcom/heytap/health/rpc/RpcMsg;)V", "", "c", "()Z", "", "data", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/RpcMsg;Ljava/lang/String;)V", "b", "Lcom/heytap/health/watchface/provider/nfc/BaseNfcShareAction;", "Lcom/heytap/health/watchface/provider/nfc/BaseNfcShareAction;", "currentSessionAction", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNfcTouchMsgReceiveHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NfcTouchMsgReceiveHandler.kt\ncom/heytap/health/watchface/provider/nfc/NfcTouchMsgReceiveHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
/* loaded from: classes2.dex */
public final class atc {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile BaseNfcShareAction currentSessionAction;

    @NotNull
    public static final atc a = new atc();
    public static final int c = 8;

    public final void a(RpcMsg msg, String data) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((CheckNfcReq) GsonUtil.a(data, CheckNfcReq.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        CheckNfcReq checkNfcReq = (CheckNfcReq) objM4889constructorimpl;
        dtc.a aVarA = dtc.a.a(checkNfcReq != null ? checkNfcReq.getDeviceId() : null);
        if (aVarA instanceof dtc.a.C0518a) {
            hnp.g("RpgMsgReceiveHandler", "onReceive nhandleCheck NfcTouchSupportGate.Result.Blocked");
            return;
        }
        if (!(aVarA instanceof dtc.a.Supported)) {
            throw new NoWhenBranchMatchedException();
        }
        dtc.a.Supported supported = (dtc.a.Supported) aVarA;
        BaseNfcShareAction baseNfcShareActionB = usc.a.b(supported.getMac(), supported.getModel());
        if (baseNfcShareActionB == null) {
            hnp.g("RpgMsgReceiveHandler", "onReceive getOrCreate null.");
        } else {
            currentSessionAction = baseNfcShareActionB;
            baseNfcShareActionB.D(msg, data);
        }
    }

    public final void b(RpcMsg msg, String data) {
        Object objM4889constructorimpl;
        BaseNfcShareAction baseNfcShareAction = currentSessionAction;
        if (baseNfcShareAction != null) {
            baseNfcShareAction.J(msg, data);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((ShareDataReq) GsonUtil.a(data, ShareDataReq.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        ShareDataReq shareDataReq = (ShareDataReq) objM4889constructorimpl;
        dtc.a aVarB = dtc.a.b(shareDataReq != null ? shareDataReq.getDeviceId() : null);
        if (aVarB instanceof dtc.a.C0518a) {
            return;
        }
        if (!(aVarB instanceof dtc.a.Supported)) {
            throw new NoWhenBranchMatchedException();
        }
        dtc.a.Supported supported = (dtc.a.Supported) aVarB;
        BaseNfcShareAction baseNfcShareActionB = usc.a.b(supported.getMac(), supported.getModel());
        if (baseNfcShareActionB != null) {
            currentSessionAction = baseNfcShareActionB;
            baseNfcShareActionB.J(msg, data);
        }
    }

    public final boolean c() {
        return jln.b();
    }

    public final void d(@NotNull RpcMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getData() == null) {
            return;
        }
        if (!c()) {
            hnp.b("RpgMsgReceiveHandler", "block NFC touch flow: privacy not agreed, cid=" + msg.getCid());
            return;
        }
        byte[] data = msg.getData();
        Intrinsics.checkNotNull(data);
        String str = new String(data, Charsets.UTF_8);
        hnp.d("RpgMsgReceiveHandler", "onReceive data:" + str);
        int cid = msg.getCid();
        if (cid == 1) {
            a(msg, str);
            return;
        }
        if (cid == 2) {
            b(msg, str);
            return;
        }
        hnp.g("RpgMsgReceiveHandler", "onReceive not support cid:" + msg.getCid());
    }
}
