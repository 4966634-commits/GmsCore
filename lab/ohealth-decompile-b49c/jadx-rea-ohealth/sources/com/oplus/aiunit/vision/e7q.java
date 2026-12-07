package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public final class e7q {

    @JvmField
    @NotNull
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("persist.sys.");
        byte[] bArr = ol0.d.b;
        byte[] bArr2 = {bArr[0], bArr[1], bArr[2], bArr[3]};
        Charset charset = StandardCharsets.UTF_8;
        sb.append((Object) new String(bArr2, charset));
        sb.append(".region");
        a = sb.toString();
        byte[] bArr3 = ol0.d.d;
        new String(new byte[]{bArr3[0], bArr3[1], bArr3[2], bArr3[3], bArr3[4], bArr3[5], bArr3[6]}, charset);
    }
}
