package com.heytap.epona.ipc.remote;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.db6;
import com.oplus.aiunit.vision.e3f;
import com.oplus.aiunit.vision.o2b;
import com.oplus.aiunit.vision.w75;
import java.util.List;

/* loaded from: classes8.dex */
public class DispatcherProvider extends ContentProvider {
    public final Bundle a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE", db6.c().b(bundle.getString("com.heytap.epona.Dispatcher.TRANSFER_KEY")));
        }
        return bundle2;
    }

    public final boolean b() {
        return w75.e().g() || getContext().checkCallingPermission("com.oppo.permission.safe.SECURITY") == 0;
    }

    public final Bundle c(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putBoolean("REGISTER_TRANSFER_RESULT", db6.c().d(bundle.getString("com.heytap.epona.Dispatcher.TRANSFER_KEY"), bundle.getBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE"), str));
        }
        return bundle2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    @Override // android.content.ContentProvider
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        char c = 0;
        if (!b()) {
            o2b.c("DispatcherProvider", "<CALL> Calling package : [" + getCallingPackage() + "] have no permission : com.oppo.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        str.getClass();
        switch (str.hashCode()) {
            case -388087951:
                if (!str.equals("com.heytap.epona.Dispatcher.REGISTER_TRANSFER")) {
                    c = 65535;
                    break;
                }
                break;
            case 272846363:
                if (str.equals("com.heytap.epona.Dispatcher.FIND_TRANSFER")) {
                    c = 1;
                    break;
                }
                break;
            case 581077383:
                if (str.equals("com.heytap.epona.Dispatcher.REMOTE_SNAPSHOT")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return c(bundle, getCallingPackage());
            case 1:
                return a(bundle);
            case 2:
                return d();
            default:
                return super.call(str, str2, bundle);
        }
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putString("REMOTE_SNAPSHOT", db6.c().e());
        return bundle;
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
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
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        if (!b()) {
            o2b.c("DispatcherProvider", "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : com.oppo.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.size() <= 0) {
            o2b.c("DispatcherProvider", "Could not find the uri : " + uri, new Object[0]);
        } else {
            if ("find_transfer".equals(pathSegments.get(0))) {
                Bundle bundle = new Bundle();
                if (pathSegments.size() > 1) {
                    bundle.putBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE", db6.c().b(pathSegments.get(1)));
                    return e3f.h(bundle);
                }
                o2b.c("DispatcherProvider", "Get ComponentName error : " + uri, new Object[0]);
                return null;
            }
            o2b.c("DispatcherProvider", "The path is not /find_transfer : " + pathSegments.get(0), new Object[0]);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
