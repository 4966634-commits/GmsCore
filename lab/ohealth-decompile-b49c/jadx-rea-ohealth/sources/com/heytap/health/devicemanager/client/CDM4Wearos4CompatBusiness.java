package com.heytap.health.devicemanager.client;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.api.DBAccountDeviceProcessorApi;
import com.heytap.health.devicemanager.client.CDM4Wearos4CompatBusiness;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.deviceinfo.IParentalControlEnableListener;
import com.heytap.health.devicemanager.lock.LockList;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.wearableservice.api.GMSListenerManagaerApi;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.g22;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.i8e;
import com.oplus.aiunit.vision.ifi;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.kn4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.my5;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ug8;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.z2h;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0095\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0006\n\u0002\b\u0005\n\u0002\b\u0006*\u0003U[`\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022 \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0004\u0012\u00020\b0\u00032\u00020\t2\u00020\n2\u00020\u000b:\u0001dB\u0007¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u0012*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\rJ\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\rJ\u0019\u0010$\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b$\u0010\u001dJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b)\u0010(J\u0017\u0010*\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\b2\u0006\u0010&\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\b2\u0006\u0010&\u001a\u00020.¢\u0006\u0004\b1\u00100J\u0015\u00104\u001a\u00020\b2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\u00020\b2\f\u00106\u001a\b\u0012\u0004\u0012\u0002020\u0005H\u0016¢\u0006\u0004\b7\u00108J*\u0010:\u001a\u00020\b2\u0018\u00109\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004H\u0096\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\u001eH\u0016¢\u0006\u0004\bA\u0010BJ\u001d\u0010D\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u0016¢\u0006\u0004\bD\u0010\u001aJ\u0017\u0010E\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bE\u0010\u001dJ\u0017\u0010F\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bF\u0010\u001dJ\u0013\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00160G¢\u0006\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020%0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020.0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010OR\u0014\u0010T\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\bS\u0010KR\u001b\u0010Z\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006e"}, d2 = {"Lcom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness;", "Lcom/heytap/health/devicemanager/client/CDM3Business;", "Lcom/oplus/aiunit/vision/tx5;", "Lkotlin/Function1;", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "Lcom/google/android/libraries/wear/companion/watch/WatchApi$PairedWatchesError;", "", "Lcom/oplus/aiunit/vision/my5;", "Lcom/oplus/aiunit/vision/jp4$a;", "Lcom/oplus/aiunit/vision/ug8;", "<init>", "()V", "Lcom/heytap/health/wearableservice/api/GMSListenerManagaerApi;", "G3", "()Lcom/heytap/health/wearableservice/api/GMSListenerManagaerApi;", "S3", "", XmlReader.VALUE_ENABLE, "R3", "(Z)V", "", IDeviceEvent.FLAG_MAC, "model", "b4", "(Ljava/lang/String;Ljava/lang/String;)V", "reason", "C3", "(Ljava/lang/String;)V", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "N3", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "path", "e", "Lcom/oplus/aiunit/vision/g22;", "listener", "x3", "(Lcom/oplus/aiunit/vision/g22;)V", "Y3", "K3", "(Ljava/lang/String;)Z", "h4", "(Ljava/lang/String;Z)V", "Lcom/oplus/aiunit/vision/i8e;", "z3", "(Lcom/oplus/aiunit/vision/i8e;)V", "e4", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "c4", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "list", "q", "(Ljava/util/List;)V", "result", "L3", "(Ljava/lang/Object;)V", "", "deviceListSize", "b", "(I)V", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "currMac", "Q3", "g4", "a4", "", "H3", "()Ljava/util/Set;", UserInfo.SEX_FEMALE, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/devicemanager/lock/LockList;", "G", "Lcom/heytap/health/devicemanager/lock/LockList;", "mDevicesRemoveRefreshLists", "H", "mParentalControlEnableListener", "I", "transfermsg", "com/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1", "L", "Lkotlin/Lazy;", "J3", "()Lcom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1;", "mRemoveDevicesBinder", "com/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$mParentalControlEnableBinder$2$1", "M", "I3", "()Lcom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$mParentalControlEnableBinder$2$1;", "mParentalControlEnableBinder", "com/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$b", "Q", "Lcom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$b;", "wearosNodeStatusChanged", "BTStateChangeReceiver", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCDM4Wearos4CompatBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CDM4Wearos4CompatBusiness.kt\ncom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,527:1\n17#2,9:528\n17#2,9:537\n28#2,9:546\n17#2,9:555\n17#2,9:564\n28#2,5:573\n34#2,3:580\n1869#3,2:578\n1869#3,2:583\n1869#3,2:585\n1563#3:587\n1634#3,3:588\n*S KotlinDebug\n*F\n+ 1 CDM4Wearos4CompatBusiness.kt\ncom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness\n*L\n131#1:528,9\n140#1:537,9\n151#1:546,9\n184#1:555,9\n195#1:564,9\n206#1:573,5\n206#1:580,3\n207#1:578,2\n309#1:583,2\n416#1:585,2\n505#1:587\n505#1:588,3\n*E\n"})
/* loaded from: classes10.dex */
public class CDM4Wearos4CompatBusiness extends CDM3Business implements tx5, Function1<Result<? extends List<? extends Watch>, ? extends WatchApi.PairedWatchesError>, Unit>, my5, jp4.a, ug8 {

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CDM4Wearos4CompatBusiness";

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final LockList<g22> mDevicesRemoveRefreshLists = new LockList<>();

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final LockList<i8e> mParentalControlEnableListener = new LockList<>();

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final String transfermsg = "/end_of_setup/rpc/setup_cancelled";

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRemoveDevicesBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g82
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CDM4Wearos4CompatBusiness.P3(this.i);
        }
    });

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final Lazy mParentalControlEnableBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.p82
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CDM4Wearos4CompatBusiness.O3(this.i);
        }
    });

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final b wearosNodeStatusChanged;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$BTStateChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class BTStateChangeReceiver extends BroadcastReceiver {
        public BTStateChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (!CDM4Wearos4CompatBusiness.this.k()) {
                gp4.b(CDM4Wearos4CompatBusiness.this.TAG, "BTStateChangeReceiver wearos is not vaild");
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.REASON", -1);
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice != null) {
                gp4.a(CDM4Wearos4CompatBusiness.this.TAG, "BTEnableReceiver address:" + bluetoothDevice.getAddress() + ", state:" + intExtra + ",reason:" + intExtra2);
                if (10 == intExtra) {
                    if (intExtra2 == 9 || intExtra2 == 1) {
                        WearOsHelper wearOsHelper = WearOsHelper.a;
                        wearOsHelper.r();
                        Watch watchQ = wearOsHelper.q(bluetoothDevice.getAddress());
                        if (watchQ != null) {
                            String str = CDM4Wearos4CompatBusiness.this.TAG;
                            ConnectionState currentValue = watchQ.isConnected().getCurrentValue();
                            gp4.d(str, "bt remove " + (currentValue != null ? currentValue.name() : null));
                        }
                    }
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$a", "Lcom/oplus/aiunit/vision/yv0;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCDM4Wearos4CompatBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CDM4Wearos4CompatBusiness.kt\ncom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$onMessageReceived$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,527:1\n1#2:528\n*E\n"})
    public static final class a extends yv0<List<? extends UserDeviceInfo>> {
        public final /* synthetic */ String j;

        public a(String str) {
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<? extends UserDeviceInfo> result) {
            Object obj = null;
            if (result != null) {
                String str = this.j;
                Iterator<T> it = result.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (UserDeviceInfo.isSameDevice((UserDeviceInfo) next, str)) {
                        obj = next;
                        break;
                    }
                }
                obj = (UserDeviceInfo) obj;
            }
            if (obj == null) {
                gp4.d(CDM4Wearos4CompatBusiness.this.TAG, "MigrateDisconnect getUserDeviceInfoList not find device " + d7b.a(this.j));
                return;
            }
            gp4.d(CDM4Wearos4CompatBusiness.this.TAG, "MigrateDisconnect getUserDeviceInfoList find device " + d7b.a(this.j));
            CDM4Wearos4CompatBusiness.this.Q3("Migrate No Reconnection", this.j);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            gp4.b(CDM4Wearos4CompatBusiness.this.TAG, "MigrateDisconnect getUserDeviceInfoList error:" + e.getMessage());
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$b", "Lcom/oplus/aiunit/vision/up4$b;", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements up4.b {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(Node node, mvc nodeStatus) {
            int i;
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            super.J(node, nodeStatus);
            String nodeId = node.getNodeId();
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            gp4.d(CDM4Wearos4CompatBusiness.this.TAG, "wearos state change,mac:" + d7b.a(nodeId) + ",state:" + nodeStatus + ";currActiveMac:" + d7b.a(currActiveMac));
            if (TextUtils.equals(nodeId, currActiveMac)) {
                if (Intrinsics.areEqual(nodeStatus, mvc.l.e)) {
                    i = 2000;
                } else if (Intrinsics.areEqual(nodeStatus, mvc.m.e)) {
                    i = 3000;
                } else if (!Intrinsics.areEqual(nodeStatus, mvc.n.e)) {
                    return;
                } else {
                    i = 1000;
                }
                CDM4Wearos4CompatBusiness.this.B1(currActiveMac, i, "wearos state update");
            }
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.n.e);
            interests.add(mvc.l.e);
            interests.add(mvc.m.e);
        }
    }

    public CDM4Wearos4CompatBusiness() {
        b bVar = new b();
        this.wearosNodeStatusChanged = bVar;
        boolean zK = k();
        if (zK) {
            d26 d26Var = lo4.devicePrimary;
            d26Var.wearOsNodeApi.b(bVar);
            CompanionSdk.INSTANCE.getApiProvider().getWatchApi().getPairedWatches().subscribe(this);
            WearOsHelper.a.r();
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.q82
                @Override // java.lang.Runnable
                public final void run() {
                    CDM4Wearos4CompatBusiness.u3(this.i);
                }
            });
            d26Var.messageApi.m(this);
        }
        gp4.d("CDM4Wearos4CompatBusiness", "init wearosIsValid:" + zK);
    }

    public static final void A3(final CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        cDM4Wearos4CompatBusiness.g("addParentalControlEnableChangeListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.o82
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM4Wearos4CompatBusiness.B3(this.i, (IDeviceManager) obj);
            }
        });
    }

    public static final Unit B3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addParentalControlEnableChangeListener(cDM4Wearos4CompatBusiness.I3());
        return Unit.INSTANCE;
    }

    public static final boolean D3(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.S5();
    }

    public static final void E3(String str, CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness, Ref.IntRef intRef, String str2, String str3) {
        boolean zAreEqual = Intrinsics.areEqual(str2, str);
        gp4.d(cDM4Wearos4CompatBusiness.TAG, "removeDevice " + d7b.a(str2) + ",is curr pair mac:" + zAreEqual);
        if (zAreEqual) {
            return;
        }
        cDM4Wearos4CompatBusiness.b4(str2, str3);
        intRef.element++;
    }

    public static final void F3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        cDM4Wearos4CompatBusiness.C3("deviceListChange");
    }

    public static final void M3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        cDM4Wearos4CompatBusiness.C3("wearos list changed");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.devicemanager.client.CDM4Wearos4CompatBusiness$mParentalControlEnableBinder$2$1] */
    public static final CDM4Wearos4CompatBusiness$mParentalControlEnableBinder$2$1 O3(final CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        return new IParentalControlEnableListener.Stub() { // from class: com.heytap.health.devicemanager.client.CDM4Wearos4CompatBusiness$mParentalControlEnableBinder$2$1
            @Override // com.heytap.health.devicemanager.deviceinfo.IParentalControlEnableListener
            public void onChange(boolean enable) {
                gp4.d(this.this$0.TAG, "ParentalControl onChange:" + enable);
                this.this$0.R3(enable);
            }
        };
    }

    public static final CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1 P3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        return new CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1(cDM4Wearos4CompatBusiness);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R3(boolean enable) {
        LockList<i8e> lockList = this.mParentalControlEnableListener;
        try {
            lockList.readLock();
            for (i8e i8eVar : this.mParentalControlEnableListener) {
                gp4.a(this.TAG, "notifyParentalControlEnableChangeListener " + i8eVar);
                i8eVar.onChange(enable);
            }
            Unit unit = Unit.INSTANCE;
            lockList.readUnLock();
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    public static final Unit T3(g22 g22Var) {
        g22Var.onRefresh();
        return Unit.INSTANCE;
    }

    public static final boolean U3(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.S5();
    }

    public static final void V3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        ip4 ip4Var = lo4.managerApi;
        ip4Var.connectDeviceByMac(new ConnectParams(ip4Var.getCurrActiveMac(), cDM4Wearos4CompatBusiness.transfermsg));
    }

    public static final Unit W3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDevicesRemoveRefreshListener(cDM4Wearos4CompatBusiness.J3());
        return Unit.INSTANCE;
    }

    public static final Unit X3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addParentalControlEnableChangeListener(cDM4Wearos4CompatBusiness.I3());
        return Unit.INSTANCE;
    }

    public static final Unit Z3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.removeDevicesRemoveRefreshListener(cDM4Wearos4CompatBusiness.J3());
        return Unit.INSTANCE;
    }

    public static final Unit d4(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness, z2h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cDM4Wearos4CompatBusiness.S3();
        return Unit.INSTANCE;
    }

    public static final Unit f4(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.removeParentalControlEnableChangeListener(cDM4Wearos4CompatBusiness.I3());
        return Unit.INSTANCE;
    }

    public static final Unit i4(boolean z, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.notifyParentalControlEnableChangeListener(z);
        return Unit.INSTANCE;
    }

    public static final void u3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        Context contextA = jf8.a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        orf.a(contextA, cDM4Wearos4CompatBusiness.new BTStateChangeReceiver(), intentFilter, 2);
    }

    public static final Unit y3(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness, IDeviceManager it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.addDevicesRemoveRefreshListener(cDM4Wearos4CompatBusiness.J3());
        return Unit.INSTANCE;
    }

    public final void C3(String reason) {
        gp4.d(this.TAG, "checkLocaDeviceInWatchList reason:" + reason);
        if (!k()) {
            gp4.b(this.TAG, "checkLocaDeviceInBtList not main process");
            return;
        }
        ip4 ip4Var = lo4.managerApi;
        List<UserDeviceInfo> boundDeviceInfos = ip4Var.getBoundDeviceInfos();
        if (boundDeviceInfos.isEmpty()) {
            gp4.b(this.TAG, "checkLocaDeviceInBtList locaBondedDevices is empty");
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        List<Watch> listP = WearOsHelper.a.p();
        String strR = ip4Var.r();
        String str = this.TAG;
        Integer numValueOf = listP != null ? Integer.valueOf(listP.size()) : null;
        gp4.d(str, "pairedWatches size:" + numValueOf + ",currPairMac:" + d7b.a(strR));
        if (listP == null) {
            return;
        }
        for (UserDeviceInfo userDeviceInfo : boundDeviceInfos) {
            if (((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.h82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CDM4Wearos4CompatBusiness.D3((uv5) obj));
                }
            })).booleanValue()) {
                if (listP.isEmpty()) {
                    String mac = userDeviceInfo.getMac();
                    Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                    String model = userDeviceInfo.getModel();
                    Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
                    E3(strR, this, intRef, mac, model);
                } else if (WearOsHelper.a.q(userDeviceInfo.getMac()) == null) {
                    String mac2 = userDeviceInfo.getMac();
                    Intrinsics.checkNotNullExpressionValue(mac2, "getMac(...)");
                    String model2 = userDeviceInfo.getModel();
                    Intrinsics.checkNotNullExpressionValue(model2, "getModel(...)");
                    E3(strR, this, intRef, mac2, model2);
                }
            }
        }
        gp4.d(this.TAG, "checkLocaDeviceInBtList removeCount:" + intRef.element);
        if (intRef.element != 0) {
            S3();
        }
    }

    public final GMSListenerManagaerApi G3() {
        Object objNavigation = u1.c().a("/gmsservice/GMSListenerManagaerApi").navigation();
        if (objNavigation instanceof GMSListenerManagaerApi) {
            return (GMSListenerManagaerApi) objNavigation;
        }
        return null;
    }

    @NotNull
    public final Set<String> H3() {
        Set<String> set = (Set) new Gson().fromJson(ifi.d(jf8.a(), "history_pair_mac_list", ""), new TypeToken<Set<String>>() { // from class: com.heytap.health.devicemanager.client.CDM4Wearos4CompatBusiness$getHistoryBondList$1
        }.getType());
        return set == null ? new LinkedHashSet() : set;
    }

    public final CDM4Wearos4CompatBusiness$mParentalControlEnableBinder$2$1 I3() {
        return (CDM4Wearos4CompatBusiness$mParentalControlEnableBinder$2$1) this.mParentalControlEnableBinder.getValue();
    }

    public final CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1 J3() {
        return (CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1) this.mRemoveDevicesBinder.getValue();
    }

    public final boolean K3(@Nullable String mac) {
        if (mac == null) {
            gp4.b(this.TAG, "getParentalControlEnableStatus mac is null");
            return false;
        }
        boolean zA = ifi.a(jf8.a(), "parental_control_status&" + mac);
        gp4.d(this.TAG, "getParentalControlEnableStatus " + d7b.a(mac) + " " + zA);
        return zA;
    }

    public void L3(@NotNull Object result) {
        gp4.d(this.TAG, "wearos watch refresh,result:" + Result.m4810toStringimpl(result));
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.s82
            @Override // java.lang.Runnable
            public final void run() {
                CDM4Wearos4CompatBusiness.M3(this.i);
            }
        });
    }

    public final boolean N3(MessageEvent messageEvent) {
        return 11 == messageEvent.getServiceId() && 20 == messageEvent.getCommandId();
    }

    public final void Q3(@NotNull String reason, @NotNull String currMac) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(currMac, "currMac");
        ip4 ip4Var = lo4.managerApi;
        ip4Var.setInterceptDevice(currMac, true, reason);
        ip4Var.disableTryConnect(true, reason);
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(currMac);
        if (boundDeviceInfoByMac == null) {
            gp4.b(this.TAG, "notifyMigrateNoReconnection not find " + d7b.a(currMac));
            return;
        }
        gp4.d(this.TAG, reason + ", disconnect model:" + boundDeviceInfoByMac.getModel() + " mac:" + d7b.a(currMac));
        ip4Var.d(new DMPairParams(boundDeviceInfoByMac.getMac(), boundDeviceInfoByMac.getModel(), reason, 0, null, null, null, 120, null));
    }

    public final void S3() {
        LockList<g22> lockList = this.mDevicesRemoveRefreshLists;
        try {
            lockList.readLock();
            Iterator<g22> it = this.mDevicesRemoveRefreshLists.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                g22 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                final g22 g22Var = next;
                kn4.a("notifyRemoveDeviceRefresh", g22Var, new Function0() { // from class: com.oplus.aiunit.vision.i82
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CDM4Wearos4CompatBusiness.T3(g22Var);
                    }
                });
            }
            Unit unit = Unit.INSTANCE;
            lockList.readUnLock();
        } catch (Throwable th) {
            lockList.readUnLock();
            throw th;
        }
    }

    public final void Y3(@NotNull g22 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<g22> lockList = this.mDevicesRemoveRefreshLists;
        try {
            lockList.writeLock();
            this.mDevicesRemoveRefreshLists.remove(listener);
            lockList.writeUnLock();
            if (this.mDevicesRemoveRefreshLists.isEmpty()) {
                g("removeDevicesRemoveRefreshListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.v82
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CDM4Wearos4CompatBusiness.Z3(this.i, (IDeviceManager) obj);
                    }
                });
            }
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    public final void a4(@Nullable String mac) {
        if (mac == null || mac.length() == 0) {
            gp4.b(this.TAG, "removeHistoryBondListByMac mac is null");
            return;
        }
        Set<String> setH3 = H3();
        boolean zRemove = setH3.remove(mac);
        ifi.g(jf8.a(), "history_pair_mac_list", new Gson().toJson(setH3));
        gp4.a(this.TAG, "removeHistoryBondListByMac " + d7b.a(mac) + " result:" + zRemove);
    }

    @Override // com.oplus.aiunit.vision.my5
    public void b(int deviceListSize) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.l82
            @Override // java.lang.Runnable
            public final void run() {
                CDM4Wearos4CompatBusiness.F3(this.i);
            }
        });
    }

    public final void b4(String mac, String model) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = kotlin.Result.INSTANCE;
            gp4.d(this.TAG, "removeLocaDevice " + d7b.a(mac));
            ip4 ip4Var = lo4.managerApi;
            ip4Var.disconnectDeviceByMac(new DMPairParams(mac, model, "removeLocaDevice from wearos list change", 0, null, null, null, 120, null));
            ip4Var.deleteDeviceByMac(mac);
            Node nodeByMac = ip4Var.getNodeByMac(mac);
            if (nodeByMac != null) {
                ip4Var.a("removeLocaDevice from wearos list change", nodeByMac, mvc.j.e);
            }
            ip4Var.w(mac, model, "removeLocaDevice from wearos list change");
            Object objNavigation = u1.c().a("/devicemanager/DBAccountDeviceProcessorApi").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.devicemanager.api.DBAccountDeviceProcessorApi");
            ((DBAccountDeviceProcessorApi) objNavigation).Y3(jf8.a(), mac).c();
            yx1.a.m(mac);
            objM4889constructorimpl = kotlin.Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM4889constructorimpl = kotlin.Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = kotlin.Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(this.TAG, "removeLocaDevice error:" + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    public final void c4(@NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        gp4.d(this.TAG, "mRemoveDevicesBinder remove " + d7b.a(deviceInfo.getMac()));
        String mac = deviceInfo.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        String model = deviceInfo.getModel();
        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
        b4(mac, model);
        WearOsHelper.a.v(deviceInfo.getMac(), deviceInfo.getModel()).j(new Function1() { // from class: com.oplus.aiunit.vision.r82
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM4Wearos4CompatBusiness.d4(this.i, (z2h) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ug8
    public void e(@Nullable String path) {
        gp4.d(this.TAG, "onGmsMessagePathReceived " + path);
        if (Intrinsics.areEqual(this.transfermsg, path)) {
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.t82
                @Override // java.lang.Runnable
                public final void run() {
                    CDM4Wearos4CompatBusiness.V3(this.i);
                }
            });
        }
    }

    public final void e4(@NotNull i8e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<i8e> lockList = this.mParentalControlEnableListener;
        try {
            lockList.writeLock();
            this.mParentalControlEnableListener.remove(listener);
            lockList.writeUnLock();
            if (this.mParentalControlEnableListener.isEmpty()) {
                g("removeParentalControlEnableChangeListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.w82
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CDM4Wearos4CompatBusiness.f4(this.i, (IDeviceManager) obj);
                    }
                });
            }
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    public final void g4(@Nullable String mac) {
        if (mac == null || mac.length() == 0) {
            gp4.b(this.TAG, "saveDeviceToHistoryPairList mac is null");
            return;
        }
        Set<String> setH3 = H3();
        setH3.add(mac);
        ifi.g(jf8.a(), "history_pair_mac_list", new Gson().toJson(setH3));
        String str = this.TAG;
        Set<String> set = setH3;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(d7b.a((String) it.next()));
        }
        gp4.a(str, "saveDeviceToHistoryPairList:" + arrayList);
    }

    public final void h4(@Nullable String mac, final boolean enable) {
        if (mac == null) {
            gp4.b(this.TAG, "setParentalControlEnableStatus mac is null");
            return;
        }
        gp4.d(this.TAG, "setParentalControlEnableStatus " + d7b.a(mac) + " " + enable);
        Context contextA = jf8.a();
        StringBuilder sb = new StringBuilder();
        sb.append("parental_control_status&");
        sb.append(mac);
        ifi.e(contextA, sb.toString(), enable);
        g("notifyParentalControlEnableChangeListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.u82
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CDM4Wearos4CompatBusiness.i4(enable, (IDeviceManager) obj);
            }
        });
    }

    @Override // com.heytap.health.devicemanager.client.CDM3Business, com.oplus.aiunit.vision.i72, com.heytap.health.devicemanager.client.CDM1DeviceManager, com.oplus.aiunit.vision.x52
    public void i() {
        super.i();
        if (k()) {
            X(this);
            a0(this);
        }
        if (this.mDevicesRemoveRefreshLists != null && (!r0.isEmpty())) {
            g("addBtListRemoveRefreshListener,onServiceConnect", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.j82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM4Wearos4CompatBusiness.W3(this.i, (IDeviceManager) obj);
                }
            });
        }
        if (this.mParentalControlEnableListener != null && (!r0.isEmpty())) {
            g("addParentalControlEnableChangeListener,onServiceConnect", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.k82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM4Wearos4CompatBusiness.X3(this.i, (IDeviceManager) obj);
                }
            });
        }
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        if (c0f.h(contextA)) {
            GMSListenerManagaerApi gMSListenerManagaerApiG3 = G3();
            if (gMSListenerManagaerApiG3 != null) {
                gMSListenerManagaerApiG3.l0(this.transfermsg, this);
            } else {
                gp4.b(this.TAG, "getGmsManager addMessageListenerByPath is null");
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.google.android.libraries.wear.common.result.Result<? extends List<? extends Watch>, ? extends WatchApi.PairedWatchesError> result) {
        L3(result.getZza());
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.devicemanager.client.CDM1DeviceManager, com.oplus.aiunit.vision.x52
    public void j() {
        super.j();
        if (k()) {
            F0(this);
            G0(this);
        }
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        if (c0f.h(contextA)) {
            GMSListenerManagaerApi gMSListenerManagaerApiG3 = G3();
            if (gMSListenerManagaerApiG3 != null) {
                gMSListenerManagaerApiG3.q(this.transfermsg, this);
            } else {
                gp4.b(this.TAG, "getGmsManager removeMessageListenerByPath is null");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        if (N3(event)) {
            gp4.d(this.TAG, "MigrateDisconnect");
            Object objNavigation = u1.c().a("/devicemanager/DBAccountDeviceProcessorApi").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.devicemanager.api.DBAccountDeviceProcessorApi");
            ((DBAccountDeviceProcessorApi) objNavigation).a1(jf8.a()).subscribe(new a(mac));
        }
    }

    @Override // com.oplus.aiunit.vision.tx5
    public void q(@NotNull List<? extends UserDeviceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (UserDeviceInfo userDeviceInfo : list) {
            if (((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.n82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CDM4Wearos4CompatBusiness.U3((uv5) obj));
                }
            })).booleanValue() && UserDeviceInfo.getWearosConnectState(userDeviceInfo.getConnectionState()) == 0) {
                mvc mvcVarD = lo4.devicePrimary.wearOsNodeApi.d(userDeviceInfo.getMac());
                int i = mvcVarD == mvc.l.e ? 2000 : mvcVarD == mvc.m.e ? 3000 : 1000;
                gp4.d(this.TAG, "onServiceConnect update mac:" + d7b.a(userDeviceInfo.getMac()) + " wearosCon:" + i);
                String mac = userDeviceInfo.getMac();
                Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                B1(mac, i, "CDM4 onServiceConnect");
            }
        }
    }

    public final void x3(@NotNull g22 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<g22> lockList = this.mDevicesRemoveRefreshLists;
        try {
            lockList.writeLock();
            this.mDevicesRemoveRefreshLists.add(listener);
            lockList.writeUnLock();
            g("addDevicesRemoveRefreshListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.x82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CDM4Wearos4CompatBusiness.y3(this.i, (IDeviceManager) obj);
                }
            });
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }

    public final void z3(@NotNull i8e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LockList<i8e> lockList = this.mParentalControlEnableListener;
        try {
            lockList.writeLock();
            this.mParentalControlEnableListener.add(listener);
            lockList.writeUnLock();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.m82
                @Override // java.lang.Runnable
                public final void run() {
                    CDM4Wearos4CompatBusiness.A3(this.i);
                }
            });
        } catch (Throwable th) {
            lockList.writeUnLock();
            throw th;
        }
    }
}
