package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class vnr implements ipr {

    @GuardedBy("ConfigurationContentLoader.class")
    public static final Map<Uri, vnr> h = new ArrayMap();
    public static final String[] i = {"key", "value"};
    public final ContentResolver a;
    public final Uri b;
    public final Runnable c;
    public final ContentObserver d;
    public final Object e;
    public volatile Map<String, String> f;

    @GuardedBy("this")
    public final List<tor> g;

    public vnr(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        cor corVar = new cor(this, null);
        this.d = corVar;
        this.e = new Object();
        this.g = new ArrayList();
        jse.s(contentResolver);
        jse.s(uri);
        this.a = contentResolver;
        this.b = uri;
        this.c = runnable;
        contentResolver.registerContentObserver(uri, false, corVar);
    }

    public static vnr a(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        vnr vnrVar;
        synchronized (vnr.class) {
            Map<Uri, vnr> map = h;
            vnrVar = map.get(uri);
            if (vnrVar == null) {
                try {
                    vnr vnrVar2 = new vnr(contentResolver, uri, runnable);
                    try {
                        map.put(uri, vnrVar2);
                    } catch (SecurityException unused) {
                    }
                    vnrVar = vnrVar2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return vnrVar;
    }

    public static synchronized void d() {
        try {
            for (vnr vnrVar : h.values()) {
                vnrVar.a.unregisterContentObserver(vnrVar.d);
            }
            h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Map<String, String> b() {
        Map<String, String> mapF = this.f;
        if (mapF == null) {
            synchronized (this.e) {
                try {
                    mapF = this.f;
                    if (mapF == null) {
                        mapF = f();
                        this.f = mapF;
                    }
                } finally {
                }
            }
        }
        return mapF != null ? mapF : Collections.EMPTY_MAP;
    }

    public final /* synthetic */ Map c() {
        Cursor cursorQuery = this.a.query(this.b, i, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            Map arrayMap = count <= 256 ? new ArrayMap(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                arrayMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return arrayMap;
        } finally {
            cursorQuery.close();
        }
    }

    public final void e() {
        synchronized (this.e) {
            this.f = null;
            this.c.run();
        }
        synchronized (this) {
            try {
                Iterator<tor> it = this.g.iterator();
                while (it.hasNext()) {
                    it.next().zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final Map<String, String> f() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                return (Map) dpr.a(new spr() { // from class: com.oplus.aiunit.vision.mor
                    @Override // com.oplus.aiunit.vision.spr
                    public final Object zza() {
                        return this.a.c();
                    }
                });
            } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                return null;
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    @Override // com.oplus.aiunit.vision.ipr
    public final /* synthetic */ Object zza(String str) {
        return b().get(str);
    }
}
