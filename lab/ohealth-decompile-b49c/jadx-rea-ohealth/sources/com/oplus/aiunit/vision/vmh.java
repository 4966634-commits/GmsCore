package com.oplus.aiunit.vision;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;
import com.heytap.health.annotation.ProcessName;
import com.oplus.health.apiprovider.host.ServiceManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes7.dex */
public abstract class vmh extends ContentProvider {
    public final String i;
    public final ProcessName j;

    public vmh(ProcessName processName) {
        this.j = processName;
        this.i = "SMProvider@" + processName.name();
    }

    public final void a(Context context) {
        if (!this.j.mSupportProviderApi) {
            throw new IllegalArgumentException("please config mSupportProviderApi to true in mProcessName#" + this.j + " this=" + this);
        }
        String strReplace = c0f.a().replace(context.getPackageName(), "");
        if (TextUtils.equals(strReplace, this.j.mPName)) {
            return;
        }
        throw new IllegalArgumentException("ProcessName" + this.j + ".mPName=" + this.j.mPName + ", but current processSuffix=" + strReplace + " this=" + this);
    }

    public final ServiceManager b(Context context) {
        return ServiceManager.getInstance(context, this.j);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        b(getContext()).dump(fileDescriptor, printWriter, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (!ml0.s()) {
            a(context);
        }
        f2b.o(this.i, "onCreate: " + context);
        return true;
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        b(getContext()).onTrimMemory(i);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        String str3 = "query:  selection=" + str + " caller=" + Binder.getCallingPid();
        nbn.b(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, str3);
        MatrixCursor matrixCursor = new MatrixCursor(new String[0], 1);
        try {
            Bundle bundle = new Bundle();
            if (TextUtils.equals("ISM", str)) {
                bundle.putBinder("ISM", b(getContext()));
            }
            matrixCursor.setExtras(bundle);
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            nbn.d();
            f2b.o(this.i, str3 + " delay=" + jUptimeMillis2);
            matrixCursor.close();
            return matrixCursor;
        } catch (Throwable th) {
            try {
                matrixCursor.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
