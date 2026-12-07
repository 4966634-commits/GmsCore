package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.measurement.zzgg;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class lmr implements skr {
    public final AtomicBoolean a = new AtomicBoolean();

    @Nullable
    @GuardedBy("this")
    public HashMap<String, String> b = null;

    @GuardedBy("this")
    public final HashMap<String, Boolean> c = new HashMap<>(16, 1.0f);

    @GuardedBy("this")
    public final HashMap<String, Integer> d = new HashMap<>(16, 1.0f);

    @GuardedBy("this")
    public final HashMap<String, Long> e = new HashMap<>(16, 1.0f);

    @GuardedBy("this")
    public final HashMap<String, Float> f = new HashMap<>(16, 1.0f);

    @Nullable
    @GuardedBy("this")
    public Object g = null;

    @GuardedBy("this")
    public boolean h = false;

    @GuardedBy("this")
    public String[] i = new String[0];
    public final xmr j = new mmr();

    @Override // com.oplus.aiunit.vision.skr
    @Nullable
    public final String a(@Nullable ContentResolver contentResolver, String str, @Nullable String str2) {
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.a.set(false);
                    this.b = new HashMap<>(16, 1.0f);
                    this.g = new Object();
                    contentResolver.registerContentObserver(dkr.a, true, new rmr(this, null));
                } else if (this.a.getAndSet(false)) {
                    this.b.clear();
                    this.c.clear();
                    this.d.clear();
                    this.e.clear();
                    this.f.clear();
                    this.g = new Object();
                    this.h = false;
                }
                Object obj = this.g;
                if (this.b.containsKey(str)) {
                    String str3 = this.b.get(str);
                    return str3 != null ? str3 : null;
                }
                for (String str4 : this.i) {
                    if (str.startsWith(str4)) {
                        if (!this.h) {
                            try {
                                HashMap<String, String> map = (HashMap) this.j.b(contentResolver, this.i, new gnr() { // from class: com.oplus.aiunit.vision.zkr
                                    @Override // com.oplus.aiunit.vision.gnr
                                    public final Map zza(int i) {
                                        return new HashMap(i, 1.0f);
                                    }
                                });
                                if (!map.isEmpty()) {
                                    Set<String> setKeySet = map.keySet();
                                    setKeySet.removeAll(this.c.keySet());
                                    setKeySet.removeAll(this.d.keySet());
                                    setKeySet.removeAll(this.e.keySet());
                                    setKeySet.removeAll(this.f.keySet());
                                }
                                if (!map.isEmpty()) {
                                    if (this.b.isEmpty()) {
                                        this.b = map;
                                    } else {
                                        this.b.putAll(map);
                                    }
                                }
                                this.h = true;
                            } catch (zzgg unused) {
                            }
                            if (this.b.containsKey(str)) {
                                String str5 = this.b.get(str);
                                return str5 != null ? str5 : null;
                            }
                        }
                        return null;
                    }
                }
                try {
                    String strA = this.j.a(contentResolver, str);
                    if (strA != null && strA.equals(null)) {
                        strA = null;
                    }
                    synchronized (this) {
                        try {
                            if (obj == this.g) {
                                this.b.put(str, strA);
                            }
                        } finally {
                        }
                    }
                    if (strA != null) {
                        return strA;
                    }
                    return null;
                } catch (zzgg unused2) {
                    return null;
                }
            } finally {
            }
        }
    }
}
