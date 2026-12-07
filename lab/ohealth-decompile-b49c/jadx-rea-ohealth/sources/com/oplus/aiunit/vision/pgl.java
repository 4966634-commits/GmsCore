package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class pgl extends xo0<InputStream> {
    public pgl(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.oplus.aiunit.vision.fy4
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.oplus.aiunit.vision.xo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.oplus.aiunit.vision.xo0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public InputStream d(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }
}
