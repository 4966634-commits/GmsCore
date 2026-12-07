package com.heytap.health.watchface;

import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.oplus.aiunit.vision.bgd;

/* loaded from: classes2.dex */
public interface WatchFaceApi extends IProvider {
    void C2(AppCompatActivity appCompatActivity, String str, String str2, int i, int i2, String str3);

    void E(String str, String str2);

    void V(String str, bgd bgdVar);

    void e(String str);

    void l3(AppCompatActivity appCompatActivity, String str, String str2);

    void onDeviceConnected(String str);

    void t3(String str, boolean z);
}
