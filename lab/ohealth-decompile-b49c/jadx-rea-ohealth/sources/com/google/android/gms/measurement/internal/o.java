package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.a1;
import com.google.android.gms.internal.measurement.c1;
import com.google.android.gms.internal.measurement.d1;
import com.google.android.gms.internal.measurement.e0;
import com.google.android.gms.internal.measurement.e1;
import com.google.android.gms.internal.measurement.f0;
import com.google.android.gms.internal.measurement.f1;
import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.internal.measurement.r1;
import com.google.android.gms.internal.measurement.u1;
import com.google.android.gms.internal.measurement.v0;
import com.google.android.gms.internal.measurement.w0;
import com.google.android.gms.internal.measurement.x0;
import com.google.android.gms.internal.measurement.y0;
import com.google.android.gms.internal.measurement.zzff$zzd;
import com.google.android.gms.internal.measurement.zzff$zzf;
import com.google.android.gms.internal.measurement.zzfn$zzi;
import com.google.android.gms.internal.measurement.zzjt;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.measurement.internal.zzin;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.arq;
import com.oplus.aiunit.vision.bgr;
import com.oplus.aiunit.vision.bkq;
import com.oplus.aiunit.vision.css;
import com.oplus.aiunit.vision.cuq;
import com.oplus.aiunit.vision.djr;
import com.oplus.aiunit.vision.fkq;
import com.oplus.aiunit.vision.hkr;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.jls;
import com.oplus.aiunit.vision.l0s;
import com.oplus.aiunit.vision.lns;
import com.oplus.aiunit.vision.mls;
import com.oplus.aiunit.vision.nkr;
import com.oplus.aiunit.vision.ntr;
import com.oplus.aiunit.vision.oss;
import com.oplus.aiunit.vision.qhs;
import com.oplus.aiunit.vision.rnq;
import com.oplus.aiunit.vision.ror;
import com.oplus.aiunit.vision.rqq;
import com.oplus.aiunit.vision.srs;
import com.oplus.aiunit.vision.tas;
import com.oplus.aiunit.vision.vjq;
import com.oplus.aiunit.vision.vws;
import com.oplus.aiunit.vision.wms;
import com.oplus.aiunit.vision.y93;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class o extends mls {
    public o(n nVar) {
        super(nVar);
    }

    public static a1 A(y0 y0Var, String str) {
        for (a1 a1Var : y0Var.b0()) {
            if (a1Var.b0().equals(str)) {
                return a1Var;
            }
        }
        return null;
    }

    public static <BuilderT extends tas> BuilderT D(BuilderT buildert, byte[] bArr) throws zzjt {
        r1 r1VarA = r1.a();
        return r1VarA != null ? (BuilderT) buildert.Y(bArr, r1VarA) : (BuilderT) buildert.zza(bArr);
    }

    public static String H(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static List<Long> I(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i << 6) + i2;
                if (i3 < bitSet.length()) {
                    if (bitSet.get(i3)) {
                        j |= 1 << i2;
                    }
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static void L(Uri.Builder builder, String str, String str2, Set<String> set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static void M(Uri.Builder builder, String[] strArr, Bundle bundle, Set<String> set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(Consistents.CONTACT_DOS);
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                L(builder, str3, string, set);
            }
        }
    }

    public static void N(y0.a aVar, String str, Object obj) {
        List<a1> listG = aVar.G();
        int i = 0;
        while (true) {
            if (i >= listG.size()) {
                i = -1;
                break;
            } else if (str.equals(listG.get(i).b0())) {
                break;
            } else {
                i++;
            }
        }
        a1.a aVarV = a1.X().v(str);
        if (obj instanceof Long) {
            aVarV.s(((Long) obj).longValue());
        } else if (obj instanceof String) {
            aVarV.x((String) obj);
        } else if (obj instanceof Double) {
            aVarV.r(((Double) obj).doubleValue());
        }
        if (i >= 0) {
            aVar.s(i, aVarV);
        } else {
            aVar.v(aVarV);
        }
    }

    public static void R(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static void T(StringBuilder sb, int i, String str, zzff$zzd zzff_zzd) {
        if (zzff_zzd == null) {
            return;
        }
        R(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (zzff_zzd.L()) {
            V(sb, i, "comparison_type", zzff_zzd.E().name());
        }
        if (zzff_zzd.N()) {
            V(sb, i, "match_as_float", Boolean.valueOf(zzff_zzd.K()));
        }
        if (zzff_zzd.M()) {
            V(sb, i, "comparison_value", zzff_zzd.H());
        }
        if (zzff_zzd.P()) {
            V(sb, i, "min_comparison_value", zzff_zzd.J());
        }
        if (zzff_zzd.O()) {
            V(sb, i, "max_comparison_value", zzff_zzd.I());
        }
        R(sb, i);
        sb.append("}\n");
    }

    public static void U(StringBuilder sb, int i, String str, d1 d1Var) {
        if (d1Var == null) {
            return;
        }
        R(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (d1Var.H() != 0) {
            R(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : d1Var.X()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(Consistents.SPLIT_DOS);
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (d1Var.P() != 0) {
            R(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : d1Var.a0()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(Consistents.SPLIT_DOS);
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (d1Var.l() != 0) {
            R(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (x0 x0Var : d1Var.W()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(Consistents.SPLIT_DOS);
                }
                sb.append(x0Var.M() ? Integer.valueOf(x0Var.l()) : null);
                sb.append(":");
                sb.append(x0Var.L() ? Long.valueOf(x0Var.I()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (d1Var.L() != 0) {
            R(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (e1 e1Var : d1Var.Z()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(Consistents.SPLIT_DOS);
                }
                sb.append(e1Var.N() ? Integer.valueOf(e1Var.I()) : null);
                sb.append(": [");
                Iterator<Long> it = e1Var.M().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(Consistents.SPLIT_DOS);
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        R(sb, 3);
        sb.append("}\n");
    }

    public static void V(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        R(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    @WorkerThread
    public static boolean Y(zzbf zzbfVar, zzn zznVar) {
        ise.l(zzbfVar);
        ise.l(zznVar);
        return (TextUtils.isEmpty(zznVar.zzb) && TextUtils.isEmpty(zznVar.zzp)) ? false : true;
    }

    public static boolean Z(List<Long> list, int i) {
        if (i < (list.size() << 6)) {
            return ((1 << (i % 64)) & list.get(i / 64).longValue()) != 0;
        }
        return false;
    }

    public static Object a0(y0 y0Var, String str) {
        a1 a1VarA = A(y0Var, str);
        if (a1VarA == null) {
            return null;
        }
        if (a1VarA.i0()) {
            return a1VarA.c0();
        }
        if (a1VarA.g0()) {
            return Long.valueOf(a1VarA.V());
        }
        if (a1VarA.e0()) {
            return Double.valueOf(a1VarA.E());
        }
        if (a1VarA.T() <= 0) {
            return null;
        }
        List<a1> listD0 = a1VarA.d0();
        ArrayList arrayList = new ArrayList();
        for (a1 a1Var : listD0) {
            if (a1Var != null) {
                Bundle bundle = new Bundle();
                for (a1 a1Var2 : a1Var.d0()) {
                    if (a1Var2.i0()) {
                        bundle.putString(a1Var2.b0(), a1Var2.c0());
                    } else if (a1Var2.g0()) {
                        bundle.putLong(a1Var2.b0(), a1Var2.V());
                    } else if (a1Var2.e0()) {
                        bundle.putDouble(a1Var2.b0(), a1Var2.E());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static boolean b0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static int t(c1.a aVar, String str) {
        if (aVar == null) {
            return -1;
        }
        for (int i = 0; i < aVar.X(); i++) {
            if (str.equals(aVar.G0(i).X())) {
                return i;
            }
        }
        return -1;
    }

    public static Bundle w(List<a1> list) {
        Bundle bundle = new Bundle();
        for (a1 a1Var : list) {
            String strB0 = a1Var.b0();
            if (a1Var.e0()) {
                bundle.putDouble(strB0, a1Var.E());
            } else if (a1Var.f0()) {
                bundle.putFloat(strB0, a1Var.P());
            } else if (a1Var.i0()) {
                bundle.putString(strB0, a1Var.c0());
            } else if (a1Var.g0()) {
                bundle.putLong(strB0, a1Var.V());
            }
        }
        return bundle;
    }

    public final zzbf B(vjq vjqVar) {
        Object obj;
        Bundle bundleX = x(vjqVar.g(), true);
        String string = (!bundleX.containsKey("_o") || (obj = bundleX.get("_o")) == null) ? zzfjs.zzaA : obj.toString();
        String strB = l0s.b(vjqVar.e());
        if (strB == null) {
            strB = vjqVar.e();
        }
        return new zzbf(strB, new zzba(bundleX), string, vjqVar.a());
    }

    @TargetApi(30)
    public final zzmu C(String str, c1.a aVar, y0.a aVar2, String str2) {
        int iIndexOf;
        if (!srs.a() || !b().y(str, cuq.C0)) {
            return null;
        }
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        String[] strArrSplit = b().w(str, cuq.f0).split(Consistents.CONTACT_DOS);
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) str3));
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        jls jlsVarO = o();
        String strM = jlsVarO.m().M(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(jlsVarO.b().w(str, cuq.Y));
        if (TextUtils.isEmpty(strM)) {
            builder.authority(jlsVarO.b().w(str, cuq.Z));
        } else {
            builder.authority(strM + "." + jlsVarO.b().w(str, cuq.Z));
        }
        builder.path(jlsVarO.b().w(str, cuq.a0));
        L(builder, "gmp_app_id", aVar.b1(), setUnmodifiableSet);
        L(builder, "gmp_version", "95001", setUnmodifiableSet);
        String strY0 = aVar.Y0();
        fkq fkqVarB = b();
        djr<Boolean> djrVar = cuq.F0;
        if (fkqVarB.y(str, djrVar) && m().W(str)) {
            strY0 = "";
        }
        L(builder, "app_instance_id", strY0, setUnmodifiableSet);
        L(builder, "rdid", aVar.d1(), setUnmodifiableSet);
        L(builder, "bundle_id", aVar.X0(), setUnmodifiableSet);
        String strF = aVar2.F();
        String strA = l0s.a(strF);
        if (!TextUtils.isEmpty(strA)) {
            strF = strA;
        }
        L(builder, "app_event_name", strF, setUnmodifiableSet);
        L(builder, DBTableConstants.ECGRecordTable.APPVERSION, String.valueOf(aVar.I()), setUnmodifiableSet);
        String strC1 = aVar.c1();
        if (b().y(str, djrVar) && m().a0(str) && !TextUtils.isEmpty(strC1) && (iIndexOf = strC1.indexOf(".")) != -1) {
            strC1 = strC1.substring(0, iIndexOf);
        }
        L(builder, DBTableConstants.UserBoundDeviceTable.OS_VERSION, strC1, setUnmodifiableSet);
        L(builder, "timestamp", String.valueOf(aVar2.D()), setUnmodifiableSet);
        if (aVar.H()) {
            L(builder, "lat", "1", setUnmodifiableSet);
        }
        L(builder, "privacy_sandbox_version", String.valueOf(aVar.q()), setUnmodifiableSet);
        L(builder, "trigger_uri_source", "1", setUnmodifiableSet);
        L(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
        L(builder, "request_uuid", str2, setUnmodifiableSet);
        List<a1> listG = aVar2.G();
        Bundle bundle = new Bundle();
        for (a1 a1Var : listG) {
            String strB0 = a1Var.b0();
            if (a1Var.e0()) {
                bundle.putString(strB0, String.valueOf(a1Var.E()));
            } else if (a1Var.f0()) {
                bundle.putString(strB0, String.valueOf(a1Var.P()));
            } else if (a1Var.i0()) {
                bundle.putString(strB0, a1Var.c0());
            } else if (a1Var.g0()) {
                bundle.putString(strB0, String.valueOf(a1Var.V()));
            }
        }
        M(builder, b().w(str, cuq.e0).split(XmlReader.SEPERATOR), bundle, setUnmodifiableSet);
        List<f1> listF = aVar.F();
        Bundle bundle2 = new Bundle();
        for (f1 f1Var : listF) {
            String strX = f1Var.X();
            if (f1Var.a0()) {
                bundle2.putString(strX, String.valueOf(f1Var.E()));
            } else if (f1Var.b0()) {
                bundle2.putString(strX, String.valueOf(f1Var.M()));
            } else if (f1Var.e0()) {
                bundle2.putString(strX, f1Var.Z());
            } else if (f1Var.c0()) {
                bundle2.putString(strX, String.valueOf(f1Var.S()));
            }
        }
        M(builder, b().w(str, cuq.d0).split(XmlReader.SEPERATOR), bundle2, setUnmodifiableSet);
        L(builder, "dma", aVar.G() ? "1" : "0", setUnmodifiableSet);
        if (!aVar.a1().isEmpty()) {
            L(builder, "dma_cps", aVar.a1(), setUnmodifiableSet);
        }
        return new zzmu(builder.build().toString(), jCurrentTimeMillis, 1);
    }

    public final String E(e0 e0Var) {
        if (e0Var == null) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (e0Var.T()) {
            V(sb, 0, "filter_id", Integer.valueOf(e0Var.J()));
        }
        V(sb, 0, "event_name", d().c(e0Var.N()));
        String strH = H(e0Var.P(), e0Var.Q(), e0Var.R());
        if (!strH.isEmpty()) {
            V(sb, 0, "filter_type", strH);
        }
        if (e0Var.S()) {
            T(sb, 1, "event_count_filter", e0Var.M());
        }
        if (e0Var.l() > 0) {
            sb.append("  filters {\n");
            Iterator<f0> it = e0Var.O().iterator();
            while (it.hasNext()) {
                S(sb, 2, it.next());
            }
        }
        R(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    public final String F(g0 g0Var) {
        if (g0Var == null) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (g0Var.N()) {
            V(sb, 0, "filter_id", Integer.valueOf(g0Var.l()));
        }
        V(sb, 0, "property_name", d().g(g0Var.J()));
        String strH = H(g0Var.K(), g0Var.L(), g0Var.M());
        if (!strH.isEmpty()) {
            V(sb, 0, "filter_type", strH);
        }
        S(sb, 1, g0Var.G());
        sb.append("}\n");
        return sb.toString();
    }

    public final String G(zzfn$zzi zzfn_zzi) {
        v0 v0VarB3;
        if (zzfn_zzi == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (oss.a() && b().o(cuq.v0) && zzfn_zzi.l() > 0) {
            f();
            if (lns.C0(zzfn_zzi.E(0).F3()) && zzfn_zzi.N()) {
                V(sb, 0, "UploadSubdomain", zzfn_zzi.L());
            }
        }
        for (c1 c1Var : zzfn_zzi.M()) {
            if (c1Var != null) {
                R(sb, 1);
                sb.append("bundle {\n");
                if (c1Var.a1()) {
                    V(sb, 1, LaunchConstant.PROTOCOL_VERSION, Integer.valueOf(c1Var.e2()));
                }
                if (css.a() && b().y(c1Var.F3(), cuq.u0) && c1Var.d1()) {
                    V(sb, 1, "session_stitching_token", c1Var.p0());
                }
                V(sb, 1, "platform", c1Var.n0());
                if (c1Var.V0()) {
                    V(sb, 1, "gmp_version", Long.valueOf(c1Var.i3()));
                }
                if (c1Var.i1()) {
                    V(sb, 1, "uploading_gmp_version", Long.valueOf(c1Var.A3()));
                }
                if (c1Var.T0()) {
                    V(sb, 1, "dynamite_version", Long.valueOf(c1Var.Y2()));
                }
                if (c1Var.B0()) {
                    V(sb, 1, "config_version", Long.valueOf(c1Var.K2()));
                }
                V(sb, 1, "gmp_app_id", c1Var.E());
                V(sb, 1, "admob_app_id", c1Var.E3());
                V(sb, 1, "app_id", c1Var.F3());
                V(sb, 1, DBTableConstants.ECGRecordTable.APPVERSION, c1Var.e0());
                if (c1Var.y0()) {
                    V(sb, 1, "app_version_major", Integer.valueOf(c1Var.C0()));
                }
                V(sb, 1, "firebase_instance_id", c1Var.k0());
                if (c1Var.S0()) {
                    V(sb, 1, "dev_cert_hash", Long.valueOf(c1Var.R2()));
                }
                V(sb, 1, "app_store", c1Var.d0());
                if (c1Var.h1()) {
                    V(sb, 1, "upload_timestamp_millis", Long.valueOf(c1Var.x3()));
                }
                if (c1Var.e1()) {
                    V(sb, 1, "start_timestamp_millis", Long.valueOf(c1Var.r3()));
                }
                if (c1Var.U0()) {
                    V(sb, 1, "end_timestamp_millis", Long.valueOf(c1Var.f3()));
                }
                if (c1Var.Z0()) {
                    V(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(c1Var.o3()));
                }
                if (c1Var.Y0()) {
                    V(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(c1Var.l3()));
                }
                V(sb, 1, "app_instance_id", c1Var.G3());
                V(sb, 1, "resettable_device_id", c1Var.o0());
                V(sb, 1, "ds_id", c1Var.j0());
                if (c1Var.X0()) {
                    V(sb, 1, "limited_ad_tracking", Boolean.valueOf(c1Var.w0()));
                }
                V(sb, 1, DBTableConstants.UserBoundDeviceTable.OS_VERSION, c1Var.m0());
                V(sb, 1, "device_model", c1Var.i0());
                V(sb, 1, "user_default_language", c1Var.q0());
                if (c1Var.g1()) {
                    V(sb, 1, "time_zone_offset_minutes", Integer.valueOf(c1Var.u2()));
                }
                if (c1Var.A0()) {
                    V(sb, 1, "bundle_sequential_index", Integer.valueOf(c1Var.j1()));
                }
                if (oss.a()) {
                    f();
                    if (lns.C0(c1Var.F3()) && b().o(cuq.v0) && c1Var.R0()) {
                        V(sb, 1, "delivery_index", Integer.valueOf(c1Var.I1()));
                    }
                }
                if (c1Var.c1()) {
                    V(sb, 1, "service_upload", Boolean.valueOf(c1Var.x0()));
                }
                V(sb, 1, "health_monitor", c1Var.l0());
                if (c1Var.b1()) {
                    V(sb, 1, "retry_counter", Integer.valueOf(c1Var.m2()));
                }
                if (c1Var.P0()) {
                    V(sb, 1, "consent_signals", c1Var.g0());
                }
                if (c1Var.W0()) {
                    V(sb, 1, "is_dma_region", Boolean.valueOf(c1Var.v0()));
                }
                if (c1Var.Q0()) {
                    V(sb, 1, "core_platform_services", c1Var.h0());
                }
                if (c1Var.O0()) {
                    V(sb, 1, "consent_diagnostics", c1Var.f0());
                }
                if (c1Var.f1()) {
                    V(sb, 1, "target_os_version", Long.valueOf(c1Var.u3()));
                }
                if (srs.a() && b().y(c1Var.F3(), cuq.C0)) {
                    V(sb, 1, "ad_services_version", Integer.valueOf(c1Var.l()));
                    if (c1Var.z0() && (v0VarB3 = c1Var.B3()) != null) {
                        R(sb, 2);
                        sb.append("attribution_eligibility_status {\n");
                        V(sb, 2, "eligible", Boolean.valueOf(v0VarB3.V()));
                        V(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(v0VarB3.a0()));
                        V(sb, 2, "pre_r", Boolean.valueOf(v0VarB3.b0()));
                        V(sb, 2, "r_extensions_too_old", Boolean.valueOf(v0VarB3.c0()));
                        V(sb, 2, "adservices_extension_too_old", Boolean.valueOf(v0VarB3.S()));
                        V(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(v0VarB3.P()));
                        V(sb, 2, "measurement_manager_disabled", Boolean.valueOf(v0VarB3.Z()));
                        R(sb, 2);
                        sb.append("}\n");
                    }
                }
                List<f1> listT0 = c1Var.t0();
                if (listT0 != null) {
                    for (f1 f1Var : listT0) {
                        if (f1Var != null) {
                            R(sb, 2);
                            sb.append("user_property {\n");
                            V(sb, 2, "set_timestamp_millis", f1Var.d0() ? Long.valueOf(f1Var.U()) : null);
                            V(sb, 2, "name", d().g(f1Var.X()));
                            V(sb, 2, "string_value", f1Var.Z());
                            V(sb, 2, "int_value", f1Var.c0() ? Long.valueOf(f1Var.S()) : null);
                            V(sb, 2, "double_value", f1Var.a0() ? Double.valueOf(f1Var.E()) : null);
                            R(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<w0> listR0 = c1Var.r0();
                c1Var.F3();
                if (listR0 != null) {
                    for (w0 w0Var : listR0) {
                        if (w0Var != null) {
                            R(sb, 2);
                            sb.append("audience_membership {\n");
                            if (w0Var.R()) {
                                V(sb, 2, "audience_id", Integer.valueOf(w0Var.l()));
                            }
                            if (w0Var.S()) {
                                V(sb, 2, "new_audience", Boolean.valueOf(w0Var.Q()));
                            }
                            U(sb, 2, "current_data", w0Var.O());
                            if (w0Var.T()) {
                                U(sb, 2, "previous_data", w0Var.P());
                            }
                            R(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<y0> listS0 = c1Var.s0();
                if (listS0 != null) {
                    for (y0 y0Var : listS0) {
                        if (y0Var != null) {
                            R(sb, 2);
                            sb.append("event {\n");
                            V(sb, 2, "name", d().c(y0Var.a0()));
                            if (y0Var.e0()) {
                                V(sb, 2, "timestamp_millis", Long.valueOf(y0Var.W()));
                            }
                            if (y0Var.d0()) {
                                V(sb, 2, "previous_timestamp_millis", Long.valueOf(y0Var.V()));
                            }
                            if (y0Var.c0()) {
                                V(sb, 2, DataCollection.COUNT, Integer.valueOf(y0Var.l()));
                            }
                            if (y0Var.R() != 0) {
                                W(sb, 2, y0Var.b0());
                            }
                            R(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                R(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    public final List<Long> J(List<Long> list, List<Integer> list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                zzj().G().b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    zzj().G().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    public final Map<String, Object> K(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(K((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList2.get(i);
                            i++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(K((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(K((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public final void O(a1.a aVar, Object obj) {
        ise.l(obj);
        aVar.A().y().w().z();
        if (obj instanceof String) {
            aVar.x((String) obj);
            return;
        }
        if (obj instanceof Long) {
            aVar.s(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            aVar.r(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            zzj().B().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                a1.a aVarX = a1.X();
                for (String str : bundle.keySet()) {
                    a1.a aVarV = a1.X().v(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        aVarV.s(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        aVarV.x((String) obj2);
                    } else if (obj2 instanceof Double) {
                        aVarV.r(((Double) obj2).doubleValue());
                    }
                    aVarX.t(aVarV);
                }
                if (aVarX.q() > 0) {
                    arrayList.add((a1) ((u1) aVarX.zzag()));
                }
            }
        }
        aVar.u(arrayList);
    }

    public final void P(c1.a aVar) {
        zzj().F().a("Checking account type status for ad personalization signals");
        if (d0(aVar.X0())) {
            zzj().A().a("Turning off ad personalization due to account type");
            f1 f1Var = (f1) ((u1) f1.V().t("_npa").v(c().p()).s(1L).zzag());
            int i = 0;
            while (true) {
                if (i >= aVar.X()) {
                    aVar.A(f1Var);
                    break;
                } else {
                    if ("_npa".equals(aVar.G0(i).X())) {
                        aVar.u(i, f1Var);
                        break;
                    }
                    i++;
                }
            }
            a aVarB = a.b(aVar.Z0());
            aVarB.d(zzin.zza.AD_PERSONALIZATION, zzai.CHILD_ACCOUNT);
            aVar.m0(aVarB.toString());
        }
    }

    public final void Q(f1.a aVar, Object obj) {
        ise.l(obj);
        aVar.x().u().q();
        if (obj instanceof String) {
            aVar.w((String) obj);
            return;
        }
        if (obj instanceof Long) {
            aVar.s(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            aVar.r(((Double) obj).doubleValue());
        } else {
            zzj().B().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public final void S(StringBuilder sb, int i, f0 f0Var) {
        if (f0Var == null) {
            return;
        }
        R(sb, i);
        sb.append("filter {\n");
        if (f0Var.M()) {
            V(sb, i, "complement", Boolean.valueOf(f0Var.L()));
        }
        if (f0Var.O()) {
            V(sb, i, "param_name", d().f(f0Var.K()));
        }
        if (f0Var.P()) {
            int i2 = i + 1;
            zzff$zzf zzff_zzfJ = f0Var.J();
            if (zzff_zzfJ != null) {
                R(sb, i2);
                sb.append("string_filter");
                sb.append(" {\n");
                if (zzff_zzfJ.M()) {
                    V(sb, i2, "match_type", zzff_zzfJ.E().name());
                }
                if (zzff_zzfJ.L()) {
                    V(sb, i2, "expression", zzff_zzfJ.H());
                }
                if (zzff_zzfJ.K()) {
                    V(sb, i2, "case_sensitive", Boolean.valueOf(zzff_zzfJ.J()));
                }
                if (zzff_zzfJ.l() > 0) {
                    R(sb, i + 2);
                    sb.append("expression_list {\n");
                    for (String str : zzff_zzfJ.I()) {
                        R(sb, i + 3);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                R(sb, i2);
                sb.append("}\n");
            }
        }
        if (f0Var.N()) {
            T(sb, i + 1, "number_filter", f0Var.I());
        }
        R(sb, i);
        sb.append("}\n");
    }

    public final void W(StringBuilder sb, int i, List<a1> list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        for (a1 a1Var : list) {
            if (a1Var != null) {
                R(sb, i2);
                sb.append("param {\n");
                V(sb, i2, "name", a1Var.h0() ? d().f(a1Var.b0()) : null);
                V(sb, i2, "string_value", a1Var.i0() ? a1Var.c0() : null);
                V(sb, i2, "int_value", a1Var.g0() ? Long.valueOf(a1Var.V()) : null);
                V(sb, i2, "double_value", a1Var.e0() ? Double.valueOf(a1Var.E()) : null);
                if (a1Var.T() > 0) {
                    W(sb, i2, a1Var.d0());
                }
                R(sb, i2);
                sb.append("}\n");
            }
        }
    }

    public final boolean X(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(zzb().currentTimeMillis() - j) > j2;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    public final byte[] c0(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.zzj().B().b("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    public final boolean d0(String str) {
        if (wms.a() && b().o(cuq.U0)) {
            return false;
        }
        ise.l(str);
        bgr bgrVarC0 = l().C0(str);
        return bgrVarC0 != null && c().t() && bgrVarC0.y() && m().R(str);
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    public final byte[] e0(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i);
            }
        } catch (IOException e) {
            this.zzj().B().b("Failed to ungzip content", e);
            throw e;
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    public final List<Integer> f0() throws NumberFormatException {
        Map<String, String> mapC = cuq.c(this.b.zza());
        if (mapC == null || mapC.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iIntValue = cuq.Q.a(null).intValue();
        for (Map.Entry<String, String> entry : mapC.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int i = Integer.parseInt(entry.getValue());
                    if (i != 0) {
                        arrayList.add(Integer.valueOf(i));
                        if (arrayList.size() >= iIntValue) {
                            zzj().G().b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    zzj().G().b("Experiment ID NumberFormatException", e);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ o j() {
        return super.j();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ vws k() {
        return super.k();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ rnq l() {
        return super.l();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ d m() {
        return super.m();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ qhs n() {
        return super.n();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ jls o() {
        return super.o();
    }

    @Override // com.oplus.aiunit.vision.mls
    public final boolean s() {
        return false;
    }

    public final long u(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return v(str.getBytes(Charset.forName("UTF-8")));
    }

    @WorkerThread
    public final long v(byte[] bArr) throws NoSuchAlgorithmException {
        ise.l(bArr);
        f().i();
        MessageDigest messageDigestQ0 = lns.Q0();
        if (messageDigestQ0 != null) {
            return lns.w(messageDigestQ0.digest(bArr));
        }
        zzj().B().a("Failed to get MD5");
        return 0L;
    }

    public final Bundle x(Map<String, Object> map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(x((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public final <T extends Parcelable> T y(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            zzj().B().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final y0 z(rqq rqqVar) {
        y0.a aVarU = y0.X().u(rqqVar.e);
        Iterator<String> it = rqqVar.f.iterator();
        while (it.hasNext()) {
            String next = it.next();
            a1.a aVarV = a1.X().v(next);
            Object objZzc = rqqVar.f.zzc(next);
            ise.l(objZzc);
            O(aVarV, objZzc);
            aVarU.v(aVarV);
        }
        return (y0) ((u1) aVarU.zzag());
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
