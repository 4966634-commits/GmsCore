package com.heytap.health.watchpair.controller;

import android.os.Bundle;
import android.os.RemoteException;
import com.oplus.aiunit.vision.f22;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.OnResultCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class FindConnectedNodeTask extends OnResultCallback.Stub {
    private static final String EXTRA_CONNECTED_NODES = "extra_connected_nodes";
    private static final String TAG = "FindConnectedNodeTask";
    private WeakReference<f22> mCallbackReference;

    public FindConnectedNodeTask(f22 f22Var) {
        this.mCallbackReference = new WeakReference<>(f22Var);
    }

    @Override // com.oplus.wearable.linkservice.sdk.OnResultCallback
    public void onFailure(String str) throws RemoteException {
        f22 f22Var = this.mCallbackReference.get();
        if (f22Var == null) {
            gp4.a(TAG, "[onSuccess] callback is miss");
        } else {
            gp4.a(TAG, " [getConnectedNodes] onFailure");
            f22Var.a();
        }
    }

    @Override // com.oplus.wearable.linkservice.sdk.OnResultCallback
    public void onSuccess(Bundle bundle) throws RemoteException {
        f22 f22Var = this.mCallbackReference.get();
        if (f22Var == null) {
            gp4.a(TAG, "[onSuccess] callback is miss");
            return;
        }
        bundle.setClassLoader(jf8.a().getClassLoader());
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(EXTRA_CONNECTED_NODES);
        if (parcelableArrayList == null || parcelableArrayList.size() == 0) {
            gp4.d(TAG, "[onSuccess] nodes size is 0");
            f22Var.a();
            return;
        }
        gp4.d(TAG, "[getConnectedDeviceOfWearOS] Thread:" + Thread.currentThread().toString());
        ArrayList arrayList = new ArrayList();
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            Node node = (Node) it.next();
            gp4.d(TAG, "[getConnectedDeviceOfWearOS] node:" + node.toString());
            BTDevice bTDevice = new BTDevice();
            bTDevice.setMac(node.getNodeId());
            bTDevice.setName(node.getDisplayName());
            arrayList.add(bTDevice);
        }
        f22Var.onSuccess(arrayList);
    }
}
