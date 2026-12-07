package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzba;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzno;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.heytap.sporthealth.blib.Consistents;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public final class lns extends tzr {
    public static final String[] i = {"firebase_", "google_", "ga_"};
    public static final String[] j = {"_err"};
    public SecureRandom c;
    public final AtomicLong d;
    public int e;
    public MeasurementManagerFutures f;
    public Boolean g;
    public Integer h;

    public lns(bur burVar) {
        super(burVar);
        this.h = null;
        this.d = new AtomicLong(0L);
    }

    public static Bundle B(List<zzno> list) {
        Bundle bundle = new Bundle();
        if (list != null) {
            for (zzno zznoVar : list) {
                String str = zznoVar.zzd;
                if (str != null) {
                    bundle.putString(zznoVar.zza, str);
                } else {
                    Long l = zznoVar.zzc;
                    if (l != null) {
                        bundle.putLong(zznoVar.zza, l.longValue());
                    } else {
                        Double d = zznoVar.zzf;
                        if (d != null) {
                            bundle.putDouble(zznoVar.zza, d.doubleValue());
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static boolean B0(String str, String str2) {
        return str.equals("*") || Arrays.asList(str.split(Consistents.CONTACT_DOS)).contains(str2);
    }

    public static boolean C0(String str) {
        return B0(cuq.x0.a(null), str);
    }

    public static String E(String str, int i2, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i2) {
            return str;
        }
        if (!z) {
            return null;
        }
        return str.substring(0, str.offsetByCodePoints(0, i2)) + "...";
    }

    public static boolean E0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static void G(Bundle bundle, int i2, String str, Object obj) {
        if (q0(bundle, i2)) {
            bundle.putString("_ev", E(str, 40, true));
            if (obj != null) {
                ise.l(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static boolean G0(String str) {
        ise.f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean I0(String str) {
        for (String str2 : j) {
            if (str2.equals(str)) {
                return false;
            }
        }
        return true;
    }

    public static int L0(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return ("_lgclid".equals(str) || "_gbraid".equals(str) || "_dl_gbraid".equals(str) || "_mr_gbraid".equals(str)) ? 100 : 36;
    }

    @VisibleForTesting
    private static boolean O0(String str) {
        ise.l(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    public static MessageDigest Q0() throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    @WorkerThread
    public static void S(was wasVar, Bundle bundle, boolean z) {
        if (bundle == null || wasVar == null || (bundle.containsKey("_sc") && !z)) {
            if (bundle != null && wasVar == null && z) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = wasVar.a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = wasVar.b;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", wasVar.c);
    }

    public static void T(ins insVar, int i2, String str, String str2, int i3) {
        U(insVar, null, i2, str, str2, i3);
    }

    public static void U(ins insVar, String str, int i2, String str2, String str3, int i3) {
        Bundle bundle = new Bundle();
        q0(bundle, i2);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i2 == 6 || i2 == 7 || i2 == 2) {
            bundle.putLong("_el", i3);
        }
        insVar.b(str, "_err", bundle);
    }

    @TargetApi(30)
    @WorkerThread
    private final boolean U0() throws ExecutionException, InterruptedException, TimeoutException {
        Integer num;
        if (this.g == null) {
            MeasurementManagerFutures measurementManagerFuturesN0 = N0();
            boolean z = false;
            if (measurementManagerFuturesN0 == null) {
                return false;
            }
            Integer num2 = null;
            try {
                num = measurementManagerFuturesN0.getMeasurementApiStatusAsync().get(10000L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z = true;
                        }
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e) {
                        e = e;
                        num2 = num;
                        zzj().G().b("Measurement manager api exception", e);
                        this.g = Boolean.FALSE;
                        num = num2;
                        zzj().F().b("Measurement manager api status result", num);
                        return this.g.booleanValue();
                    }
                }
                this.g = Boolean.valueOf(z);
            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e2) {
                e = e2;
            }
            zzj().F().b("Measurement manager api status result", num);
        }
        return this.g.booleanValue();
    }

    public static boolean Y(Context context) {
        ActivityInfo receiverInfo;
        ise.l(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean Z(Context context, boolean z) {
        ise.l(context);
        return w0(context, "com.google.android.gms.measurement.AppMeasurementJobService");
    }

    public static boolean a0(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static boolean b0(Bundle bundle, int i2) {
        int i3 = 0;
        if (bundle.size() <= i2) {
            return false;
        }
        for (String str : new TreeSet(bundle.keySet())) {
            i3++;
            if (i3 > i2) {
                bundle.remove(str);
            }
        }
        return true;
    }

    public static boolean c0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean h0(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            ise.l(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            return (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) ? !TextUtils.isEmpty(str4) : !str3.equals(str4);
        }
        if (zIsEmpty || !zIsEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static boolean i0(String str, String[] strArr) {
        ise.l(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] l0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList<Bundle> o0(List<zzac> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (zzac zzacVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", zzacVar.zza);
            bundle.putString(TtmlNode.ATTR_TTS_ORIGIN, zzacVar.zzb);
            bundle.putLong("creation_timestamp", zzacVar.zzd);
            bundle.putString("name", zzacVar.zzc.zza);
            a0s.b(bundle, ise.l(zzacVar.zzc.zza()));
            bundle.putBoolean("active", zzacVar.zze);
            String str = zzacVar.zzf;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzbf zzbfVar = zzacVar.zzg;
            if (zzbfVar != null) {
                bundle.putString("timed_out_event_name", zzbfVar.zza);
                zzba zzbaVar = zzbfVar.zzb;
                if (zzbaVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbaVar.zzb());
                }
            }
            bundle.putLong("trigger_timeout", zzacVar.zzh);
            zzbf zzbfVar2 = zzacVar.zzi;
            if (zzbfVar2 != null) {
                bundle.putString("triggered_event_name", zzbfVar2.zza);
                zzba zzbaVar2 = zzbfVar2.zzb;
                if (zzbaVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbaVar2.zzb());
                }
            }
            bundle.putLong("triggered_timestamp", zzacVar.zzc.zzb);
            bundle.putLong("time_to_live", zzacVar.zzj);
            zzbf zzbfVar3 = zzacVar.zzk;
            if (zzbfVar3 != null) {
                bundle.putString("expired_event_name", zzbfVar3.zza);
                zzba zzbaVar3 = zzbfVar3.zzb;
                if (zzbaVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbaVar3.zzb());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean q0(Bundle bundle, int i2) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i2);
        return true;
    }

    public static Bundle[] s0(Object obj) {
        if (obj instanceof Bundle) {
            return new Bundle[]{(Bundle) obj};
        }
        if (obj instanceof Parcelable[]) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            return (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
        }
        if (!(obj instanceof ArrayList)) {
            return null;
        }
        ArrayList arrayList = (ArrayList) obj;
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static long t(long j2, long j3) {
        return (j2 + (j3 * 60000)) / 86400000;
    }

    public static int t0() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    public static long v(zzba zzbaVar) {
        long length = 0;
        if (zzbaVar == null) {
            return 0L;
        }
        Iterator<String> it = zzbaVar.iterator();
        while (it.hasNext()) {
            if (zzbaVar.zzc(it.next()) instanceof Parcelable[]) {
                length += ((Parcelable[]) r3).length;
            }
        }
        return length;
    }

    @VisibleForTesting
    public static long w(byte[] bArr) {
        ise.l(bArr);
        int i2 = 0;
        ise.r(bArr.length > 0);
        long j2 = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j2 += (bArr[length] & 255) << i2;
            i2 += 8;
        }
        return j2;
    }

    public static boolean w0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static Bundle y(Bundle bundle) {
        if (bundle == null) {
            return new Bundle();
        }
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle2.keySet()) {
            Object obj = bundle2.get(str);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str, new Bundle((Bundle) obj));
            } else {
                int i2 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i2 < parcelableArr.length) {
                        if (parcelableArr[i2] instanceof Bundle) {
                            parcelableArr[i2] = new Bundle((Bundle) parcelableArr[i2]);
                        }
                        i2++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i2 < list.size()) {
                        Object obj2 = list.get(i2);
                        if (obj2 instanceof Bundle) {
                            list.set(i2, new Bundle((Bundle) obj2));
                        }
                        i2++;
                    }
                }
            }
        }
        return bundle2;
    }

    public static boolean y0(String str) {
        return B0(cuq.c0.a(null), str);
    }

    public final Bundle A(String str, String str2, Bundle bundle, List<String> list, boolean z) {
        int iK0;
        List<String> list2 = list;
        boolean zI0 = i0(str2, l0s.d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int iB = b().B();
        int i2 = 0;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str3)) {
                iK0 = !z ? K0(str3) : 0;
                if (iK0 == 0) {
                    iK0 = J0(str3);
                }
            } else {
                iK0 = 0;
            }
            if (iK0 != 0) {
                G(bundle2, iK0, str3, iK0 == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int iS = s(str, str2, str3, bundle.get(str3), bundle2, list2, z, zI0);
                if (iS == 17) {
                    G(bundle2, iS, str3, Boolean.FALSE);
                } else if (iS != 0 && !"_ev".equals(str3)) {
                    G(bundle2, iS, iS == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (G0(str3) && (i2 = i2 + 1) > iB) {
                    zzj().C().c("Event can't contain more than " + iB + " params", d().c(str2), d().a(bundle));
                    q0(bundle2, 5);
                    bundle2.remove(str3);
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    @WorkerThread
    public final boolean A0(String str) {
        i();
        if (gwp.a(zza()).a(str) == 0) {
            return true;
        }
        zzj().A().b("Permission not granted", str);
        return false;
    }

    public final zzbf C(String str, String str2, Bundle bundle, String str3, long j2, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (q(str2) != 0) {
            zzj().B().b("Invalid conditional property event name", d().g(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleA = A(str, str2, bundle2, df3.b("_o"), true);
        if (z) {
            bundleA = z(bundleA, str);
        }
        ise.l(bundleA);
        return new zzbf(str2, new zzba(bundleA), str3, j2);
    }

    public final Object D(int i2, Object obj, boolean z, boolean z2, String str) {
        Bundle bundleZ;
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return E(String.valueOf(obj), i2, z);
        }
        if (!z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if ((parcelable instanceof Bundle) && (bundleZ = z((Bundle) parcelable, null)) != null && !bundleZ.isEmpty()) {
                arrayList.add(bundleZ);
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final int D0() {
        if (this.h == null) {
            this.h = Integer.valueOf(com.google.android.gms.common.b.f().a(zza()) / 1000);
        }
        return this.h.intValue();
    }

    public final URL F(long j2, String str, String str2, long j3, String str3) {
        try {
            ise.f(str2);
            ise.f(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", Long.valueOf(j2), Integer.valueOf(D0())), str2, str, Long.valueOf(j3));
            if (str.equals(b().L())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat(SmartXAxisRenderer.STR);
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException | MalformedURLException e) {
            zzj().B().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    @WorkerThread
    public final long F0() {
        i();
        if (!y0(this.a.w().A())) {
            return 0L;
        }
        long j2 = Build.VERSION.SDK_INT < 30 ? 4L : SdkExtensions.getExtensionVersion(30) < 4 ? 8L : t0() < cuq.W.a(null).intValue() ? 16L : 0L;
        if (!A0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j2 |= 2;
        }
        if (j2 == 0 && !U0()) {
            j2 |= 64;
        }
        if (j2 == 0) {
            return 1L;
        }
        return j2;
    }

    @WorkerThread
    public final void H(Bundle bundle, long j2) {
        long j3 = bundle.getLong("_et");
        if (j3 != 0) {
            zzj().G().b("Params already contained engagement", Long.valueOf(j3));
        }
        bundle.putLong("_et", j2 + j3);
    }

    public final boolean H0(String str) {
        List<ResolveInfo> listQueryIntentActivities;
        return (TextUtils.isEmpty(str) || (listQueryIntentActivities = zza().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }

    public final void I(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                f().J(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void J(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            zzj().H().c("Not putting event parameter. Invalid value type. name, type", d().f(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final int J0(String str) {
        if (!r0("event param", str)) {
            return 3;
        }
        if (j0("event param", null, str)) {
            return !e0("event param", 40, str) ? 3 : 0;
        }
        return 14;
    }

    public final void K(zzdd zzddVar, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i2);
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            this.a.zzj().G().b("Error returning int value to wrapper", e);
        }
    }

    public final int K0(String str) {
        if (!x0("event param", str)) {
            return 3;
        }
        if (j0("event param", null, str)) {
            return !e0("event param", 40, str) ? 3 : 0;
        }
        return 14;
    }

    public final void L(zzdd zzddVar, long j2) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j2);
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            this.a.zzj().G().b("Error returning long value to wrapper", e);
        }
    }

    public final void M(zzdd zzddVar, Bundle bundle) {
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            this.a.zzj().G().b("Error returning bundle value to wrapper", e);
        }
    }

    public final long M0() {
        long andIncrement;
        long j2;
        if (this.d.get() != 0) {
            synchronized (this.d) {
                this.d.compareAndSet(-1L, 1L);
                andIncrement = this.d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.d) {
            long jNextLong = new Random(System.nanoTime() ^ zzb().currentTimeMillis()).nextLong();
            int i2 = this.e + 1;
            this.e = i2;
            j2 = jNextLong + i2;
        }
        return j2;
    }

    public final void N(zzdd zzddVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            this.a.zzj().G().b("Error returning string value to wrapper", e);
        }
    }

    public final MeasurementManagerFutures N0() {
        if (this.f == null) {
            this.f = MeasurementManagerFutures.from(zza());
        }
        return this.f;
    }

    public final void O(zzdd zzddVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            this.a.zzj().G().b("Error returning bundle list to wrapper", e);
        }
    }

    public final void P(zzdd zzddVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            this.a.zzj().G().b("Error returning boolean value to wrapper", e);
        }
    }

    public final String P0() {
        byte[] bArr = new byte[16];
        R0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final void Q(zzdd zzddVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzddVar.zza(bundle);
        } catch (RemoteException e) {
            this.a.zzj().G().b("Error returning byte array to wrapper", e);
        }
    }

    public final void R(kmr kmrVar, int i2) {
        int i3 = 0;
        for (String str : new TreeSet(kmrVar.d.keySet())) {
            if (G0(str) && (i3 = i3 + 1) > i2) {
                zzj().C().c("Event can't contain more than " + i2 + " params", d().c(kmrVar.a), d().a(kmrVar.d));
                q0(kmrVar.d, 5);
                kmrVar.d.remove(str);
            }
        }
    }

    @WorkerThread
    public final SecureRandom R0() {
        i();
        if (this.c == null) {
            this.c = new SecureRandom();
        }
        return this.c;
    }

    @WorkerThread
    public final boolean S0() {
        i();
        return F0() == 1;
    }

    public final boolean T0() throws ClassNotFoundException {
        try {
            zza().getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final void V(String str, String str2, String str3, Bundle bundle, List<String> list, boolean z) {
        int iK0;
        int iS;
        List<String> list2 = list;
        if (bundle == null) {
            return;
        }
        int iS2 = b().s();
        int i2 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str4)) {
                iK0 = !z ? K0(str4) : 0;
                if (iK0 == 0) {
                    iK0 = J0(str4);
                }
            } else {
                iK0 = 0;
            }
            if (iK0 != 0) {
                G(bundle, iK0, str4, iK0 == 3 ? str4 : null);
                bundle.remove(str4);
            } else {
                if (c0(bundle.get(str4))) {
                    zzj().H().d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str4);
                    iS = 22;
                } else {
                    iS = s(str, str2, str4, bundle.get(str4), bundle, list2, z, false);
                }
                if (iS != 0 && !"_ev".equals(str4)) {
                    G(bundle, iS, str4, bundle.get(str4));
                    bundle.remove(str4);
                } else if (G0(str4) && !i0(str4, u0s.d)) {
                    i2++;
                    if (!X(231100000, true)) {
                        zzj().C().c("Item array not supported on client's version of Google Play Services (Android Only)", d().c(str2), d().a(bundle));
                        q0(bundle, 23);
                        bundle.remove(str4);
                    } else if (i2 > iS2) {
                        if (dqs.a() && b().o(cuq.A0)) {
                            zzj().C().c("Item can't contain more than " + iS2 + " item-scoped custom params", d().c(str2), d().a(bundle));
                            q0(bundle, 28);
                            bundle.remove(str4);
                        } else {
                            zzj().C().c("Item cannot contain custom parameters", d().c(str2), d().a(bundle));
                            q0(bundle, 23);
                            bundle.remove(str4);
                        }
                    }
                }
            }
            list2 = list;
        }
    }

    public final void W(Parcelable[] parcelableArr, int i2, boolean z) {
        ise.l(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i3 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (G0(str) && !i0(str, u0s.d) && (i3 = i3 + 1) > i2) {
                    if (z) {
                        zzj().C().c("Param can't contain more than " + i2 + " item-scoped custom parameters", d().f(str), d().a(bundle));
                        q0(bundle, 28);
                    } else {
                        zzj().C().c("Param cannot contain item-scoped custom parameters", d().f(str), d().a(bundle));
                        q0(bundle, 23);
                    }
                    bundle.remove(str);
                }
            }
        }
    }

    public final boolean X(int i2, boolean z) {
        Boolean boolR = this.a.E().R();
        if (D0() < i2 / 1000) {
            return (boolR == null || boolR.booleanValue()) ? false : true;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @SuppressLint({"ApplySharedPref"})
    public final boolean d0(String str, double d) {
        try {
            SharedPreferences.Editor editorEdit = zza().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d));
            return editorEdit.commit();
        } catch (RuntimeException e) {
            this.zzj().B().b("Failed to persist Deferred Deep Link. exception", e);
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    public final boolean e0(String str, int i2, String str2) {
        if (str2 == null) {
            zzj().C().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i2) {
            return true;
        }
        zzj().C().d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i2), str2);
        return false;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    public final boolean f0(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (O0(str)) {
                return true;
            }
            if (this.a.m()) {
                zzj().C().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", nkr.q(str));
            }
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (this.a.m()) {
                zzj().C().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        if (O0(str2)) {
            return true;
        }
        zzj().C().b("Invalid admob_app_id. Analytics disabled.", nkr.q(str2));
        return false;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    public final boolean g0(String str, String str2, int i2, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String strValueOf = String.valueOf(obj);
            if (strValueOf.codePointCount(0, strValueOf.length()) > i2) {
                zzj().H().d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.tzr
    @WorkerThread
    public final void j() {
        i();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                zzj().G().a("Utils falling back to Random for random id");
            }
        }
        this.d.set(jNextLong);
    }

    public final boolean j0(String str, String[] strArr, String str2) {
        return k0(str, strArr, null, str2);
    }

    public final boolean k0(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            zzj().C().b("Name is required and can't be null. Type", str);
            return false;
        }
        ise.l(str2);
        for (String str3 : i) {
            if (str2.startsWith(str3)) {
                zzj().C().c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !i0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && i0(str2, strArr2)) {
            return true;
        }
        zzj().C().c("Name is reserved. Type, name", str, str2);
        return false;
    }

    public final int m0(String str) {
        if (!r0("user property", str)) {
            return 6;
        }
        if (j0("user property", p0s.a, str)) {
            return !e0("user property", 24, str) ? 6 : 0;
        }
        return 15;
    }

    public final Object n0(String str, Object obj) {
        if ("_ev".equals(str)) {
            return D(b().r(null, false), obj, true, true, null);
        }
        return D(E0(str) ? b().r(null, false) : b().m(null, false), obj, false, true, null);
    }

    @Override // com.oplus.aiunit.vision.tzr
    public final boolean o() {
        return true;
    }

    public final int p(int i2) {
        return com.google.android.gms.common.b.f().h(zza(), 12451000);
    }

    @VisibleForTesting
    public final boolean p0(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoE = gwp.a(context).e(str, 64);
            if (packageInfoE == null || (signatureArr = packageInfoE.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            this.zzj().B().b("Package name not found", e);
            return true;
        } catch (CertificateException e2) {
            this.zzj().B().b("Error obtaining certificate", e2);
            return true;
        }
    }

    public final int q(String str) {
        if (!r0(NotificationCompat.CATEGORY_EVENT, str)) {
            return 2;
        }
        if (k0(NotificationCompat.CATEGORY_EVENT, l0s.a, l0s.b, str)) {
            return !e0(NotificationCompat.CATEGORY_EVENT, 40, str) ? 2 : 0;
        }
        return 13;
    }

    public final int r(String str, Object obj) {
        return "_ldl".equals(str) ? g0("user property referrer", str, L0(str), obj) : g0("user property", str, L0(str), obj) ? 0 : 7;
    }

    public final boolean r0(String str, String str2) {
        if (str2 == null) {
            zzj().C().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzj().C().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            zzj().C().c("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                zzj().C().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int s(String str, String str2, String str3, Object obj, Bundle bundle, List<String> list, boolean z, boolean z2) {
        int i2;
        int size;
        i();
        int i3 = 0;
        if (!c0(obj)) {
            i2 = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!i0(str3, u0s.c)) {
                return 20;
            }
            if (!this.a.E().b0()) {
                return 25;
            }
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else {
                if (obj instanceof ArrayList) {
                    size = ((ArrayList) obj).size();
                }
                i2 = 0;
            }
            if (size > 200) {
                zzj().H().d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i2 = 17;
            }
        }
        if (g0("param", str3, (E0(str2) || E0(str3)) ? b().r(null, false) : b().m(null, false), obj)) {
            return i2;
        }
        if (!z2) {
            return 4;
        }
        if (obj instanceof Bundle) {
            V(str, str2, str3, (Bundle) obj, list, z);
            return i2;
        }
        if (obj instanceof Parcelable[]) {
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (!(parcelable instanceof Bundle)) {
                    zzj().H().c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                    return 4;
                }
                V(str, str2, str3, (Bundle) parcelable, list, z);
            }
            return i2;
        }
        if (!(obj instanceof ArrayList)) {
            return 4;
        }
        ArrayList arrayList2 = (ArrayList) obj;
        int size2 = arrayList2.size();
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            int i4 = i3 + 1;
            if (!(obj2 instanceof Bundle)) {
                zzj().H().c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : AbstractJsonLexerKt.NULL, str3);
                return 4;
            }
            V(str, str2, str3, (Bundle) obj2, list, z);
            i3 = i4;
        }
        return i2;
    }

    @WorkerThread
    public final long u(Context context, String str) throws NoSuchAlgorithmException {
        i();
        ise.l(context);
        ise.f(str);
        PackageManager packageManager = context.getPackageManager();
        MessageDigest messageDigestQ0 = Q0();
        if (messageDigestQ0 == null) {
            zzj().B().a("Could not get MD5 instance");
            return -1L;
        }
        if (packageManager == null) {
            return 0L;
        }
        try {
            if (p0(context, str)) {
                return 0L;
            }
            Signature[] signatureArr = gwp.a(context).e(zza().getPackageName(), 64).signatures;
            if (signatureArr != null && signatureArr.length > 0) {
                return w(messageDigestQ0.digest(signatureArr[0].toByteArray()));
            }
            zzj().G().a("Could not get signatures");
            return -1L;
        } catch (PackageManager.NameNotFoundException e) {
            zzj().B().b("Package name not found", e);
            return 0L;
        }
    }

    @WorkerThread
    public final long u0(String str) {
        if (zza().getPackageManager() == null) {
            return 0L;
        }
        int i2 = 0;
        try {
            ApplicationInfo applicationInfoC = gwp.a(zza()).c(str, 0);
            if (applicationInfoC != null) {
                i2 = applicationInfoC.targetSdkVersion;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            zzj().E().b("PackageManager failed to find running app: app_id", str);
        }
        return i2;
    }

    public final Object v0(String str, Object obj) {
        return "_ldl".equals(str) ? D(L0(str), obj, true, false, null) : D(L0(str), obj, false, false, null);
    }

    public final Bundle x(Uri uri, boolean z) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String str;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = z ? uri.getQueryParameter("gbraid") : null;
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && ((!z || TextUtils.isEmpty(queryParameter5)) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9))) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (TextUtils.isEmpty(queryParameter)) {
                str = "sfmc_id";
            } else {
                str = "sfmc_id";
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString(CervicalMucusRecord.Sensation.MEDIUM, queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (z && !TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (z && !TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString(DataCollection.CONTENT, queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString(str, queryParameter9);
            }
            return bundle;
        } catch (UnsupportedOperationException e) {
            zzj().G().b("Install referrer url isn't a hierarchical URI", e);
            return null;
        }
    }

    public final boolean x0(String str, String str2) {
        if (str2 == null) {
            zzj().C().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzj().C().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            zzj().C().c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                zzj().C().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final Bundle z(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object objN0 = n0(str2, bundle.get(str2));
                if (objN0 == null) {
                    zzj().H().b("Param value can't be null", d().f(str2));
                } else {
                    J(bundle2, str2, objN0);
                }
            }
        }
        return bundle2;
    }

    public final boolean z0(String str, String str2) {
        if (oss.a() && b().o(cuq.w0) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return b().K().equals(str);
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
