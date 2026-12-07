package com.heytap.health.cervical_vertebra.viewmodel;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.cervical_vertebra.bean.ActionRequest;
import com.heytap.health.cervical_vertebra.bean.ActionResponse;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RespMsgResult;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.nk8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationDetectViewModel;", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "<init>", "()V", "", "L", "M", "N", "Landroidx/lifecycle/MutableLiveData;", "", "q", "Landroidx/lifecycle/MutableLiveData;", "K", "()Landroidx/lifecycle/MutableLiveData;", "mCalibrationDetectLiveData", "r", "I", "latestMsgId", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CalibrationDetectViewModel extends HandsetStateViewModel {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> mCalibrationDetectLiveData = new MutableLiveData<>();

    /* renamed from: r, reason: from kotlin metadata */
    public int latestMsgId;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/CalibrationDetectViewModel$a", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "", "msgId", "", "isSuccess", "", "b", "(IZ)V", "Lcom/heytap/health/rpc/host/b;", "result", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements RpcMsgAPI.a {
        public a() {
        }

        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult result) {
            byte[] data;
            Intrinsics.checkNotNullParameter(result, "result");
            super.a(result);
            l33.Companion companion = l33.INSTANCE;
            companion.b("onRespMsgResult: " + result);
            RpcMsg rspMsg = result.getRspMsg();
            ActionResponse actionResponse = (rspMsg == null || (data = rspMsg.getData()) == null) ? null : (ActionResponse) nk8.a(new String(data, Charsets.UTF_8), ActionResponse.class);
            companion.b("onRespMsgResult response: " + actionResponse);
            CalibrationDetectViewModel.this.K().postValue(actionResponse != null ? Integer.valueOf(actionResponse.getResultCode()) : null);
            if (result.d()) {
                CalibrationDetectViewModel.this.N();
            }
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int msgId, boolean isSuccess) {
            super.b(msgId, isSuccess);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/CalibrationDetectViewModel$b", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "Lcom/heytap/health/rpc/host/b;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements RpcMsgAPI.a {
        public final /* synthetic */ RpcMsg a;
        public final /* synthetic */ CalibrationDetectViewModel b;

        public b(RpcMsg rpcMsg, CalibrationDetectViewModel calibrationDetectViewModel) {
            this.a = rpcMsg;
            this.b = calibrationDetectViewModel;
        }

        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult result) {
            byte[] data;
            Intrinsics.checkNotNullParameter(result, "result");
            super.a(result);
            l33.Companion companion = l33.INSTANCE;
            companion.b("onRespMsgResult: " + result);
            RpcMsg rspMsg = result.getRspMsg();
            ActionResponse actionResponse = (rspMsg == null || (data = rspMsg.getData()) == null) ? null : (ActionResponse) GsonUtil.a(new String(data, Charsets.UTF_8), ActionResponse.class);
            companion.b("onRespMsgResult response: " + actionResponse);
            if (this.a.getMsgId() == this.b.latestMsgId) {
                this.b.K().postValue(actionResponse != null ? Integer.valueOf(actionResponse.getResultCode()) : null);
            }
            if (result.d()) {
                this.b.N();
            }
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int i, boolean z) {
            super.b(i, z);
        }
    }

    @NotNull
    public final MutableLiveData<Integer> K() {
        return this.mCalibrationDetectLiveData;
    }

    public final void L() {
        RpcMsgAPI rpcMsgAPI = RpcMsgAPI.a;
        RpcMsg.Companion companion = RpcMsg.INSTANCE;
        String strG = nk8.g(new ActionRequest(1));
        Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
        byte[] bytes = strG.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        rpcMsgAPI.y(1, companion.b(1, 7, bytes), new a(), AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
    }

    public final void M() {
        RpcMsg.Companion companion = RpcMsg.INSTANCE;
        String strE = GsonUtil.e(new ActionRequest(1));
        Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
        byte[] bytes = strE.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        RpcMsg rpcMsgB = companion.b(1, 7, bytes);
        this.latestMsgId = rpcMsgB.getMsgId();
        RpcMsgAPI.a.y(1, rpcMsgB, new b(rpcMsgB, this), 10000);
    }

    public final void N() {
        RpcMsgAPI rpcMsgAPI = RpcMsgAPI.a;
        RpcMsg.Companion companion = RpcMsg.INSTANCE;
        String strG = nk8.g(new ActionRequest(2));
        Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
        byte[] bytes = strG.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        rpcMsgAPI.x(1, companion.b(1, 7, bytes));
    }
}
