package com.heytap.health.cervical_vertebra.viewmodel;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.cervical_vertebra.bean.HandsetEvent;
import com.heytap.health.cervical_vertebra.datamodel.MediaConfig;
import com.heytap.health.cervical_vertebra.datamodel.MobilityRequestBean;
import com.heytap.health.cervical_vertebra.datamodel.Procedure;
import com.heytap.health.cervical_vertebra.datamodel.ProcedureBean;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RespMsgResult;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kbc;
import com.oplus.aiunit.vision.lio;
import com.oplus.aiunit.vision.ljc;
import com.oplus.aiunit.vision.oya;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004*\u0001J\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020&0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002000%8\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u00103R\u001d\u00108\u001a\b\u0012\u0004\u0012\u0002050%8\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u00103R\u0017\u0010<\u001a\u0002058\u0006¢\u0006\f\n\u0004\b\u0014\u00109\u001a\u0004\b:\u0010;R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020>0=8\u0006¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\b@\u0010AR$\u0010I\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010K¨\u0006M"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_SS, "", "Lcom/heytap/databaseengine/model/cervicalspine/DetectType;", "dataList", "B", "(Ljava/util/List;)V", ExifInterface.LONGITUDE_EAST, "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "D", "C", "onCleared", "", "json", "Lcom/heytap/health/rpc/RpcMsg;", "r", "(Ljava/lang/String;)Lcom/heytap/health/rpc/RpcMsg;", "j", "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/lio;", "k", "Lcom/oplus/aiunit/vision/lio;", "videoRepository", "Lcom/oplus/aiunit/vision/kbc;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/kbc;", "evaluateRepository", "Lcom/google/gson/Gson;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/google/gson/Gson;", "gson", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "n", "Landroidx/lifecycle/MutableLiveData;", "_curProcedure", "Landroidx/lifecycle/LiveData;", "o", "Landroidx/lifecycle/LiveData;", "t", "()Landroidx/lifecycle/LiveData;", "curProcedure", "Lcom/heytap/health/rpc/host/b;", TtmlNode.TAG_P, "u", "()Landroidx/lifecycle/MutableLiveData;", "evaluateResulLiveData", "Lcom/heytap/health/cervical_vertebra/bean/HandsetEvent;", "q", "v", "handsetEventLiveData", "Lcom/heytap/health/cervical_vertebra/bean/HandsetEvent;", "w", "()Lcom/heytap/health/cervical_vertebra/bean/HandsetEvent;", "mHandsetEvent", "", "Lcom/heytap/health/cervical_vertebra/datamodel/ProcedureBean;", "Ljava/util/List;", "y", "()Ljava/util/List;", "procedures", "Lcom/heytap/health/cervical_vertebra/datamodel/MediaConfig;", "Lcom/heytap/health/cervical_vertebra/datamodel/MediaConfig;", "x", "()Lcom/heytap/health/cervical_vertebra/datamodel/MediaConfig;", "setMediaConfig", "(Lcom/heytap/health/cervical_vertebra/datamodel/MediaConfig;)V", "mediaConfig", "com/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel$b", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel$b;", "mHandsetStateListener", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MobilityEvaluateViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "MobilityEvaluateViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final lio videoRepository = new lio();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final kbc evaluateRepository = new kbc();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Gson gson = new Gson();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Procedure> _curProcedure;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Procedure> curProcedure;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<RespMsgResult> evaluateResulLiveData;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<HandsetEvent> handsetEventLiveData;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final HandsetEvent mHandsetEvent;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final List<ProcedureBean> procedures;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public MediaConfig mediaConfig;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final b mHandsetStateListener;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Procedure.values().length];
            try {
                iArr[Procedure.PREPARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Procedure.ROTATE_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Procedure.ROTATE_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Procedure.FORWARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Procedure.BACKWARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Procedure.LEFT_FLEXION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Procedure.RIGHT_FLEXION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Procedure.END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel$b", "Lcom/oplus/aiunit/vision/oya;", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "onMsgReceived", "(ILcom/heytap/health/rpc/RpcMsg;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMobilityEvaluateViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilityEvaluateViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel$mHandsetStateListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1#2:198\n*E\n"})
    public static final class b implements oya {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.oya
        public void onMsgReceived(int appId, RpcMsg msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            f2b.c(MobilityEvaluateViewModel.this.TAG, "onMsgReceived: msg=" + msg);
            String str = MobilityEvaluateViewModel.this.TAG;
            byte[] data = msg.getData();
            f2b.c(str, "onMsgReceived: data=" + (data != null ? new String(data, Charsets.UTF_8) : null));
            if (msg.getCid() == 8) {
                byte[] data2 = msg.getData();
                HandsetEvent handsetEvent = data2 != null ? (HandsetEvent) MobilityEvaluateViewModel.this.gson.fromJson(new String(data2, Charsets.UTF_8), HandsetEvent.class) : null;
                if (handsetEvent != null) {
                    if (handsetEvent.getWearStatus() != null) {
                        MobilityEvaluateViewModel.this.getMHandsetEvent().setWearStatus(handsetEvent.getWearStatus());
                    }
                    if (handsetEvent.getConnectStatus() != null) {
                        MobilityEvaluateViewModel.this.getMHandsetEvent().setConnectStatus(handsetEvent.getConnectStatus());
                    }
                    MobilityEvaluateViewModel.this.v().postValue(MobilityEvaluateViewModel.this.getMHandsetEvent());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel$c", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "", "msgId", "", "isSuccess", "", "b", "(IZ)V", "Lcom/heytap/health/rpc/host/b;", "result", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements RpcMsgAPI.a {
        public c() {
        }

        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult result) {
            byte[] data;
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c(MobilityEvaluateViewModel.this.TAG, "send end: For RESP MsgResult msg=" + result);
            RpcMsg rspMsg = result.getRspMsg();
            if (rspMsg != null && (data = rspMsg.getData()) != null) {
                f2b.c(MobilityEvaluateViewModel.this.TAG, "send end: For RESP MsgResult response=" + new String(data, Charsets.UTF_8));
            }
            MobilityEvaluateViewModel.this.u().postValue(result);
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int msgId, boolean isSuccess) {
            f2b.c(MobilityEvaluateViewModel.this.TAG, "send end: For RESP SendResult msgId=" + msgId + " result=" + isSuccess);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel$d", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "", "msgId", "", "isSuccess", "", "b", "(IZ)V", "Lcom/heytap/health/rpc/host/b;", "result", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements RpcMsgAPI.a {
        public d() {
        }

        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult result) {
            byte[] data;
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c(MobilityEvaluateViewModel.this.TAG, "send start: For RESP MsgResult msg=" + result);
            RpcMsg rspMsg = result.getRspMsg();
            if (rspMsg == null || (data = rspMsg.getData()) == null) {
                return;
            }
            f2b.c(MobilityEvaluateViewModel.this.TAG, "send start: For RESP MsgResult response=" + new String(data, Charsets.UTF_8));
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int msgId, boolean isSuccess) {
            f2b.c(MobilityEvaluateViewModel.this.TAG, "send start: For RESP SendResult msgId=" + msgId + " result=" + isSuccess);
        }
    }

    public MobilityEvaluateViewModel() {
        MutableLiveData<Procedure> mutableLiveData = new MutableLiveData<>();
        this._curProcedure = mutableLiveData;
        this.curProcedure = mutableLiveData;
        this.evaluateResulLiveData = new MutableLiveData<>();
        this.handsetEventLiveData = new MutableLiveData<>();
        this.mHandsetEvent = new HandsetEvent("[2,2]", 2);
        this.procedures = new ArrayList();
        b bVar = new b();
        this.mHandsetStateListener = bVar;
        RpcMsgAPI.a.l(bVar, ljc.INSTANCE.a(1, 1));
    }

    public final void A() {
        this._curProcedure.postValue(this.curProcedure.getValue());
    }

    public final void B(@NotNull List<DetectType> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.evaluateRepository.d(dataList, null, null);
    }

    public final void C() {
        Procedure value = this.curProcedure.getValue();
        Intrinsics.checkNotNull(value);
        String json = this.gson.toJson(new MobilityRequestBean(value.getType(), 2));
        f2b.c(this.TAG, "send end command, data=" + json);
        RpcMsgAPI rpcMsgAPI = RpcMsgAPI.a;
        Intrinsics.checkNotNull(json);
        RpcMsgAPI.z(rpcMsgAPI, 1, r(json), new c(), 0, 8, null);
    }

    public final void D() {
        Procedure value = this.curProcedure.getValue();
        Intrinsics.checkNotNull(value);
        String json = this.gson.toJson(new MobilityRequestBean(value.getType(), 1));
        f2b.c(this.TAG, "send start command, data=" + json);
        RpcMsgAPI rpcMsgAPI = RpcMsgAPI.a;
        Intrinsics.checkNotNull(json);
        RpcMsgAPI.z(rpcMsgAPI, 1, r(json), new d(), 0, 8, null);
    }

    public final void E() {
        this._curProcedure.postValue(Procedure.PREPARE);
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        RpcMsgAPI.a.w(this.mHandsetStateListener);
        super.onCleared();
    }

    public final RpcMsg r(String json) {
        RpcMsg.Companion companion = RpcMsg.INSTANCE;
        byte[] bytes = json.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return companion.b(1, 3, bytes);
    }

    public final void s() {
        MediaConfig mediaConfigC = this.videoRepository.c();
        this.mediaConfig = mediaConfigC;
        if (mediaConfigC == null) {
            f2b.g(this.TAG, "get local video configs null");
        } else {
            this.procedures.clear();
            this.procedures.addAll(mediaConfigC.getProcedures());
        }
    }

    @NotNull
    public final LiveData<Procedure> t() {
        return this.curProcedure;
    }

    @NotNull
    public final MutableLiveData<RespMsgResult> u() {
        return this.evaluateResulLiveData;
    }

    @NotNull
    public final MutableLiveData<HandsetEvent> v() {
        return this.handsetEventLiveData;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final HandsetEvent getMHandsetEvent() {
        return this.mHandsetEvent;
    }

    @Nullable
    /* renamed from: x, reason: from getter */
    public final MediaConfig getMediaConfig() {
        return this.mediaConfig;
    }

    @NotNull
    public final List<ProcedureBean> y() {
        return this.procedures;
    }

    public final void z() {
        Procedure value = this.curProcedure.getValue();
        Procedure procedure = Procedure.PREPARE;
        switch (value == null ? -1 : a.$EnumSwitchMapping$0[value.ordinal()]) {
            case 1:
                procedure = Procedure.ROTATE_LEFT;
                break;
            case 2:
                procedure = Procedure.ROTATE_RIGHT;
                break;
            case 3:
                procedure = Procedure.FORWARD;
                break;
            case 4:
                procedure = Procedure.BACKWARD;
                break;
            case 5:
                procedure = Procedure.LEFT_FLEXION;
                break;
            case 6:
                procedure = Procedure.RIGHT_FLEXION;
                break;
            case 7:
                procedure = Procedure.END;
                break;
        }
        this._curProcedure.postValue(procedure);
    }
}
