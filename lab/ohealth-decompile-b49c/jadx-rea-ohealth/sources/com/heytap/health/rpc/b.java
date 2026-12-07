package com.heytap.health.rpc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/health/rpc/b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/rpc/b$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "packageName", "expectedSHA1", "", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "", "certBytes", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)Ljava/lang/String;", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPackageUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackageUtil.kt\ncom/heytap/health/rpc/PackageUtil$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,57:1\n12637#2,2:58\n*S KotlinDebug\n*F\n+ 1 PackageUtil.kt\ncom/heytap/health/rpc/PackageUtil$Companion\n*L\n29#1:58,2\n*E\n"})
    /* renamed from: com.heytap.health.rpc.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(byte[] certBytes) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(certBytes);
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    String hexString = Integer.toHexString(b & 255);
                    Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
                    String upperCase = hexString.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    if (upperCase.length() == 1) {
                        sb.append("0");
                    }
                    sb.append(upperCase);
                    sb.append(":");
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String strSubstring = string.substring(0, string.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            } catch (NoSuchAlgorithmException e) {
                c.INSTANCE.b("certToSHA1 NoSuchAlgorithmException, error=" + e);
                return null;
            }
        }

        public final boolean b(@NotNull Context context, @NotNull String packageName, @NotNull String expectedSHA1) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(expectedSHA1, "expectedSHA1");
            try {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(packageName, C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
                if (signingInfo == null) {
                    return false;
                }
                Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                if (apkContentsSigners != null) {
                    for (Signature signature : apkContentsSigners) {
                        Companion companion = b.INSTANCE;
                        byte[] byteArray = signature.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                        if (Intrinsics.areEqual(companion.a(byteArray), expectedSHA1)) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (PackageManager.NameNotFoundException e) {
                c.INSTANCE.b("Package info not found, package=" + packageName + ", error=" + e);
                return false;
            } catch (Exception e2) {
                c.INSTANCE.b("hasMatchingSHA1 error, package=" + packageName + ", error=" + e2);
                return false;
            }
        }

        public Companion() {
        }
    }
}
