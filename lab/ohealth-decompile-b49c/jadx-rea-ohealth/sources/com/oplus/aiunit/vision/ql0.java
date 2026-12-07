package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes4.dex */
public class ql0 extends Writer implements AutoCloseable {
    public final Appendable i;
    public boolean j;

    public ql0(Appendable appendable) {
        this.i = (Appendable) jse.s(appendable);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j = true;
        Appendable appendable = this.i;
        if (appendable instanceof Closeable) {
            ((Closeable) appendable).close();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        h();
        Appendable appendable = this.i;
        if (appendable instanceof Flushable) {
            ((Flushable) appendable).flush();
        }
    }

    public final void h() throws IOException {
        if (this.j) {
            throw new IOException("Cannot write to a closed writer.");
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        h();
        this.i.append(new String(cArr, i, i2));
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        h();
        this.i.append((char) i);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) throws IOException {
        h();
        this.i.append(c);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        jse.s(str);
        h();
        this.i.append(str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        h();
        this.i.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) throws IOException {
        h();
        this.i.append(charSequence, i, i2);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        jse.s(str);
        h();
        this.i.append(str, i, i2 + i);
    }
}
