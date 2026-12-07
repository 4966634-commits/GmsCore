package com.heytap.health.core.provider;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.core.provider.adapter.LaunchedAdapter;
import com.heytap.health.core.provider.adapter.NetworkGrantAdapter;
import com.heytap.health.core.provider.adapter.SportDataAdapter;
import com.heytap.health.core.provider.adapter.SyncStateAdapter;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ov8;

/* loaded from: classes10.dex */
public class SportHealthProvider extends ContentProvider {
    public static final String AUTHORITY = "com.heytap.health.international.sporthealthprovider";
    private static final int MATCH_ASSISTANT_SCREEN = 1003;
    private static final int MATCH_BREENO = 1002;
    private static final int MATCH_CALLER = 1000;
    private static final int MATCH_LAUNCHED = 2002;
    private static final int MATCH_NETWORK_GRANT = 2004;
    private static final int MATCH_SELF = 1001;
    private static final int MATCH_SPORT = 2001;
    private static final int MATCH_SYNC_STATE = 2003;
    private static final int MATCH_TYPE = 2000;
    private static String TAG = "SportHealthProvider";
    private static final UrisMatcher URL_MATCHER;
    private ContentProcessor mContentProcessor;

    static {
        UrisMatcher urisMatcher = new UrisMatcher(-1);
        URL_MATCHER = urisMatcher;
        urisMatcher.addURI(AUTHORITY, "self/sport", 2001);
        urisMatcher.addURI(AUTHORITY, "self/sync", 2003);
        urisMatcher.addURI(AUTHORITY, "self/network", 2004);
        urisMatcher.addURI(AUTHORITY, "assistantScreen/sport", 2001);
        urisMatcher.addURI(AUTHORITY, "assistantScreen/launch", 2002);
    }

    public static Bundle querySportData(Context context) throws Throwable {
        Throwable th;
        Bundle bundle;
        f2b.c("SportHealthProvider", "querySportData");
        Bundle bundle2 = null;
        if (context != null) {
            try {
                Cursor cursorQuery = context.getApplicationContext().getContentResolver().query(Uri.parse(ProviderConstant.SPORT_URI), new String[]{"step", "distance", "calorie", "stepGoal", "timeStamp"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        cursorQuery.moveToFirst();
                        bundle = new Bundle();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        bundle.putLong("step", cursorQuery.getLong(0));
                        bundle.putDouble("distance", cursorQuery.getDouble(1));
                        bundle.putDouble("calorie", cursorQuery.getDouble(2));
                        bundle.putLong("stepGoal", cursorQuery.getLong(3) == 0 ? ov8.a : cursorQuery.getLong(3));
                        bundle.putLong("timeStamp", cursorQuery.getLong(4));
                        f2b.c("SportHealthProvider", bundle.toString());
                        bundle2 = bundle;
                    } catch (Throwable th3) {
                        th = th3;
                        bundle2 = bundle;
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                            throw th;
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return bundle2;
            } catch (Exception e) {
                f2b.g(TAG, e.getMessage());
            }
        }
        return bundle2;
    }

    public static void updateSportData(Context context, ContentValues contentValues) {
        if (context != null) {
            f2b.c("SportHealthProvider", "updateSportProvider---ContentValues: " + contentValues.toString());
            try {
                context.getApplicationContext().getContentResolver().update(Uri.parse(ProviderConstant.SPORT_URI), contentValues, null, null);
            } catch (Exception e) {
                f2b.g(TAG, e.getMessage());
            }
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        ProviderProxy.getInstance().setContentProvider(this);
        ProviderProxy.getInstance().notifyOnAttachInfo(providerInfo);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        f2b.c(TAG, "delete---uri: " + uri);
        return this.mContentProcessor.delete(uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        f2b.c(TAG, "insert---uri: " + uri + ", values: " + contentValues);
        return this.mContentProcessor.insert(uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        ProviderProxy.getInstance().notifyOnCreate();
        ContentProcessor contentProcessor = new ContentProcessor(this, URL_MATCHER);
        this.mContentProcessor = contentProcessor;
        contentProcessor.add(2001, new SportDataAdapter(this));
        this.mContentProcessor.add(2002, new LaunchedAdapter(this));
        this.mContentProcessor.add(2003, new SyncStateAdapter(this));
        this.mContentProcessor.add(2004, new NetworkGrantAdapter(this));
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        f2b.c(TAG, "query---uri: " + uri + Consistents.SPLIT_DOS);
        return this.mContentProcessor.query(uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        f2b.c(TAG, "update---uri: " + uri + ", values: " + contentValues);
        return this.mContentProcessor.update(uri, contentValues, str, strArr);
    }

    public static void updateSportData(Context context, long j, double d, double d2, long j2) {
        if (context != null) {
            f2b.c("SportHealthProvider", "updateSportProvider---step: " + j + ",distance: " + d + ",calorie: " + d2 + ",stepGoal: " + j2);
            try {
                ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put("step", Long.valueOf(j));
                contentValues.put("distance", Double.valueOf(d));
                contentValues.put("calorie", Double.valueOf(d2));
                contentValues.put("stepGoal", Long.valueOf(j2));
                contentResolver.update(Uri.parse(ProviderConstant.SPORT_URI), contentValues, null, null);
            } catch (Exception e) {
                f2b.g(TAG, e.getMessage());
            }
        }
    }
}
