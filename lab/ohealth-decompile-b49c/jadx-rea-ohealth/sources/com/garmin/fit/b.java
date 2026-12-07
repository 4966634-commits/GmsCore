package com.garmin.fit;

import com.garmin.fit.Fit;
import com.oplus.aiunit.vision.di2;
import com.oplus.aiunit.vision.m4c;
import com.oplus.aiunit.vision.o4c;
import com.oplus.aiunit.vision.u2f;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CheckedOutputStream;

/* loaded from: classes9.dex */
public class b {
    public java.io.File a;
    public CheckedOutputStream b;
    public di2 c;
    public o4c[] d = new o4c[16];
    public Fit.ProtocolVersion e;
    public u2f f;

    public b(java.io.File file, Fit.ProtocolVersion protocolVersion) throws IOException {
        this.e = protocolVersion;
        this.f = d.a(protocolVersion);
        b(file);
    }

    public void a() throws IOException {
        if (this.a == null) {
            throw new FitRuntimeException("File not open.");
        }
        try {
            e();
            long value = this.b.getChecksum().getValue();
            this.b.write((int) (value & 255));
            this.b.write((int) ((value >> 8) & 255));
            this.b.close();
            this.a = null;
        } catch (IOException e) {
            throw new FitRuntimeException(e);
        }
    }

    public void b(java.io.File file) throws IOException {
        file.delete();
        this.c = new di2();
        this.a = file;
        e();
        try {
            this.b = new CheckedOutputStream(new FileOutputStream(this.a, true), this.c);
        } catch (IOException e) {
            throw new FitRuntimeException(e);
        }
    }

    public void c(m4c m4cVar) throws IOException {
        if (this.a == null) {
            throw new FitRuntimeException("File not open.");
        }
        if (!this.f.b(m4cVar)) {
            throw new FitRuntimeException("Incompatible Protocol Features");
        }
        o4c o4cVar = this.d[m4cVar.c];
        if (o4cVar == null || !o4cVar.d(m4cVar)) {
            d(new o4c(m4cVar));
        }
        m4cVar.g(this.b, this.d[m4cVar.c]);
    }

    public void d(o4c o4cVar) throws IOException {
        if (this.a == null) {
            throw new FitRuntimeException("File not open.");
        }
        if (!this.f.a(o4cVar)) {
            throw new FitRuntimeException("Incompatible Protocol Features");
        }
        o4cVar.f(this.b);
        this.d[o4cVar.b] = o4cVar;
    }

    public final void e() throws IOException {
        if (this.a == null) {
            throw new FitRuntimeException("File not open.");
        }
        try {
            di2 di2Var = new di2();
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.a, "rw");
            long length = this.a.length() - 14;
            if (length < 0) {
                length = 0;
            }
            byte[] bArr = {14, (byte) this.e.getVersion(), -107, 82, (byte) (length & 255), (byte) ((length >> 8) & 255), (byte) ((length >> 16) & 255), (byte) ((length >> 24) & 255), 46, 70, 73, 84};
            randomAccessFile.write(bArr);
            di2Var.update(bArr, 0, 12);
            long value = di2Var.getValue();
            randomAccessFile.write((byte) (value & 255));
            randomAccessFile.write((byte) ((value >> 8) & 255));
            randomAccessFile.close();
        } catch (IOException e) {
            throw new FitRuntimeException(e);
        }
    }
}
