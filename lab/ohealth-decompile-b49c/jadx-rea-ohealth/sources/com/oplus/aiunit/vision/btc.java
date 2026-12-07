package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RespMsgResult;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.heytap.health.watchface.provider.nfc.CheckRspResult;
import com.heytap.health.watchface.provider.nfc.ShareDataRsp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/btc;", "", "<init>", "()V", "", "respId", "Lcom/heytap/health/watchface/provider/nfc/CheckRspResult;", "checkRspResult", "", "b", "(ILcom/heytap/health/watchface/provider/nfc/CheckRspResult;)V", "Lcom/heytap/health/watchface/provider/nfc/ShareDataRsp;", "sendDataRsp", "d", "(ILcom/heytap/health/watchface/provider/nfc/ShareDataRsp;)V", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "", "data", "c", "(IIILjava/lang/String;)V", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class btc {

    @NotNull
    public static final btc a = new btc();

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/btc$a", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "", "msgId", "", "isSuccess", "", "b", "(IZ)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements RpcMsgAPI.a {
        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult respMsgResult) {
            super.a(respMsgResult);
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int msgId, boolean isSuccess) {
            hnp.g("RpcMsgSendClient", "onSendResult msgId:" + msgId + " isSuccess " + isSuccess);
        }
    }

    public final boolean a(Context context) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.oplus.linker", 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            hnp.d("RpcMsgSendClient", "checkMetaData get applicationInfo " + applicationInfo);
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                return bundle.containsKey("is_support_touch_share");
            }
            return false;
        } catch (Exception e) {
            hnp.b("RpcMsgSendClient", "checkMetaData err=" + e);
            return false;
        }
    }

    public final void b(int respId, @NotNull CheckRspResult checkRspResult) {
        Intrinsics.checkNotNullParameter(checkRspResult, "checkRspResult");
        String strE = GsonUtil.e(checkRspResult);
        Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
        c(1, 1, respId, strE);
    }

    public final void c(int sid, int cid, int respId, String data) {
        hnp.g("RpcMsgSendClient", "sendData sid " + sid + " cid " + cid + " data " + data);
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        int i = a(contextA) ? 3 : 2;
        RpcMsgAPI rpcMsgAPI = RpcMsgAPI.a;
        RpcMsg.Companion companion = RpcMsg.INSTANCE;
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        RpcMsgAPI.z(rpcMsgAPI, i, companion.d(sid, cid, respId, bytes), new a(), 0, 8, null);
    }

    public final void d(int respId, @NotNull ShareDataRsp sendDataRsp) {
        Intrinsics.checkNotNullParameter(sendDataRsp, "sendDataRsp");
        String strE = GsonUtil.e(sendDataRsp);
        Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
        c(1, 2, respId, strE);
    }
}
