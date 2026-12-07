package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class icd {

    public static final class a {
        public final List a;
        public final Object b;

        public /* synthetic */ a(Object obj, byte[] bArr) {
            ise.l(obj);
            this.b = obj;
            this.a = new ArrayList();
        }

        @NonNull
        public a a(@NonNull String str, @Nullable Object obj) {
            ise.l(str);
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(length + 1 + strValueOf.length());
            sb.append(str);
            sb.append(zzfjs.zzaO);
            sb.append(strValueOf);
            this.a.add(sb.toString());
            return this;
        }

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.b.getClass().getSimpleName());
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
            List list = this.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append((String) list.get(i));
                if (i < size - 1) {
                    sb.append(Consistents.SPLIT_DOS);
                }
            }
            sb.append(AbstractJsonLexerKt.END_OBJ);
            return sb.toString();
        }
    }

    public static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(@NonNull Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @NonNull
    public static a c(@NonNull Object obj) {
        return new a(obj, null);
    }
}
