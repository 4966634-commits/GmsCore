package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Bundle;

/* loaded from: classes8.dex */
public class e3f extends MatrixCursor {
    public static final String[] j = {"col"};
    public Bundle i;

    public e3f(String[] strArr, Bundle bundle) {
        super(strArr);
        this.i = new Bundle(bundle);
    }

    public static e3f h(Bundle bundle) {
        return new e3f(j, bundle);
    }

    public static Bundle v(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        return cursor.getExtras();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public Bundle getExtras() {
        return this.i;
    }
}
