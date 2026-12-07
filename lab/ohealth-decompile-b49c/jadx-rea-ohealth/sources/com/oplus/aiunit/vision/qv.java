package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qv;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class qv {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    public static final byte[] b;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/qv$a;", "", "<init>", "()V", "Ljava/io/File;", "zipFile", "outFile", "", "passWord", "", "d", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V", "f", "file", "", "e", "(Ljava/io/File;)Z", "", "b", "(Ljava/io/File;)J", "", "g", "()[B", "Ljava/io/Closeable;", "c", "(Ljava/io/Closeable;)V", "IV", "[B", CmcdData.STREAMING_FORMAT_HLS, "TAG", "Ljava/lang/String;", "", "IV_LENGTH", "I", "ALG_ORITHMSTR", "GCM_TAG_LENGTH", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAesFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AesFileUtils.kt\ncom/heytap/health/data_migration/utils/AesFileUtils$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1#2:165\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.qv$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long b(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            if (!file.isDirectory()) {
                return file.length();
            }
            File[] fileArrListFiles = file.listFiles();
            long jB = 0;
            if (fileArrListFiles != null) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    Intrinsics.checkNotNull(file2);
                    jB += b(file2);
                }
            }
            return jB;
        }

        public final void c(Closeable c) throws IOException {
            try {
                c.close();
            } catch (Exception unused) {
            }
        }

        public final void d(@NotNull File zipFile, @NotNull File outFile, @NotNull String passWord) {
            Intrinsics.checkNotNullParameter(zipFile, "zipFile");
            Intrinsics.checkNotNullParameter(outFile, "outFile");
            Intrinsics.checkNotNullParameter(passWord, "passWord");
            f2b.c("AesFileUtils", "decryptZip() called with: zipFile = " + zipFile + ", parent = " + outFile.getParent() + ", outFile = " + outFile + ", passWord = " + passWord + ", IV = " + h());
            String parent = outFile.getParent();
            File file = parent != null ? new File(parent) : null;
            if (file != null && !file.exists()) {
                f2b.c("AesFileUtils", "decryptFile mk = " + file.mkdirs());
            }
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = passWord.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKeySpec, new GCMParameterSpec(128, h()));
            byte[] bArr = new byte[1024];
            CipherInputStream cipherInputStream = new CipherInputStream(new BufferedInputStream(new FileInputStream(zipFile)), cipher);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(outFile));
            while (true) {
                int i = cipherInputStream.read(bArr);
                if (i == -1) {
                    c(cipherInputStream);
                    c(bufferedOutputStream);
                    return;
                }
                bufferedOutputStream.write(bArr, 0, i);
            }
        }

        public final boolean e(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            if (!file.exists()) {
                return true;
            }
            if (file.isDirectory()) {
                Iterator it = ArrayIteratorKt.iterator(file.list());
                while (it.hasNext()) {
                    if (!e(new File(file, (String) it.next()))) {
                        return false;
                    }
                }
            }
            return file.delete();
        }

        public final void f(@NotNull File zipFile, @NotNull File outFile, @NotNull String passWord) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(zipFile, "zipFile");
            Intrinsics.checkNotNullParameter(outFile, "outFile");
            Intrinsics.checkNotNullParameter(passWord, "passWord");
            f2b.c("AesFileUtils", "encryptZip() called with: zipFile = " + zipFile + ", outFile = " + outFile + ", passWord = " + passWord + ", IV = " + h());
            String parent = outFile.getParent();
            File file = parent != null ? new File(parent) : null;
            if (file != null && !file.exists()) {
                file.mkdirs();
            }
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = passWord.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeySpec, new GCMParameterSpec(128, h()));
            byte[] bArr = new byte[1024];
            FileInputStream fileInputStream = new FileInputStream(zipFile);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
            CipherOutputStream cipherOutputStream = new CipherOutputStream(new BufferedOutputStream(new FileOutputStream(outFile)), cipher);
            while (true) {
                int i = bufferedInputStream.read(bArr);
                if (i == -1) {
                    c(bufferedInputStream);
                    c(fileInputStream);
                    c(cipherOutputStream);
                    return;
                }
                cipherOutputStream.write(bArr, 0, i);
            }
        }

        public final byte[] g() {
            byte[] bArr = new byte[16];
            for (int i = 0; i < 16; i++) {
                bArr[i] = (byte) i;
            }
            f2b.c("AesFileUtils", "generateSecureBytes() called with:" + new String(bArr, Charsets.UTF_8));
            return bArr;
        }

        @NotNull
        public final byte[] h() {
            return qv.b;
        }

        public Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        b = companion.g();
    }
}
