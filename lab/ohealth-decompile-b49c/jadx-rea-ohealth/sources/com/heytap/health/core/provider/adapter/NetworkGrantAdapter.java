package com.heytap.health.core.provider.adapter;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import androidx.annotation.Nullable;
import com.heytap.health.core.provider.ProviderConstant;
import com.heytap.health.core.provider.SPContentAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.wrc;

/* loaded from: classes10.dex */
public class NetworkGrantAdapter extends SPContentAdapter {
    public NetworkGrantAdapter(ContentProvider contentProvider) {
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
        boolean zC = wrc.c();
        f2b.c(((SPContentAdapter) this).TAG, "isAgreeProtocol :" + zC);
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{ProviderConstant.NTTWORK_STATE_COLUMN}, 1);
        matrixCursor.addRow(new Object[]{String.valueOf(zC)});
        return matrixCursor;
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public int update(@Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
