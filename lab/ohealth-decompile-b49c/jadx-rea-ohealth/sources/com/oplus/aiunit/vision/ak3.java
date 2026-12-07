package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanFilter;
import android.companion.AssociationInfo;
import android.companion.AssociationRequest;
import android.companion.BluetoothDeviceFilter;
import android.companion.BluetoothLeDeviceFilter;
import android.companion.CompanionDeviceManager;
import android.companion.DeviceNotAssociatedException;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.IntentSender;
import android.net.MacAddress;
import android.os.Build;
import android.os.Handler;
import android.util.ArraySet;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.dataShare.StravaActivity;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\n¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/ak3;", "Lcom/oplus/aiunit/vision/wp4$b;", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "", Node.ADDRESS, "", "g", "(Ljava/lang/String;)Z", ServiceNodeBundleKeys.DEVICE_ADDRESS, "showAlertDialog", "Lkotlin/Function1;", "result", "c", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "j", "(Ljava/lang/String;)V", "k", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "Lcom/oplus/aiunit/vision/tq5;", "getInterestingStatus", "(Landroid/util/ArraySet;)Lcom/oplus/aiunit/vision/tq5;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "onNodeStatusChanged", "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompanionDeviceManagerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompanionDeviceManagerHelper.kt\ncom/heytap/health/cdm/CompanionDeviceManagerHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,292:1\n1761#2,3:293\n1761#2,3:296\n*S KotlinDebug\n*F\n+ 1 CompanionDeviceManagerHelper.kt\ncom/heytap/health/cdm/CompanionDeviceManagerHelper\n*L\n64#1:293,3\n66#1:296,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ak3 implements wp4.b {

    @NotNull
    public static final ak3 i = new ak3();

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/oplus/aiunit/vision/ak3$a", "Landroid/companion/CompanionDeviceManager$Callback;", "Landroid/content/IntentSender;", "intentSender", "", "onDeviceFound", "(Landroid/content/IntentSender;)V", "Landroid/companion/AssociationInfo;", "associationInfo", "onAssociationCreated", "(Landroid/companion/AssociationInfo;)V", "onAssociationPending", "", StravaActivity.ERROR, "onFailure", "(Ljava/lang/CharSequence;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends CompanionDeviceManager.Callback {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Activity activity, Function1<? super Boolean, Unit> function1) {
            this.a = activity;
            this.b = function1;
        }

        @Override // android.companion.CompanionDeviceManager.Callback
        @SuppressLint({"MissingPermission"})
        public void onAssociationCreated(AssociationInfo associationInfo) throws DeviceNotAssociatedException {
            Intrinsics.checkNotNullParameter(associationInfo, "associationInfo");
            if (Build.VERSION.SDK_INT >= 33) {
                f2b.o("CDM#CompanionDeviceHelper", "manager.associate -> onAssociationCreated : " + ((Object) associationInfo.getDisplayName()));
                ak3.i.j(String.valueOf(associationInfo.getDeviceMacAddress()));
            }
            this.b.invoke(Boolean.TRUE);
        }

        @Override // android.companion.CompanionDeviceManager.Callback
        public void onAssociationPending(IntentSender intentSender) throws IntentSender.SendIntentException {
            Intrinsics.checkNotNullParameter(intentSender, "intentSender");
            f2b.o("CDM#CompanionDeviceHelper", "manager.associate -> onAssociationPending : " + intentSender);
            this.a.startIntentSenderForResult(intentSender, 608, null, 0, 0, 0);
        }

        @Override // android.companion.CompanionDeviceManager.Callback
        @Deprecated(message = "Deprecated in Java")
        public void onDeviceFound(IntentSender intentSender) throws IntentSender.SendIntentException {
            Intrinsics.checkNotNullParameter(intentSender, "intentSender");
            f2b.o("CDM#CompanionDeviceHelper", "manager.associate -> onDeviceFound : " + intentSender);
            this.a.startIntentSenderForResult(intentSender, 608, null, 0, 0, 0);
        }

        @Override // android.companion.CompanionDeviceManager.Callback
        public void onFailure(CharSequence error) {
            f2b.g("CDM#CompanionDeviceHelper", "manager.associate -> onFailure : " + ((Object) error));
            this.b.invoke(Boolean.FALSE);
        }
    }

    public static final void d(Function1 function1, DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        function1.invoke(Boolean.TRUE);
    }

    public static final void e(String str, CompanionDeviceManager companionDeviceManager, Activity activity, Function1 function1, DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        f(str, companionDeviceManager, activity, function1);
    }

    public static final void f(String str, CompanionDeviceManager companionDeviceManager, Activity activity, Function1<? super Boolean, Unit> function1) {
        AssociationRequest.Builder singleDevice = new AssociationRequest.Builder().addDeviceFilter(new BluetoothLeDeviceFilter.Builder().setScanFilter(new ScanFilter.Builder().setDeviceAddress(str).build()).build()).addDeviceFilter(new BluetoothDeviceFilter.Builder().setAddress(str).build()).setSingleDevice(true);
        Intrinsics.checkNotNullExpressionValue(singleDevice, "setSingleDevice(...)");
        if (Build.VERSION.SDK_INT >= 35) {
            singleDevice.setDeviceProfile("android.app.role.COMPANION_DEVICE_WATCH");
        }
        companionDeviceManager.associate(singleDevice.build(), new a(activity, function1), (Handler) null);
    }

    public final void c(@NotNull final String deviceAddress, boolean showAlertDialog, @NotNull final Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!i(deviceAddress)) {
            result.invoke(Boolean.TRUE);
            return;
        }
        ContextWrapper contextWrapperN = bt.j().n();
        if (contextWrapperN == null) {
            contextWrapperN = jf8.b();
        }
        Object systemService = contextWrapperN.getSystemService("companiondevice");
        final CompanionDeviceManager companionDeviceManager = systemService instanceof CompanionDeviceManager ? (CompanionDeviceManager) systemService : null;
        if (companionDeviceManager == null) {
            f2b.g("CDM#CompanionDeviceHelper", "CompanionDeviceManager is null");
            result.invoke(Boolean.TRUE);
            return;
        }
        final Activity activityN = bt.j().n();
        if (activityN == null) {
            f2b.g("CDM#CompanionDeviceHelper", "no top activity");
            result.invoke(Boolean.TRUE);
        } else if (showAlertDialog) {
            new HealthAlertDialogBuilder(activityN).setTitle(com.heytap.health.watchpair.R$string.device_pair_cdm_dialog_title).setMessage(com.heytap.health.watchpair.R$string.device_pair_cdm_dialog_desc).setCancelable(false).setNegativeButton(com.heytap.health.watchpair.R$string.device_pair_cdm_no, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.yj3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    ak3.d(result, dialogInterface, i2);
                }
            }).setPositiveButton(com.heytap.health.watchpair.R$string.device_pair_cdm_positive, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.zj3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    ak3.e(deviceAddress, companionDeviceManager, activityN, result, dialogInterface, i2);
                }
            }).show();
        } else {
            f(deviceAddress, companionDeviceManager, activityN, result);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(@NotNull String address) {
        Intrinsics.checkNotNullParameter(address, "address");
        boolean z = true;
        if (!i(address)) {
            return true;
        }
        ContextWrapper contextWrapperN = bt.j().n();
        if (contextWrapperN == null) {
            contextWrapperN = jf8.b();
        }
        Object systemService = contextWrapperN.getSystemService("companiondevice");
        CompanionDeviceManager companionDeviceManager = systemService instanceof CompanionDeviceManager ? (CompanionDeviceManager) systemService : null;
        if (companionDeviceManager == null) {
            f2b.g("CDM#CompanionDeviceHelper", "CompanionDeviceManager is null");
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            List myAssociations = companionDeviceManager.getMyAssociations();
            Intrinsics.checkNotNullExpressionValue(myAssociations, "getMyAssociations(...)");
            List list = myAssociations;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = false;
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    MacAddress deviceMacAddress = p2r.a(it.next()).getDeviceMacAddress();
                    if (StringsKt.equals(address, deviceMacAddress != null ? deviceMacAddress.toString() : null, true)) {
                        break;
                    }
                }
                z = false;
            }
        } else {
            List<String> associations = companionDeviceManager.getAssociations();
            Intrinsics.checkNotNullExpressionValue(associations, "getAssociations(...)");
            List<String> list2 = associations;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.equals(address, (String) it2.next(), true)) {
                        break;
                    }
                }
                z = false;
            }
        }
        if (!z && Build.VERSION.SDK_INT >= 33) {
            Iterator it3 = companionDeviceManager.getMyAssociations().iterator();
            while (it3.hasNext()) {
                AssociationInfo associationInfoA = p2r.a(it3.next());
                f2b.o("CDM#CompanionDeviceHelper", "myAssociations : " + d7b.a(String.valueOf(associationInfoA.getDeviceMacAddress())) + " " + ((Object) associationInfoA.getDisplayName()));
            }
        }
        f2b.o("CDM#CompanionDeviceHelper", "hasAssociate : " + d7b.a(address) + " ->hasAssociate: " + z);
        return z;
    }

    @Override // com.oplus.aiunit.vision.wp4.b
    @NotNull
    public tq5 getInterestingStatus(@NotNull ArraySet<mvc> interests) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        interests.add(mvc.j.e);
        interests.add(mvc.e.e);
        return tq5.a.c;
    }

    public final void h() {
        lo4.deviceMultiple.nodeApi.f(this);
    }

    public final boolean i(String address) {
        return BluetoothAdapter.checkBluetoothAddress(address);
    }

    @SuppressLint({"MissingPermission"})
    public final void j(@NotNull String deviceAddress) throws DeviceNotAssociatedException {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        if (i(deviceAddress)) {
            try {
                if (Build.VERSION.SDK_INT < 31) {
                    f2b.v("CDM#CompanionDeviceHelper", "startObservingDevicePresence requires Android 12+");
                    return;
                }
                ContextWrapper contextWrapperN = bt.j().n();
                if (contextWrapperN == null) {
                    contextWrapperN = jf8.b();
                }
                Object systemService = contextWrapperN.getSystemService("companiondevice");
                CompanionDeviceManager companionDeviceManager = systemService instanceof CompanionDeviceManager ? (CompanionDeviceManager) systemService : null;
                if (companionDeviceManager == null) {
                    f2b.g("CDM#CompanionDeviceHelper", "CompanionDeviceManager is null");
                    return;
                }
                companionDeviceManager.startObservingDevicePresence(deviceAddress);
                f2b.o("CDM#CompanionDeviceHelper", "startObservingDevicePresence " + d7b.a(deviceAddress));
            } catch (Exception e) {
                f2b.o("CDM#CompanionDeviceHelper", "startObservingDevicePresence error: " + e.getMessage());
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void k(@NotNull String deviceAddress) throws DeviceNotAssociatedException {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        if (i(deviceAddress)) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 31) {
                    return;
                }
                ContextWrapper contextWrapperN = bt.j().n();
                if (contextWrapperN == null) {
                    contextWrapperN = jf8.b();
                }
                Object systemService = contextWrapperN.getSystemService("companiondevice");
                Object obj = null;
                CompanionDeviceManager companionDeviceManager = systemService instanceof CompanionDeviceManager ? (CompanionDeviceManager) systemService : null;
                if (companionDeviceManager == null) {
                    return;
                }
                companionDeviceManager.stopObservingDevicePresence(deviceAddress);
                if (i2 >= 33) {
                    List myAssociations = companionDeviceManager.getMyAssociations();
                    Intrinsics.checkNotNullExpressionValue(myAssociations, "getMyAssociations(...)");
                    Iterator it = myAssociations.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        MacAddress deviceMacAddress = p2r.a(next).getDeviceMacAddress();
                        if (StringsKt.equals(deviceAddress, deviceMacAddress != null ? deviceMacAddress.toString() : null, true)) {
                            obj = next;
                            break;
                        }
                    }
                    AssociationInfo associationInfoA = p2r.a(obj);
                    if (associationInfoA != null) {
                        companionDeviceManager.disassociate(associationInfoA.getId());
                    }
                } else if (g(deviceAddress)) {
                    companionDeviceManager.disassociate(deviceAddress);
                }
                f2b.o("CDM#CompanionDeviceHelper", "stopObservingDevicePresence " + d7b.a(deviceAddress));
            } catch (Exception e) {
                f2b.g("CDM#CompanionDeviceHelper", "stopObservingDevicePresence error: " + e.getMessage());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wp4.b
    public void onNodeStatusChanged(@NotNull tq5.c role, @NotNull Node node, @NotNull mvc nodeStatus) throws DeviceNotAssociatedException {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
        f2b.o("CDM#CompanionDeviceHelper", "onNodeStatusChanged:" + nodeStatus + " -> " + d7b.a(node.getNodeId()));
        if (Intrinsics.areEqual(nodeStatus, mvc.j.e)) {
            String nodeId = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            k(nodeId);
            return;
        }
        String nodeId2 = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId2, "getNodeId(...)");
        if (g(nodeId2)) {
            String nodeId3 = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId3, "getNodeId(...)");
            j(nodeId3);
        }
    }
}
