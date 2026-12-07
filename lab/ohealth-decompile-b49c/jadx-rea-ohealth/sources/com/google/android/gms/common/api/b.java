package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.zacm;
import com.oplus.aiunit.vision.acq;
import com.oplus.aiunit.vision.bdq;
import com.oplus.aiunit.vision.bg0;
import com.oplus.aiunit.vision.e7l;
import com.oplus.aiunit.vision.hr0;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.lrg;
import com.oplus.aiunit.vision.m93;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.rvc;
import com.oplus.aiunit.vision.sf0;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uh8;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.vcq;
import com.oplus.aiunit.vision.x1o;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class b<O extends a.d> implements d<O> {

    @NonNull
    protected final uh8 zaa;
    private final Context zab;

    @Nullable
    private final String zac;

    @Nullable
    private final hr0 zad;
    private final com.google.android.gms.common.api.a zae;
    private final a.d zaf;
    private final bg0 zag;
    private final Looper zah;
    private final int zai;
    private final c zaj;
    private final e7l zak;

    public static class a {

        @NonNull
        public static final a c = new C0200a().a();

        @NonNull
        public final e7l a;

        @NonNull
        public final Looper b;

        /* renamed from: com.google.android.gms.common.api.b$a$a, reason: collision with other inner class name */
        public static class C0200a {
            public e7l a;
            public Looper b;

            /* JADX WARN: Multi-variable type inference failed */
            @NonNull
            public a a() {
                if (this.a == null) {
                    this.a = new sf0();
                }
                if (this.b == null) {
                    this.b = Looper.getMainLooper();
                }
                return new a(this.a, null, this.b, 0 == true ? 1 : 0);
            }

            @NonNull
            public C0200a b(@NonNull Looper looper) {
                ise.m(looper, "Looper must not be null.");
                this.b = looper;
                return this;
            }

            @NonNull
            public C0200a c(@NonNull e7l e7lVar) {
                ise.m(e7lVar, "StatusExceptionMapper must not be null.");
                this.a = e7lVar;
                return this;
            }
        }

        public a(e7l e7lVar, Account account, Looper looper) {
            this.a = e7lVar;
            this.b = looper;
        }

        public /* synthetic */ a(e7l e7lVar, Account account, Looper looper, byte[] bArr) {
            this(e7lVar, null, looper);
        }
    }

    @MainThread
    public b(@NonNull Activity activity, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o, @NonNull a aVar2) {
        this(activity, activity, aVar, o, aVar2);
    }

    private final com.google.android.gms.common.api.internal.a zad(int i, @NonNull com.google.android.gms.common.api.internal.a aVar) {
        aVar.zak();
        this.zaa.v(this, i, aVar);
        return aVar;
    }

    private final nkm zae(int i, @NonNull okm okmVar) {
        nlm nlmVar = new nlm();
        this.zaa.w(this, i, okmVar, nlmVar, this.zak);
        return nlmVar.a();
    }

    @NonNull
    public c asGoogleApiClient() {
        return this.zaj;
    }

    @NonNull
    public m93.a createClientSettingsBuilder() {
        GoogleSignInAccount googleSignInAccount;
        GoogleSignInAccount googleSignInAccount2;
        m93.a aVar = new m93.a();
        a.d dVar = this.zaf;
        boolean z = dVar instanceof a.d.b;
        aVar.c((!z || (googleSignInAccount2 = ((a.d.b) dVar).getGoogleSignInAccount()) == null) ? dVar instanceof a.d.InterfaceC0198a ? ((a.d.InterfaceC0198a) dVar).getAccount() : null : googleSignInAccount2.getAccount());
        Set<Scope> requestedScopes = (!z || (googleSignInAccount = ((a.d.b) dVar).getGoogleSignInAccount()) == null) ? Collections.EMPTY_SET : googleSignInAccount.getRequestedScopes();
        aVar.d(requestedScopes);
        Context context = this.zab;
        aVar.e(context.getClass().getName());
        aVar.b(context.getPackageName());
        return aVar;
    }

    @NonNull
    public nkm<Boolean> disconnectService() {
        return this.zaa.u(this);
    }

    @NonNull
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.a<? extends p2h, A>> T doBestEffortWrite(@NonNull T t) {
        zad(2, t);
        return t;
    }

    @NonNull
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.a<? extends p2h, A>> T doRead(@NonNull T t) {
        zad(0, t);
        return t;
    }

    @NonNull
    @Deprecated
    public <A extends a.b, T extends lrg<A, ?>, U extends x1o<A, ?>> nkm<Void> doRegisterEventListener(@NonNull T t, @NonNull U u) {
        ise.l(t);
        ise.l(u);
        ise.m(t.getListenerKey(), "Listener has already been released.");
        ise.m(u.getListenerKey(), "Listener has already been released.");
        ise.b(icd.a(t.getListenerKey(), u.getListenerKey()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.zaa.y(this, t, u, new Runnable() { // from class: com.oplus.aiunit.vision.ecq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
            }
        });
    }

    @NonNull
    public nkm<Boolean> doUnregisterEventListener(@NonNull twa.a<?> aVar) {
        return doUnregisterEventListener(aVar, 0);
    }

    @NonNull
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.a<? extends p2h, A>> T doWrite(@NonNull T t) {
        zad(1, t);
        return t;
    }

    @Nullable
    public String getApiFallbackAttributionTag(@NonNull Context context) {
        return null;
    }

    @Override // com.google.android.gms.common.api.d
    @NonNull
    public final bg0<O> getApiKey() {
        return this.zag;
    }

    @NonNull
    public O getApiOptions() {
        return (O) this.zaf;
    }

    @NonNull
    public Context getApplicationContext() {
        return this.zab;
    }

    @Nullable
    public String getContextAttributionTag() {
        return this.zac;
    }

    @Nullable
    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    @NonNull
    public Looper getLooper() {
        return this.zah;
    }

    @NonNull
    public <L> twa<L> registerListener(@NonNull L l, @NonNull String str) {
        return uwa.a(l, this.zah, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public final a.f zaa(Looper looper, vcq vcqVar) {
        m93 m93VarA = createClientSettingsBuilder().a();
        a.f fVarBuildClient = ((a.AbstractC0197a) ise.l(this.zae.a())).buildClient(this.zab, looper, m93VarA, (m93) this.zaf, (c.a) vcqVar, (c.b) vcqVar);
        hr0 hr0Var = this.zad;
        if (hr0Var != null && (fVarBuildClient instanceof com.google.android.gms.common.internal.a)) {
            ((com.google.android.gms.common.internal.a) fVarBuildClient).setAttributionSourceWrapper(hr0Var);
            return fVarBuildClient;
        }
        if (hr0Var != null && (fVarBuildClient instanceof rvc)) {
            ((rvc) fVarBuildClient).d(hr0Var);
            return fVarBuildClient;
        }
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (fVarBuildClient instanceof com.google.android.gms.common.internal.a)) {
            ((com.google.android.gms.common.internal.a) fVarBuildClient).setAttributionTag(contextAttributionTag);
        }
        if (contextAttributionTag != null && (fVarBuildClient instanceof rvc)) {
            ((rvc) fVarBuildClient).c(contextAttributionTag);
        }
        return fVarBuildClient;
    }

    public final int zab() {
        return this.zai;
    }

    public final zacm zac(Context context, Handler handler) {
        return new zacm(context, handler, createClientSettingsBuilder().a());
    }

    @Deprecated
    public b(@NonNull Activity activity, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o, @NonNull e7l e7lVar) {
        a.C0200a c0200a = new a.C0200a();
        c0200a.c(e7lVar);
        c0200a.b(activity.getMainLooper());
        this(activity, (com.google.android.gms.common.api.a) aVar, (a.d) o, c0200a.a());
    }

    @NonNull
    public <TResult, A extends a.b> nkm<TResult> doBestEffortWrite(@NonNull okm<A, TResult> okmVar) {
        return zae(2, okmVar);
    }

    @NonNull
    public <TResult, A extends a.b> nkm<TResult> doRead(@NonNull okm<A, TResult> okmVar) {
        return zae(0, okmVar);
    }

    @NonNull
    public nkm<Boolean> doUnregisterEventListener(@NonNull twa.a<?> aVar, int i) {
        ise.m(aVar, "Listener key cannot be null.");
        return this.zaa.z(this, aVar, i);
    }

    @NonNull
    public <TResult, A extends a.b> nkm<TResult> doWrite(@NonNull okm<A, TResult> okmVar) {
        return zae(1, okmVar);
    }

    private b(@NonNull Context context, @Nullable Activity activity, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        String apiFallbackAttributionTag;
        ise.m(context, "Null context is not permitted.");
        ise.m(aVar, "Api must not be null.");
        ise.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) ise.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.zab = context2;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            apiFallbackAttributionTag = ContextCompat.getAttributionTag(context);
        } else {
            apiFallbackAttributionTag = getApiFallbackAttributionTag(context);
        }
        this.zac = apiFallbackAttributionTag;
        this.zad = i >= 31 ? new hr0(context.getAttributionSource()) : null;
        this.zae = aVar;
        this.zaf = dVar;
        this.zah = aVar2.b;
        bg0 bg0VarA = bg0.a(aVar, dVar, apiFallbackAttributionTag);
        this.zag = bg0VarA;
        this.zaj = new bdq(this);
        uh8 uh8VarN = uh8.n(context2);
        this.zaa = uh8VarN;
        this.zai = uh8VarN.o();
        this.zak = aVar2.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            acq.t(activity, uh8VarN, bg0VarA);
        }
        uh8VarN.p(this);
    }

    @NonNull
    public <A extends a.b> nkm<Void> doRegisterEventListener(@NonNull prg<A, ?> prgVar) {
        ise.l(prgVar);
        ise.m(prgVar.a.getListenerKey(), "Listener has already been released.");
        x1o x1oVar = prgVar.b;
        ise.m(x1oVar.getListenerKey(), "Listener has already been released.");
        return this.zaa.y(this, prgVar.a, x1oVar, prgVar.c);
    }

    public b(@NonNull Context context, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o, @NonNull a aVar2) {
        this(context, null, aVar, o, aVar2);
    }

    @Deprecated
    public b(@NonNull Context context, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o, @NonNull e7l e7lVar) {
        a.C0200a c0200a = new a.C0200a();
        c0200a.c(e7lVar);
        this(context, aVar, o, c0200a.a());
    }
}
