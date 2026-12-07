package com.google.common.hash;

import com.oplus.aiunit.vision.k5a;
import com.oplus.aiunit.vision.zo8;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

/* loaded from: classes4.dex */
public final class Hashing {
    public static final int a = (int) System.currentTimeMillis();

    public enum ChecksumType implements k5a<Checksum> {
        CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing.ChecksumType.1
            @Override // com.google.common.hash.Hashing.ChecksumType, com.oplus.aiunit.vision.hxl
            public Checksum get() {
                return new CRC32();
            }
        },
        ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing.ChecksumType.2
            @Override // com.google.common.hash.Hashing.ChecksumType, com.oplus.aiunit.vision.hxl
            public Checksum get() {
                return new Adler32();
            }
        };

        public final zo8 hashFunction;

        @Override // com.oplus.aiunit.vision.hxl
        public abstract /* synthetic */ Object get();

        ChecksumType(String str) {
            this.hashFunction = new ChecksumHashFunction(this, 32, str);
        }
    }

    public static zo8 a() {
        return Murmur3_128HashFunction.MURMUR3_128;
    }
}
