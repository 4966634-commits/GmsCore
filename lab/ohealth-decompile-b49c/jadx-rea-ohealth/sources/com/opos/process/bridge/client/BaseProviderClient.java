package com.opos.process.bridge.client;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.navigation.NavInflater;
import com.oplus.aiunit.vision.b8c;
import com.oplus.aiunit.vision.fb6;
import com.oplus.aiunit.vision.j93;
import com.oplus.aiunit.vision.jze;
import com.oplus.aiunit.vision.o2i;
import com.oplus.aiunit.vision.r2i;
import com.oplus.aiunit.vision.s2i;
import com.oplus.aiunit.vision.t2i;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.BridgeDispatchException;
import com.opos.process.bridge.provider.BridgeExecuteException;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.StringUtil;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public class BaseProviderClient extends BaseClient {
    private static final String TAG = "BaseProviderClient";
    protected String[] defaultAuthorities;
    private final List<String> mAuthorities;
    private String mAuthority;
    private final AtomicInteger mMultiProcess;
    private String mPackage;

    public BaseProviderClient(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
        this(context, iBridgeTargetIdentify, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Bundle callFromRemote(b8c b8cVar, Object[] objArr) throws Throwable {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        ProcessBridgeLog.d(TAG, "multi process --- call remote");
        Bundle bundleEncodeParams = BundleUtil.encodeParams(b8cVar.d(), b8cVar.e(), b8cVar.c(), objArr);
        Bundle bundle = this.mData;
        if (bundle != null) {
            bundleEncodeParams.putBundle("extras", bundle);
        }
        Uri uri = Uri.parse("content://" + this.mAuthority);
        ProcessBridgeLog.d(TAG, "uri:" + uri.toString() + ",bundle:" + bundleEncodeParams);
        ContentProviderClient contentProviderClient = 0;
        try {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = b8cVar.b().getContentResolver().acquireUnstableContentProviderClient(this.mAuthority);
                try {
                    Bundle bundleMakeBundle = contentProviderClientAcquireUnstableContentProviderClient == null ? BundleUtil.makeBundle(101010, "acquireUnstableContentProviderClient error") : b8cVar.b().getContentResolver().call(uri, "dispatch", "", bundleEncodeParams);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                    }
                    return bundleMakeBundle;
                } catch (Exception e) {
                    e = e;
                    ProcessBridgeLog.e(TAG, "resolve error", e);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                contentProviderClient = this;
                if (contentProviderClient != 0) {
                    contentProviderClient.release();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th2) {
            th = th2;
            if (contentProviderClient != 0) {
            }
            throw th;
        }
    }

    private Bundle callInSameProcess(b8c b8cVar, Object[] objArr) throws ClassNotFoundException {
        ProcessBridgeLog.d(TAG, "same process --- call direct dispatch");
        HashMap map = new HashMap();
        s2i s2iVarA = new s2i.a().c(b8cVar.b()).b(b8cVar.a()).f(b8cVar.d()).d(this.mData).e(map).a();
        ProcessBridgeLog.v(TAG, "call serverInterceptors");
        Iterator<r2i> it = jze.a().c().iterator();
        if (it.hasNext()) {
            r2i next = it.next();
            next.a(s2iVarA);
            StringBuilder sb = new StringBuilder();
            sb.append("serverInterceptor --- interceptor:");
            sb.append(next.getClass().getName());
            sb.append(", result:");
            throw null;
        }
        ProcessBridgeLog.v(TAG, "ServerInterceptor savedMap:" + map);
        ProcessBridgeLog.v(TAG, "call serverMethodInterceptors");
        Iterator<t2i> it2 = jze.a().d().iterator();
        if (!it2.hasNext()) {
            ProcessBridgeLog.d(TAG, "save map and call Dispatch");
            ThreadLocalUtil.put(map);
            Bundle bundleA = fb6.b().a(b8cVar.b(), b8cVar.a(), b8cVar.d(), b8cVar.e(), b8cVar.c(), objArr);
            ThreadLocalUtil.remove((Set<String>) map.keySet());
            return bundleA;
        }
        t2i next2 = it2.next();
        next2.a(b8cVar);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("serverMethodInterceptor --- interceptor:");
        sb2.append(next2.getClass().getName());
        sb2.append(", result:");
        throw null;
    }

    private void getPackageAndAuthority(Context context) throws BridgeExecuteException {
        if (this.mAuthority == null || this.mPackage == null) {
            PackageManager packageManager = this.mContext.getPackageManager();
            this.mAuthorities.clear();
            this.mTargets.clear();
            String[] strArr = this.defaultAuthorities;
            if (strArr != null) {
                this.mAuthorities.addAll(Arrays.asList(strArr));
            }
            ProcessBridgeLog.v(TAG, "query Authorities:" + StringUtil.listToString(this.mAuthorities));
            for (String strReplace : this.mAuthorities) {
                if (!TextUtils.isEmpty(strReplace)) {
                    if (strReplace.contains(NavInflater.APPLICATION_ID_PLACEHOLDER)) {
                        strReplace = strReplace.replace(NavInflater.APPLICATION_ID_PLACEHOLDER, context.getPackageName());
                    }
                    ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strReplace, 128);
                    if (providerInfoResolveContentProvider != null && !TextUtils.isEmpty(providerInfoResolveContentProvider.packageName) && (TextUtils.isEmpty(getTargetClass()) || providerInfoResolveContentProvider.name.equals(getTargetClass()))) {
                        this.mTargets.add(TargetInfo.targetInfoAuthorities(providerInfoResolveContentProvider.packageName, strReplace, providerInfoResolveContentProvider.name));
                    }
                }
            }
            ProcessBridgeLog.v(TAG, "get targets:" + StringUtil.listToString(this.mTargets));
            if (this.mTargets.size() < 1) {
                ProcessBridgeLog.e(TAG, "No target found for all authorities");
                throw new BridgeExecuteException("No target found for all authorities", 101001);
            }
            this.mPackage = this.mTargets.get(0).packageName;
            this.mAuthority = this.mTargets.get(0).authorities;
            ProcessBridgeLog.v(TAG, "select first package:" + this.mPackage + ", authority:" + this.mAuthority);
        }
        ProcessBridgeLog.d(TAG, "use package:" + this.mPackage + ", authority:" + this.mAuthority);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void addClientMethodInterceptor(j93 j93Var) {
        super.addClientMethodInterceptor(j93Var);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public void call(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i, Object... objArr) throws BridgeExecuteException, BridgeDispatchException {
        ProcessBridgeLog.d(TAG, "call method call");
        super.call(context, str, iBridgeTargetIdentify, i, objArr);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public Object callForResult(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i, Object... objArr) throws BridgeExecuteException, BridgeDispatchException {
        ProcessBridgeLog.d(TAG, "callForResult method call");
        return super.callForResult(context, str, iBridgeTargetIdentify, i, objArr);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public Bundle callRemote(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i, Object... objArr) throws BridgeExecuteException {
        ProcessBridgeLog.d(TAG, "callRemote");
        if (!BundleUtil.checkParams(objArr)) {
            return BundleUtil.makeBundle(101006, "Invalid params");
        }
        b8c b8cVarA = new b8c.a().c(context).b(context.getPackageName()).d(this.mData).f(str).g(iBridgeTargetIdentify).e(i).a();
        ProcessBridgeLog.v(TAG, "call clientMethodInterceptors");
        Iterator<j93> it = this.clientMethodInterceptors.iterator();
        if (it.hasNext()) {
            j93 next = it.next();
            next.a(b8cVarA);
            StringBuilder sb = new StringBuilder();
            sb.append("clientMethodInterceptor --- interceptor:");
            sb.append(next.getClass().getName());
            sb.append(", result:");
            throw null;
        }
        if (this.mAuthority == null || this.mPackage == null) {
            try {
                if (this.lock.tryLock() || this.lock.tryLock(this.defaultTimeOut, TimeUnit.MILLISECONDS)) {
                    if (this.mMultiProcess.get() < 0) {
                        getPackageAndAuthority(context);
                    }
                    this.lock.unlock();
                } else {
                    ProcessBridgeLog.d(TAG, "lock fail");
                }
            } catch (InterruptedException e) {
                ProcessBridgeLog.e(TAG, "lock", e);
                try {
                    this.lock.unlock();
                } catch (Exception e2) {
                    ProcessBridgeLog.e(TAG, "unlock", e2);
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("content://");
        sb2.append(this.mAuthority);
        return checkMultiProcess(context, Uri.parse(sb2.toString())) ? callFromRemote(b8cVarA, objArr) : callInSameProcess(b8cVarA, objArr);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public void checkMainThread() throws BridgeExecuteException {
        ProcessBridgeLog.d(TAG, "ProviderClient checkMainThread");
    }

    public boolean checkMultiProcess(Context context, Uri uri) {
        ProcessBridgeLog.d(TAG, "checkMultiProcess");
        int i = this.mMultiProcess.get();
        if (i >= 0) {
            return i == 1;
        }
        try {
            String myProcessName = ProcessUtil.getMyProcessName(context.getApplicationContext());
            ProviderInfo providerInfoResolveContentProvider = context.getApplicationContext().getPackageManager().resolveContentProvider(uri.getAuthority(), 128);
            if (providerInfoResolveContentProvider != null && !TextUtils.isEmpty(providerInfoResolveContentProvider.processName) && providerInfoResolveContentProvider.processName.equals(myProcessName)) {
                this.mMultiProcess.compareAndSet(-1, 0);
                return false;
            }
        } catch (Exception unused) {
        }
        this.mMultiProcess.compareAndSet(-1, 1);
        return true;
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void checkNullResultType(Object obj, Class cls) throws BridgeExecuteException {
        super.checkNullResultType(obj, cls);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void clearClientMethodInterceptor() {
        super.clearClientMethodInterceptor();
    }

    public String getAuthority() throws BridgeExecuteException {
        if (TextUtils.isEmpty(this.mAuthority)) {
            getPackageAndAuthority(this.mContext);
        }
        return this.mAuthority;
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ Bundle getData() {
        return super.getData();
    }

    public String getTargetClass() {
        return null;
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ boolean removeClientMethodInterceptor(j93 j93Var) {
        return super.removeClientMethodInterceptor(j93Var);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void setDefaultTimeOut(int i) {
        super.setDefaultTimeOut(i);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void setServerFilter(o2i o2iVar) {
        super.setServerFilter(o2iVar);
    }

    public BaseProviderClient(Context context, IBridgeTargetIdentify iBridgeTargetIdentify, Bundle bundle) {
        this.mPackage = null;
        this.mAuthority = null;
        this.mAuthorities = new ArrayList();
        this.defaultAuthorities = null;
        this.mMultiProcess = new AtomicInteger(-1);
        this.mContext = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.mTargetIdentify = iBridgeTargetIdentify;
        this.mData = bundle;
    }
}
