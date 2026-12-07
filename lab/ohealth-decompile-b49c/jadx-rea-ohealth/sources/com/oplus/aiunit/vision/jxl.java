package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

/* loaded from: classes8.dex */
public class jxl extends ef1<Fragment> {
    public jxl(@NonNull Fragment fragment) {
        super(fragment);
    }

    @Override // com.oplus.aiunit.vision.qde
    public void a(int i, @NonNull String... strArr) {
        b().requestPermissions(strArr, i);
    }
}
