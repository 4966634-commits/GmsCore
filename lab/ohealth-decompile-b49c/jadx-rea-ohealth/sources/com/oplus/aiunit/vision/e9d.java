package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.accessorymanager.AccessoryManager;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.owconnect.diagnosis.Events$OWConnection;
import com.heytap.health.owconnect.diagnosis.Events$OWStep;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import com.oplus.wearable.linkservice.sdk.Node;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0016\u001a\u00020\u00152\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u0003J\u001d\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0003J%\u0010$\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J%\u0010&\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\u000e¢\u0006\u0004\b'\u0010\u0003J%\u0010-\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*¢\u0006\u0004\b-\u0010.J\u001d\u0010/\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b/\u0010\u001cJ\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\t2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\t2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b5\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0006R)\u0010C\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\"\u0010I\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u00101\"\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010ER\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\"\u0010\\\u001a\u0010\u0012\f\u0012\n Y*\u0004\u0018\u00010\u00110\u00110X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00180*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00110c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010dR\u0015\u0010h\u001a\u00020\t*\u00020f8F¢\u0006\u0006\u001a\u0004\b;\u0010g¨\u0006i"}, d2 = {"Lcom/oplus/aiunit/vision/e9d;", "Lcom/oplus/aiunit/vision/s53;", "<init>", "()V", "", "z", "()J", "Landroid/content/Context;", "context", "", "H", "(Landroid/content/Context;)Z", "Lkotlin/Function1;", "Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent$Builder;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", "t", "(Lkotlin/jvm/functions/Function1;)Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", "Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection$Builder;", "Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;", "S", "(Lkotlin/jvm/functions/Function1;)Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;", "", Node.ADDRESS, "reason", "u", "(Ljava/lang/String;Ljava/lang/String;)V", "D", "Q", "", "errCode", UserInfo.SEX_OTHER, "(ILjava/lang/String;)V", "r", TtmlNode.TAG_P, "(Ljava/lang/String;ILjava/lang/String;)V", "n", "x", "Lcom/heytap/accessory/bean/PeerAccessory;", AccessoryManager.EXTRA_ACCESSORY, "", "Lcom/heytap/accessory/bean/ServiceProfile;", "profiles", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/accessory/bean/PeerAccessory;Ljava/util/List;)V", UserInfo.SEX_FEMALE, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Z", IDeviceEvent.FLAG_MAC, "K", "(Ljava/lang/String;)Z", "M", "Lcom/oplus/aiunit/vision/l07;", "b", "Lcom/oplus/aiunit/vision/l07;", "eventRepo", "c", "J", "C", "startTime", "Ljava/util/concurrent/ConcurrentHashMap;", "d", "Ljava/util/concurrent/ConcurrentHashMap;", "B", "()Ljava/util/concurrent/ConcurrentHashMap;", "serviceProfile", "e", "Z", "getNoRetryWhenDoctor", "U", "(Z)V", "noRetryWhenDoctor", "f", "autoRetry", "Landroid/bluetooth/BluetoothAdapter;", "g", "Lkotlin/Lazy;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroid/bluetooth/BluetoothAdapter;", "sBluetoothAdapter", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/owconnect/diagnosis/Events$WConnectEvent;", "IDLE_EVENT", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;", "_owConnection", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "j", "Landroidx/lifecycle/MutableLiveData;", "_watchdog", "k", "Ljava/util/List;", "ignoreInterruptReason", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/owconnect/diagnosis/Events$OWConnection;", "owConnection", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "watchdog", "Landroid/bluetooth/BluetoothDevice;", "(Landroid/bluetooth/BluetoothDevice;)Z", "isConnected", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOWCnctCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OWCnctCheck.kt\ncom/heytap/health/owconnect/OWConnectRecord\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,369:1\n343#1:370\n339#1:371\n339#1:372\n339#1:373\n339#1:374\n339#1:375\n339#1:376\n339#1:377\n339#1:378\n339#1:382\n1761#2,3:379\n1#3:383\n*S KotlinDebug\n*F\n+ 1 OWCnctCheck.kt\ncom/heytap/health/owconnect/OWConnectRecord\n*L\n85#1:370\n86#1:371\n136#1:372\n152#1:373\n174#1:374\n191#1:375\n215#1:376\n241#1:377\n258#1:378\n314#1:382\n286#1:379,3\n*E\n"})
/* loaded from: classes10.dex */
public final class e9d implements s53 {

    @NotNull
    public static final e9d a = new e9d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final l07 eventRepo;

    /* renamed from: c, reason: from kotlin metadata */
    public static final long startTime;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<Integer, List<ServiceProfile>> serviceProfile;

    /* renamed from: e, reason: from kotlin metadata */
    public static boolean noRetryWhenDoctor;

    /* renamed from: f, reason: from kotlin metadata */
    public static boolean autoRetry;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Lazy sBluetoothAdapter;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Events$WConnectEvent IDLE_EVENT;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static volatile Events$OWConnection _owConnection;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final MutableLiveData<Events$WConnectEvent> _watchdog;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<String> ignoreInterruptReason;

    static {
        l07 l07Var = l07.a;
        eventRepo = l07Var;
        startTime = l07Var.c();
        serviceProfile = new ConcurrentHashMap<>();
        autoRetry = true;
        sBluetoothAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t8d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return e9d.T();
            }
        });
        Events$WConnectEvent.Builder builderNewBuilder = Events$WConnectEvent.newBuilder();
        builderNewBuilder.setStep(Events$OWStep.IDLE);
        Events$WConnectEvent events$WConnectEventBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(events$WConnectEventBuild, "build(...)");
        Events$WConnectEvent events$WConnectEvent = events$WConnectEventBuild;
        IDLE_EVENT = events$WConnectEvent;
        Events$OWConnection events$OWConnectionBuild = Events$OWConnection.newBuilder().build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        _owConnection = events$OWConnectionBuild;
        _watchdog = new MutableLiveData<>(events$WConnectEvent);
        ignoreInterruptReason = CollectionsKt.listOf((Object[]) new String[]{"lowLevel dis", "disconnect orther", "bt cancel", "connect error code"});
    }

    public static final Unit E(String str, Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(_owConnection.getMac());
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.HFP);
        connectEvent.setConnect(true);
        connectEvent.setMessage(str);
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public static final Unit G(boolean z, String str, Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(_owConnection.getMac());
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.INTERRUPTED);
        connectEvent.setConnect(false);
        connectEvent.setCode(-110);
        if (z) {
            str = "bt closed";
        }
        connectEvent.setMessage(str);
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean I(e9d e9dVar, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = jf8.a();
            Intrinsics.checkNotNullExpressionValue(context, "getAppContext(...)");
        }
        return e9dVar.H(context);
    }

    public static /* synthetic */ boolean L(e9d e9dVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yc9.NodeApi.getActiveNodeId();
        }
        return e9dVar.K(str);
    }

    public static /* synthetic */ boolean N(e9d e9dVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yc9.NodeApi.getActiveNodeId();
        }
        return e9dVar.M(str);
    }

    public static final Unit P(int i, String str, Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(_owConnection.getMac());
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.KSC);
        connectEvent.setConnect(false);
        connectEvent.setCode(i);
        connectEvent.setMessage(str);
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public static final Unit R(Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(_owConnection.getMac());
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.KSC);
        connectEvent.setConnect(true);
        connectEvent.setMessage("KSC OK");
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public static final BluetoothAdapter T() {
        return BluetoothAdapter.getDefaultAdapter();
    }

    public static final Unit o(int i, String str, Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(_owConnection.getMac());
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.AA15);
        connectEvent.setConnect(false);
        connectEvent.setCode(i);
        connectEvent.setMessage(str);
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public static final Unit q(int i, String str, Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(_owConnection.getMac());
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.BB15);
        connectEvent.setConnect(false);
        connectEvent.setCode(i);
        connectEvent.setMessage(str);
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public static final Unit s(Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(_owConnection.getMac());
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.BB15);
        connectEvent.setConnect(true);
        connectEvent.setMessage("bb15OK");
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public static final Unit v(final String str, final boolean z, final String str2, Events$OWConnection.Builder oWConnection) {
        Intrinsics.checkNotNullParameter(oWConnection, "$this$oWConnection");
        oWConnection.setMac(str);
        MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
        Events$WConnectEvent events$WConnectEventT = a.t(new Function1() { // from class: com.oplus.aiunit.vision.d9d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9d.w(str, z, str2, (Events$WConnectEvent.Builder) obj);
            }
        });
        oWConnection.addEvents(events$WConnectEventT);
        mutableLiveData.postValue(events$WConnectEventT);
        return Unit.INSTANCE;
    }

    public static final Unit w(String str, boolean z, String str2, Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(str);
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.REQ);
        connectEvent.setConnect(z);
        connectEvent.setMessage(str2);
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public static final Unit y(Events$WConnectEvent.Builder connectEvent) {
        Intrinsics.checkNotNullParameter(connectEvent, "$this$connectEvent");
        connectEvent.setMac(_owConnection.getMac());
        e9d e9dVar = a;
        connectEvent.setTime(e9dVar.z());
        connectEvent.setStep(Events$OWStep.OWCONNECTED);
        connectEvent.setConnect(true);
        List<Events$WConnectEvent> eventsList = _owConnection.getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        connectEvent.setMessage(((Events$WConnectEvent) CollectionsKt.first((List) eventsList)).getMessage());
        connectEvent.setBackground(I(e9dVar, null, 1, null));
        return Unit.INSTANCE;
    }

    public final BluetoothAdapter A() {
        Object value = sBluetoothAdapter.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BluetoothAdapter) value;
    }

    @NotNull
    public final ConcurrentHashMap<Integer, List<ServiceProfile>> B() {
        return serviceProfile;
    }

    public final long C() {
        return startTime;
    }

    public final void D(@NotNull String address, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(reason, "reason");
        s6p.d("OWDoctor", "hfpOK -> " + d7b.a(address) + " ");
        if (Intrinsics.areEqual(_owConnection.getMac(), address)) {
            MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
            Events$WConnectEvent events$WConnectEventT = t(new Function1() { // from class: com.oplus.aiunit.vision.a9d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e9d.E(reason, (Events$WConnectEvent.Builder) obj);
                }
            });
            Events$OWConnection.Builder builder = _owConnection.toBuilder();
            builder.addEvents(events$WConnectEventT);
            Events$OWConnection events$OWConnectionBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
            _owConnection = events$OWConnectionBuild;
            mutableLiveData.postValue(events$WConnectEventT);
            return;
        }
        s6p.d("OWDoctor", "hfpOK ignored mac not match start -> " + d7b.a(address) + " _watchdog:" + d7b.a(_owConnection.getMac()));
    }

    public final void F(@NotNull String address, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(reason, "reason");
        List<String> list = ignoreInterruptReason;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default((CharSequence) reason, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return;
                }
            }
        }
        if (!Intrinsics.areEqual(_owConnection.getMac(), address) || _owConnection.getEventsList().isEmpty()) {
            s6p.d("OWDoctor", "interrupted ignored mac not match start -> " + d7b.a(address) + " _watchdog:" + d7b.a(_owConnection.getMac()) + "> " + reason);
            return;
        }
        s6p.d("OWDoctor", "interrupted -> " + d7b.a(address) + " > " + reason);
        List<Events$WConnectEvent> eventsList = _owConnection.getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        if (((Events$WConnectEvent) CollectionsKt.last((List) eventsList)).getStep() == Events$OWStep.INTERRUPTED) {
            s6p.d("OWDoctor", "interrupted -> ignore, already disconnected");
            return;
        }
        final boolean z = !BluetoothAdapter.getDefaultAdapter().isEnabled();
        MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
        Events$WConnectEvent events$WConnectEventT = t(new Function1() { // from class: com.oplus.aiunit.vision.b9d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9d.G(z, reason, (Events$WConnectEvent.Builder) obj);
            }
        });
        Events$OWConnection.Builder builder = _owConnection.toBuilder();
        builder.addEvents(events$WConnectEventT);
        Events$OWConnection events$OWConnectionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        _owConnection = events$OWConnectionBuild;
        mutableLiveData.postValue(events$WConnectEventT);
        eventRepo.d(_owConnection);
    }

    public final boolean H(Context context) {
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && Intrinsics.areEqual(runningAppProcessInfo.processName, context.getPackageName())) {
                return true;
            }
        }
        return false;
    }

    public final boolean J(@NotNull BluetoothDevice bluetoothDevice) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "<this>");
        Object objInvoke = bluetoothDevice.getClass().getDeclaredMethod("isConnected", null).invoke(bluetoothDevice, null);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objInvoke).booleanValue();
    }

    public final boolean K(@Nullable String mac) {
        if (mac == null) {
            return false;
        }
        BluetoothDevice remoteDevice = A().getRemoteDevice(mac);
        Intrinsics.checkNotNullExpressionValue(remoteDevice, "getRemoteDevice(...)");
        return J(remoteDevice);
    }

    public final boolean M(@Nullable String mac) {
        if (mac == null) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(A().getRemoteDevice(mac), "getRemoteDevice(...)");
        return !J(r3);
    }

    public final void O(final int errCode, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        s6p.d("OWDoctor", "kscFail -> " + errCode + " > " + reason);
        MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
        Events$WConnectEvent events$WConnectEventT = t(new Function1() { // from class: com.oplus.aiunit.vision.v8d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9d.P(errCode, reason, (Events$WConnectEvent.Builder) obj);
            }
        });
        Events$OWConnection.Builder builder = _owConnection.toBuilder();
        builder.addEvents(events$WConnectEventT);
        Events$OWConnection events$OWConnectionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        _owConnection = events$OWConnectionBuild;
        mutableLiveData.postValue(events$WConnectEventT);
        eventRepo.d(_owConnection);
    }

    public final void Q() {
        s6p.d("OWDoctor", "kscOK ->");
        MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
        Events$WConnectEvent events$WConnectEventT = t(new Function1() { // from class: com.oplus.aiunit.vision.z8d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9d.R((Events$WConnectEvent.Builder) obj);
            }
        });
        Events$OWConnection.Builder builder = _owConnection.toBuilder();
        builder.addEvents(events$WConnectEventT);
        Events$OWConnection events$OWConnectionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        _owConnection = events$OWConnectionBuild;
        mutableLiveData.postValue(events$WConnectEventT);
    }

    public final Events$OWConnection S(Function1<? super Events$OWConnection.Builder, Unit> block) {
        Events$OWConnection.Builder builderNewBuilder = Events$OWConnection.newBuilder();
        block.invoke(builderNewBuilder);
        Events$OWConnection events$OWConnectionBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        return events$OWConnectionBuild;
    }

    public final void U(boolean z) {
        noRetryWhenDoctor = z;
    }

    public final boolean V() {
        return !noRetryWhenDoctor && autoRetry;
    }

    public final void W(@Nullable PeerAccessory accessory, @NotNull List<? extends ServiceProfile> profiles) {
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        if (accessory != null) {
            serviceProfile.put(Integer.valueOf(accessory.getUUIDType()), profiles);
        }
    }

    @Override // com.oplus.aiunit.vision.s53
    @NotNull
    public Events$OWConnection a() {
        return _owConnection;
    }

    @Override // com.oplus.aiunit.vision.s53
    @NotNull
    public LiveData<Events$WConnectEvent> b() {
        return _watchdog;
    }

    public final void n(@NotNull String address, final int errCode, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(reason, "reason");
        s6p.d("OWDoctor", "aa15Fail -> " + d7b.a(address) + " > " + errCode + " " + reason);
        if (!Intrinsics.areEqual(_owConnection.getMac(), address)) {
            s6p.d("OWDoctor", "aa15Fail ignored mac not match start -> " + d7b.a(address) + " _watchdog:" + d7b.a(_owConnection.getMac()));
            return;
        }
        autoRetry = (errCode == -2106 || errCode == -1106) ? false : true;
        MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
        Events$WConnectEvent events$WConnectEventT = t(new Function1() { // from class: com.oplus.aiunit.vision.u8d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9d.o(errCode, reason, (Events$WConnectEvent.Builder) obj);
            }
        });
        Events$OWConnection.Builder builder = _owConnection.toBuilder();
        builder.addEvents(events$WConnectEventT);
        Events$OWConnection events$OWConnectionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        _owConnection = events$OWConnectionBuild;
        mutableLiveData.postValue(events$WConnectEventT);
        eventRepo.d(_owConnection);
    }

    public final void p(@NotNull String address, final int errCode, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(reason, "reason");
        s6p.d("OWDoctor", "bb15Fail -> " + d7b.a(address) + " > " + errCode + " " + reason);
        if (!Intrinsics.areEqual(_owConnection.getMac(), address)) {
            s6p.d("OWDoctor", "bb15Fail ignored mac not match start -> " + d7b.a(address) + " _watchdog:" + d7b.a(_owConnection.getMac()));
            return;
        }
        autoRetry = (errCode == -2106 || errCode == -1141) ? false : true;
        MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
        Events$WConnectEvent events$WConnectEventT = t(new Function1() { // from class: com.oplus.aiunit.vision.c9d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9d.q(errCode, reason, (Events$WConnectEvent.Builder) obj);
            }
        });
        Events$OWConnection.Builder builder = _owConnection.toBuilder();
        builder.addEvents(events$WConnectEventT);
        Events$OWConnection events$OWConnectionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        _owConnection = events$OWConnectionBuild;
        mutableLiveData.postValue(events$WConnectEventT);
        eventRepo.d(_owConnection);
    }

    public final void r() {
        s6p.d("OWDoctor", "bb15OK ->");
        MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
        Events$WConnectEvent events$WConnectEventT = t(new Function1() { // from class: com.oplus.aiunit.vision.w8d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9d.s((Events$WConnectEvent.Builder) obj);
            }
        });
        Events$OWConnection.Builder builder = _owConnection.toBuilder();
        builder.addEvents(events$WConnectEventT);
        Events$OWConnection events$OWConnectionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        _owConnection = events$OWConnectionBuild;
        mutableLiveData.postValue(events$WConnectEventT);
    }

    public final Events$WConnectEvent t(Function1<? super Events$WConnectEvent.Builder, Unit> block) {
        Events$WConnectEvent.Builder builderNewBuilder = Events$WConnectEvent.newBuilder();
        block.invoke(builderNewBuilder);
        Events$WConnectEvent events$WConnectEventBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(events$WConnectEventBuild, "build(...)");
        return events$WConnectEventBuild;
    }

    public final void u(@NotNull final String address, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            if (!Intrinsics.areEqual(_owConnection.getMac(), address) || !f9d.b(_owConnection)) {
                serviceProfile.clear();
                BluetoothDevice remoteDevice = A().getRemoteDevice(address);
                Intrinsics.checkNotNullExpressionValue(remoteDevice, "getRemoteDevice(...)");
                final boolean zJ = J(remoteDevice);
                _owConnection = S(new Function1() { // from class: com.oplus.aiunit.vision.y8d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return e9d.v(address, zJ, reason, (Events$OWConnection.Builder) obj);
                    }
                });
                s6p.d("OWDoctor", "toConnect " + zJ + " -> " + d7b.a(address) + " > " + reason);
                if (zJ) {
                    D(address, reason);
                    return;
                }
                return;
            }
            s6p.d("OWDoctor", "toConnect when connecting -> " + d7b.a(address) + " > " + reason);
            Events$WConnectEvent events$WConnectEvent = _owConnection.getEventsList().get(0);
            Intrinsics.checkNotNullExpressionValue(events$WConnectEvent, "get(...)");
            Events$WConnectEvent.Builder builder = events$WConnectEvent.toBuilder();
            Events$WConnectEvent.Builder builder2 = builder;
            builder2.setMessage(reason + "<-" + builder2.getMessage());
            Events$WConnectEvent events$WConnectEventBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(events$WConnectEventBuild, "build(...)");
            Events$OWConnection.Builder builder3 = _owConnection.toBuilder();
            builder3.setEvents(0, events$WConnectEventBuild);
            Events$OWConnection events$OWConnectionBuild = builder3.build();
            Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
            _owConnection = events$OWConnectionBuild;
            if (!Intrinsics.areEqual(reason, "acl connected") && !Intrinsics.areEqual(reason, "hfp connected")) {
                return;
            }
            D(address, reason);
        } catch (Exception e) {
            s6p.d("OWDoctor", "toConnect error -> " + e.getMessage());
        }
    }

    public final void x() {
        s6p.d("OWDoctor", "connected ->>>>");
        MutableLiveData<Events$WConnectEvent> mutableLiveData = _watchdog;
        Events$WConnectEvent events$WConnectEventT = t(new Function1() { // from class: com.oplus.aiunit.vision.x8d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9d.y((Events$WConnectEvent.Builder) obj);
            }
        });
        Events$OWConnection.Builder builder = _owConnection.toBuilder();
        builder.addEvents(events$WConnectEventT);
        Events$OWConnection events$OWConnectionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(events$OWConnectionBuild, "build(...)");
        _owConnection = events$OWConnectionBuild;
        mutableLiveData.postValue(events$WConnectEventT);
        eventRepo.d(_owConnection);
    }

    public final long z() {
        return System.currentTimeMillis() / 1000;
    }
}
