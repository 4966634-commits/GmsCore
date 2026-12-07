package l80;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.bin;
import com.oplus.aiunit.vision.cnh;
import com.oplus.aiunit.vision.de5;
import com.oplus.aiunit.vision.ht9;
import com.oplus.aiunit.vision.ll0;
import com.oplus.aiunit.vision.lt9;
import com.oplus.aiunit.vision.yn9;
import java.io.File;

/* loaded from: classes2.dex */
public class i {
    public Context a;
    public e f;
    public b g;
    public lt9 o;
    public bin p;
    public ht9 y;
    public boolean z;
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "HLog_File_";
    public String h = "";
    public int i = 3;
    public int j = 3;
    public int k = 7;
    public String l = "";
    public String m = "";
    public String n = "";
    public String q = "";
    public String r = "";
    public long s = 500;
    public int t = 0;
    public boolean u = true;
    public String v = null;
    public boolean w = true;
    public boolean x = false;
    public long A = 8;
    public long B = 1761607680;
    public long C = 52428800;
    public int D = 50000;
    public int E = 768000;

    public static class a {
        public i a = new i();

        public a(Context context, String str, String str2, String str3, b bVar, e eVar) {
            ll0.x(context);
            ll0.y(context);
            this.a.I(context);
            this.a.F(str);
            this.a.N(str2);
            this.a.O(str3);
            this.a.J(bVar);
            this.a.Q(eVar);
        }

        public i a() {
            i iVar = this.a;
            i iVarB = b(iVar, iVar.f());
            this.a = iVarB;
            return iVarB;
        }

        public final i b(i iVar, Context context) {
            if (TextUtils.isEmpty(iVar.A())) {
                iVar.U(context.getPackageName());
            }
            if (TextUtils.isEmpty(iVar.d())) {
                String strX = i.x(context);
                StringBuilder sb = new StringBuilder();
                sb.append(strX);
                String str = File.separator;
                sb.append(str);
                sb.append("HeyTap");
                sb.append(str);
                sb.append("HLog_cache");
                iVar.G(sb.toString());
            }
            iVar.G(f(iVar));
            File file = new File(iVar.d());
            if (!file.exists()) {
                file.mkdirs();
            }
            if (iVar.t() == null) {
                iVar.P(new yn9());
            }
            if (TextUtils.isEmpty(iVar.v())) {
                String strX2 = i.x(context);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strX2);
                String str2 = File.separator;
                sb2.append(str2);
                sb2.append("HeyTap");
                sb2.append(str2);
                sb2.append("HLog_file");
                String string = sb2.toString();
                iVar.R(string);
                iVar.V(string);
                cnh.a().n("opush-nx-dir", string);
            }
            File file2 = new File(iVar.v());
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(iVar.B());
            if (!file3.exists()) {
                file3.mkdirs();
            }
            if (iVar.z() == null) {
                iVar.T(new bin());
            }
            if (iVar.p() < 0) {
                iVar.M(500L);
            }
            return iVar;
        }

        public a c(int i) {
            this.a.H(i);
            return this;
        }

        public a d(int i) {
            this.a.K(i);
            return this;
        }

        public a e(int i) {
            this.a.L(i);
            return this;
        }

        public final String f(i iVar) {
            String strC = iVar.c();
            String strQ = iVar.q();
            String strJ = ll0.j(iVar.f());
            StringBuilder sb = new StringBuilder();
            String strD = iVar.d();
            sb.append(strD);
            String str = File.separator;
            if (!strD.endsWith(str)) {
                sb.append(str);
            }
            iVar.v().endsWith(str);
            if (!TextUtils.isEmpty(strC) && !TextUtils.isEmpty(strQ)) {
                sb.append(strC + "_" + strQ);
                sb.append(str);
            } else if (!TextUtils.isEmpty(strC)) {
                sb.append(strC);
                sb.append(str);
            } else if (!TextUtils.isEmpty(strQ)) {
                sb.append(strQ);
                sb.append(str);
            }
            if (!TextUtils.isEmpty(strJ)) {
                sb.append(strJ);
                sb.append(str);
            }
            Log.d("HLog_Settings", "Isolated Cache paths generated: " + ((Object) sb));
            return sb.toString();
        }

        public a g(String str) {
            this.a.S(str);
            return this;
        }
    }

    public interface b {
        String a();
    }

    public interface c {
    }

    @Deprecated
    public interface d {
    }

    public interface e {
        String a();

        String b();

        String getGuid();
    }

    public static String x(Context context) {
        if (context == null) {
            Log.e("Error", "context is null, hlog init failure ...");
            return "";
        }
        context.getCacheDir().getAbsolutePath();
        try {
            String absolutePath = context.getExternalCacheDir().getAbsolutePath();
            return TextUtils.isEmpty(absolutePath) ? context.getCacheDir().getAbsolutePath() : absolutePath;
        } catch (Exception e2) {
            Log.e("HLog", "hlog direction error : " + e2.toString());
            return (context.getApplicationContext() == null || context.getApplicationContext().getExternalFilesDir(null) == null) ? context.getCacheDir().getAbsolutePath() : context.getApplicationContext().getExternalFilesDir(null).getAbsolutePath();
        }
    }

    public String A() {
        return this.h;
    }

    public String B() {
        return this.d;
    }

    public ht9 C() {
        if (this.y == null) {
            this.y = new de5();
        }
        return this.y;
    }

    public boolean D() {
        return this.z;
    }

    public boolean E() {
        return this.u;
    }

    @Deprecated
    public void F(String str) {
        this.l = str;
    }

    @Deprecated
    public void G(String str) {
        this.c = str;
        cnh.a().n("cache-nx-dir", str);
    }

    public void H(int i) {
        this.j = i;
    }

    public void I(Context context) {
        this.a = context;
        if (context != null) {
            ll0.x(context);
        }
    }

    public void J(b bVar) {
        this.g = bVar;
    }

    public void K(int i) {
        if (i >= 3 && i <= 30) {
            this.k = i;
            return;
        }
        Log.e("HLog_Settings", "日志缓存时间至少3天,最长30天," + i + "天不合法");
    }

    public void L(int i) {
        this.i = i;
    }

    @Deprecated
    public void M(long j) {
        if (j < 500) {
            return;
        }
        this.s = j;
    }

    @Deprecated
    public void N(String str) {
        this.m = str;
    }

    @Deprecated
    public void O(String str) {
        this.n = str;
    }

    @Deprecated
    public void P(lt9 lt9Var) {
        this.o = lt9Var;
    }

    public void Q(e eVar) {
        this.f = eVar;
    }

    @Deprecated
    public void R(String str) {
        this.b = str;
        cnh.a().n("log-nx-dir", str);
    }

    public void S(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ll0.z(str);
        this.v = str;
    }

    @Deprecated
    public void T(bin binVar) {
        this.p = binVar;
    }

    public void U(String str) {
        this.h = str;
    }

    @Deprecated
    public void V(String str) {
        this.d = str;
        TextUtils.isEmpty(str);
    }

    public long b() {
        return this.B;
    }

    public String c() {
        return this.l;
    }

    public String d() {
        return this.c;
    }

    public int e() {
        return this.j;
    }

    public Context f() {
        return this.a;
    }

    public b g() {
        return this.g;
    }

    public int h() {
        return this.t;
    }

    public int i() {
        return this.k;
    }

    public int j() {
        return this.i;
    }

    public int k() {
        return this.D;
    }

    public c l() {
        return null;
    }

    @Deprecated
    public d m() {
        return null;
    }

    public int n() {
        return this.E;
    }

    public long o() {
        return this.A;
    }

    public long p() {
        if (this.s < 500) {
            this.s = 500L;
        }
        return this.s;
    }

    public String q() {
        return this.m;
    }

    public long r() {
        return this.C;
    }

    public String s() {
        return this.e + this.l + "_";
    }

    public lt9 t() {
        return this.o;
    }

    public e u() {
        return this.f;
    }

    public String v() {
        return this.b;
    }

    public String w() {
        return this.v;
    }

    public String y() {
        return this.q;
    }

    public bin z() {
        return this.p;
    }
}
