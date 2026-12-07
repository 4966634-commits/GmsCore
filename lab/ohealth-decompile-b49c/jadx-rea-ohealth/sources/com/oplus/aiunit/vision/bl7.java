package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Fit;
import com.garmin.fit.FitRuntimeException;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes9.dex */
public abstract class bl7 {
    public static boolean b = false;
    public ArrayList<Object> a = new ArrayList<>();

    public bl7() {
    }

    public final void a(int i, Object obj) {
        boolean z = obj instanceof String;
        if (!z || !obj.equals("")) {
            if (!z) {
                this.a.set(i, q(Integer.valueOf(n()), obj));
                return;
            } else {
                if (((String) obj).getBytes(StandardCharsets.UTF_8).length > 254) {
                    throw new FitRuntimeException(String.format("Invalid string size. Byte count can not be greater than %d bytes.", 254));
                }
                this.a.set(i, obj);
                return;
            }
        }
        int iN = n();
        if (iN != 0 && iN != 1 && iN != 2) {
            if (iN == 7) {
                this.a.set(i, q(Integer.valueOf(n()), obj));
                return;
            }
            if (iN != 10 && iN != 13 && iN != 136 && iN != 137 && iN != 139 && iN != 140) {
                switch (iN) {
                    case CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE:
                    case 132:
                    case CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE:
                    case 134:
                        break;
                    default:
                        switch (iN) {
                            case 142:
                            case 143:
                            case CID_NTF_SYNC_NEED_ICON_VALUE:
                                break;
                            default:
                                return;
                        }
                }
            }
        }
        this.a.set(i, Fit.d0.get(Integer.valueOf(n())));
    }

    public void b(Object obj) {
        if (!(obj instanceof Number) || n() != 7) {
            this.a.add(obj);
            return;
        }
        String strL = l(0, null);
        Number number = (Number) obj;
        if (strL == null) {
            strL = "";
        }
        s(0, strL + String.valueOf((char) number.intValue()), null);
    }

    public abstract String c();

    public Long d(int i, int i2) {
        return e(i, m(i2));
    }

    public Long e(int i, dtl dtlVar) {
        Object objP = p(i, dtlVar);
        if (objP == null) {
            return null;
        }
        return Long.valueOf(((Number) objP).longValue());
    }

    public String f() {
        return g(null);
    }

    public final String g(dtl dtlVar) {
        return dtlVar == null ? c() : dtlVar.a;
    }

    public int h() {
        return this.a.size();
    }

    public abstract double i();

    public abstract double j();

    public int k() {
        int iN = n();
        if (iN != 0 && iN != 1 && iN != 2) {
            int length = 0;
            if (iN == 7) {
                Iterator<Object> it = this.a.iterator();
                while (it.hasNext()) {
                    try {
                        length += it.next().toString().getBytes("UTF-8").length + 1;
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
                return length;
            }
            if (iN != 10 && iN != 13 && iN != 136 && iN != 137 && iN != 139 && iN != 140) {
                switch (iN) {
                    case CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE:
                    case 132:
                    case CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE:
                    case 134:
                        break;
                    default:
                        switch (iN) {
                            case 142:
                            case 143:
                            case CID_NTF_SYNC_NEED_ICON_VALUE:
                                break;
                            default:
                                return 0;
                        }
                }
            }
        }
        return h() * Fit.b0[n() & 31];
    }

    public String l(int i, dtl dtlVar) {
        Object objP = p(i, dtlVar);
        int iO = o(dtlVar);
        if (objP == null) {
            return null;
        }
        if (b || !Fit.d0.get(Integer.valueOf(iO)).equals(objP)) {
            return objP.toString();
        }
        return null;
    }

    public abstract dtl m(int i);

    public abstract int n();

    public final int o(dtl dtlVar) {
        return dtlVar == null ? n() : dtlVar.b;
    }

    public Object p(int i, dtl dtlVar) {
        double dJ;
        double dI;
        if (i >= this.a.size()) {
            return null;
        }
        if (dtlVar == null) {
            dJ = j();
            dI = i();
        } else {
            dJ = dtlVar.c;
            dI = dtlVar.d;
        }
        int iO = o(dtlVar);
        Object obj = this.a.get(i);
        if (!(obj instanceof Number)) {
            return obj;
        }
        HashMap<Integer, Object> map = Fit.d0;
        return map.get(Integer.valueOf(iO)).equals(obj) ? map.get(Integer.valueOf(iO)) : (dJ == 1.0d && dI == AudioStats.AUDIO_AMPLITUDE_NONE) ? obj : Double.valueOf((((Number) obj).doubleValue() / dJ) - dI);
    }

    public final Object q(Integer num, Object obj) {
        HashMap<Integer, Object> map = Fit.e0;
        if (map.get(num) != null) {
            HashMap<Integer, Object> map2 = Fit.f0;
            if (map2.get(num) != null) {
                try {
                    BigDecimal bigDecimal = new BigDecimal(map.get(num).toString());
                    BigDecimal bigDecimal2 = new BigDecimal(map2.get(num).toString());
                    BigDecimal bigDecimal3 = new BigDecimal(obj.toString());
                    if (bigDecimal3.compareTo(bigDecimal) >= 0 && bigDecimal3.compareTo(bigDecimal2) <= 0) {
                        return obj;
                    }
                    return Fit.d0.get(num);
                } catch (NumberFormatException unused) {
                    return Fit.d0.get(num);
                }
            }
        }
        return obj;
    }

    public void r(int i, Object obj, int i2) {
        dtl dtlVarM;
        if (i2 != 65535) {
            dtlVarM = m(i2);
            if (dtlVarM == null) {
                throw new FitRuntimeException("com.garmin.fit.Field.setValue(): " + i2 + " is not a valid subfield index of " + f() + ".");
            }
        } else {
            dtlVarM = null;
        }
        s(i, obj, dtlVarM);
    }

    public void s(int i, Object obj, dtl dtlVar) {
        double dJ;
        double dI;
        while (i >= h()) {
            b(new Object());
        }
        if (dtlVar == null) {
            dJ = j();
            dI = i();
        } else {
            dJ = dtlVar.c;
            dI = dtlVar.d;
        }
        if (obj == null) {
            this.a.set(i, null);
            return;
        }
        if (!(obj instanceof Number) || (dJ == 1.0d && dI == AudioStats.AUDIO_AMPLITUDE_NONE)) {
            a(i, obj);
            return;
        }
        double dDoubleValue = (((Number) obj).doubleValue() + dI) * dJ;
        int iN = n();
        if (iN != 0) {
            if (iN == 1) {
                this.a.set(i, q(Integer.valueOf(n()), Long.valueOf(Math.round(dDoubleValue))));
                return;
            }
            if (iN != 2) {
                if (iN == 7) {
                    this.a.set(i, Double.valueOf(dDoubleValue).toString());
                    return;
                }
                if (iN != 10) {
                    if (iN == 13) {
                        this.a.set(i, Long.valueOf(Math.round(dDoubleValue)));
                        return;
                    }
                    if (iN == 136) {
                        this.a.set(i, q(Integer.valueOf(n()), Double.valueOf(dDoubleValue)));
                        return;
                    }
                    if (iN == 137) {
                        this.a.set(i, q(Integer.valueOf(n()), Double.valueOf(dDoubleValue)));
                        return;
                    }
                    if (iN != 139) {
                        if (iN != 140) {
                            switch (iN) {
                                case CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE:
                                    break;
                                case 132:
                                case CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE:
                                    break;
                                case 134:
                                    break;
                                default:
                                    switch (iN) {
                                        case 143:
                                        case CID_NTF_SYNC_NEED_ICON_VALUE:
                                            long jRound = Math.round(dDoubleValue);
                                            int i2 = Fit.b0[n() & 31];
                                            byte[] bArr = new byte[i2];
                                            for (int i3 = 0; i3 < i2; i3++) {
                                                bArr[i3] = (byte) (jRound >>> (i3 * 8));
                                            }
                                            this.a.set(i, q(Integer.valueOf(n()), new BigInteger(1, bArr)));
                                            break;
                                    }
                                    return;
                            }
                        }
                        this.a.set(i, q(Integer.valueOf(n()), Long.valueOf(Math.round(dDoubleValue))));
                        return;
                    }
                    this.a.set(i, q(Integer.valueOf(n()), Long.valueOf(Math.round(dDoubleValue))));
                    return;
                }
            }
        }
        this.a.set(i, q(Integer.valueOf(n()), Long.valueOf(Math.round(dDoubleValue))));
    }

    public void t(OutputStream outputStream) throws IOException {
        Iterator<Object> it = this.a.iterator();
        while (it.hasNext()) {
            v(outputStream, it.next());
        }
    }

    public void u(OutputStream outputStream, fl7 fl7Var) {
        int iA = fl7Var.a() - k();
        t(outputStream);
        while (iA > 0) {
            v(outputStream, null);
            iA -= Fit.b0[n() & 31];
        }
    }

    public final void v(OutputStream outputStream, Object obj) throws IOException {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            if (obj != null) {
                int iN = n();
                if (iN != 0 && iN != 1 && iN != 2) {
                    if (iN == 7) {
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, "UTF-8");
                        outputStreamWriter.write(obj.toString());
                        outputStreamWriter.flush();
                        outputStream.write(0);
                        return;
                    }
                    if (iN != 10 && iN != 13) {
                        if (iN == 136) {
                            dataOutputStream.writeFloat(((Number) obj).floatValue());
                            return;
                        }
                        if (iN == 137) {
                            dataOutputStream.writeDouble(((Number) obj).doubleValue());
                            return;
                        }
                        if (iN != 139) {
                            if (iN != 140) {
                                switch (iN) {
                                    case CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE:
                                    case 132:
                                        break;
                                    case CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE:
                                    case 134:
                                        break;
                                    default:
                                        switch (iN) {
                                            case 142:
                                            case 143:
                                            case CID_NTF_SYNC_NEED_ICON_VALUE:
                                                dataOutputStream.writeLong(((Number) obj).longValue());
                                                break;
                                        }
                                }
                            }
                            dataOutputStream.writeInt((int) Math.round(((Number) obj).doubleValue()));
                            return;
                        }
                        dataOutputStream.writeShort((int) Math.round(((Number) obj).doubleValue()));
                        return;
                    }
                }
                if (obj instanceof String) {
                    System.err.printf("Field.write(): Field %s value should not be string value %s\n", c(), obj);
                }
                dataOutputStream.writeByte((int) Math.round(((Number) obj).doubleValue()));
            }
            int iN2 = n();
            if (iN2 == 0) {
                dataOutputStream.writeByte(Fit.g.shortValue());
                return;
            }
            if (iN2 == 1) {
                dataOutputStream.writeByte(Fit.j.byteValue());
                return;
            }
            if (iN2 == 2) {
                dataOutputStream.writeByte(Fit.m.shortValue());
                return;
            }
            if (iN2 == 7) {
                dataOutputStream.writeByte(0);
                return;
            }
            if (iN2 == 10) {
                dataOutputStream.writeByte(Fit.I.shortValue());
                return;
            }
            if (iN2 == 13) {
                dataOutputStream.writeByte(Fit.R.shortValue());
                return;
            }
            if (iN2 == 136) {
                dataOutputStream.writeFloat(Fit.A.floatValue());
                return;
            }
            if (iN2 == 137) {
                dataOutputStream.writeDouble(Fit.D.doubleValue());
                return;
            }
            if (iN2 == 139) {
                dataOutputStream.writeShort(Fit.L.intValue());
                return;
            }
            if (iN2 == 140) {
                dataOutputStream.writeInt((int) Fit.O.longValue());
                return;
            }
            switch (iN2) {
                case CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE:
                    dataOutputStream.writeShort(Fit.p.shortValue());
                    break;
                case 132:
                    dataOutputStream.writeShort(Fit.s.intValue());
                    break;
                case CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE:
                    dataOutputStream.writeInt(Fit.v.intValue());
                    break;
                case 134:
                    dataOutputStream.writeInt((int) Fit.y.longValue());
                    break;
                default:
                    switch (iN2) {
                        case 142:
                            dataOutputStream.writeLong(Fit.U.longValue());
                            break;
                        case 143:
                            dataOutputStream.writeLong(Fit.X.longValue());
                            break;
                        case CID_NTF_SYNC_NEED_ICON_VALUE:
                            dataOutputStream.writeLong(Fit.a0.longValue());
                            break;
                    }
            }
        } catch (IOException unused) {
        }
    }

    public bl7(bl7 bl7Var) {
        if (bl7Var != null) {
            Iterator<Object> it = bl7Var.a.iterator();
            while (it.hasNext()) {
                this.a.add(it.next());
            }
        }
    }
}
