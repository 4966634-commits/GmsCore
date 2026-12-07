package com.heytap.health.core.provider.adapter;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import androidx.annotation.Nullable;
import com.heytap.health.core.provider.SPContentAdapter;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.hnh;

/* loaded from: classes10.dex */
public class LaunchedAdapter extends SPContentAdapter {
    public LaunchedAdapter(ContentProvider contentProvider) {
        super(contentProvider);
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public int delete(@Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public boolean insert(@Nullable ContentValues contentValues) {
        return false;
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public String permissions() {
        return "[{'packageName' : 'com.coloros.assistantscreen', 'sha1' : '57:A1:BC:09:A1:82:9E:6E:1C:63:A7:93:64:3A:C0:67:99:21:36:63', 'permission' : 1}]";
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public Cursor query(@Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        boolean zIsLogin = bm.a().isLogin();
        int i = 0;
        if (hnh.l().h("has_launched", false) && zIsLogin) {
            i = 1;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"hasLaunched"}, 1);
        matrixCursor.addRow(new Object[]{Integer.valueOf(i)});
        return matrixCursor;
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public int update(@Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
