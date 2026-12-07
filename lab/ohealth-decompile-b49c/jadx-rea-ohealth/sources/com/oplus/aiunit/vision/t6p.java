package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import com.oplus.weatherservicesdk.model.SecureSettingsData;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes12.dex */
public class t6p {
    public static volatile t6p h;
    public b c;
    public a d;
    public final Lock f;
    public final Lock g;
    public final Map<String, m6p> a = new HashMap();
    public Context b = null;
    public boolean e = false;

    public final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 100:
                    Bundle data = message.getData();
                    if (data != null) {
                        t6p.this.w(data.getString("node_id"), (MessageEvent) data.getParcelable("message_event"));
                        break;
                    }
                    break;
                case 102:
                    t6p.this.v((FileTransferTask) message.obj);
                    break;
                case 103:
                    t6p.this.u((FileTransferTask) message.obj);
                    break;
                case 104:
                    t6p.this.t((FileTransferTask) message.obj);
                    break;
            }
        }
    }

    public final class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String schemeSpecificPart;
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            r6p.d("WearableProxyManager", "onReceive: action=" + action);
            if (action == null) {
                return;
            }
            Uri data = intent.getData();
            if (data == null) {
                r6p.k("WearableProxyManager", "onReceive: uri is null, rescan package info");
                return;
            }
            schemeSpecificPart = data.getSchemeSpecificPart();
            action.getClass();
            switch (action) {
                case "android.intent.action.PACKAGE_CHANGED":
                    t6p.this.E(schemeSpecificPart);
                    break;
                case "android.intent.action.PACKAGE_REMOVED":
                    t6p.this.B(schemeSpecificPart);
                    break;
                case "android.intent.action.PACKAGE_ADDED":
                    t6p.this.h(schemeSpecificPart);
                    break;
            }
        }

        public b() {
        }
    }

    public t6p() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f = reentrantReadWriteLock.writeLock();
        this.g = reentrantReadWriteLock.readLock();
        this.c = new b();
        this.d = new a(Looper.getMainLooper());
    }

    public static t6p l() {
        if (h == null) {
            synchronized (t6p.class) {
                try {
                    if (h == null) {
                        h = new t6p();
                    }
                } finally {
                }
            }
        }
        return h;
    }

    public void A() {
        try {
            this.f.lock();
            this.a.clear();
            this.f.unlock();
            D();
        } catch (Throwable th) {
            this.f.unlock();
            throw th;
        }
    }

    public final void B(String str) {
        if (TextUtils.isEmpty(str)) {
            r6p.k("WearableProxyManager", "removeProxy parameter is invalid");
            return;
        }
        try {
            this.f.lock();
            this.a.remove(str);
        } finally {
            this.f.unlock();
        }
    }

    public void C(String str, IWearableListener iWearableListener) {
        try {
            this.g.lock();
            m6p m6pVar = this.a.get(str);
            if (m6pVar != null) {
                m6pVar.o(iWearableListener);
            }
        } finally {
            this.g.unlock();
        }
    }

    public final void D() {
        if (this.e) {
            this.b.unregisterReceiver(this.c);
        }
        this.e = false;
    }

    public final void E(String str) {
        if (TextUtils.isEmpty(str)) {
            r6p.k("WearableProxyManager", "updateProxy parameter is invalid");
            return;
        }
        try {
            this.g.lock();
            if (!this.a.containsKey(str)) {
                r6p.k("WearableProxyManager", "packageName is new, cannot update");
                return;
            }
            m6p m6pVar = this.a.get(str);
            if (m6pVar == null) {
                r6p.k("WearableProxyManager", "proxy is null, cannot update");
                return;
            }
            try {
                m6pVar.q(x(this.b.getPackageManager().getPackageInfo(str, 128)));
            } catch (PackageManager.NameNotFoundException e) {
                r6p.b("WearableProxyManager", "name not found exception: " + e.getMessage());
            }
        } finally {
            this.g.unlock();
        }
    }

    public final void h(String str) {
        if (TextUtils.isEmpty(str)) {
            r6p.k("WearableProxyManager", "addClientProxy parameter is invalid");
            return;
        }
        try {
            m6p m6pVarX = x(this.b.getPackageManager().getPackageInfo(str, 128));
            try {
                this.f.lock();
                if (!this.a.containsKey(str)) {
                    this.a.put(str, m6pVarX);
                }
            } finally {
                this.f.unlock();
            }
        } catch (PackageManager.NameNotFoundException e) {
            r6p.b("WearableProxyManager", "parsePackageInfo exception: " + e.getMessage());
        }
    }

    public void i(String str, IWearableListener iWearableListener) {
        try {
            this.g.lock();
            m6p m6pVar = this.a.get(str);
            if (m6pVar != null) {
                m6pVar.m(iWearableListener);
            }
        } finally {
            this.g.unlock();
        }
    }

    public void j(PrintWriter printWriter, String[] strArr) {
        printWriter.println("WearableProxyManager:");
        try {
            this.g.lock();
            printWriter.println("  mClientProxies: " + this.a.size());
            for (Map.Entry<String, m6p> entry : this.a.entrySet()) {
                printWriter.println(entry.getKey() + "    " + entry.getValue().toString());
            }
        } finally {
            this.g.unlock();
        }
    }

    public m6p k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            this.g.lock();
            return this.a.get(str);
        } finally {
            this.g.unlock();
        }
    }

    public void m(FileTransferTask fileTransferTask) {
        a aVar = this.d;
        if (aVar != null) {
            this.d.sendMessage(aVar.obtainMessage(104, fileTransferTask));
        }
    }

    public void n(FileTransferTask fileTransferTask) {
        a aVar = this.d;
        if (aVar != null) {
            this.d.sendMessage(aVar.obtainMessage(103, fileTransferTask));
        }
    }

    public void o(FileTransferTask fileTransferTask) {
        a aVar = this.d;
        if (aVar != null) {
            this.d.sendMessage(aVar.obtainMessage(102, fileTransferTask));
        }
    }

    public void p(String str, MessageEvent messageEvent) {
        a aVar = this.d;
        if (aVar != null) {
            Message messageObtainMessage = aVar.obtainMessage(100);
            Bundle bundle = new Bundle();
            bundle.putString("node_id", str);
            bundle.putParcelable("message_event", messageEvent);
            messageObtainMessage.setData(bundle);
            this.d.sendMessage(messageObtainMessage);
        }
    }

    public void q(Context context) {
        this.b = context;
        List<PackageInfo> packagesHoldingPermissions = context.getPackageManager().getPackagesHoldingPermissions(new String[]{"com.heytap.wearable.linkservice.international.permission.WEARABLE"}, 128);
        try {
            this.f.lock();
            if (this.a.size() > 0) {
                this.a.clear();
            }
            Iterator<PackageInfo> it = packagesHoldingPermissions.iterator();
            while (it.hasNext()) {
                m6p m6pVarX = x(it.next());
                this.a.put(m6pVarX.c(), m6pVarX);
            }
            this.f.unlock();
            z();
        } catch (Throwable th) {
            this.f.unlock();
            throw th;
        }
    }

    public void r(DeviceInfo deviceInfo) {
        try {
            this.g.lock();
            Iterator<m6p> it = this.a.values().iterator();
            while (it.hasNext()) {
                it.next().e(deviceInfo);
            }
        } finally {
            this.g.unlock();
        }
    }

    public void s(DeviceInfo deviceInfo, int i) {
        try {
            this.g.lock();
            Iterator<m6p> it = this.a.values().iterator();
            while (it.hasNext()) {
                it.next().f(deviceInfo);
            }
        } finally {
            this.g.unlock();
        }
    }

    public final void t(FileTransferTask fileTransferTask) {
        if (fileTransferTask == null) {
            return;
        }
        try {
            this.g.lock();
            for (m6p m6pVar : this.a.values()) {
                if (m6pVar.n(fileTransferTask.getServiceId())) {
                    m6pVar.g(fileTransferTask);
                }
            }
        } finally {
            this.g.unlock();
        }
    }

    public final void u(FileTransferTask fileTransferTask) {
        if (fileTransferTask == null) {
            return;
        }
        try {
            this.g.lock();
            for (m6p m6pVar : this.a.values()) {
                if (m6pVar.n(fileTransferTask.getServiceId())) {
                    m6pVar.h(fileTransferTask);
                }
            }
        } finally {
            this.g.unlock();
        }
    }

    public final void v(FileTransferTask fileTransferTask) {
        if (fileTransferTask == null) {
            return;
        }
        try {
            this.g.lock();
            for (m6p m6pVar : this.a.values()) {
                if (m6pVar.n(fileTransferTask.getServiceId())) {
                    m6pVar.i(fileTransferTask);
                }
            }
        } finally {
            this.g.unlock();
        }
    }

    public final void w(String str, MessageEvent messageEvent) {
        if (messageEvent == null) {
            return;
        }
        try {
            this.g.lock();
            Collection<m6p> collectionValues = this.a.values();
            if (collectionValues.size() == 0) {
                r6p.b("WearableProxyManager", "onMessageEvent: not find client");
            }
            boolean z = false;
            for (m6p m6pVar : collectionValues) {
                if (m6pVar.n(messageEvent.getServiceId())) {
                    m6pVar.j(str, messageEvent);
                    z = true;
                }
            }
            if (!z) {
                r6p.k("WearableProxyManager", "onMessageEvent: not client register " + messageEvent.getServiceId());
            }
            this.g.unlock();
        } catch (Throwable th) {
            this.g.unlock();
            throw th;
        }
    }

    public final m6p x(PackageInfo packageInfo) {
        ComponentName componentName;
        List<ResolveInfo> listQueryIntentServices = this.b.getPackageManager().queryIntentServices(new Intent("com.heytap.wearable.linkservice.international.BIND_LISTENER"), 131072);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
            if (serviceInfo != null && TextUtils.equals(serviceInfo.packageName, packageInfo.packageName)) {
                arrayList.add(resolveInfo);
            }
        }
        if (arrayList.size() > 0) {
            ServiceInfo serviceInfo2 = ((ResolveInfo) arrayList.get(0)).serviceInfo;
            componentName = new ComponentName(serviceInfo2.packageName, serviceInfo2.name);
            r6p.d("WearableProxyManager", "parsePackageInfo: listener service is " + componentName);
        } else {
            componentName = null;
        }
        Bundle bundle = packageInfo.applicationInfo.metaData;
        Set<Integer> setY = y(bundle != null ? String.valueOf(bundle.get("serviceId")) : "");
        m6p m6pVar = new m6p(this.b, packageInfo.packageName);
        m6pVar.b(componentName);
        m6pVar.p(setY);
        return m6pVar;
    }

    public final Set<Integer> y(String str) {
        if (str == null) {
            return null;
        }
        HashSet<String> hashSet = new HashSet(Arrays.asList(str.split(SecureSettingsData.SEPARATOR)));
        HashSet hashSet2 = new HashSet();
        for (String str2 : hashSet) {
            if (!TextUtils.isEmpty(str2)) {
                Integer numValueOf = TextUtils.isDigitsOnly(str2) ? Integer.valueOf(str2) : str2.matches("0[xX][0-9,a-fA-F]+") ? Integer.valueOf(str2.substring(2), 16) : null;
                if (numValueOf != null) {
                    hashSet2.add(numValueOf);
                }
            }
        }
        return hashSet2;
    }

    public final void z() {
        if (this.e) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        orf.a(this.b, this.c, intentFilter, 2);
        this.e = true;
    }
}
