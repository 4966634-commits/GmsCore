package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes8.dex */
public class bpb {
    public static ContentResolver b = jf8.a().getContentResolver();
    public srb a;

    public <T extends MediaStore.MediaColumns> bpb(Class<T> cls, srb srbVar) {
        lse.b(cls);
        lse.b(srbVar);
        this.a = srbVar;
    }

    public static ParcelFileDescriptor c(Uri uri) {
        return d(uri, "rw");
    }

    public static ParcelFileDescriptor d(Uri uri, String str) {
        try {
            return b.openFileDescriptor(uri, str);
        } catch (FileNotFoundException e) {
            f2b.c("MediaFile", "openFileDescriptor: " + e.getMessage());
            b.delete(uri, null, null);
            return null;
        }
    }

    public Uri a() {
        f2b.c("MediaFile", "create");
        return b.insert(this.a.a(), this.a.b());
    }

    public int b() {
        String[] strArr;
        StringBuilder sb = new StringBuilder();
        ContentValues contentValuesB = this.a.b();
        Set<String> setKeySet = contentValuesB.keySet();
        ArrayList arrayList = new ArrayList();
        int size = setKeySet.size();
        String[] strArr2 = new String[size];
        setKeySet.toArray(strArr2);
        for (int i = 0; i < size; i++) {
            if (i == size - 1) {
                sb.append(strArr2[i] + "=?");
            } else {
                sb.append(strArr2[i] + "=? and ");
            }
            arrayList.add(contentValuesB.getAsString(strArr2[i]));
        }
        if (arrayList.size() > 0) {
            strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
        } else {
            strArr = null;
        }
        return b.delete(this.a.a(), sb.toString(), strArr);
    }

    public Cursor e() {
        String[] strArr;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        ContentValues contentValuesB = this.a.b();
        Set<String> setKeySet = contentValuesB.keySet();
        int size = setKeySet.size();
        String[] strArr2 = new String[size];
        setKeySet.toArray(strArr2);
        for (int i = 0; i < size; i++) {
            if (i == size - 1) {
                sb.append(strArr2[i] + " =?");
            } else {
                sb.append(strArr2[i] + " =? and ");
            }
            arrayList.add(contentValuesB.getAsString(strArr2[i]));
        }
        if (arrayList.size() > 0) {
            strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
        } else {
            strArr = null;
        }
        return f(sb.toString(), strArr);
    }

    public Cursor f(String str, String[] strArr) {
        f2b.c("MediaFile", "query: " + str);
        return b.query(this.a.a(), null, str, strArr, null);
    }
}
