package com.oplus.aiunit.vision;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class rm7 {
    public File a;
    public Files.FileType b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Files.FileType.values().length];
            a = iArr;
            try {
                iArr[Files.FileType.Internal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Files.FileType.Classpath.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Files.FileType.Absolute.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Files.FileType.External.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public rm7() {
    }

    public rm7 a(String str) {
        return this.a.getPath().length() == 0 ? new rm7(new File(str), this.b) : new rm7(new File(this.a, str), this.b);
    }

    public final int b() {
        int iF = (int) f();
        if (iF != 0) {
            return iF;
        }
        return 512;
    }

    public boolean c() {
        int i = a.a[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return e().exists();
            }
        } else if (e().exists()) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("/");
        sb.append(this.a.getPath().replace(AbstractJsonLexerKt.STRING_ESC, '/'));
        return rm7.class.getResource(sb.toString()) != null;
    }

    public String d() {
        String name = this.a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? "" : name.substring(iLastIndexOf + 1);
    }

    public File e() {
        return this.b == Files.FileType.External ? new File(ec8.e.d(), this.a.getPath()) : this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof rm7)) {
            return false;
        }
        rm7 rm7Var = (rm7) obj;
        return this.b == rm7Var.b && j().equals(rm7Var.j());
    }

    public long f() {
        Files.FileType fileType = this.b;
        if (fileType != Files.FileType.Classpath && (fileType != Files.FileType.Internal || this.a.exists())) {
            return e().length();
        }
        InputStream inputStreamM = m();
        try {
            long jAvailable = inputStreamM.available();
            ygl.a(inputStreamM);
            return jAvailable;
        } catch (Exception unused) {
            ygl.a(inputStreamM);
            return 0L;
        } catch (Throwable th) {
            ygl.a(inputStreamM);
            throw th;
        }
    }

    public String g() {
        return this.a.getName();
    }

    public String h() {
        String name = this.a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? name : name.substring(0, iLastIndexOf);
    }

    public int hashCode() {
        return ((37 + this.b.hashCode()) * 67) + j().hashCode();
    }

    public rm7 i() {
        File parentFile = this.a.getParentFile();
        if (parentFile == null) {
            parentFile = this.b == Files.FileType.Absolute ? new File("/") : new File("");
        }
        return new rm7(parentFile, this.b);
    }

    public String j() {
        return this.a.getPath().replace(AbstractJsonLexerKt.STRING_ESC, '/');
    }

    public String k() {
        String strReplace = this.a.getPath().replace(AbstractJsonLexerKt.STRING_ESC, '/');
        int iLastIndexOf = strReplace.lastIndexOf(46);
        return iLastIndexOf == -1 ? strReplace : strReplace.substring(0, iLastIndexOf);
    }

    public BufferedInputStream l(int i) {
        return new BufferedInputStream(m(), i);
    }

    public InputStream m() {
        Files.FileType fileType = this.b;
        if (fileType == Files.FileType.Classpath || ((fileType == Files.FileType.Internal && !e().exists()) || (this.b == Files.FileType.Local && !e().exists()))) {
            InputStream resourceAsStream = rm7.class.getResourceAsStream("/" + this.a.getPath().replace(AbstractJsonLexerKt.STRING_ESC, '/'));
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            throw new GdxRuntimeException("File not found: " + this.a + " (" + this.b + ")");
        }
        try {
            return new FileInputStream(e());
        } catch (Exception e) {
            if (e().isDirectory()) {
                throw new GdxRuntimeException("Cannot open a stream to a directory: " + this.a + " (" + this.b + ")", e);
            }
            throw new GdxRuntimeException("Error reading file: " + this.a + " (" + this.b + ")", e);
        }
    }

    public byte[] n() {
        InputStream inputStreamM = m();
        try {
            try {
                return ygl.d(inputStreamM, b());
            } catch (IOException e) {
                throw new GdxRuntimeException("Error reading file: " + this, e);
            }
        } finally {
            ygl.a(inputStreamM);
        }
    }

    public String o() {
        return p(null);
    }

    public String p(String str) {
        StringBuilder sb = new StringBuilder(b());
        InputStreamReader inputStreamReader = null;
        try {
            try {
                inputStreamReader = str == null ? new InputStreamReader(m()) : new InputStreamReader(m(), str);
                char[] cArr = new char[256];
                while (true) {
                    int i = inputStreamReader.read(cArr);
                    if (i == -1) {
                        ygl.a(inputStreamReader);
                        return sb.toString();
                    }
                    sb.append(cArr, 0, i);
                }
            } catch (IOException e) {
                throw new GdxRuntimeException("Error reading layout file: " + this, e);
            }
        } catch (Throwable th) {
            ygl.a(inputStreamReader);
            throw th;
        }
    }

    public BufferedReader q(int i) {
        return new BufferedReader(new InputStreamReader(m()), i);
    }

    public Reader r(String str) {
        InputStream inputStreamM = m();
        try {
            return new InputStreamReader(inputStreamM, str);
        } catch (UnsupportedEncodingException e) {
            ygl.a(inputStreamM);
            throw new GdxRuntimeException("Error reading file: " + this, e);
        }
    }

    public rm7 s(String str) {
        if (this.a.getPath().length() != 0) {
            return new rm7(new File(this.a.getParent(), str), this.b);
        }
        throw new GdxRuntimeException("Cannot get the sibling of the root.");
    }

    public Files.FileType t() {
        return this.b;
    }

    public String toString() {
        return this.a.getPath().replace(AbstractJsonLexerKt.STRING_ESC, '/');
    }

    public rm7(String str, Files.FileType fileType) {
        this.b = fileType;
        this.a = new File(str);
    }

    public rm7(File file, Files.FileType fileType) {
        this.a = file;
        this.b = fileType;
    }
}
