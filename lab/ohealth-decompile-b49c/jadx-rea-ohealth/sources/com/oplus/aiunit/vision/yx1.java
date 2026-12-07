package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.permission.b;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.kx1;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0006J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001d\u0010\rJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/yx1;", "", "<init>", "()V", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/oplus/aiunit/vision/yx1$a;", "bluetoothCallback", "", "r", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/yx1$a;)V", "Lcom/oplus/aiunit/vision/pp0;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/pp0;", "o", "", "changedMac", "localMac", "q", "(Ljava/lang/String;Ljava/lang/String;)Z", IDeviceEvent.FLAG_MAC, CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)V", ServiceNodeBundleKeys.DEVICE_ADDRESS, TtmlNode.TAG_P, "(Ljava/lang/String;)Z", "v", "Landroid/bluetooth/BluetoothDevice;", "bluetoothDevice", "y", "(Landroid/bluetooth/BluetoothDevice;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class yx1 {

    @NotNull
    public static final yx1 a = new yx1();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/yx1$a;", "", "", "onSuccess", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a();

        void onSuccess();
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/vision/yx1$b", "Lcom/oplus/aiunit/vision/kx1$b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements kx1.b {
        public final /* synthetic */ AppCompatActivity a;
        public final /* synthetic */ a b;
        public final /* synthetic */ kx1 c;

        public b(AppCompatActivity appCompatActivity, a aVar, kx1 kx1Var) {
            this.a = appCompatActivity;
            this.b = aVar;
            this.c = kx1Var;
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void a() {
            yx1.a.r(this.a, this.b);
            this.c.y();
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void b() {
            this.c.y();
        }
    }

    public static final Unit j(final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.xx1
            @Override // java.lang.Runnable
            public final void run() {
                yx1.k(callback);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void k(Function1 function1) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.valueOf(BluetoothAdapter.getDefaultAdapter().isEnabled()))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String n(Ref.ObjectRef objectRef, uv5 applyInfo) {
        String bleMac;
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        if (!applyInfo.M()) {
            return (String) objectRef.element;
        }
        UserDeviceInfo userDeviceInfoW8 = applyInfo.getDeviceInfo();
        return (userDeviceInfoW8 == null || (bleMac = userDeviceInfoW8.getBleMac()) == null) ? "" : bleMac;
    }

    public static final void s(final AppCompatActivity appCompatActivity, final a aVar, DialogInterface dialogInterface, int i) {
        if (!BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
            dialogInterface.dismiss();
            new com.heytap.health.base.permission.b(appCompatActivity.getSupportFragmentManager()).d(intent, 100, new b.InterfaceC0321b() { // from class: com.oplus.aiunit.vision.tx1
                @Override // com.heytap.health.base.permission.b.InterfaceC0321b
                public final void d(int i2, int i3, Intent intent2) {
                    yx1.t(aVar, appCompatActivity, i2, i3, intent2);
                }
            });
        } else {
            dialogInterface.dismiss();
            if (aVar != null) {
                aVar.onSuccess();
            }
        }
    }

    public static final void t(a aVar, AppCompatActivity appCompatActivity, int i, int i2, Intent intent) {
        if (i == 100) {
            if (i2 != -1) {
                a.v(appCompatActivity, aVar);
            } else if (aVar != null) {
                aVar.onSuccess();
            }
        }
    }

    public static final void u(a aVar, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (aVar != null) {
            aVar.a();
        }
    }

    public static final void w(a aVar, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (aVar != null) {
            aVar.a();
        }
    }

    public static final void x(AppCompatActivity appCompatActivity, a aVar, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        a.r(appCompatActivity, aVar);
    }

    @NotNull
    public final pp0<Boolean> i() {
        return new pp0<>(new Function1() { // from class: com.oplus.aiunit.vision.wx1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yx1.j((Function1) obj);
            }
        });
    }

    public final boolean l() {
        if (Build.VERSION.SDK_INT >= 31) {
            return zde.j(8, "android.permission.BLUETOOTH_CONNECT") && zde.j(8, "android.permission.BLUETOOTH_SCAN");
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.Object] */
    public final void m(@Nullable String mac) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Set<BluetoothDevice> bondedDevices;
        if (!a.l()) {
            f2b.g("BluetoothUtil", "deletePairedDeviceInPhone not os12 bluetooth permission");
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = mac;
        ?? A = ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.sx1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yx1.n(objectRef, (uv5) obj);
            }
        });
        objectRef.element = A;
        gp4.d("BluetoothUtil", "deletePairedDeviceInPhone " + d7b.a((String) A));
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || (bondedDevices = defaultAdapter.getBondedDevices()) == null || bondedDevices.isEmpty()) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (TextUtils.equals((CharSequence) objectRef.element, bluetoothDevice.getAddress())) {
                Intrinsics.checkNotNull(bluetoothDevice);
                y(bluetoothDevice);
            }
        }
    }

    public final boolean o() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            return false;
        }
        return defaultAdapter.isEnabled();
    }

    public final boolean p(@Nullable String deviceAddress) {
        BluetoothAdapter defaultAdapter;
        Set<BluetoothDevice> bondedDevices;
        if (deviceAddress == null || Intrinsics.areEqual("", deviceAddress) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null || (bondedDevices = defaultAdapter.getBondedDevices()) == null || bondedDevices.isEmpty()) {
            return false;
        }
        Iterator<BluetoothDevice> it = bondedDevices.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(deviceAddress, it.next().getAddress())) {
                return true;
            }
        }
        return false;
    }

    public final boolean q(@NotNull String changedMac, @Nullable String localMac) {
        Intrinsics.checkNotNullParameter(changedMac, "changedMac");
        f2b.c("BluetoothUtil", "isLocalDevice: changedMac:" + d7b.a(changedMac) + " localMac:" + d7b.a(localMac));
        if (TextUtils.isEmpty(changedMac) || TextUtils.isEmpty(localMac)) {
            return false;
        }
        return StringsKt.equals(changedMac, localMac, true);
    }

    public final void r(@NotNull final AppCompatActivity activity, @Nullable final a bluetoothCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || activity.isDestroyed()) {
            f2b.g("BluetoothUtil", "requestBluetoothEnable activity is not alive");
            if (bluetoothCallback != null) {
                bluetoothCallback.a();
                return;
            }
            return;
        }
        if (!l()) {
            kx1 kx1VarN = kx1.n(activity);
            kx1VarN.d = false;
            kx1VarN.A(new b(activity, bluetoothCallback, kx1VarN));
            kx1VarN.F();
            return;
        }
        if (o()) {
            if (bluetoothCallback != null) {
                bluetoothCallback.onSuccess();
                return;
            }
            return;
        }
        TextView textView = new TextView(activity);
        textView.setText(com.heytap.health.base.R$string.oobe_permmision_bluetooth_enable_message);
        textView.setTextColor(ContextCompat.getColor(activity, com.heytap.health.base.R$color.lib_base_color_text_black_F0));
        textView.setGravity(17);
        textView.setPadding(0, 10, 0, 10);
        textView.setTextSize(14.0f);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity);
        int i = com.heytap.health.base.R$string.lib_base_open;
        cOUIAlertDialogBuilder.setTitle(i).setView(textView).setPositiveButton(i, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qx1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                yx1.s(activity, bluetoothCallback, dialogInterface, i2);
            }
        }).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.rx1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                yx1.u(bluetoothCallback, dialogInterface, i2);
            }
        }).setCancelable(false).show();
    }

    public final void v(final AppCompatActivity activity, final a bluetoothCallback) {
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(activity).setTitle(activity.getResources().getString(com.heytap.health.base.R$string.oobe_permmision_bluetooth_enable_title)).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ux1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                yx1.w(bluetoothCallback, dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vx1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                yx1.x(activity, bluetoothCallback, dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
        alertDialogCreate.getButton(-1).setTextColor(ContextCompat.getColor(activity, com.heytap.health.base.R$color.lib_base_color_text_black_F0));
    }

    public final void y(BluetoothDevice bluetoothDevice) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            bluetoothDevice.getClass().getMethod("removeBond", null).invoke(bluetoothDevice, null);
        } catch (Exception e) {
            f2b.g("BluetoothUtil", " remove bond Device Error!!!" + e.getMessage());
        }
    }
}
