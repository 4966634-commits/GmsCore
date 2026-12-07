package com.heytap.health.doctor;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import com.oplus.aiunit.vision.e9d;
import com.oplus.aiunit.vision.f;
import com.oplus.aiunit.vision.f9d;
import com.oplus.aiunit.vision.g9d;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ija;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ky0;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mim;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.s53;
import com.oplus.aiunit.vision.vfa;
import com.oplus.aiunit.vision.x93;
import com.oplus.aiunit.vision.xim;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u00028;\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0006J)\u0010\u0017\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0015\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\t0\t0\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0006R)\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u00140\u001a8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010#\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001e0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R*\u0010/\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00140$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010&R-\u00102\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00140(8\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002030$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002030(8\u0006¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,R\u0014\u0010:\u001a\u0002088\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010<R\u0014\u0010@\u001a\u00020>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010?¨\u0006A"}, d2 = {"Lcom/heytap/health/doctor/OWClinicViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/oplus/aiunit/vision/x93;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", "<init>", "()V", "", Constants.JS_VIP_NEXT_BTN_PRESS, "", StravaActivity.ERROR, "suggestion", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_SS, "value", "w", "(Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;)V", "onCleared", "", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", TtmlNode.TAG_P, "()Ljava/util/List;", "r", "", "Ljava/util/List;", "t", "basicMsgs", "Lcom/oplus/aiunit/vision/g9d;", "j", "owdoctors", "k", "I", "doctorIndex", "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "_doctor", "Landroidx/lifecycle/LiveData;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/lifecycle/LiveData;", "getDoctor", "()Landroidx/lifecycle/LiveData;", "doctor", "n", "_reporter", "o", "v", "reporter", "", "_btState", "q", "u", "btState", "com/heytap/health/doctor/OWClinicViewModel$a", "Lcom/heytap/health/doctor/OWClinicViewModel$a;", "checkHandler", "com/heytap/health/doctor/OWClinicViewModel$btStateReceiver$1", "Lcom/heytap/health/doctor/OWClinicViewModel$btStateReceiver$1;", "btStateReceiver", "Lcom/oplus/aiunit/vision/s53;", "()Lcom/oplus/aiunit/vision/s53;", "checkup", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OWClinicViewModel extends ViewModel implements x93, Observer<Events$WConnectEvent> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<Integer, String>> basicMsgs = p();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<g9d> owdoctors;

    /* renamed from: k, reason: from kotlin metadata */
    public int doctorIndex;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<g9d> _doctor;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LiveData<g9d> doctor;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<String, String>> _reporter;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Pair<String, String>> reporter;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _btState;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Boolean> btState;

    /* renamed from: r, reason: from kotlin metadata */
    @SuppressLint({"HandlerLeak"})
    @NotNull
    public final a checkHandler;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final OWClinicViewModel$btStateReceiver$1 btStateReceiver;

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/heytap/health/doctor/OWClinicViewModel$a", "Landroid/os/Handler;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Handler {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.content.BroadcastReceiver, com.heytap.health.doctor.OWClinicViewModel$btStateReceiver$1] */
    public OWClinicViewModel() {
        List<g9d> listListOf = CollectionsKt.listOf((Object[]) new g9d[]{new vfa(), new f(), new ky0(), new ija()});
        this.owdoctors = listListOf;
        MutableLiveData<g9d> mutableLiveData = new MutableLiveData<>(CollectionsKt.first((List) listListOf));
        this._doctor = mutableLiveData;
        this.doctor = mutableLiveData;
        MutableLiveData<Pair<String, String>> mutableLiveData2 = new MutableLiveData<>();
        this._reporter = mutableLiveData2;
        this.reporter = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>(Boolean.valueOf(BluetoothAdapter.getDefaultAdapter().isEnabled()));
        this._btState = mutableLiveData3;
        this.btState = mutableLiveData3;
        this.checkHandler = new a();
        ?? r1 = new BroadcastReceiver() { // from class: com.heytap.health.doctor.OWClinicViewModel$btStateReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (Intrinsics.areEqual("android.bluetooth.adapter.action.STATE_CHANGED", intent != null ? intent.getAction() : null)) {
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                    if (intExtra == 10) {
                        this.a._btState.postValue(Boolean.FALSE);
                    } else {
                        if (intExtra != 12) {
                            return;
                        }
                        this.a._btState.postValue(Boolean.TRUE);
                    }
                }
            }
        };
        this.btStateReceiver = r1;
        s();
        e9d.a.U(true);
        m().b().observeForever(this);
        jf8.a().registerReceiver(r1, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
    }

    @Override // com.oplus.aiunit.vision.x93
    public void i(@NotNull String error, @NotNull String suggestion) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        r6p.d("OWDoctor", "OWClinicViewModel-> report -> " + error + " " + suggestion);
        this._reporter.postValue(TuplesKt.to(error, suggestion));
        this.doctorIndex = -1;
    }

    @Override // com.oplus.aiunit.vision.x93
    @NotNull
    public s53 m() {
        return e9d.a;
    }

    @Override // com.oplus.aiunit.vision.x93
    public void next() {
        int i = this.doctorIndex + 1;
        this.doctorIndex = i;
        if (i == this.owdoctors.size()) {
            this.doctorIndex = -1;
            return;
        }
        g9d g9dVar = this.owdoctors.get(this.doctorIndex);
        r6p.d("OWDoctor", "OWClinicViewModel-> next -> " + g9dVar);
        if (g9dVar.b(this)) {
            g9dVar.a(this);
        } else {
            next();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.checkHandler.removeCallbacksAndMessages(null);
        e9d.a.U(false);
        m().b().removeObserver(this);
        jf8.a().unregisterReceiver(this.btStateReceiver);
    }

    public final List<Pair<Integer, String>> p() {
        String name;
        Pair pair = TuplesKt.to(Integer.valueOf(R$string.device_settings_doctor_app_start_time), i55.r(Long.valueOf(e9d.a.C())));
        Integer numValueOf = Integer.valueOf(R$string.device_settings_doctor_watch_type);
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || (name = userDeviceInfoH.getName()) == null) {
            name = "";
        }
        List<Pair<Integer, String>> listMutableListOf = CollectionsKt.mutableListOf(pair, TuplesKt.to(numValueOf, name), TuplesKt.to(Integer.valueOf(R$string.device_settings_doctor_phone_type), Build.MANUFACTURER + "-" + Build.MODEL), TuplesKt.to(Integer.valueOf(R$string.device_settings_doctor_system_version), mim.b("ro.build.version.oplusrom.confidential", mim.b("ro.build.version.oplusrom", Build.VERSION.RELEASE))), TuplesKt.to(Integer.valueOf(R$string.device_settings_doctor_app_version), ml0.h()));
        if (xim.F()) {
            listMutableListOf.remove(1);
        }
        return listMutableListOf;
    }

    public final void r() {
        r6p.d("OWDoctor", "OWClinicViewModel-> connectDiagnose -> " + this.doctorIndex);
        if (this.doctorIndex == -1) {
            this._reporter.postValue(TuplesKt.to(null, null));
            next();
        }
    }

    public final void s() {
        e9d e9dVar = e9d.a;
        if (!f9d.b(e9dVar.a())) {
            ip4 ip4Var = lo4.managerApi;
            ip4Var.connectDeviceByMac(new ConnectParams(ip4Var.getActiveNodeId(), "from doctor"));
            return;
        }
        List<Events$WConnectEvent> eventsList = e9dVar.a().getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        Object objLast = CollectionsKt.last((List<? extends Object>) eventsList);
        Intrinsics.checkNotNullExpressionValue(objLast, "last(...)");
        r6p.d("OWDoctor", "OWClinicViewModel-> execConnect -> " + f9d.i((Events$WConnectEvent) objLast));
    }

    @NotNull
    public final List<Pair<Integer, String>> t() {
        return this.basicMsgs;
    }

    @NotNull
    public final LiveData<Boolean> u() {
        return this.btState;
    }

    @NotNull
    public final LiveData<Pair<String, String>> v() {
        return this.reporter;
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull Events$WConnectEvent value) {
        Intrinsics.checkNotNullParameter(value, "value");
        boolean zE = f9d.e(value);
        r6p.d("OWDoctor", "OWClinicViewModel-> onChanged-> " + f9d.i(value) + "} fail:" + zE + " doctor:" + this.doctorIndex);
        this.checkHandler.removeCallbacksAndMessages(null);
        if (zE) {
            this.checkHandler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.s8d
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.r();
                }
            }, 500L);
        } else {
            this.doctorIndex = -1;
            this._reporter.postValue(TuplesKt.to(null, null));
        }
    }
}
