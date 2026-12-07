package com.squareup.okhttp.internal.framed;

import com.oplus.aiunit.vision.j6a;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.u58;
import com.oplus.aiunit.vision.xed;
import com.oplus.aiunit.vision.y22;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.ByteString;

/* loaded from: classes12.dex */
class NameValueBlockReader {
    private int compressedLimit;
    private final j6a inflaterSource;
    private final y22 source;

    public NameValueBlockReader(y22 y22Var) {
        j6a j6aVar = new j6a(new u58(y22Var) { // from class: com.squareup.okhttp.internal.framed.NameValueBlockReader.1
            @Override // com.oplus.aiunit.vision.u58, com.oplus.aiunit.vision.ztj
            public long read(l22 l22Var, long j) throws IOException {
                if (NameValueBlockReader.this.compressedLimit == 0) {
                    return -1L;
                }
                long j2 = super.read(l22Var, Math.min(j, NameValueBlockReader.this.compressedLimit));
                if (j2 == -1) {
                    return -1L;
                }
                NameValueBlockReader.this.compressedLimit = (int) (r5.compressedLimit - j2);
                return j2;
            }
        }, new Inflater() { // from class: com.squareup.okhttp.internal.framed.NameValueBlockReader.2
            @Override // java.util.zip.Inflater
            public int inflate(byte[] bArr, int i, int i2) throws DataFormatException {
                int iInflate = super.inflate(bArr, i, i2);
                if (iInflate != 0 || !needsDictionary()) {
                    return iInflate;
                }
                setDictionary(Spdy3.DICTIONARY);
                return super.inflate(bArr, i, i2);
            }
        });
        this.inflaterSource = j6aVar;
        this.source = xed.d(j6aVar);
    }

    private void doneReading() throws IOException {
        if (this.compressedLimit > 0) {
            this.inflaterSource.v();
            if (this.compressedLimit == 0) {
                return;
            }
            throw new IOException("compressedLimit > 0: " + this.compressedLimit);
        }
    }

    private ByteString readByteString() throws IOException {
        return this.source.r(this.source.readInt());
    }

    public void close() throws IOException {
        this.source.close();
    }

    public List<Header> readNameValueBlock(int i) throws IOException {
        this.compressedLimit += i;
        int i2 = this.source.readInt();
        if (i2 < 0) {
            throw new IOException("numberOfPairs < 0: " + i2);
        }
        if (i2 > 1024) {
            throw new IOException("numberOfPairs > 1024: " + i2);
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            ByteString asciiLowercase = readByteString().toAsciiLowercase();
            ByteString byteString = readByteString();
            if (asciiLowercase.size() == 0) {
                throw new IOException("name.size == 0");
            }
            arrayList.add(new Header(asciiLowercase, byteString));
        }
        doneReading();
        return arrayList;
    }
}
