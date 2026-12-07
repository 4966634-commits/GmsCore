package com.oplus.nearx.track.internal.storage.data;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.uqn;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;

/* loaded from: classes12.dex */
public class EventContentProvider extends BaseStorageProvider {
    public static final UriMatcher j = new UriMatcher(-1);
    public uqn i;

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        try {
            j.match(uri);
            return 0;
        } catch (Exception e) {
            upn.b().c("EventContentProvider", e.toString(), null, new Object[0]);
            return 0;
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (contentValues != null && contentValues.size() != 0) {
            try {
                return this.i.b(j.match(uri), uri, contentValues);
            } catch (Exception e) {
                upn.b().c("EventContentProvider", e.toString(), null, new Object[0]);
            }
        }
        return uri;
    }

    @Override // com.oplus.nearx.track.internal.storage.BaseStorageProvider, android.content.ContentProvider
    public boolean onCreate() {
        String packageName;
        super.onCreate();
        try {
            Context context = getContext();
            if (context == null) {
                return true;
            }
            try {
                packageName = context.getApplicationContext().getPackageName();
            } catch (UnsupportedOperationException unused) {
                packageName = "com.oplus.track.demo.test";
            }
            uqn uqnVar = new uqn(context);
            this.i = uqnVar;
            uqnVar.a(j, packageName + ".EventContentProvider");
            return true;
        } catch (Exception e) {
            upn.b().c("EventContentProvider", e.toString(), null, new Object[0]);
            return true;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            return this.i.c(j.match(uri), uri);
        } catch (Exception e) {
            upn.b().c("EventContentProvider", e.toString(), null, new Object[0]);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
