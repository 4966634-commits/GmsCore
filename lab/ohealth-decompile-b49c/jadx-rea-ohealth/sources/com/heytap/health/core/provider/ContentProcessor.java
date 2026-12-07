package com.heytap.health.core.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class ContentProcessor {
    private final String TAG = ContentProcessor.class.getSimpleName();
    private Map<Integer, ContentAdapter> mContentAdapterMap;
    private ContentProvider mContentProvider;
    private PermissionChecker mPermissionChecker;
    private UrisMatcher mUriMatcher;

    public ContentProcessor(ContentProvider contentProvider, UrisMatcher urisMatcher) {
        this.mContentProvider = contentProvider;
        this.mUriMatcher = urisMatcher;
        this.mPermissionChecker = new PermissionChecker(contentProvider.getContext());
    }

    private String getCallingPackage() {
        try {
            return this.mContentProvider.getCallingPackage();
        } catch (SecurityException e) {
            f2b.g(this.TAG, e.getMessage());
            return null;
        }
    }

    private ContentAdapter getContentAdapter(Uri uri) {
        f2b.c(this.TAG, "getContentAdapter---uri: " + uri);
        if (this.mContentAdapterMap == null) {
            return null;
        }
        int iMatch = this.mUriMatcher.match(uri);
        if (this.mContentAdapterMap.containsKey(Integer.valueOf(iMatch))) {
            return this.mContentAdapterMap.get(Integer.valueOf(iMatch));
        }
        return null;
    }

    private void notifyContentChange(Uri uri) {
        List<Uri> uriListByCode = this.mUriMatcher.getUriListByCode(this.mUriMatcher.match(uri));
        if (bwa.a(uriListByCode)) {
            return;
        }
        Iterator<Uri> it = uriListByCode.iterator();
        while (it.hasNext()) {
            this.mContentProvider.getContext().getContentResolver().notifyChange(it.next(), null);
        }
    }

    public void add(int i, ContentAdapter contentAdapter) {
        if (this.mContentAdapterMap == null) {
            this.mContentAdapterMap = new HashMap();
        }
        this.mContentAdapterMap.put(Integer.valueOf(i), contentAdapter);
    }

    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        f2b.c(this.TAG, "delete---uri: " + uri);
        ContentAdapter contentAdapter = getContentAdapter(uri);
        if (contentAdapter == null || !this.mPermissionChecker.checkDelete(getCallingPackage(), contentAdapter.permissions())) {
            return 0;
        }
        ProviderProxy.getInstance().notifyOnWrite(uri);
        int iDelete = contentAdapter.delete(str, strArr);
        if (iDelete <= 0) {
            return 0;
        }
        notifyContentChange(uri);
        return iDelete;
    }

    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        f2b.c(this.TAG, "insert---uri: " + uri);
        ContentAdapter contentAdapter = getContentAdapter(uri);
        if (contentAdapter == null || !this.mPermissionChecker.checkInsert(getCallingPackage(), contentAdapter.permissions())) {
            return null;
        }
        ProviderProxy.getInstance().notifyOnWrite(uri);
        if (!contentAdapter.insert(contentValues)) {
            return null;
        }
        notifyContentChange(uri);
        return uri;
    }

    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) throws SecurityException {
        f2b.c(this.TAG, "query---uri: " + uri);
        ContentAdapter contentAdapter = getContentAdapter(uri);
        if (contentAdapter == null || !this.mPermissionChecker.checkQuery(getCallingPackage(), contentAdapter.permissions())) {
            return null;
        }
        ProviderProxy.getInstance().notifyOnRead(uri);
        return contentAdapter.query(strArr, str, strArr2, str2);
    }

    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        f2b.c(this.TAG, "update---uri: " + uri);
        ContentAdapter contentAdapter = getContentAdapter(uri);
        if (contentAdapter == null || !this.mPermissionChecker.checkUpdate(getCallingPackage(), contentAdapter.permissions())) {
            return 0;
        }
        ProviderProxy.getInstance().notifyOnWrite(uri);
        int iUpdate = contentAdapter.update(contentValues, str, strArr);
        if (iUpdate <= 0) {
            return 0;
        }
        notifyContentChange(uri);
        return iUpdate;
    }
}
