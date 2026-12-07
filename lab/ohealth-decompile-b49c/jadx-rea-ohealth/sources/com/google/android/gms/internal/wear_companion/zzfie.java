package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class zzfie {
    private String mEpsClassName;
    private String mEpsPackageName;
    private List<String> mRequiredPermissions;

    public zzfie(String str, String str2) {
        this.mEpsPackageName = str;
        this.mEpsClassName = str2;
    }

    public boolean areAllRequiredPermissionsGranted(Context context) {
        PackageManager packageManager = context.getPackageManager();
        List<String> list = this.mRequiredPermissions;
        if (list == null) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (packageManager.checkPermission(it.next(), this.mEpsPackageName) != 0) {
                return false;
            }
        }
        return true;
    }

    public String getEpsClassName() {
        return this.mEpsClassName;
    }

    public String getEpsPackageName() {
        return this.mEpsPackageName;
    }

    public String toString() {
        return "(EpsComponent[PackageName:" + this.mEpsPackageName + " ClassName:" + this.mEpsClassName + "])";
    }

    public zzfie(String str, String str2, String... strArr) {
        this(str, str2);
        this.mRequiredPermissions = new ArrayList();
        for (String str3 : strArr) {
            this.mRequiredPermissions.add(str3);
        }
    }
}
