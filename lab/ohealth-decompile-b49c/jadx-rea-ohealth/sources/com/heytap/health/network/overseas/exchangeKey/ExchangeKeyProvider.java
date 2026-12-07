package com.heytap.health.network.overseas.exchangeKey;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.tka;
import com.oplus.aiunit.vision.v9k;

/* loaded from: classes10.dex */
public class ExchangeKeyProvider extends ContentProvider {
    public static String b() {
        Cursor cursorQuery = v9k.a().getContentResolver().query(Uri.parse("content://com.heytap.health.network.overseas.exchangeKey.provider.ExchangeKeyProvider"), null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("symmetric_key"));
                    f2b.c("ExchangeKeyProvider", "getTransportSymmetricKeyAwait key=" + string);
                    cursorQuery.close();
                    return string;
                }
            } finally {
            }
        }
        if (cursorQuery == null) {
            return "";
        }
        cursorQuery.close();
        return "";
    }

    public final Cursor a() {
        String strF = tka.f();
        f2b.c("ExchangeKeyProvider", "generateSymmeticKeyCursor | process=" + c0f.a() + " thread=" + Thread.currentThread().getName() + " key=" + strF);
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"symmetric_key"}, 1);
        matrixCursor.addRow(new Object[]{String.valueOf(strF)});
        return matrixCursor;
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
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return a();
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        f2b.c("ExchangeKeyProvider", "update");
        tka.h();
        return 0;
    }
}
