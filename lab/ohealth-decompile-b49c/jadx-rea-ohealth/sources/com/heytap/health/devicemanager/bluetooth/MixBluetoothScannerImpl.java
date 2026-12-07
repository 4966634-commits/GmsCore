package com.heytap.health.devicemanager.bluetooth;

import android.annotation.SuppressLint;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.p41;
import com.oplus.aiunit.vision.zw1;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u000212B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0018\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0018\u0010\tR\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010!R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010%R\u001c\u0010)\u001a\b\u0018\u00010'R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010+R\u0014\u00100\u001a\u00020-8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl;", "Lcom/oplus/aiunit/vision/p41;", "Lkotlinx/coroutines/CoroutineScope;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "o", "()V", "q", "", "t", "()Z", "b", "destroy", "Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$a;", "interceptor", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$a;)V", "r", "n", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_MANIFEST, "u", "", "Ljava/lang/String;", "TAG", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "pushFlowJob", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/oplus/aiunit/vision/zw1;", "Lkotlinx/coroutines/channels/ProducerScope;", "producerScope", "Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$a;", "Landroid/bluetooth/le/BluetoothLeScanner;", "Landroid/bluetooth/le/BluetoothLeScanner;", "bluetoothLeScanner", "Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$BleScann;", "Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$BleScann;", "bleScan", "Landroid/content/BroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "deviceReceiver", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "BleScann", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MixBluetoothScannerImpl extends p41 implements CoroutineScope {
    public final /* synthetic */ CoroutineScope l;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Job pushFlowJob;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public ProducerScope<? super zw1> producerScope;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public a interceptor;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public BluetoothLeScanner bluetoothLeScanner;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public BleScann bleScan;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public BroadcastReceiver deviceReceiver;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0017J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¨\u0006\f"}, d2 = {"Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$BleScann;", "Landroid/bluetooth/le/ScanCallback;", "<init>", "(Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl;)V", "onScanResult", "", "callbackType", "", "result", "Landroid/bluetooth/le/ScanResult;", "onScanFailed", "errorCode", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class BleScann extends ScanCallback {
        public BleScann() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int errorCode) {
            super.onScanFailed(errorCode);
            f2b.g(MixBluetoothScannerImpl.this.TAG, "onScanFailed " + errorCode);
        }

        @Override // android.bluetooth.le.ScanCallback
        @SuppressLint({"MissingPermission"})
        public void onScanResult(int callbackType, @Nullable ScanResult result) {
            super.onScanResult(callbackType, result);
            if (result == null) {
                f2b.g(MixBluetoothScannerImpl.this.TAG, "onScanResult result is null");
            } else {
                MixBluetoothScannerImpl mixBluetoothScannerImpl = MixBluetoothScannerImpl.this;
                BuildersKt__Builders_commonKt.launch$default(mixBluetoothScannerImpl, null, null, new MixBluetoothScannerImpl$BleScann$onScanResult$1(result, mixBluetoothScannerImpl, null), 3, null);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$a;", "", "Lcom/oplus/aiunit/vision/zw1;", "bluetoothDeviceWrapper", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/zw1;)Lcom/oplus/aiunit/vision/zw1;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @Nullable
        zw1 a(@NotNull zw1 bluetoothDeviceWrapper);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixBluetoothScannerImpl(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = CoroutineScopeKt.CoroutineScope(fw8.a.e());
        this.TAG = "MixBluetoothScannerImpl";
    }

    private final void o() {
        this.deviceReceiver = new BroadcastReceiver() { // from class: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initReceiver$1
            @Override // android.content.BroadcastReceiver
            @SuppressLint({"MissingPermission"})
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNull(intent);
                String action = intent.getAction();
                if (Intrinsics.areEqual("android.bluetooth.adapter.action.DISCOVERY_STARTED", action)) {
                    gp4.a(this.a.TAG, "BT scan start");
                    return;
                }
                if (Intrinsics.areEqual("android.bluetooth.adapter.action.DISCOVERY_FINISHED", action)) {
                    gp4.a(this.a.TAG, "BT scan finish");
                    this.a.k.removeMessages(1003);
                    this.a.k.sendEmptyMessage(1003);
                    this.a.u();
                    return;
                }
                if (Intrinsics.areEqual("android.bluetooth.device.action.FOUND", action)) {
                    MixBluetoothScannerImpl mixBluetoothScannerImpl = this.a;
                    BuildersKt__Builders_commonKt.launch$default(mixBluetoothScannerImpl, null, null, new MixBluetoothScannerImpl$initReceiver$1$onReceive$1(intent, mixBluetoothScannerImpl, null), 3, null);
                }
            }
        };
    }

    private final void q() {
        gp4.d(this.TAG, "release");
        u();
        Job job = this.pushFlowJob;
        if (job == null || job.isCompleted()) {
            return;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.oplus.aiunit.vision.kp9
    public void b() {
        q();
        this.k.removeMessages(1003);
        this.k.sendEmptyMessage(1003);
    }

    @Override // com.oplus.aiunit.vision.kp9
    public void destroy() {
        q();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.l.getCoroutineContext();
    }

    public final void m() {
        this.bleScan = new BleScann();
    }

    public final void n() {
        Job job = this.pushFlowJob;
        if (Intrinsics.areEqual(job != null ? Boolean.valueOf(job.isActive()) : null, Boolean.TRUE)) {
            p();
        } else {
            gp4.d(this.TAG, "initFlow");
            this.pushFlowJob = BuildersKt__Builders_commonKt.launch$default(this, null, null, new MixBluetoothScannerImpl$initFlow$1(this, null), 3, null);
        }
    }

    @SuppressLint({"MissingPermission"})
    public final boolean p() {
        try {
            if (this.deviceReceiver == null) {
                o();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.bluetooth.device.action.FOUND");
                intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
                intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
                orf.a(this.i, this.deviceReceiver, intentFilter, 2);
            } else {
                gp4.a(this.TAG, "deviceReceiverlazy is alery init");
            }
        } catch (Exception e) {
            gp4.b(this.TAG, "regiestBluetooth error," + e.getMessage());
        }
        boolean zStartDiscovery = c().startDiscovery();
        if (this.bleScan == null) {
            m();
            BluetoothLeScanner bluetoothLeScanner = c().getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.startScan(this.bleScan);
            } else {
                bluetoothLeScanner = null;
            }
            this.bluetoothLeScanner = bluetoothLeScanner;
        }
        gp4.a(this.TAG, "startDiscovery:" + zStartDiscovery);
        return zStartDiscovery;
    }

    public final void r() {
        this.interceptor = null;
    }

    public final void s(@NotNull a interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.interceptor = interceptor;
    }

    public boolean t() {
        n();
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public final void u() {
        try {
            this.i.unregisterReceiver(this.deviceReceiver);
            this.deviceReceiver = null;
        } catch (Exception e) {
            gp4.b(this.TAG, "unregiestBluetooth error," + e.getMessage());
        }
        if (this.bleScan != null) {
            BluetoothLeScanner bluetoothLeScanner = this.bluetoothLeScanner;
            if (bluetoothLeScanner != null) {
                try {
                    if (c() != null && c().isEnabled()) {
                        bluetoothLeScanner.stopScan(this.bleScan);
                    }
                } catch (Exception e2) {
                    gp4.b(this.TAG, "stopScan error," + e2.getMessage());
                }
            }
            this.bleScan = null;
        }
    }
}
