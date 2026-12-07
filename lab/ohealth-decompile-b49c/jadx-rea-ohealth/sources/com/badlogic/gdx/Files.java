package com.badlogic.gdx;

import com.oplus.aiunit.vision.rm7;

/* loaded from: classes9.dex */
public interface Files {

    public enum FileType {
        Classpath,
        Internal,
        External,
        Absolute,
        Local
    }

    rm7 a(String str);

    String b();

    rm7 c(String str, FileType fileType);

    String d();

    rm7 e(String str);
}
