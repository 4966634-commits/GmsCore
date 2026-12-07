package com.heytap.health.cervical_vertebra.viewmodel;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.cervical_vertebra.bean.CervicalVertebraSettings;
import com.heytap.health.cervical_vertebra.bean.SettingsRequest;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RespMsgResult;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.ljc;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.oya;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010!\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel;", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "<init>", "()V", "", "isQueryCache", "", "N", "(Z)V", "Lcom/heytap/health/cervical_vertebra/bean/SettingsRequest;", "setting", UserInfo.SEX_OTHER, "(Lcom/heytap/health/cervical_vertebra/bean/SettingsRequest;)V", "", "uid", "B", "(Ljava/lang/String;)V", "onCleared", "Lcom/heytap/health/cervical_vertebra/bean/CervicalVertebraSettings;", "q", "Lcom/heytap/health/cervical_vertebra/bean/CervicalVertebraSettings;", "L", "()Lcom/heytap/health/cervical_vertebra/bean/CervicalVertebraSettings;", "P", "(Lcom/heytap/health/cervical_vertebra/bean/CervicalVertebraSettings;)V", "mCurCervicalVertebraSettings", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "r", "Landroidx/lifecycle/MutableLiveData;", "M", "()Landroidx/lifecycle/MutableLiveData;", "mSettingsLiveData", "", CmcdData.STREAMING_FORMAT_SS, "J", "mLastChangeSettingTime", "Lcom/oplus/aiunit/vision/oya;", "t", "Lcom/oplus/aiunit/vision/oya;", "mSettingChangeListener", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCervicalVertebraViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalVertebraViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
/* loaded from: classes8.dex */
public final class CervicalVertebraViewModel extends HandsetStateViewModel {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public CervicalVertebraSettings mCurCervicalVertebraSettings;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, CervicalVertebraSettings>> mSettingsLiveData = new MutableLiveData<>();

    /* renamed from: s, reason: from kotlin metadata */
    public long mLastChangeSettingTime;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final oya mSettingChangeListener;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel$a", "Lcom/oplus/aiunit/vision/oya;", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "onMsgReceived", "(ILcom/heytap/health/rpc/RpcMsg;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements oya {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.oya
        public void onMsgReceived(int appId, RpcMsg msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.getCid() == 2 || msg.getCid() == 1) {
                byte[] data = msg.getData();
                CervicalVertebraSettings cervicalVertebraSettings = data != null ? (CervicalVertebraSettings) nk8.a(new String(data, Charsets.UTF_8), CervicalVertebraSettings.class) : null;
                l33.Companion companion = l33.INSTANCE;
                companion.b("onRespMsgResult: " + msg);
                companion.b("onRespMsgResult response: " + cervicalVertebraSettings);
                if (cervicalVertebraSettings == null) {
                    CervicalVertebraViewModel.this.M().postValue(new Pair<>(8, CervicalVertebraViewModel.this.getMCurCervicalVertebraSettings()));
                    return;
                }
                if (cervicalVertebraSettings.getResultCode() == 1) {
                    CervicalVertebraViewModel.this.P(cervicalVertebraSettings);
                    hnh.m("cervical_vertebrae").B("key_settings", nk8.g(CervicalVertebraViewModel.this.getMCurCervicalVertebraSettings()));
                }
                CervicalVertebraViewModel.this.M().postValue(new Pair<>(Integer.valueOf(cervicalVertebraSettings.getResultCode()), CervicalVertebraViewModel.this.getMCurCervicalVertebraSettings()));
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel$b", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "", "msgId", "", "isSuccess", "", "b", "(IZ)V", "Lcom/heytap/health/rpc/host/b;", "result", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements RpcMsgAPI.a {
        public b() {
        }

        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            super.a(result);
            if (result.d() || result.b()) {
                CervicalVertebraViewModel.this.M().postValue(new Pair<>(8, CervicalVertebraViewModel.this.getMCurCervicalVertebraSettings()));
            }
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int msgId, boolean isSuccess) {
            super.b(msgId, isSuccess);
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel$c", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "", "msgId", "", "isSuccess", "", "b", "(IZ)V", "Lcom/heytap/health/rpc/host/b;", "result", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "", "J", "requestTime", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements RpcMsgAPI.a {

        /* renamed from: a, reason: from kotlin metadata */
        public long requestTime = SystemClock.elapsedRealtime();
        public final /* synthetic */ RpcMsg b;
        public final /* synthetic */ CervicalVertebraViewModel c;

        public c(RpcMsg rpcMsg, CervicalVertebraViewModel cervicalVertebraViewModel) {
            this.b = rpcMsg;
            this.c = cervicalVertebraViewModel;
        }

        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            super.a(result);
            l33.INSTANCE.b("requestId:" + this.b.getMsgId() + ", onRespMsgResult: " + result + Consistents.SPLIT_DOS + this.requestTime);
            if (!result.d() && !result.b()) {
                if (!result.c() || result.getRspMsg() == null) {
                    return;
                }
                this.c.mLastChangeSettingTime = this.requestTime;
                return;
            }
            if (result.getRspMsg() != null) {
                CervicalVertebraViewModel cervicalVertebraViewModel = this.c;
                if (cervicalVertebraViewModel.mLastChangeSettingTime <= this.requestTime) {
                    cervicalVertebraViewModel.M().postValue(new Pair<>(8, cervicalVertebraViewModel.getMCurCervicalVertebraSettings()));
                }
            }
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int msgId, boolean isSuccess) {
            super.b(msgId, isSuccess);
        }
    }

    public CervicalVertebraViewModel() {
        CervicalVertebraSettings cervicalVertebraSettings;
        String strU = hnh.m("cervical_vertebrae").u("key_settings", "");
        if (TextUtils.isEmpty(strU)) {
            cervicalVertebraSettings = new CervicalVertebraSettings(1, false, false, false);
        } else {
            cervicalVertebraSettings = (CervicalVertebraSettings) nk8.a(strU, CervicalVertebraSettings.class);
            Intrinsics.checkNotNull(cervicalVertebraSettings);
        }
        this.mCurCervicalVertebraSettings = cervicalVertebraSettings;
        l33.INSTANCE.b("init settings: " + nk8.g(cervicalVertebraSettings));
        a aVar = new a();
        this.mSettingChangeListener = aVar;
        RpcMsgAPI.a.l(aVar, ljc.INSTANCE.a(1, 1));
    }

    @Override // com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel
    public void B(@Nullable String uid) {
        N(false);
    }

    @NotNull
    /* renamed from: L, reason: from getter */
    public final CervicalVertebraSettings getMCurCervicalVertebraSettings() {
        return this.mCurCervicalVertebraSettings;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, CervicalVertebraSettings>> M() {
        return this.mSettingsLiveData;
    }

    public final void N(boolean isQueryCache) {
        if (isQueryCache) {
            this.mSettingsLiveData.postValue(new Pair<>(1, this.mCurCervicalVertebraSettings));
        }
        RpcMsgAPI.a.y(1, RpcMsg.Companion.c(RpcMsg.INSTANCE, 1, 2, null, 4, null), new b(), 10000);
    }

    public final void O(@NotNull SettingsRequest setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        l33.INSTANCE.b("SettingRequest: " + nk8.g(setting));
        RpcMsg.Companion companion = RpcMsg.INSTANCE;
        String strG = nk8.g(setting);
        Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
        byte[] bytes = strG.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        RpcMsg rpcMsgB = companion.b(1, 1, bytes);
        RpcMsgAPI.a.y(1, rpcMsgB, new c(rpcMsgB, this), 10000);
    }

    public final void P(@NotNull CervicalVertebraSettings cervicalVertebraSettings) {
        Intrinsics.checkNotNullParameter(cervicalVertebraSettings, "<set-?>");
        this.mCurCervicalVertebraSettings = cervicalVertebraSettings;
    }

    @Override // com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel, com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        RpcMsgAPI.a.w(this.mSettingChangeListener);
        super.onCleared();
    }
}
