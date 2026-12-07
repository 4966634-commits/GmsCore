package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import android.os.Bundle;
import android.os.IBinder;

/* loaded from: classes12.dex */
public class d3f extends MatrixCursor {
    public static final String[] j = {"col"};
    public static volatile d3f k = null;
    public Bundle i;

    public d3f(String[] strArr, IBinder iBinder) {
        super(strArr);
        Bundle bundle = new Bundle();
        this.i = bundle;
        bundle.putBinder("IBinder", iBinder);
    }

    public static d3f h(IBinder iBinder) {
        if (k == null) {
            synchronized (d3f.class) {
                try {
                    if (k == null) {
                        k = new d3f(j, iBinder);
                    }
                } finally {
                }
            }
        }
        return k;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public Bundle getExtras() {
        return this.i;
    }
}
