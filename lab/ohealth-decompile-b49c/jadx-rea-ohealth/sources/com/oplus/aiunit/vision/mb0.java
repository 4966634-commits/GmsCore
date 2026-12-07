package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class mb0 extends rm7 {
    public final AssetManager c;

    public mb0(AssetManager assetManager, String str, Files.FileType fileType) {
        super(str.replace(AbstractJsonLexerKt.STRING_ESC, '/'), fileType);
        this.c = assetManager;
    }

    @Override // com.oplus.aiunit.vision.rm7
    public rm7 a(String str) {
        String strReplace = str.replace(AbstractJsonLexerKt.STRING_ESC, '/');
        return this.a.getPath().length() == 0 ? new mb0(this.c, new File(strReplace), this.b) : new mb0(this.c, new File(this.a, strReplace), this.b);
    }

    @Override // com.oplus.aiunit.vision.rm7
    public boolean c() throws IOException {
        if (this.b != Files.FileType.Internal) {
            return super.c();
        }
        String path = this.a.getPath();
        try {
            this.c.open(path).close();
            return true;
        } catch (Exception unused) {
            try {
                return this.c.list(path).length > 0;
            } catch (Exception unused2) {
                return false;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rm7
    public File e() {
        return this.b == Files.FileType.Local ? new File(ec8.e.b(), this.a.getPath()) : super.e();
    }

    @Override // com.oplus.aiunit.vision.rm7
    public long f() throws IOException {
        if (this.b == Files.FileType.Internal) {
            AssetFileDescriptor assetFileDescriptorOpenFd = null;
            try {
                assetFileDescriptorOpenFd = this.c.openFd(this.a.getPath());
                long length = assetFileDescriptorOpenFd.getLength();
                try {
                    assetFileDescriptorOpenFd.close();
                } catch (IOException unused) {
                }
                return length;
            } catch (IOException unused2) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (IOException unused3) {
                    }
                }
            } catch (Throwable th) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        }
        return super.f();
    }

    @Override // com.oplus.aiunit.vision.rm7
    public rm7 i() {
        File parentFile = this.a.getParentFile();
        if (parentFile == null) {
            parentFile = this.b == Files.FileType.Absolute ? new File("/") : new File("");
        }
        return new mb0(this.c, parentFile, this.b);
    }

    @Override // com.oplus.aiunit.vision.rm7
    public InputStream m() {
        if (this.b != Files.FileType.Internal) {
            return super.m();
        }
        try {
            return this.c.open(this.a.getPath());
        } catch (IOException e) {
            throw new GdxRuntimeException("Error reading file: " + this.a + " (" + this.b + ")", e);
        }
    }

    @Override // com.oplus.aiunit.vision.rm7
    public rm7 s(String str) {
        String strReplace = str.replace(AbstractJsonLexerKt.STRING_ESC, '/');
        if (this.a.getPath().length() != 0) {
            return ec8.e.c(new File(this.a.getParent(), strReplace).getPath(), this.b);
        }
        throw new GdxRuntimeException("Cannot get the sibling of the root.");
    }

    public AssetFileDescriptor u() throws IOException {
        AssetManager assetManager = this.c;
        if (assetManager != null) {
            return assetManager.openFd(j());
        }
        return null;
    }

    public mb0(AssetManager assetManager, File file, Files.FileType fileType) {
        super(file, fileType);
        this.c = assetManager;
    }
}
