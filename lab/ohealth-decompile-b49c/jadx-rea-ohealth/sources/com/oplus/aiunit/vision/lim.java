package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Build;
import com.oplus.aiunit.vision.ulf;

/* loaded from: classes9.dex */
public final class lim implements ulf.b {
    @Override // com.oplus.aiunit.vision.ulf.b
    public void a(String str) {
        System.loadLibrary(str);
    }

    @Override // com.oplus.aiunit.vision.ulf.b
    public String b(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // com.oplus.aiunit.vision.ulf.b
    public String[] c() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !s8n.a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // com.oplus.aiunit.vision.ulf.b
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public void d(String str) {
        System.load(str);
    }

    @Override // com.oplus.aiunit.vision.ulf.b
    public String e(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }
}
