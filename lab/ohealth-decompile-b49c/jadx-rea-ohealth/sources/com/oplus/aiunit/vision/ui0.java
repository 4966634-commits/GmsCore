package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.provider.BaseColumns;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.GuardedBy;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class ui0 implements BaseColumns {
    public static final String a = (String) b();
    public static final Uri b = Settings.System.getUriFor("video_call");
    public static final Uri c = Settings.System.getUriFor("sip_call");
    public static final String[] d = {"user_preferred_sub1", "user_preferred_sub2"};
    public static final Uri e = Settings.System.getUriFor("mms_notification");
    public static final Uri f = Settings.System.getUriFor("ringtone_sim2");
    public static final Uri g = Settings.System.getUriFor("notification_sim2");
    public static final Uri h = Settings.System.getUriFor("calendar_sound");
    public static final String[] i = {"user_preferred_sub1", "user_preferred_sub2", "user_preferred_sub3"};

    public static final class a {

        @GuardedBy("mLock")
        public final Uri b;
        public final Object a = new Object();

        @GuardedBy("mLock")
        public final ConcurrentHashMap<Integer, ContentProviderClient> c = new ConcurrentHashMap<>();

        public a(Uri uri) {
            this.b = uri;
        }

        public ContentProviderClient a(ContentResolver contentResolver, int i) {
            if (i != -100 && i < 0) {
                Log.e("AppSettings", "Cannot support user id (below zero) : " + i + " . Please use @link [ActivityManager.getCurrentUser] instead.");
                return null;
            }
            synchronized (this.a) {
                try {
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.c.get(Integer.valueOf(i));
                    if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                        contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(b(i).getAuthority());
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            Log.e("AppSettings", "Cannot get correct uri: " + b(i).getAuthority() + " , due to OS VERSION below 11.3");
                            return null;
                        }
                        this.c.put(Integer.valueOf(i), contentProviderClientAcquireUnstableContentProviderClient);
                    }
                    return contentProviderClientAcquireUnstableContentProviderClient;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final Uri b(int i) {
            if (i == -100) {
                return this.b;
            }
            Uri.Builder builderBuildUpon = this.b.buildUpon();
            builderBuildUpon.encodedAuthority("" + i + "@" + this.b.getEncodedAuthority());
            return builderBuildUpon.build();
        }
    }

    public static class b {
        public static final String[] e = {"value"};
        public final Uri a;
        public final a b;
        public final String c;
        public final String d;

        public b(Uri uri, String str, String str2, a aVar) {
            this.a = uri;
            this.c = str;
            this.d = str2;
            this.b = aVar;
        }

        public String a(ContentResolver contentResolver, String str, int i) throws RemoteException {
            ContentProviderClient contentProviderClientA = this.b.a(contentResolver, i);
            if (contentProviderClientA == null) {
                Log.w("AppSettings", "Can't get provider for " + this.a);
                return null;
            }
            if (this.c != null) {
                try {
                    Bundle bundleCall = contentProviderClientA.call(this.c, str, new Bundle());
                    if (bundleCall != null) {
                        return bundleCall.getString("value");
                    }
                } catch (RemoteException unused) {
                }
            }
            try {
                Cursor cursorQuery = contentProviderClientA.query(this.a, e, "name=?", new String[]{str}, null);
                try {
                    if (cursorQuery == null) {
                        Log.w("AppSettings", "Can't get key " + str + " from " + this.a);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    String string = cursorQuery.moveToNext() ? cursorQuery.getString(0) : null;
                    StringBuilder sb = new StringBuilder();
                    sb.append("cache miss [");
                    sb.append(this.a.getLastPathSegment());
                    sb.append("]: ");
                    sb.append(str);
                    sb.append(" = ");
                    sb.append(string == null ? "(null)" : string);
                    Log.v("AppSettings", sb.toString());
                    cursorQuery.close();
                    return string;
                } finally {
                }
            } catch (RemoteException e2) {
                Log.w("AppSettings", "Can't get key " + str + " from " + this.a, e2);
                return null;
            }
        }
    }

    public static class c implements BaseColumns {
        public static Uri a(Uri uri, String str) {
            return Uri.withAppendedPath(uri, str);
        }
    }

    public static final class d extends c {
        public static final String a;
        public static final Uri b;
        public static final a c;
        public static final b d;

        static {
            String str = "content://" + ui0.a + "/secure";
            a = str;
            Uri uri = Uri.parse(str);
            b = uri;
            a aVar = new a(uri);
            c = aVar;
            d = new b(uri, "GET_secure", "PUT_secure", aVar);
        }

        public static int b(ContentResolver contentResolver, String str, int i) {
            String strC = c(contentResolver, str);
            if (strC != null) {
                try {
                    return Integer.parseInt(strC);
                } catch (NumberFormatException e) {
                    Log.e("AppSettings", "Secure getInt has Exception: " + e.getMessage());
                }
            }
            return i;
        }

        public static String c(ContentResolver contentResolver, String str) {
            return d(contentResolver, str, -100);
        }

        public static String d(ContentResolver contentResolver, String str, int i) {
            return d.a(contentResolver, str, i);
        }

        public static Uri e(String str) {
            return c.a(b, str);
        }
    }

    public static Object b() {
        return dod.a ? "com.oplus.appplatform.settings" : vi0.a();
    }
}
