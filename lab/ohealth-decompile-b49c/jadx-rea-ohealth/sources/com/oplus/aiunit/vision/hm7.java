package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;

/* loaded from: classes9.dex */
public class hm7 extends xo0<AssetFileDescriptor> {
    public hm7(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.oplus.aiunit.vision.fy4
    @NonNull
    public Class<AssetFileDescriptor> a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.oplus.aiunit.vision.xo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.oplus.aiunit.vision.xo0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor d(AssetManager assetManager, String str) throws IOException {
        return assetManager.openFd(str);
    }
}
