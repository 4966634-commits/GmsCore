package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.databaseengine.apiv3.data.Element;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.ii8;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.ndq;
import com.oplus.aiunit.vision.oeq;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.yo8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* loaded from: classes3.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements a.d, a.d.InterfaceC0199d, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    @NonNull
    public static final GoogleSignInOptions DEFAULT_GAMES_SIGN_IN;

    @NonNull
    public static final GoogleSignInOptions DEFAULT_SIGN_IN;

    @NonNull
    @VisibleForTesting
    public static final Scope zaa = new Scope("profile");

    @NonNull
    @VisibleForTesting
    public static final Scope zab = new Scope(NotificationCompat.CATEGORY_EMAIL);

    @NonNull
    @VisibleForTesting
    public static final Scope zac = new Scope(Element.ELEMENT_NAME_OPENID);

    @NonNull
    @VisibleForTesting
    public static final Scope zad;

    @NonNull
    @VisibleForTesting
    public static final Scope zae;
    private static final Comparator zaq;
    final int zaf;
    private final ArrayList zag;

    @Nullable
    private Account zah;
    private boolean zai;
    private final boolean zaj;
    private final boolean zak;

    @Nullable
    private String zal;

    @Nullable
    private String zam;
    private ArrayList zan;

    @Nullable
    private String zao;
    private Map zap;

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        zad = scope;
        zae = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.c();
        aVar.d();
        DEFAULT_SIGN_IN = aVar.b();
        a aVar2 = new a();
        aVar2.e(scope, new Scope[0]);
        DEFAULT_GAMES_SIGN_IN = aVar2.b();
        CREATOR = new oeq();
        zaq = new ndq();
    }

    public /* synthetic */ GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map map, String str3, byte[] bArr) {
        this(3, arrayList, account, z, z2, z3, str, str2, map, str3);
    }

    @Nullable
    public static GoogleSignInOptions zaa(@Nullable String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        String strOptString = jSONObject.has(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY) ? jSONObject.optString(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY) : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map zam(@Nullable List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.getType()), googleSignInOptionsExtensionParcelable);
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050 A[Catch: ClassCastException -> 0x008e, TryCatch #0 {ClassCastException -> 0x008e, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0033, B:17:0x0037, B:22:0x0048, B:24:0x0050, B:30:0x0068, B:32:0x0070, B:34:0x0078, B:36:0x0080, B:27:0x005b, B:20:0x003e), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b A[Catch: ClassCastException -> 0x008e, TryCatch #0 {ClassCastException -> 0x008e, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0033, B:17:0x0037, B:22:0x0048, B:24:0x0050, B:30:0x0068, B:32:0x0070, B:34:0x0078, B:36:0x0080, B:27:0x005b, B:20:0x003e), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.zan.isEmpty() && googleSignInOptions.zan.isEmpty()) {
                ArrayList arrayList = this.zag;
                if (arrayList.size() == googleSignInOptions.getScopes().size() && arrayList.containsAll(googleSignInOptions.getScopes())) {
                    Account account = this.zah;
                    if (account == null) {
                        if (googleSignInOptions.getAccount() == null) {
                            if (TextUtils.isEmpty(this.zal)) {
                                if (this.zal.equals(googleSignInOptions.getServerClientId())) {
                                    if (this.zak == googleSignInOptions.isForceCodeForRefreshToken()) {
                                        if (!TextUtils.equals(this.zao, googleSignInOptions.getLogSessionId())) {
                                        }
                                    }
                                }
                            } else if (TextUtils.isEmpty(googleSignInOptions.getServerClientId())) {
                                if (this.zak == googleSignInOptions.isForceCodeForRefreshToken() && this.zai == googleSignInOptions.isIdTokenRequested() && this.zaj == googleSignInOptions.isServerAuthCodeRequested()) {
                                    if (!TextUtils.equals(this.zao, googleSignInOptions.getLogSessionId())) {
                                        return true;
                                    }
                                }
                            }
                        }
                    } else if (account.equals(googleSignInOptions.getAccount())) {
                        if (TextUtils.isEmpty(this.zal)) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    @Nullable
    public Account getAccount() {
        return this.zah;
    }

    @NonNull
    public ArrayList<GoogleSignInOptionsExtensionParcelable> getExtensions() {
        return this.zan;
    }

    @Nullable
    public String getLogSessionId() {
        return this.zao;
    }

    @NonNull
    public Scope[] getScopeArray() {
        ArrayList arrayList = this.zag;
        return (Scope[]) arrayList.toArray(new Scope[arrayList.size()]);
    }

    @NonNull
    public ArrayList<Scope> getScopes() {
        return new ArrayList<>(this.zag);
    }

    @Nullable
    public String getServerClientId() {
        return this.zal;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.zag;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((Scope) arrayList2.get(i)).getScopeUri());
        }
        Collections.sort(arrayList);
        yo8 yo8Var = new yo8();
        yo8Var.a(arrayList);
        yo8Var.a(this.zah);
        yo8Var.a(this.zal);
        yo8Var.c(this.zak);
        yo8Var.c(this.zai);
        yo8Var.c(this.zaj);
        yo8Var.a(this.zao);
        return yo8Var.b();
    }

    public boolean isForceCodeForRefreshToken() {
        return this.zak;
    }

    public boolean isIdTokenRequested() {
        return this.zai;
    }

    public boolean isServerAuthCodeRequested() {
        return this.zaj;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.zaf;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.L(parcel, 2, getScopes(), false);
        xoh.F(parcel, 3, getAccount(), i, false);
        xoh.g(parcel, 4, isIdTokenRequested());
        xoh.g(parcel, 5, isServerAuthCodeRequested());
        xoh.g(parcel, 6, isForceCodeForRefreshToken());
        xoh.H(parcel, 7, getServerClientId(), false);
        xoh.H(parcel, 8, this.zam, false);
        xoh.L(parcel, 9, getExtensions(), false);
        xoh.H(parcel, 10, getLogSessionId(), false);
        xoh.b(parcel, iA);
    }

    @NonNull
    public final String zab() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = this.zag;
            Collections.sort(arrayList, zaq);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Scope) it.next()).getScopeUri());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.zah;
            if (account != null) {
                jSONObject.put(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, account.name);
            }
            jSONObject.put("idTokenRequested", this.zai);
            jSONObject.put("forceCodeForRefreshToken", this.zak);
            jSONObject.put("serverAuthRequested", this.zaj);
            if (!TextUtils.isEmpty(this.zal)) {
                jSONObject.put("serverClientId", this.zal);
            }
            if (!TextUtils.isEmpty(this.zam)) {
                jSONObject.put("hostedDomain", this.zam);
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public final /* synthetic */ ArrayList zad() {
        return this.zag;
    }

    public final /* synthetic */ Account zae() {
        return this.zah;
    }

    public final /* synthetic */ boolean zaf() {
        return this.zai;
    }

    public final /* synthetic */ boolean zag() {
        return this.zaj;
    }

    public final /* synthetic */ boolean zah() {
        return this.zak;
    }

    public final /* synthetic */ String zai() {
        return this.zal;
    }

    public final /* synthetic */ String zaj() {
        return this.zam;
    }

    public final /* synthetic */ ArrayList zak() {
        return this.zan;
    }

    public final /* synthetic */ String zal() {
        return this.zao;
    }

    @Deprecated
    public static final class a {
        public Set a;
        public boolean b;
        public boolean c;
        public boolean d;

        @Nullable
        public String e;

        @Nullable
        public Account f;

        @Nullable
        public String g;
        public Map h;

        @Nullable
        public String i;

        public a() {
            this.a = new HashSet();
            this.h = new HashMap();
        }

        @NonNull
        public a a(@NonNull ii8 ii8Var) {
            if (this.h.containsKey(Integer.valueOf(ii8Var.a()))) {
                throw new IllegalStateException("Only one extension per type may be added");
            }
            List<Scope> listB = ii8Var.b();
            if (listB != null) {
                this.a.addAll(listB);
            }
            this.h.put(Integer.valueOf(ii8Var.a()), new GoogleSignInOptionsExtensionParcelable(ii8Var));
            return this;
        }

        @NonNull
        public GoogleSignInOptions b() {
            if (this.a.contains(GoogleSignInOptions.zae)) {
                Set set = this.a;
                Scope scope = GoogleSignInOptions.zad;
                if (set.contains(scope)) {
                    this.a.remove(scope);
                }
            }
            if (this.d && (this.f == null || !this.a.isEmpty())) {
                c();
            }
            return new GoogleSignInOptions(3, new ArrayList(this.a), this.f, this.d, this.b, this.c, this.e, this.g, this.h, this.i, null);
        }

        @NonNull
        public a c() {
            this.a.add(GoogleSignInOptions.zac);
            return this;
        }

        @NonNull
        public a d() {
            this.a.add(GoogleSignInOptions.zaa);
            return this;
        }

        @NonNull
        public a e(@NonNull Scope scope, @NonNull Scope... scopeArr) {
            this.a.add(scope);
            this.a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        @NonNull
        public a f(@NonNull String str) {
            this.i = str;
            return this;
        }

        public a(@NonNull GoogleSignInOptions googleSignInOptions) {
            this.a = new HashSet();
            this.h = new HashMap();
            ise.l(googleSignInOptions);
            this.a = new HashSet(googleSignInOptions.zad());
            this.b = googleSignInOptions.zag();
            this.c = googleSignInOptions.zah();
            this.d = googleSignInOptions.zaf();
            this.e = googleSignInOptions.zai();
            this.f = googleSignInOptions.zae();
            this.g = googleSignInOptions.zaj();
            this.h = GoogleSignInOptions.zam(googleSignInOptions.zak());
            this.i = googleSignInOptions.zal();
        }
    }

    public GoogleSignInOptions(int i, ArrayList arrayList, @Nullable Account account, boolean z, boolean z2, boolean z3, @Nullable String str, @Nullable String str2, ArrayList arrayList2, @Nullable String str3) {
        this(i, arrayList, account, z, z2, z3, str, str2, zam(arrayList2), str3);
    }

    private GoogleSignInOptions(int i, ArrayList arrayList, @Nullable Account account, boolean z, boolean z2, boolean z3, @Nullable String str, @Nullable String str2, Map map, @Nullable String str3) {
        this.zaf = i;
        this.zag = arrayList;
        this.zah = account;
        this.zai = z;
        this.zaj = z2;
        this.zak = z3;
        this.zal = str;
        this.zam = str2;
        this.zan = new ArrayList(map.values());
        this.zap = map;
        this.zao = str3;
    }
}
