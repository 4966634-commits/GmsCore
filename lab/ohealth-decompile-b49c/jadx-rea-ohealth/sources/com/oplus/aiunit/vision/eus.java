package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class eus {
    public final String a;
    public final ros b;
    public ros c;

    public /* synthetic */ eus(String str, grs grsVar) {
        ros rosVar = new ros();
        this.b = rosVar;
        this.c = rosVar;
        str.getClass();
        this.a = str;
    }

    public final eus a(String str, Object obj) {
        ros rosVar = new ros();
        this.c.c = rosVar;
        this.c = rosVar;
        rosVar.b = obj;
        rosVar.a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        ros rosVar = this.b.c;
        String str = "";
        while (rosVar != null) {
            Object obj = rosVar.b;
            sb.append(str);
            String str2 = rosVar.a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r1.length() - 1);
            }
            rosVar = rosVar.c;
            str = Consistents.SPLIT_DOS;
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
