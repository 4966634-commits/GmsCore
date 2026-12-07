package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.oplus.nearx.track.TrackApi;

/* loaded from: classes12.dex */
public class uqn {
    public ContentResolver a;
    public Context b;
    public int c = 0;

    public uqn(Context context) {
        try {
            this.b = context;
            this.a = context.getContentResolver();
        } catch (Exception e) {
            upn.b().c("TrackProviderHelper", e.toString(), null, new Object[0]);
        }
    }

    public void a(UriMatcher uriMatcher, String str) {
        try {
            uriMatcher.addURI(str, "activity_started_count", 1);
            uriMatcher.addURI(str, "record_count", 2);
            uriMatcher.addURI(str, "reset_record_count_with_type", 3);
        } catch (Exception e) {
            upn.b().c("TrackProviderHelper", e.toString(), null, new Object[0]);
        }
    }

    public Uri b(int i, Uri uri, ContentValues contentValues) {
        try {
        } catch (Exception e) {
            upn.b().c("TrackProviderHelper", e.toString(), null, new Object[0]);
        }
        if (i == 1) {
            this.c = contentValues.getAsInteger("activity_started_count").intValue();
            return uri;
        }
        if (i != 2) {
            if (i == 3) {
                long jLongValue = contentValues.getAsLong("appId").longValue();
                int iIntValue = contentValues.getAsInteger("dataType").intValue();
                int iIntValue2 = contentValues.getAsInteger("uploadType").intValue();
                upn.b().a("TrackProviderHelper", "TABLE_RESET_RECORD_COUNT_WITH_TYPE insertPersistent: appId = " + jLongValue + "\t dataType = " + iIntValue + "\t uploadType = " + iIntValue2, null, new Object[0]);
                TrackApi.q(jLongValue).s().a().b(jLongValue, iIntValue, iIntValue2);
                return uri;
            }
            return uri;
        }
        long jLongValue2 = contentValues.getAsLong("appId").longValue();
        int iIntValue3 = contentValues.getAsInteger("dataType").intValue();
        int iIntValue4 = contentValues.getAsInteger("uploadType").intValue();
        int iIntValue5 = contentValues.getAsInteger("insertSize").intValue();
        int iA = TrackApi.q(jLongValue2).s().a().a(jLongValue2, iIntValue3, iIntValue4, iIntValue5);
        upn.b().a("TrackProviderHelper", "TABLE_RECORD_COUNT insertPersistent: appId = " + jLongValue2 + "\t dataType = " + iIntValue3 + "\t uploadType = " + iIntValue4 + "\t insertSize = " + iIntValue5 + "\t recordCount = " + iA, null, new Object[0]);
        return uri.buildUpon().appendQueryParameter("recordCount", String.valueOf(iA)).build();
    }

    public Cursor c(int i, Uri uri) {
        Integer numValueOf;
        String str;
        if (i != 1) {
            numValueOf = null;
            str = null;
        } else {
            try {
                numValueOf = Integer.valueOf(this.c);
                str = "activity_started_count";
            } catch (Exception e) {
                upn.b().c("TrackProviderHelper", e.toString(), null, new Object[0]);
                return null;
            }
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{str});
        matrixCursor.addRow(new Object[]{numValueOf});
        return matrixCursor;
    }
}
