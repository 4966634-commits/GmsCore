package com.heytap.health.connect.rawapi.impl.listener;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.ArraySet;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.result.zza;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.apiprovider.CompanionApiProvider;
import com.google.android.libraries.wear.companion.bondloss.BondLossEvent;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.connect.rawapi.impl.listener.LM5WearOs;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.r6p;
import com.oplus.wearable.linkservice.sdk.Node;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001N\b&\u0018\u00002\u00020\u0001:\u0002RSB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u00020&*\u00020\u0007¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u00020&*\u00020)¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020&¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u00020\r*\u00020\u0007¢\u0006\u0004\b1\u00102J)\u00107\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\u0010\u00106\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0019\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R&\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00150J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM5WearOs;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM4File;", "<init>", "()V", "", "P1", "D1", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "watch", "Lcom/google/android/libraries/wear/companion/bondloss/BondLossEvent;", "bondLossEvent", "A1", "(Lcom/google/android/libraries/wear/companion/watch/Watch;Lcom/google/android/libraries/wear/companion/bondloss/BondLossEvent;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "O1", "(Lcom/oplus/wearable/linkservice/sdk/Node;)Lcom/google/android/libraries/wear/companion/watch/Watch;", "", "J1", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/huc$b;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM5WearOs$a;", "L1", "(Lcom/oplus/aiunit/vision/huc$b;)Landroidx/lifecycle/Observer;", "node", "", "reason", "q1", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;)V", "s1", "listener", "B1", "(Lcom/oplus/aiunit/vision/huc$b;)V", "Q1", "w1", "()Lcom/google/android/libraries/wear/companion/watch/Watch;", "v1", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/mvc;", "N1", "(Lcom/google/android/libraries/wear/companion/watch/Watch;)Lcom/oplus/aiunit/vision/mvc;", "Lcom/google/android/libraries/wear/companion/watch/ConnectionState;", "M1", "(Lcom/google/android/libraries/wear/companion/watch/ConnectionState;)Lcom/oplus/aiunit/vision/mvc;", "y1", "()Lcom/oplus/aiunit/vision/mvc;", IDeviceEvent.FLAG_MAC, "z1", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/mvc;", "K1", "(Lcom/google/android/libraries/wear/companion/watch/Watch;)Lcom/oplus/wearable/linkservice/sdk/Node;", "Ljava/io/PrintWriter;", "writer", "", "param", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "y", "Ljava/lang/String;", "TAG", "Lcom/google/android/libraries/wear/companion/apiprovider/CompanionApiProvider;", "z", "Lkotlin/Lazy;", "x1", "()Lcom/google/android/libraries/wear/companion/apiprovider/CompanionApiProvider;", "apiProvider", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/util/Map;", "listenerMap", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "B", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "streamDisposable", "Landroidx/lifecycle/MutableLiveData;", "C", "Landroidx/lifecycle/MutableLiveData;", "statusLivedata", "com/heytap/health/connect/rawapi/impl/listener/LM5WearOs$c", "D", "Lcom/heytap/health/connect/rawapi/impl/listener/LM5WearOs$c;", "oafStateListener", "BTStateChangeReceiver", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM5WearOs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM5WearOs.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM5WearOs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,357:1\n1#2:358\n1869#3,2:359\n774#3:363\n865#3,2:364\n1869#3,2:366\n216#4,2:361\n*S KotlinDebug\n*F\n+ 1 LM5WearOs.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM5WearOs\n*L\n308#1:359,2\n124#1:363\n124#1:364,2\n124#1:366,2\n317#1:361,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class LM5WearOs extends LM4File {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Map<huc.b, Observer<NodeWithStatus>> listenerMap;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public StreamDisposable streamDisposable;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<NodeWithStatus> statusLivedata;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final c oafStateListener;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearOsNodeApi";

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy apiProvider = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cpa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LM5WearOs.p1();
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM5WearOs$BTStateChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/heytap/health/connect/rawapi/impl/listener/LM5WearOs;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLM5WearOs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM5WearOs.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM5WearOs$BTStateChangeReceiver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,357:1\n1#2:358\n*E\n"})
    public final class BTStateChangeReceiver extends BroadcastReceiver {
        public BTStateChangeReceiver() {
        }

        public static final Unit b(LM5WearOs lM5WearOs, BluetoothDevice bluetoothDevice, SuccessOrFailure it) {
            Intrinsics.checkNotNullParameter(it, "it");
            r6p.b(lM5WearOs.TAG, "BTStateChangeReceiver, onReceive => " + d7b.a(bluetoothDevice.getAddress()) + " BluetoothDevice.BOND_NONE > disableConnection:" + it.isSuccess());
            return Unit.INSTANCE;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @NotNull Intent intent) {
            List listJ1;
            Object next;
            Intrinsics.checkNotNullParameter(intent, "intent");
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.REASON", -1);
            r6p.d(LM5WearOs.this.TAG, "BTStateChangeReceiver, onReceive => state:" + intExtra + " reason:" + intExtra2);
            final BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (intExtra != 10 || bluetoothDevice == null || !CompanionSdk.INSTANCE.isInitialized() || (listJ1 = LM5WearOs.this.J1()) == null) {
                return;
            }
            Iterator it = listJ1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((Watch) next).getMacAddress().get(), bluetoothDevice.getAddress())) {
                        break;
                    }
                }
            }
            Watch watch = (Watch) next;
            if (watch != null) {
                final LM5WearOs lM5WearOs = LM5WearOs.this;
                watch.disableConnection().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.opa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LM5WearOs.BTStateChangeReceiver.b(lM5WearOs, bluetoothDevice, (SuccessOrFailure) obj);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM5WearOs$a;", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "status", "<init>", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/wearable/linkservice/sdk/Node;", "()Lcom/oplus/wearable/linkservice/sdk/Node;", "b", "Lcom/oplus/aiunit/vision/mvc;", "()Lcom/oplus/aiunit/vision/mvc;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.connect.rawapi.impl.listener.LM5WearOs$a, reason: from toString */
    public static final /* data */ class NodeWithStatus {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Node node;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final mvc status;

        public NodeWithStatus(@NotNull Node node, @NotNull mvc status) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(status, "status");
            this.node = node;
            this.status = status;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Node getNode() {
            return this.node;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final mvc getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (other != null && (other instanceof NodeWithStatus)) {
                NodeWithStatus nodeWithStatus = (NodeWithStatus) other;
                if (Intrinsics.areEqual(nodeWithStatus.node.getNodeId(), this.node.getNodeId()) && Intrinsics.areEqual(nodeWithStatus.status, this.status)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.node.hashCode() * 31) + this.status.hashCode();
        }

        @NotNull
        public String toString() {
            return "NodeWithStatus(node=" + this.node + ", status=" + this.status + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConnectionState.values().length];
            try {
                iArr[ConnectionState.BLUETOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConnectionState.CLOUD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/connect/rawapi/impl/listener/LM5WearOs$c", "Lcom/oplus/aiunit/vision/huc$a;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements huc.a {
        public c() {
        }

        public static final void c(LM5WearOs lM5WearOs, c cVar) {
            lM5WearOs.D1();
            lM5WearOs.x0(cVar);
        }

        public static final void e(LM5WearOs lM5WearOs, c cVar) {
            lM5WearOs.D1();
            lM5WearOs.x0(cVar);
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerConnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            final LM5WearOs lM5WearOs = LM5WearOs.this;
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.ppa
                @Override // java.lang.Runnable
                public final void run() {
                    LM5WearOs.c.c(lM5WearOs, this);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerDisconnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            final LM5WearOs lM5WearOs = LM5WearOs.this;
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.qpa
                @Override // java.lang.Runnable
                public final void run() {
                    LM5WearOs.c.e(lM5WearOs, this);
                }
            });
        }
    }

    public LM5WearOs() {
        Map<huc.b, Observer<NodeWithStatus>> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.listenerMap = mapSynchronizedMap;
        this.statusLivedata = new MutableLiveData<>();
        this.oafStateListener = new c();
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.fpa
            @Override // java.lang.Runnable
            public final void run() {
                LM5WearOs.l1(this.i);
            }
        });
    }

    public static final void C1(LM5WearOs lM5WearOs, huc.b bVar) {
        Observer<NodeWithStatus> observer = lM5WearOs.listenerMap.get(bVar);
        r6p.d(lM5WearOs.TAG, "monitorWearosStatus-->" + bVar + ">" + observer);
        if (observer != null) {
            return;
        }
        Observer<NodeWithStatus> observerL1 = lM5WearOs.L1(bVar);
        lM5WearOs.listenerMap.put(bVar, observerL1);
        lM5WearOs.statusLivedata.observeForever(observerL1);
    }

    public static final Unit E1(final LM5WearOs lM5WearOs, Result result) {
        Node node;
        Object next;
        Node node2;
        StreamDisposable streamDisposable = lM5WearOs.streamDisposable;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
        Object zza = result.getZza();
        if (zza instanceof zza) {
            zza = null;
        }
        List list = (List) zza;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            r6p.d(lM5WearOs.TAG, "pairedWatches-->no watch paired");
            NodeWithStatus value = lM5WearOs.statusLivedata.getValue();
            if (value != null && (node = value.getNode()) != null) {
                lM5WearOs.statusLivedata.postValue(new NodeWithStatus(node, mvc.n.e));
            }
            return Unit.INSTANCE;
        }
        List list3 = list;
        r6p.d(lM5WearOs.TAG, "paired watches-->" + CollectionsKt.joinToString$default(list3, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.kpa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM5WearOs.G1((Watch) obj);
            }
        }, 31, null));
        final String strX = lM5WearOs.X();
        ArrayList<Watch> arrayList = new ArrayList();
        for (Object obj : list3) {
            if (!Intrinsics.areEqual(((Watch) obj).getMacAddress().get(), strX)) {
                arrayList.add(obj);
            }
        }
        for (Watch watch : arrayList) {
            r6p.d(lM5WearOs.TAG, "paired watches-->not activeWatch->" + d7b.a(watch.getDisplayName()) + " -> to disableConnection");
            watch.disableConnection();
        }
        Iterator it = list3.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Watch) next).getMacAddress().get(), strX)) {
                break;
            }
        }
        final Watch watch2 = (Watch) next;
        String str = lM5WearOs.TAG;
        r6p.d(str, "pairedWatches-->activeWatch->" + d7b.a(watch2 != null ? watch2.getDisplayName() : null) + " ->" + d7b.a(strX));
        if (watch2 != null) {
            final Node nodeK1 = lM5WearOs.K1(watch2);
            lM5WearOs.streamDisposable = watch2.isConnected().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.lpa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LM5WearOs.H1(this.i, watch2, nodeK1, (ConnectionState) obj2);
                }
            });
            watch2.getBondLossEventStream().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.mpa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LM5WearOs.I1(this.i, watch2, (BondLossEvent) obj2);
                }
            });
            if (BluetoothAdapter.getDefaultAdapter().getRemoteDevice(nodeK1.getNodeId()).getBondState() == 10) {
                r6p.d(lM5WearOs.TAG, "pairedWatches-->activeWatch->" + d7b.a(watch2.getDisplayName()) + " ->" + d7b.a(strX) + " not bond, disableConnection()");
                watch2.disableConnection().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.npa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LM5WearOs.F1(this.i, watch2, strX, (SuccessOrFailure) obj2);
                    }
                });
            }
        } else {
            NodeWithStatus value2 = lM5WearOs.statusLivedata.getValue();
            if (value2 != null && (node2 = value2.getNode()) != null) {
                lM5WearOs.statusLivedata.postValue(new NodeWithStatus(node2, mvc.n.e));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit F1(LM5WearOs lM5WearOs, Watch watch, String str, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str2 = lM5WearOs.TAG;
        r6p.d(str2, "pairedWatches-->activeWatch->" + d7b.a(watch != null ? watch.getDisplayName() : null) + " ->" + d7b.a(str) + " not bond, disableConnection(" + it.isSuccess() + ")");
        return Unit.INSTANCE;
    }

    public static final CharSequence G1(Watch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strA = d7b.a(it.getDisplayName());
        Intrinsics.checkNotNullExpressionValue(strA, "confusedMac(...)");
        return strA;
    }

    public static final Unit H1(LM5WearOs lM5WearOs, Watch watch, Node node, ConnectionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        r6p.d(lM5WearOs.TAG, "pairedWatches-->activeWatch:" + d7b.a(watch.getDisplayName()) + "->ConnectionState->" + state);
        lM5WearOs.statusLivedata.postValue(new NodeWithStatus(node, lM5WearOs.M1(state)));
        return Unit.INSTANCE;
    }

    public static final Unit I1(LM5WearOs lM5WearOs, Watch watch, BondLossEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lM5WearOs.A1(watch, it);
        return Unit.INSTANCE;
    }

    public static final void R1(LM5WearOs lM5WearOs, huc.b bVar) {
        r6p.d(lM5WearOs.TAG, "unMonitorWearosStatus-->" + bVar);
        Observer<NodeWithStatus> observerRemove = lM5WearOs.listenerMap.remove(bVar);
        if (observerRemove != null) {
            lM5WearOs.statusLivedata.removeObserver(observerRemove);
        }
    }

    public static final void l1(LM5WearOs lM5WearOs) {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        if (c0f.b(contextA)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            orf.a(jf8.a(), lM5WearOs.new BTStateChangeReceiver(), intentFilter, 2);
        }
        lM5WearOs.P1();
    }

    public static final CompanionApiProvider p1() {
        return CompanionSdk.INSTANCE.getApiProvider();
    }

    public static final Unit r1(LM5WearOs lM5WearOs, String str, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        r6p.d(lM5WearOs.TAG, "connectWearOs-->reason:" + str + " isSuccess:" + it.isSuccess());
        return Unit.INSTANCE;
    }

    public static final Unit t1(LM5WearOs lM5WearOs, String str, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        r6p.d(lM5WearOs.TAG, "disconnectWearOs-->reason:" + str + " isSuccess:" + it.isSuccess());
        return Unit.INSTANCE;
    }

    public static final CharSequence u1(Watch it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strA = d7b.a(it.getDisplayName());
        Intrinsics.checkNotNullExpressionValue(strA, "confusedMac(...)");
        return strA;
    }

    public final void A1(Watch watch, BondLossEvent bondLossEvent) {
        r6p.b(this.TAG, "handleBondLossEvent--> bondRecovered:" + bondLossEvent.getBondRecovered() + " wasUserTriggered:" + bondLossEvent.getWasUserTriggered() + " time:" + bondLossEvent.getTimestampMillis());
        if (bondLossEvent.getBondRecovered()) {
            watch.enableConnection();
        } else {
            watch.disableConnection();
        }
    }

    public final void B1(@NotNull final huc.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ipa
            @Override // java.lang.Runnable
            public final void run() {
                LM5WearOs.C1(this.i, listener);
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    public final void D1() {
        if (CompanionSdk.INSTANCE.isInitialized()) {
            x1().getWatchApi().getPairedWatches().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.hpa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LM5WearOs.E1(this.i, (Result) obj);
                }
            });
        }
    }

    public final List<Watch> J1() {
        Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = x1().getWatchApi().getPairedWatches().getCurrentValue();
        if (currentValue == null) {
            return null;
        }
        Object zza = currentValue.getZza();
        return (List) (zza instanceof zza ? null : zza);
    }

    @NotNull
    public final Node K1(@NotNull Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "<this>");
        return new Node(watch.getMacAddress().get());
    }

    public final Observer<NodeWithStatus> L1(final huc.b bVar) {
        return new Observer<NodeWithStatus>(this) { // from class: com.heytap.health.connect.rawapi.impl.listener.LM5WearOs$toObserver$1

            /* renamed from: i, reason: from kotlin metadata */
            public final ArraySet<mvc> statuses;

            /* renamed from: j, reason: from kotlin metadata */
            public mvc status;
            public final /* synthetic */ LM5WearOs l;

            {
                this.l = this;
                ArraySet<mvc> arraySet = new ArraySet<>();
                this.statuses = arraySet;
                this.k.getInterestingStatus(arraySet);
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(LM5WearOs.NodeWithStatus value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (Intrinsics.areEqual(value.getStatus(), this.status) || !this.statuses.contains(value.getStatus())) {
                    return;
                }
                mvc status = value.getStatus();
                this.status = status;
                r6p.d(this.l.TAG, "notify-->listener:" + this.k + "->" + status);
                this.k.J(value.getNode(), value.getStatus());
            }
        };
    }

    @NotNull
    public final mvc M1(@NotNull ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(connectionState, "<this>");
        int i = b.$EnumSwitchMapping$0[connectionState.ordinal()];
        return i != 1 ? i != 2 ? mvc.n.e : mvc.m.e : mvc.l.e;
    }

    @NotNull
    public final mvc N1(@NotNull Watch watch) {
        mvc mvcVarM1;
        Intrinsics.checkNotNullParameter(watch, "<this>");
        ConnectionState currentValue = watch.isConnected().getCurrentValue();
        return (currentValue == null || (mvcVarM1 = M1(currentValue)) == null) ? mvc.n.e : mvcVarM1;
    }

    public final Watch O1(Node node) {
        List<Watch> listJ1 = J1();
        Object obj = null;
        if (listJ1 == null) {
            return null;
        }
        Iterator<T> it = listJ1.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Watch) next).getMacAddress().get(), node.getNodeId())) {
                obj = next;
                break;
            }
        }
        return (Watch) obj;
    }

    public final void P1() {
        if (CompanionSdk.INSTANCE.isInitialized() && this.streamDisposable == null) {
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            if (c0f.b(contextA)) {
                if (X() != null) {
                    D1();
                } else {
                    r6p.d(this.TAG, "onConnect, activeNodeId is null");
                    W(this.oafStateListener);
                }
            }
        }
    }

    public final void Q1(@NotNull final huc.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.gpa
            @Override // java.lang.Runnable
            public final void run() {
                LM5WearOs.R1(this.i, listener);
            }
        });
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM4File, com.heytap.health.connect.rawapi.impl.listener.LM3Message, com.heytap.health.connect.rawapi.impl.listener.LM2Node, com.heytap.health.connect.rawapi.impl.listener.LM1RunMode, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap, com.oplus.health.apiprovider.ClientManager.b
    public void dumpWithParam(@NotNull PrintWriter writer, @Nullable String[] param) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.dumpWithParam(writer, param);
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        if (c0f.b(contextA) && CompanionSdk.INSTANCE.isInitialized()) {
            writer.println("============================== wearos ===================================");
            writer.println("time: " + DateUtils.formatDateTime(getMContext(), System.currentTimeMillis(), 17));
            List<Watch> listJ1 = J1();
            writer.println("paired watches: " + (listJ1 != null ? CollectionsKt.joinToString$default(listJ1, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.jpa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LM5WearOs.u1((Watch) obj);
                }
            }, 31, null) : null));
            List<Watch> listJ12 = J1();
            if (listJ12 != null) {
                for (Watch watch : listJ12) {
                    String strA = d7b.a(watch.getDisplayName());
                    String str = watch.getMacAddress().get();
                    writer.println("name:" + strA + " | mac:" + ((Object) str) + " | state:" + watch.isConnected().getCurrentValue());
                }
            }
            writer.println("wearos state listeners: " + this.statusLivedata.hasObservers());
            for (Map.Entry<huc.b, Observer<NodeWithStatus>> entry : this.listenerMap.entrySet()) {
                writer.println("listener:" + entry.getKey() + " --- " + entry.getValue());
            }
            writer.println("============================== wearos ===================================");
        }
    }

    public final void q1(@NotNull Node node, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Watch watchO1 = O1(node);
        if (watchO1 == null) {
            r6p.d(this.TAG, "connectWearOs-->reason:" + reason + " not support");
            return;
        }
        ConnectionState currentValue = watchO1.isConnected().getCurrentValue();
        r6p.d(this.TAG, "connectWearOs-->reason:" + reason + " state:" + currentValue);
        if (currentValue == ConnectionState.BLUETOOTH) {
            this.statusLivedata.postValue(new NodeWithStatus(node, mvc.l.e));
        } else {
            watchO1.enableConnection().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.epa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LM5WearOs.r1(this.i, reason, (SuccessOrFailure) obj);
                }
            });
        }
    }

    public final void s1(@NotNull Node node, @NotNull final String reason) {
        SingleValueStream<SuccessOrFailure> singleValueStreamDisableConnection;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        r6p.d(this.TAG, "disconnectWearOs-->reason:" + reason);
        Watch watchO1 = O1(node);
        if (watchO1 == null || (singleValueStreamDisableConnection = watchO1.disableConnection()) == null) {
            return;
        }
        singleValueStreamDisableConnection.subscribe(new Function1() { // from class: com.oplus.aiunit.vision.dpa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM5WearOs.t1(this.i, reason, (SuccessOrFailure) obj);
            }
        });
    }

    @Nullable
    public final String v1() {
        Watch watchW1 = w1();
        if (watchW1 != null) {
            return watchW1.getPeerId();
        }
        return null;
    }

    @Nullable
    public final Watch w1() {
        List<Watch> listJ1 = J1();
        Object obj = null;
        if (listJ1 == null) {
            return null;
        }
        Iterator<T> it = listJ1.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Watch) next).getMacAddress().get(), X())) {
                obj = next;
                break;
            }
        }
        return (Watch) obj;
    }

    public final CompanionApiProvider x1() {
        return (CompanionApiProvider) this.apiProvider.getValue();
    }

    @NotNull
    public final mvc y1() {
        mvc status;
        NodeWithStatus value = this.statusLivedata.getValue();
        return (value == null || (status = value.getStatus()) == null) ? mvc.n.e : status;
    }

    @NotNull
    public final mvc z1(@Nullable String mac) {
        List list;
        String strV1 = v1();
        StreamDisposable streamDisposable = this.streamDisposable;
        if (streamDisposable == null || strV1 == null) {
            r6p.d(this.TAG, "getWearosConnectState WearOsNodeApi may be not ready return DisConnect " + streamDisposable + " " + strV1);
            NodeWithStatus value = this.statusLivedata.getValue();
            if (value != null) {
                mvc status = Intrinsics.areEqual(value.getNode().getNodeId(), mac) ? value.getStatus() : mvc.n.e;
                if (status != null) {
                    return status;
                }
            }
            return mvc.n.e;
        }
        if (mac == null || mac.length() == 0) {
            r6p.d(this.TAG, "getWearosConnectState mac is empty");
            return mvc.n.e;
        }
        Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = x1().getWatchApi().getPairedWatches().getCurrentValue();
        Object obj = null;
        if (currentValue != null) {
            Object zza = currentValue.getZza();
            if (zza instanceof zza) {
                zza = null;
            }
            list = (List) zza;
        } else {
            list = null;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            r6p.d(this.TAG, "getWearosConnectState pairedWatches is empty");
            return mvc.n.e;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (TextUtils.equals(((Watch) next).getMacAddress().orNull(), mac)) {
                obj = next;
                break;
            }
        }
        Watch watch = (Watch) obj;
        if (watch != null) {
            mvc mvcVarN1 = N1(watch);
            r6p.d(this.TAG, "getWearosConnectState api,curr watch state:" + mvcVarN1);
            if (mvcVarN1 != null) {
                return mvcVarN1;
            }
        }
        r6p.b(this.TAG, "getWearosConnectState api not find " + d7b.a(mac) + " in wearos watchs");
        return mvc.n.e;
    }
}
