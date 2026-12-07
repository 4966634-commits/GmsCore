package com.heytap.health.core.provider.adapter;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import androidx.annotation.Nullable;
import com.heytap.health.core.provider.ProviderConstant;
import com.heytap.health.core.provider.SPContentAdapter;
import com.oplus.aiunit.vision.hnh;

/* loaded from: classes10.dex */
public class SyncStateAdapter extends SPContentAdapter {
    public SyncStateAdapter(ContentProvider contentProvider) {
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
    public Cursor query(@Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        String strU = hnh.m("privacy_sync_data_state").u("privacy_data_sync_state", "1");
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{ProviderConstant.SYNC_SWITCH_STATE_COLUMN}, 1);
        matrixCursor.addRow(new Object[]{strU});
        return matrixCursor;
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public int update(@Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
