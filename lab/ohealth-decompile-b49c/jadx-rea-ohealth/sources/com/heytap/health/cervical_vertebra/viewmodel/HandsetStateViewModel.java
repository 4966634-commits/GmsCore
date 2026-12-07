package com.heytap.health.cervical_vertebra.viewmodel;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.cervical_vertebra.bean.ActionResponse;
import com.heytap.health.cervical_vertebra.bean.HandsetChange;
import com.heytap.health.cervical_vertebra.bean.HandsetEvent;
import com.heytap.health.cervical_vertebra.bean.HandsetState;
import com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RespMsgResult;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.oplus.aiunit.vision.al0;
import com.oplus.aiunit.vision.c43;
import com.oplus.aiunit.vision.ej2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.ljc;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0007*\u00018\b\u0016\u0018\u0000 <2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0012J\u001d\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070,8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100R\u0018\u00107\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "C", "onCleared", "", "isCheckWear", CmcdData.STREAMING_FORMAT_SS, "(Z)Z", "", "errCode", ExifInterface.LONGITUDE_EAST, "(I)V", "t", "(I)I", "z", "()Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "uid", "B", "(Ljava/lang/String;)V", "y", "Landroid/app/Activity;", "activity", "type", UserInfo.SEX_FEMALE, "(Landroid/app/Activity;I)V", "Lcom/heytap/health/cervical_vertebra/bean/HandsetState;", "j", "Lcom/heytap/health/cervical_vertebra/bean/HandsetState;", "u", "()Lcom/heytap/health/cervical_vertebra/bean/HandsetState;", "D", "(Lcom/heytap/health/cervical_vertebra/bean/HandsetState;)V", "mHandState", "Lcom/heytap/health/cervical_vertebra/bean/HandsetEvent;", "k", "Lcom/heytap/health/cervical_vertebra/bean/HandsetEvent;", "w", "()Lcom/heytap/health/cervical_vertebra/bean/HandsetEvent;", "mHandsetEvent", "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "v", "()Landroidx/lifecycle/MutableLiveData;", "mHandStateLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "x", "mHandsetWearStateLiveData", "n", "Ljava/lang/String;", "mHandsetUid", "com/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel$b", "o", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel$b;", "mHandsetStateListener", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHandsetStateViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandsetStateViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,290:1\n434#2:291\n507#2,5:292\n*S KotlinDebug\n*F\n+ 1 HandsetStateViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel\n*L\n183#1:291\n183#1:292,5\n*E\n"})
/* loaded from: classes8.dex */
public class HandsetStateViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public HandsetState mHandState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final HandsetEvent mHandsetEvent = new HandsetEvent(null, null);

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<HandsetState> mHandStateLiveData = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> mHandsetWearStateLiveData = new MutableLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String mHandsetUid;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final b mHandsetStateListener;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel$b", "Lcom/oplus/aiunit/vision/oya;", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "onMsgReceived", "(ILcom/heytap/health/rpc/RpcMsg;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHandsetStateViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandsetStateViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel$mHandsetStateListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,290:1\n1#2:291\n434#3:292\n507#3,5:293\n*S KotlinDebug\n*F\n+ 1 HandsetStateViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel$mHandsetStateListener$1\n*L\n65#1:292\n65#1:293,5\n*E\n"})
    public static final class b implements oya {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
        @Override // com.oplus.aiunit.vision.oya
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onMsgReceived(int appId, RpcMsg msg) throws IOException {
            HandsetState mHandState;
            String string;
            Intrinsics.checkNotNullParameter(msg, "msg");
            l33.Companion companion = l33.INSTANCE;
            companion.b("RpcMsg: " + msg);
            byte[] data = msg.getData();
            companion.b("RpcMsg data: " + (data != null ? new String(data, Charsets.UTF_8) : null));
            int cid = msg.getCid();
            if (cid == 5) {
                byte[] data2 = msg.getData();
                HandsetState handsetState = data2 != null ? (HandsetState) nk8.a(new String(data2, Charsets.UTF_8), HandsetState.class) : null;
                HandsetStateViewModel.this.D(handsetState);
                HandsetStateViewModel.this.mHandsetUid = handsetState != null ? handsetState.getUid() : null;
                HandsetStateViewModel.this.v().postValue(HandsetStateViewModel.this.getMHandState());
                return;
            }
            if (cid == 6) {
                HandsetStateViewModel.this.C();
                byte[] data3 = msg.getData();
                HandsetChange handsetChange = data3 != null ? (HandsetChange) nk8.a(new String(data3, Charsets.UTF_8), HandsetChange.class) : null;
                HandsetStateViewModel.this.mHandsetUid = handsetChange != null ? handsetChange.getUid() : null;
                HandsetStateViewModel.this.B(handsetChange != null ? handsetChange.getUid() : null);
                return;
            }
            if (cid == 7) {
                byte[] data4 = msg.getData();
                ActionResponse actionResponse = data4 != null ? (ActionResponse) nk8.a(new String(data4, Charsets.UTF_8), ActionResponse.class) : null;
                if (actionResponse == null || actionResponse.getResultCode() != 1 || (mHandState = HandsetStateViewModel.this.getMHandState()) == null) {
                    return;
                }
                mHandState.setCalibration(Boolean.TRUE);
                return;
            }
            if (cid != 8) {
                return;
            }
            byte[] data5 = msg.getData();
            HandsetEvent handsetEvent = data5 != null ? (HandsetEvent) GsonUtil.a(new String(data5, Charsets.UTF_8), HandsetEvent.class) : null;
            if (handsetEvent != null) {
                HandsetStateViewModel handsetStateViewModel = HandsetStateViewModel.this;
                if (handsetEvent.getWearStatus() != null) {
                    handsetStateViewModel.getMHandsetEvent().setWearStatus(handsetEvent.getWearStatus());
                    String wearStatus = handsetStateViewModel.getMHandsetEvent().getWearStatus();
                    if (wearStatus != null) {
                        StringBuilder sb = new StringBuilder();
                        int length = wearStatus.length();
                        for (int i = 0; i < length; i++) {
                            char cCharAt = wearStatus.charAt(i);
                            if (cCharAt == '2') {
                                sb.append(cCharAt);
                            }
                        }
                        string = sb.toString();
                    } else {
                        string = null;
                    }
                    MutableLiveData<Boolean> mutableLiveDataX = handsetStateViewModel.x();
                    if (!TextUtils.isEmpty(string)) {
                        Intrinsics.checkNotNull(string);
                        boolean z = StringsKt.contains$default((CharSequence) string, (CharSequence) "2", false, 2, (Object) null);
                        mutableLiveDataX.postValue(Boolean.valueOf(z));
                    }
                }
                if (handsetEvent.getConnectStatus() != null) {
                    handsetStateViewModel.getMHandsetEvent().setConnectStatus(handsetEvent.getConnectStatus());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel$c", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "", "msgId", "", "isSuccess", "", "b", "(IZ)V", "Lcom/heytap/health/rpc/host/b;", "result", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements RpcMsgAPI.a {
        public c() {
        }

        @Override // com.heytap.health.rpc.host.RpcMsgAPI.b
        public void a(RespMsgResult result) {
            byte[] data;
            Intrinsics.checkNotNullParameter(result, "result");
            super.a(result);
            RpcMsg rspMsg = result.getRspMsg();
            HandsetState handsetState = (rspMsg == null || (data = rspMsg.getData()) == null) ? null : (HandsetState) nk8.a(new String(data, Charsets.UTF_8), HandsetState.class);
            HandsetStateViewModel.this.D(handsetState);
            HandsetStateViewModel.this.mHandsetUid = handsetState != null ? handsetState.getUid() : null;
            HandsetStateViewModel.this.v().postValue(HandsetStateViewModel.this.getMHandState());
        }

        @Override // com.oplus.aiunit.vision.qjc
        public void b(int msgId, boolean isSuccess) {
            super.b(msgId, isSuccess);
            l33.INSTANCE.b("onSendResult: " + isSuccess);
        }
    }

    public HandsetStateViewModel() {
        b bVar = new b();
        this.mHandsetStateListener = bVar;
        RpcMsgAPI.a.l(bVar, ljc.INSTANCE.a(1, 1));
    }

    public static final void G(DialogInterface dialogInterface, int i) {
    }

    public static final void H(Activity activity, DialogInterface dialogInterface, int i) {
        if (wrc.e()) {
            al0.d(activity, ej2.l());
        } else {
            xt7.l(R$string.lib_base_share_network_not_connected);
        }
    }

    public final boolean A() {
        Integer resultCode;
        HandsetState handsetState = this.mHandState;
        if (handsetState != null && (handsetState == null || (resultCode = handsetState.getResultCode()) == null || resultCode.intValue() != 8)) {
            return true;
        }
        Integer connectStatus = this.mHandsetEvent.getConnectStatus();
        return connectStatus != null && connectStatus.intValue() == 2;
    }

    public void B(@Nullable String uid) {
    }

    public final void C() {
        RpcMsgAPI.a.y(1, RpcMsg.Companion.c(RpcMsg.INSTANCE, 1, 5, null, 4, null), new c(), 10000);
    }

    public final void D(@Nullable HandsetState handsetState) {
        this.mHandState = handsetState;
    }

    public final void E(int errCode) {
        iin.e(jf8.a().getString(c43.a.a(errCode)));
    }

    public final void F(@NotNull final Activity activity, int type) {
        HandsetState handsetState;
        Integer support;
        Integer support2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        c43 c43Var = c43.a;
        if (!c43Var.i()) {
            new HealthAlertDialogBuilder(activity).setTitle(activity.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_download_title)).setMessage(com.heytap.health.cervical_vertebra.R$string.cervical_vertebra_err_msg_install).setNegativeButton(activity.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_download_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.uo8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    HandsetStateViewModel.G(dialogInterface, i);
                }
            }).setPositiveButton(activity.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_download_go), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vo8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    HandsetStateViewModel.H(activity, dialogInterface, i);
                }
            }).show();
            return;
        }
        f2b.c("HandsetStateViewModel", "tryGotoMelody handsetState=" + this.mHandState + ", uid=" + this.mHandsetUid);
        HandsetState handsetState2 = this.mHandState;
        if ((handsetState2 != null && (support2 = handsetState2.getSupport()) != null && support2.intValue() == 2) || (((handsetState = this.mHandState) != null && (support = handsetState.getSupport()) != null && support.intValue() == 3) || !A())) {
            E(2);
            return;
        }
        if (type == 1) {
            String str = this.mHandsetUid;
            c43Var.e(activity, str != null ? str : "");
            return;
        }
        if (type == 2) {
            if (!y()) {
                u1.c().a("/cervical_vertebra/CervicalVertebraSettingsActivity").navigation(activity);
                return;
            } else {
                String str2 = this.mHandsetUid;
                c43Var.h(activity, str2 != null ? str2 : "");
                return;
            }
        }
        if (type == 3) {
            String str3 = this.mHandsetUid;
            c43Var.f(activity, str3 != null ? str3 : "");
        } else {
            if (type != 4) {
                return;
            }
            if (!y()) {
                u1.c().a("/cervical_vertebra/CervicalSpineListActivity").navigation(activity);
            } else {
                String str4 = this.mHandsetUid;
                c43Var.d(activity, str4 != null ? str4 : "");
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        RpcMsgAPI.a.w(this.mHandsetStateListener);
        super.onCleared();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean s(boolean isCheckWear) throws IOException {
        HandsetState handsetState;
        Integer support;
        Integer resultCode;
        Integer resultCode2;
        Integer resultCode3;
        if (!c43.a.i()) {
            E(1);
            return false;
        }
        HandsetState handsetState2 = this.mHandState;
        if ((handsetState2 != null && (resultCode3 = handsetState2.getResultCode()) != null && resultCode3.intValue() == 8) || ((handsetState = this.mHandState) != null && (resultCode2 = handsetState.getResultCode()) != null && resultCode2.intValue() == 11)) {
            E(2);
            return false;
        }
        HandsetState handsetState3 = this.mHandState;
        if (handsetState3 != null && (resultCode = handsetState3.getResultCode()) != null && resultCode.intValue() == 12) {
            E(3);
            return false;
        }
        HandsetState handsetState4 = this.mHandState;
        String string = null;
        if (handsetState4 == null || (support = handsetState4.getSupport()) == null || support.intValue() != 1) {
            HandsetState handsetState5 = this.mHandState;
            Integer support2 = handsetState5 != null ? handsetState5.getSupport() : null;
            if (support2 != null && support2.intValue() == 2) {
                E(2);
                return false;
            }
            if (support2 != null && support2.intValue() == 3) {
                E(2);
                return false;
            }
            if (support2 != null && support2.intValue() == 4) {
                E(3);
                return false;
            }
            l33.Companion companion = l33.INSTANCE;
            HandsetState handsetState6 = this.mHandState;
            companion.a("not define support type: " + (handsetState6 != null ? handsetState6.getSupport() : null));
            E(1);
            return false;
        }
        Integer connectStatus = this.mHandsetEvent.getConnectStatus();
        if (connectStatus != null && connectStatus.intValue() == 3) {
            E(2);
            return false;
        }
        if (!isCheckWear) {
            return true;
        }
        HandsetState handsetState7 = this.mHandState;
        if ((handsetState7 != null ? Intrinsics.areEqual(handsetState7.isWearing(), Boolean.TRUE) : false) && TextUtils.isEmpty(this.mHandsetEvent.getWearStatus())) {
            return true;
        }
        String wearStatus = this.mHandsetEvent.getWearStatus();
        if (wearStatus != null) {
            StringBuilder sb = new StringBuilder();
            int length = wearStatus.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = wearStatus.charAt(i);
                if ((cCharAt == '2') != false) {
                    sb.append(cCharAt);
                }
            }
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            if ((string != null && Integer.parseInt(string) == 22) != false) {
                return true;
            }
        }
        E(4);
        return false;
    }

    public final int t(int errCode) {
        return errCode == 8 ? 2 : 4;
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final HandsetState getMHandState() {
        return this.mHandState;
    }

    @NotNull
    public final MutableLiveData<HandsetState> v() {
        return this.mHandStateLiveData;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final HandsetEvent getMHandsetEvent() {
        return this.mHandsetEvent;
    }

    @NotNull
    public final MutableLiveData<Boolean> x() {
        return this.mHandsetWearStateLiveData;
    }

    public final boolean y() {
        Integer supportVersion;
        HandsetState handsetState = this.mHandState;
        return ((handsetState == null || (supportVersion = handsetState.getSupportVersion()) == null) ? 0 : supportVersion.intValue()) >= 2;
    }

    public final boolean z() {
        HandsetState handsetState = this.mHandState;
        if (handsetState != null) {
            return Intrinsics.areEqual(handsetState.isCalibration(), Boolean.TRUE);
        }
        return false;
    }
}
