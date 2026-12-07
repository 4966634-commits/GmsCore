package com.heytap.health.connect.rawapi.impl.listener;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.util.ArraySet;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.connect.R$string;
import com.heytap.health.connect.rawapi.IHNodeStatusChanged;
import com.heytap.health.connect.rawapi.impl.listener.LM0Heytap;
import com.heytap.health.connect.rawapi.impl.listener.LM2Node$mNodeStatusCallback$1;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.r6p;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"com/heytap/health/connect/rawapi/impl/listener/LM2Node$mNodeStatusCallback$1", "Lcom/heytap/health/connect/rawapi/IHNodeStatusChanged$Stub;", "OAF_LEAK_PERMISSION", "", "mOafLeakPermissionDialogShow", "", "onStatusChange", "", "node", "Lcom/oplus/wearable/linkservice/sdk/Node;", "statusInt", "notifyActiveDeviceChanged", IDeviceEvent.FLAG_MAC, "", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM2Node.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM2Node.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM2Node$mNodeStatusCallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,473:1\n1869#2,2:474\n*S KotlinDebug\n*F\n+ 1 LM2Node.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM2Node$mNodeStatusCallback$1\n*L\n198#1:474,2\n*E\n"})
/* loaded from: classes8.dex */
public final class LM2Node$mNodeStatusCallback$1 extends IHNodeStatusChanged.Stub {
    private final int OAF_LEAK_PERMISSION = -1141;
    private boolean mOafLeakPermissionDialogShow;
    final /* synthetic */ LM2Node this$0;

    public LM2Node$mNodeStatusCallback$1(LM2Node lM2Node) {
        this.this$0 = lM2Node;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStatusChange$lambda$11(final LM2Node$mNodeStatusCallback$1 lM2Node$mNodeStatusCallback$1) {
        final Activity activityL = bt.j().l();
        if (activityL == null || new COUIAlertDialogBuilder(activityL).setCancelable(false).setTitle(activityL.getString(R$string.lib_connect_oaf_leak_permission_title)).setMessage(activityL.getString(R$string.lib_connect_oaf_leak_permission_desc)).setPositiveButton(activityL.getString(R$string.lib_connect_oaf_leak_permission_to), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.coa
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LM2Node$mNodeStatusCallback$1.onStatusChange$lambda$11$lambda$9$lambda$7(activityL, lM2Node$mNodeStatusCallback$1, dialogInterface, i);
            }
        }).setNegativeButton(activityL.getString(com.heytap.health.base.R$string.lib_base_share_dialog_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.doa
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LM2Node$mNodeStatusCallback$1.onStatusChange$lambda$11$lambda$9$lambda$8(this.i, dialogInterface, i);
            }
        }).show() == null) {
            lM2Node$mNodeStatusCallback$1.mOafLeakPermissionDialogShow = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStatusChange$lambda$11$lambda$9$lambda$7(Activity activity, LM2Node$mNodeStatusCallback$1 lM2Node$mNodeStatusCallback$1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", "com.heytap.accessory", null));
        activity.startActivity(intent);
        lM2Node$mNodeStatusCallback$1.mOafLeakPermissionDialogShow = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStatusChange$lambda$11$lambda$9$lambda$8(LM2Node$mNodeStatusCallback$1 lM2Node$mNodeStatusCallback$1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        lM2Node$mNodeStatusCallback$1.mOafLeakPermissionDialogShow = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStatusChange$lambda$3(mvc mvcVar, final Node node, LM2Node lM2Node) {
        r6p.d("ListenerManager", "onStatusChange: DEVICE-" + mvcVar + " " + node);
        try {
            lM2Node.mNodeStatusCallbackHolder.writeLock();
            ArraySet<huc.a> arraySet = null;
            if (Intrinsics.areEqual(mvcVar, mvc.g.e)) {
                lM2Node.mConnectedNodes.put(node.getNodeId(), node);
            } else if (Intrinsics.areEqual(mvcVar, mvc.h.e)) {
                lM2Node.mConnectedNodes.remove(node.getNodeId());
                lM2Node.mBondConnectNode = null;
            }
            lM2Node.mNodeStatusCallbackHolder.writeUnLock();
            if (Intrinsics.areEqual(mvcVar, mvc.f.e) || Intrinsics.areEqual(mvcVar, mvc.e.e)) {
                try {
                    lM2Node.mNodeStatusCallbackHolder.writeLock();
                    arraySet = new ArraySet(lM2Node.mPeerListenerHolder);
                } finally {
                    lM2Node.mNodeStatusCallbackHolder.writeUnLock();
                }
            }
            if (arraySet != null) {
                for (final huc.a aVar : arraySet) {
                    if (Intrinsics.areEqual(mvcVar, mvc.f.e)) {
                        LM0Heytap.Companion companion = LM0Heytap.INSTANCE;
                        LM0Heytap.q("onPeerDisconnected", aVar, new Function0() { // from class: com.oplus.aiunit.vision.eoa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LM2Node$mNodeStatusCallback$1.onStatusChange$lambda$3$lambda$2$lambda$0(aVar, node);
                            }
                        });
                    } else if (Intrinsics.areEqual(mvcVar, mvc.e.e)) {
                        LM0Heytap.Companion companion2 = LM0Heytap.INSTANCE;
                        LM0Heytap.q("onPeerConnected", aVar, new Function0() { // from class: com.oplus.aiunit.vision.foa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LM2Node$mNodeStatusCallback$1.onStatusChange$lambda$3$lambda$2$lambda$1(aVar, node);
                            }
                        });
                    }
                }
            }
            lM2Node.r0(mvcVar, node);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStatusChange$lambda$3$lambda$2$lambda$0(huc.a aVar, Node node) {
        r6p.a("ListenerManager", "onStatusChange, dispatch onPeerDisconnected to -> " + aVar);
        aVar.onPeerDisconnected(node);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStatusChange$lambda$3$lambda$2$lambda$1(huc.a aVar, Node node) {
        r6p.a("ListenerManager", "onStatusChange, dispatch onPeerConnected to -> " + aVar);
        aVar.onPeerConnected(node);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.connect.rawapi.IHNodeStatusChanged
    public void notifyActiveDeviceChanged(String mac) {
        r6p.d("ListenerManager", "setActiveDevice: " + d7b.a(mac));
        this.this$0.mCurrentConnectNodeId = mac;
    }

    @Override // com.heytap.health.connect.rawapi.IHNodeStatusChanged
    public void onStatusChange(final Node node, int statusInt) {
        Intrinsics.checkNotNullParameter(node, "node");
        final mvc mvcVarA = mvc.INSTANCE.a(statusInt);
        final LM2Node lM2Node = this.this$0;
        final Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.yna
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LM2Node$mNodeStatusCallback$1.onStatusChange$lambda$3(mvcVarA, node, lM2Node);
            }
        };
        if (mvcVarA.getSingleDispatch()) {
            this.this$0.getMClientExecutor().h(new Runnable() { // from class: com.oplus.aiunit.vision.zna
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            this.this$0.getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.aoa
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
        if (this.mOafLeakPermissionDialogShow || node.getErrorCode() != this.OAF_LEAK_PERMISSION) {
            return;
        }
        Context mContext = this.this$0.getMContext();
        Intrinsics.checkNotNullExpressionValue(mContext, "<get-mContext>(...)");
        if (c0f.b(mContext)) {
            this.mOafLeakPermissionDialogShow = true;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.boa
                @Override // java.lang.Runnable
                public final void run() {
                    LM2Node$mNodeStatusCallback$1.onStatusChange$lambda$11(this.i);
                }
            });
        }
    }
}
