package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.dataShare.StravaActivity;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class d7h {
    public static int h;
    public static PendingIntent i;
    public static final Executor j = new Executor() { // from class: com.oplus.aiunit.vision.f6t
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    public static final Pattern k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    public final Context b;
    public final c4t c;
    public final ScheduledExecutorService d;
    public Messenger f;
    public com.google.android.gms.cloudmessaging.zzd g;
    public final SimpleArrayMap a = new SimpleArrayMap();
    public final Messenger e = new Messenger(new skq(this, Looper.getMainLooper()));

    public d7h(@NonNull Context context) {
        this.b = context;
        this.c = new c4t(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor;
    }

    public static /* synthetic */ nkm e(Bundle bundle) throws Exception {
        return m(bundle) ? mmm.f(null) : mmm.f(bundle);
    }

    public static /* bridge */ /* synthetic */ void g(d7h d7hVar, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new zyq());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof com.google.android.gms.cloudmessaging.zzd) {
                        d7hVar.g = (com.google.android.gms.cloudmessaging.zzd) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        d7hVar.f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        d7hVar.l(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra(StravaActivity.ERROR);
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (d7hVar.a) {
                        for (int i2 = 0; i2 < d7hVar.a.getSize(); i2++) {
                            try {
                                d7hVar.l((String) d7hVar.a.keyAt(i2), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split(XmlReader.SEPERATOR);
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                d7hVar.l(str, intent2.putExtra(StravaActivity.ERROR, strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    public static synchronized String j() {
        int i2;
        i2 = h;
        h = i2 + 1;
        return Integer.toString(i2);
    }

    public static synchronized void k(Context context, Intent intent) {
        try {
            if (i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                i = PendingIntent.getBroadcast(context, 0, intent2, tgq.a);
            }
            intent.putExtra(zzfjs.zzaA, i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    @NonNull
    public nkm<CloudMessage> a() {
        return this.c.a() >= 241100000 ? e2t.b(this.b).d(5, Bundle.EMPTY).i(j, new b74() { // from class: com.oplus.aiunit.vision.djq
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar) {
                Intent intent = (Intent) ((Bundle) nkmVar.l()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
            }
        }) : mmm.e(new IOException(zza.zzb.zzb));
    }

    @NonNull
    public nkm<Void> b(@NonNull CloudMessage cloudMessage) {
        if (this.c.a() < 233700000) {
            return mmm.e(new IOException(zza.zzb.zzb));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", cloudMessage.getMessageId());
        Integer numZza = cloudMessage.zza();
        if (numZza != null) {
            bundle.putInt("google.product_id", numZza.intValue());
        }
        return e2t.b(this.b).c(3, bundle);
    }

    @NonNull
    public nkm<Bundle> c(@NonNull final Bundle bundle) {
        return this.c.a() < 12000000 ? this.c.b() != 0 ? i(bundle).j(j, new b74() { // from class: com.oplus.aiunit.vision.o7t
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar) {
                return this.a.f(bundle, nkmVar);
            }
        }) : mmm.e(new IOException("MISSING_INSTANCEID_SERVICE")) : e2t.b(this.b).d(1, bundle).i(j, new b74() { // from class: com.oplus.aiunit.vision.oiq
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar) throws IOException {
                if (nkmVar.p()) {
                    return (Bundle) nkmVar.l();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(nkmVar.k())));
                }
                throw new IOException(zza.zzb.zzb, nkmVar.k());
            }
        });
    }

    @NonNull
    public nkm<Void> d(boolean z) {
        if (this.c.a() < 241100000) {
            return mmm.e(new IOException(zza.zzb.zzb));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z);
        return e2t.b(this.b).c(4, bundle);
    }

    public final /* synthetic */ nkm f(Bundle bundle, nkm nkmVar) throws Exception {
        return (nkmVar.p() && m((Bundle) nkmVar.l())) ? i(bundle).r(j, new ntl() { // from class: com.oplus.aiunit.vision.j5t
            @Override // com.oplus.aiunit.vision.ntl
            public final nkm a(Object obj) {
                return d7h.e((Bundle) obj);
            }
        }) : nkmVar;
    }

    public final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, nkm nkmVar) {
        synchronized (this.a) {
            this.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @AnyThread
    public final nkm i(Bundle bundle) throws RemoteException {
        final String strJ = j();
        final nlm nlmVar = new nlm();
        synchronized (this.a) {
            this.a.put(strJ, nlmVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.b, intent);
        intent.putExtra("kid", "|ID|" + strJ + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.e);
        if (this.f != null || this.g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.g.zzb(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
        } else if (this.c.b() == 2) {
            this.b.sendBroadcast(intent);
        } else {
            this.b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.d.schedule(new Runnable() { // from class: com.oplus.aiunit.vision.qjq
            @Override // java.lang.Runnable
            public final void run() {
                if (nlmVar.d(new IOException(zza.zzb.zzh))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        nlmVar.a().c(j, new lfd() { // from class: com.oplus.aiunit.vision.ckq
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                this.a.h(strJ, scheduledFutureSchedule, nkmVar);
            }
        });
        return nlmVar.a();
    }

    public final void l(String str, @Nullable Bundle bundle) {
        synchronized (this.a) {
            try {
                nlm nlmVar = (nlm) this.a.remove(str);
                if (nlmVar != null) {
                    nlmVar.c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
