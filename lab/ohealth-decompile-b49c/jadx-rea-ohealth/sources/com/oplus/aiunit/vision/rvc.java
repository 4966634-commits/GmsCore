package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.a;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes3.dex */
public final class rvc implements a.f, ServiceConnection {

    @Nullable
    public final String i;

    @Nullable
    public final String j;

    @Nullable
    public final ComponentName k;
    public final Context l;
    public final kx3 m;
    public final Handler n;
    public final mfd o;

    @Nullable
    public IBinder p;
    public boolean q;

    @Nullable
    public String r;

    @Nullable
    public String s;

    @Nullable
    public hr0 t;

    public final /* synthetic */ void a() {
        this.q = false;
        this.p = null;
        g("Disconnected.");
        this.m.onConnectionSuspended(1);
    }

    public final void c(@Nullable String str) {
        this.s = str;
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final void connect(@NonNull a.c cVar) {
        f();
        g("Connect started.");
        if (isConnected()) {
            try {
                disconnect("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.k;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.i).setAction(this.j);
            }
            boolean zBindService = this.l.bindService(intent, this, sg8.a());
            this.q = zBindService;
            if (!zBindService) {
                this.p = null;
                this.o.onConnectionFailed(new ConnectionResult(16));
            }
            g("Finished connect.");
        } catch (SecurityException e) {
            this.q = false;
            this.p = null;
            throw e;
        }
    }

    public final void d(@Nullable hr0 hr0Var) {
        this.t = hr0Var;
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final void disconnect() {
        f();
        g("Disconnect called.");
        try {
            this.l.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.q = false;
        this.p = null;
    }

    public final /* synthetic */ void e(IBinder iBinder) {
        this.q = false;
        this.p = iBinder;
        g("Connected.");
        this.m.onConnected(new Bundle());
    }

    @WorkerThread
    public final void f() {
        if (Thread.currentThread() != this.n.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    public final void g(String str) {
        String.valueOf(this.p);
        String.valueOf(this.q);
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public final Feature[] getAvailableFeatures() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public final String getEndpointPackageName() {
        String str = this.i;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.k;
        ise.l(componentName);
        return componentName.getPackageName();
    }

    @Override // com.google.android.gms.common.api.a.f
    @Nullable
    public final String getLastDisconnectMessage() {
        return this.r;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void getRemoteService(@Nullable IAccountAccessor iAccountAccessor, @Nullable Set<Scope> set) {
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public final Set<Scope> getScopesForConnectionlessNonSignIn() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final boolean isConnected() {
        f();
        return this.p != null;
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final boolean isConnecting() {
        f();
        return this.q;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull final IBinder iBinder) {
        this.n.post(new Runnable() { // from class: com.oplus.aiunit.vision.pdq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.i.e(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
        this.n.post(new Runnable() { // from class: com.oplus.aiunit.vision.odq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.i.a();
            }
        });
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void onUserSignOut(@NonNull a.e eVar) {
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean requiresGooglePlayServices() {
        return false;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean requiresSignIn() {
        return false;
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final void disconnect(@NonNull String str) {
        f();
        this.r = str;
        disconnect();
    }
}
