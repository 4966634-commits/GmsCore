package com.garmin.fit;

import androidx.media3.extractor.ts.TsExtractor;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import java.math.BigInteger;
import java.util.HashMap;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.ShortCompanionObject;

/* loaded from: classes9.dex */
public class Fit {
    public static final Float A;
    public static final Float B;
    public static final Float C;
    public static final Double D;
    public static final Double E;
    public static final Double F;
    public static final Short G;
    public static final Short H;
    public static final Short I;
    public static final Integer J;
    public static final Integer K;
    public static final Integer L;
    public static final Long M;
    public static final Long N;
    public static final Long O;
    public static final Short P;
    public static final Short Q;
    public static final Short R;
    public static final Long S;
    public static final Long T;
    public static final Long U;
    public static final BigInteger V;
    public static final BigInteger W;
    public static final BigInteger X;
    public static final BigInteger Y;
    public static final BigInteger Z;
    public static final BigInteger a0;
    public static final int[] b0;
    public static final byte[] c0;
    public static final HashMap<Integer, Object> d0;
    public static final HashMap<Integer, Object> e0;
    public static final HashMap<Integer, Object> f0;
    public static final Short g;
    public static final Byte h;
    public static final Byte i;
    public static final Byte j;
    public static final Short k;
    public static final Short l;
    public static final Short m;
    public static final Short n;
    public static final Short o;
    public static final Short p;
    public static final Integer q;
    public static final Integer r;
    public static final Integer s;
    public static final Integer t;
    public static final Integer u;
    public static final Integer v;
    public static final Long w;
    public static final Long x;
    public static final Long y;
    public static final String z;
    public static final int a = ProtocolVersion.getHighestVersion().getVersion();
    public static final int b = ProtocolVersion.getHighestVersion().getMajor();
    public static final int c = ProtocolVersion.getHighestVersion().getMinor();
    public static final String d = new String();
    public static final Short e = (short) 255;
    public static final Short f = (short) 0;

    public enum ProtocolVersion {
        V1_0(1, 0),
        V2_0(2, 0);

        private final int major;
        private final int minor;

        ProtocolVersion(int i, int i2) {
            this.major = i;
            this.minor = i2;
        }

        public static ProtocolVersion getHighestVersion() {
            return V2_0;
        }

        public int getMajor() {
            return this.major;
        }

        public int getMinor() {
            return this.minor;
        }

        public int getVersion() {
            return this.minor | (this.major << 4);
        }
    }

    static {
        Short shDecode = Short.decode("0xFF");
        g = shDecode;
        h = (byte) 127;
        Byte bValueOf = Byte.valueOf(ByteCompanionObject.MIN_VALUE);
        i = bValueOf;
        Byte bDecode = Byte.decode("0x7F");
        j = bDecode;
        k = (short) 255;
        l = (short) 0;
        Short shDecode2 = Short.decode("0xFF");
        m = shDecode2;
        Short shValueOf = Short.valueOf(ShortCompanionObject.MAX_VALUE);
        n = shValueOf;
        Short shValueOf2 = Short.valueOf(ShortCompanionObject.MIN_VALUE);
        o = shValueOf2;
        Short shDecode3 = Short.decode("0x7FFF");
        p = shDecode3;
        Integer numDecode = Integer.decode("0xFFFF");
        q = numDecode;
        Integer numDecode2 = Integer.decode("0");
        r = numDecode2;
        Integer numDecode3 = Integer.decode("0xFFFF");
        s = numDecode3;
        t = Integer.MAX_VALUE;
        u = Integer.MIN_VALUE;
        Integer numDecode4 = Integer.decode("0x7FFFFFFF");
        v = numDecode4;
        Long lDecode = Long.decode("0xFFFFFFFF");
        w = lDecode;
        Long lDecode2 = Long.decode("0");
        x = lDecode2;
        Long lDecode3 = Long.decode("0xFFFFFFFF");
        y = lDecode3;
        String str = new String();
        z = str;
        Float fValueOf = Float.valueOf(Float.intBitsToFloat(-1));
        A = fValueOf;
        Float fValueOf2 = Float.valueOf(Float.MAX_VALUE);
        B = fValueOf2;
        Float fValueOf3 = Float.valueOf(-3.4028235E38f);
        C = fValueOf3;
        Double dValueOf = Double.valueOf(Double.longBitsToDouble(-1L));
        D = dValueOf;
        Double dValueOf2 = Double.valueOf(Double.MAX_VALUE);
        E = dValueOf2;
        Double dValueOf3 = Double.valueOf(-1.7976931348623157E308d);
        F = dValueOf3;
        G = (short) 255;
        H = (short) 0;
        Short shDecode4 = Short.decode("0x00");
        I = shDecode4;
        J = 65535;
        K = 0;
        Integer numDecode5 = Integer.decode("0x0000");
        L = numDecode5;
        Long lDecode4 = Long.decode("0xFFFFFFFF");
        M = lDecode4;
        Long lDecode5 = Long.decode("0");
        N = lDecode5;
        Long lDecode6 = Long.decode("0x00000000");
        O = lDecode6;
        P = (short) 255;
        Q = (short) 0;
        R = (short) 255;
        S = Long.MAX_VALUE;
        T = Long.MIN_VALUE;
        Long lDecode7 = Long.decode("0x7FFFFFFFFFFFFFFF");
        U = lDecode7;
        BigInteger bigInteger = new BigInteger("FFFFFFFFFFFFFFFF", 16);
        V = bigInteger;
        BigInteger bigInteger2 = new BigInteger("00000000000000000");
        W = bigInteger2;
        BigInteger bigInteger3 = new BigInteger("FFFFFFFFFFFFFFFF", 16);
        X = bigInteger3;
        BigInteger bigInteger4 = new BigInteger("FFFFFFFFFFFFFFFF", 16);
        Y = bigInteger4;
        BigInteger bigInteger5 = new BigInteger("0000000000000000");
        Z = bigInteger5;
        BigInteger bigInteger6 = new BigInteger("0000000000000000", 16);
        a0 = bigInteger6;
        b0 = new int[]{1, 1, 1, 2, 2, 4, 4, 1, 4, 8, 1, 2, 4, 1, 8, 8, 8};
        c0 = new byte[]{-17, -69, -65};
        HashMap<Integer, Object> map = new HashMap<>(20);
        d0 = map;
        map.put(0, shDecode);
        map.put(1, bDecode);
        map.put(2, shDecode2);
        Integer numValueOf = Integer.valueOf(FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE);
        map.put(numValueOf, shDecode3);
        map.put(132, numDecode3);
        Integer numValueOf2 = Integer.valueOf(FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE);
        map.put(numValueOf2, numDecode4);
        map.put(134, lDecode3);
        map.put(7, str);
        Integer numValueOf3 = Integer.valueOf(TsExtractor.TS_STREAM_TYPE_DTS_HD);
        map.put(numValueOf3, fValueOf);
        map.put(137, dValueOf);
        map.put(10, shDecode4);
        map.put(139, numDecode5);
        map.put(140, lDecode6);
        map.put(13, (short) 255);
        map.put(142, lDecode7);
        map.put(143, bigInteger3);
        map.put(Integer.valueOf(NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE), bigInteger6);
        HashMap<Integer, Object> map2 = new HashMap<>(20);
        e0 = map2;
        map2.put(0, (short) 0);
        map2.put(1, bValueOf);
        map2.put(2, (short) 0);
        map2.put(numValueOf, shValueOf2);
        map2.put(132, numDecode2);
        map2.put(numValueOf2, Integer.MIN_VALUE);
        map2.put(134, lDecode2);
        map2.put(numValueOf3, fValueOf3);
        map2.put(137, dValueOf3);
        map2.put(10, (short) 0);
        map2.put(139, 0);
        map2.put(140, lDecode5);
        map2.put(13, (short) 0);
        map2.put(142, Long.MIN_VALUE);
        map2.put(143, bigInteger2);
        map2.put(Integer.valueOf(NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE), bigInteger5);
        HashMap<Integer, Object> map3 = new HashMap<>(20);
        f0 = map3;
        map3.put(0, (short) 255);
        map3.put(1, (byte) 127);
        map3.put(2, (short) 255);
        map3.put(numValueOf, shValueOf);
        map3.put(132, numDecode);
        map3.put(numValueOf2, Integer.MAX_VALUE);
        map3.put(134, lDecode);
        map3.put(numValueOf3, fValueOf2);
        map3.put(137, dValueOf2);
        map3.put(10, (short) 255);
        map3.put(139, 65535);
        map3.put(140, lDecode4);
        map3.put(13, (short) 255);
        map3.put(142, Long.MAX_VALUE);
        map3.put(143, bigInteger);
        map3.put(Integer.valueOf(NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE), bigInteger4);
    }
}
