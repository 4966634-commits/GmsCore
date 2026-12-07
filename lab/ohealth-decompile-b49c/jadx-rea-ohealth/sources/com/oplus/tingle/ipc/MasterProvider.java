package com.oplus.tingle.ipc;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.d3f;
import com.oplus.aiunit.vision.kab;
import com.oplus.aiunit.vision.lde;
import com.oplus.aiunit.vision.mz3;
import com.oplus.aiunit.vision.r2b;
import com.oplus.aiunit.vision.x75;
import com.oplus.aiunit.vision.ybo;

/* loaded from: classes12.dex */
public class MasterProvider extends ContentProvider {
    public static Object b() {
        return kab.a();
    }

    public static Object d() {
        return kab.b();
    }

    public final IBinder a() {
        return ybo.a() ? Master.getInstance() : (IBinder) b();
    }

    public final String c() {
        return ybo.a() ? "com.oplus.permission.safe.SECURITY" : (String) d();
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (e()) {
            if ("sendBinder".equals(str)) {
                bundle2.putBinder(mz3.e(), a());
            }
            return bundle2;
        }
        r2b.c("MasterProvider", "<CALL> Calling package : [" + getCallingPackage() + "] have no permission : " + c(), new Object[0]);
        bundle2.putBinder(mz3.e(), null);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    public final boolean e() {
        return x75.e().g() || getContext().checkCallingPermission(c()) == 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        r2b.b("MasterProvider", "Provider onCreate", new Object[0]);
        lde.a().c(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        if (e()) {
            return d3f.h(a());
        }
        r2b.c("MasterProvider", "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : " + c(), new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
