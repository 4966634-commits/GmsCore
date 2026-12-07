package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.UShort;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes9.dex */
public class dv6 implements Closeable, AutoCloseable {
    public final int i = 1179403647;
    public final FileChannel j;

    public dv6(File file) throws FileNotFoundException {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.j = new FileInputStream(file).getChannel();
    }

    public List<String> B() throws IOException {
        long j;
        long j2;
        this.j.position(0L);
        ArrayList arrayList = new ArrayList();
        yu6 yu6VarV = v();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(yu6VarV.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j3 = yu6VarV.f;
        int i = 0;
        if (j3 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j3 = yu6VarV.c(0).a;
        }
        long j4 = 0;
        while (true) {
            j = 1;
            if (j4 >= j3) {
                j2 = 0;
                break;
            }
            zu6 zu6VarB = yu6VarV.b(j4);
            if (zu6VarB.a == 2) {
                j2 = zu6VarB.b;
                break;
            }
            j4++;
        }
        if (j2 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j5 = 0;
        while (true) {
            xu6 xu6VarA = yu6VarV.a(j2, i);
            long j6 = j;
            long j7 = xu6VarA.a;
            if (j7 == j6) {
                arrayList2.add(Long.valueOf(xu6VarA.b));
            } else if (j7 == 5) {
                j5 = xu6VarA.b;
            }
            i++;
            if (xu6VarA.a == 0) {
                break;
            }
            j = j6;
            j3 = j3;
        }
        if (j5 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jH = h(yu6VarV, j3, j5);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(Y(byteBufferAllocate, ((Long) it.next()).longValue() + jH));
        }
        return arrayList;
    }

    public void C(ByteBuffer byteBuffer, long j, int i) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i);
        long j2 = 0;
        while (j2 < i) {
            int i2 = this.j.read(byteBuffer, j + j2);
            if (i2 == -1) {
                throw new EOFException();
            }
            j2 += i2;
        }
        byteBuffer.position(0);
    }

    public short S(ByteBuffer byteBuffer, long j) throws IOException {
        C(byteBuffer, j, 1);
        return (short) (byteBuffer.get() & 255);
    }

    public int T(ByteBuffer byteBuffer, long j) throws IOException {
        C(byteBuffer, j, 2);
        return byteBuffer.getShort() & UShort.MAX_VALUE;
    }

    public long W(ByteBuffer byteBuffer, long j) throws IOException {
        C(byteBuffer, j, 8);
        return byteBuffer.getLong();
    }

    public String Y(ByteBuffer byteBuffer, long j) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short S = S(byteBuffer, j);
            if (S == 0) {
                return sb.toString();
            }
            sb.append((char) S);
            j = j2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j.close();
    }

    public long f0(ByteBuffer byteBuffer, long j) throws IOException {
        C(byteBuffer, j, 4);
        return byteBuffer.getInt() & 4294967295L;
    }

    public final long h(yu6 yu6Var, long j, long j2) throws IOException {
        for (long j3 = 0; j3 < j; j3++) {
            zu6 zu6VarB = yu6Var.b(j3);
            if (zu6VarB.a == 1) {
                long j4 = zu6VarB.c;
                if (j4 <= j2 && j2 <= zu6VarB.d + j4) {
                    return (j2 - j4) + zu6VarB.b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public yu6 v() throws IOException {
        this.j.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (f0(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short S = S(byteBufferAllocate, 4L);
        boolean z = S(byteBufferAllocate, 5L) == 2;
        if (S == 1) {
            return new bv6(z, this);
        }
        if (S == 2) {
            return new cv6(z, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }
}
