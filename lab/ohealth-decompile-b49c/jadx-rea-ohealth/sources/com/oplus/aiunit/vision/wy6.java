package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "by", "", "b", "([B)Ljava/lang/String;", "region", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "d", "()Ljava/util/List;", "env_oversea_extension_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes7.dex */
public final class wy6 {
    public static final String b(byte[] bArr) {
        Charset charsetForName = Charset.forName("utf-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "Charset.forName(\"utf-8\")");
        return new String(bArr, charsetForName);
    }

    @NotNull
    public static final String c(@NotNull String region) {
        Intrinsics.checkNotNullParameter(region, "region");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
        String upperCase = region.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        int iHashCode = upperCase.hashCode();
        if (iHashCode != 2331) {
            if (iHashCode != 2341) {
                if (iHashCode != 2476) {
                    if (iHashCode != 2552) {
                        if (iHashCode != 2676) {
                            if (iHashCode != 2691) {
                                if (iHashCode != 2744 || !upperCase.equals("VN")) {
                                    return "";
                                }
                            } else if (!upperCase.equals("TW")) {
                                return "";
                            }
                        } else if (!upperCase.equals("TH")) {
                            return "";
                        }
                    } else if (!upperCase.equals("PH")) {
                        return "";
                    }
                } else if (!upperCase.equals("MY")) {
                    return "";
                }
            } else if (!upperCase.equals("IN")) {
                return "";
            }
        } else if (!upperCase.equals("ID")) {
            return "";
        }
        return dm9.b.a();
    }

    @NotNull
    public static final List<String> d() {
        return CollectionsKt.listOf(dm9.b.a());
    }
}
